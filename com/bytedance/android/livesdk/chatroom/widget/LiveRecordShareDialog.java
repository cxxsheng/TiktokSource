package com.bytedance.android.livesdk.chatroom.widget;

import X.AsyncTaskC532060Kn3;
import X.C07GS;
import X.C0WW3;
import X.C0XNL;
import X.C1261570ipE;
import X.C1295704vQ;
import X.C1427140n8H;
import X.C1621630sBy;
import X.C1646680sqN;
import X.C1873907Fm;
import X.C1960907fQ;
import X.C20675715oe;
import X.C21244117y8;
import X.C439940H6v;
import X.C818860VxZ;
import X.C940080aSh;
import X.InterfaceC1774330wAG;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.PointF;
import android.media.MediaScannerConnection;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.MimeTypeMap;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.room.api.ILiveShareService;
import com.bytedance.android.live.room.api.share.model.LiveShareType;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper;
import com.bytedance.android.livesdk.chatroom.ui.LiveRecordSaveDialog;
import com.bytedance.android.livesdk.chatroom.widget.LiveRecordShareDialog;
import com.bytedance.android.livesdk.log.MobLogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadAsyncTask;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class LiveRecordShareDialog extends Dialog implements View.OnClickListener, SurfaceHolder.Callback, MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, WeakHandler.IHandler {
    public static final String TAG = "LiveRecordShareDialog";
    public AsyncContext _async_context;
    public CompositeDisposable compositeDisposable;
    public final Activity mActivity;
    public View mAnchorActionContainer;
    public View mAudienceActionContainer;
    public String mFilePath;
    public WeakHandler mHandler;
    public boolean mHasPublished;
    public boolean mHasSaved;
    public boolean mHasSharedVideo;
    public HSImageView mImagePreviewView;
    public boolean mIsAnchor;
    public boolean mIsPublishing;
    public boolean mIsSaving;
    public boolean mIsViewValid;
    public MediaPlayer mMediaPlayer;
    public Dialog mProgressDialog;
    public C07GS mRecordResultDeliver;
    public Room mRoom;
    public int mSharedPlatform;
    public String mThumbnailPath;
    public int mType;
    public SurfaceView mVideoPreviewView;
    public String mVideoUrl;

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    /* renamed from: com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_-670811078_android_media_MediaScannerConnection_scanFile, reason: not valid java name */
    public static void m305x89c27308(Context context, String[] strArr, String[] strArr2, MediaScannerConnection.OnScanCompletedListener onScanCompletedListener) {
        if (HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class)) {
            MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
            return;
        }
        Object[] objArr = {context, strArr, strArr2, onScanCompletedListener};
        if (HeliosOptimize.shouldSkip(104400, MediaScannerConnection.class, objArr)) {
            MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/content/Context;[Ljava/lang/String;[Ljava/lang/String;Landroid/media/MediaScannerConnection$OnScanCompletedListener;)V");
        extraInfo.setHashTokenValue(-670811078);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(104400, "android/media/MediaScannerConnection", "scanFile", MediaScannerConnection.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        MediaScannerConnection.scanFile(context, strArr, strArr2, onScanCompletedListener);
    }

    private void upload() {
    }

    public void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__onStop$___twin___() {
        super.onStop();
    }

    public void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Throwable {
        ViewEventTracker.onViewClick(view);
        com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    private void initAnchorActionView() {
        this.mAudienceActionContainer.setVisibility(8);
        this.mAnchorActionContainer.setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mAnchorActionContainer, this);
    }

    private void publish() {
        if (!this.mIsSaving && !this.mIsPublishing) {
            if (this.mHasPublished) {
                ToastUtil.centerToast(R.string.__res_0x7f11a440);
                return;
            }
            MediaPlayer mediaPlayer = this.mMediaPlayer;
            if (mediaPlayer != null) {
                int duration = mediaPlayer.getDuration();
                if (duration <= 0 || duration > 15000) {
                    ToastUtil.centerToast(R.string.__res_0x7f11a43d);
                }
            }
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.mIsViewValid = true;
        if (this.mType == 0) {
            this.mImagePreviewView.setImageURI(Uri.fromFile(new File(this.mFilePath)));
        } else {
            android_view_SurfaceHolder_fork_by_transmit_addCallback(this.mVideoPreviewView.getHolder(), this);
        }
    }

    public void save() {
        if (!this.mIsSaving && !this.mIsPublishing) {
            if (this.mHasSaved) {
                ToastUtil.centerToast(R.string.__res_0x7f11a443);
                return;
            }
            this.mIsSaving = true;
            updateProgressView(true);
            AsyncTaskHook.execute(new AsyncTaskC532060Kn3(this.mHandler, 0), this.mFilePath);
        }
    }

    private void initAudienceActionView() {
        if (1 == this.mType) {
            this.mAnchorActionContainer.setVisibility(0);
            this.mAudienceActionContainer.setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mAnchorActionContainer, this);
            return;
        }
        this.mAudienceActionContainer.setVisibility(0);
        this.mAnchorActionContainer.setVisibility(8);
        ViewGroup viewGroup = (ViewGroup) findViewById(R.id.ej);
        if (C439940H6v.LIZ(getContext(), "com.tencent.mm")) {
            viewGroup.addView(getActionView(1));
            viewGroup.addView(getActionView(2));
        }
        if (C439940H6v.LIZ(getContext(), "com.tencent.mobileqq")) {
            viewGroup.addView(getActionView(3));
        }
        viewGroup.addView(getActionView(4));
    }

    private void saveBefore() {
        if (Build.VERSION.SDK_INT >= 33) {
            save();
        } else {
            if (C1646680sqN.LIZ.getValue().booleanValue()) {
                Activity activityLIZ = C1295704vQ.LIZ(C1621630sBy.LJI());
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8(activityLIZ).LIZIZ(new InterfaceC1774330wAG() { // from class: X.1Ek6
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... strArr) {
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... strArr) {
                        this.LIZ.save();
                    }
                }, null, TokenCert.with("bpea-live_record_LiveRecordShareDialog"), "android.permission.WRITE_EXTERNAL_STORAGE");
                return;
            }
            save();
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public void onDetachedFromWindow() {
        MediaPlayer mediaPlayer;
        super.onDetachedFromWindow();
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.mIsViewValid = false;
        Dialog dialog = this.mProgressDialog;
        if (dialog != null && dialog.isShowing()) {
            this.mProgressDialog.dismiss();
        }
        if (1 == this.mType && (mediaPlayer = this.mMediaPlayer) != null) {
            mediaPlayer.stop();
            this.mMediaPlayer.release();
        }
        if (this.mHasSharedVideo && ServiceManager.getService(IRoomService.class) != null) {
            ((C940080aSh) ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).roomInteractService()).LIZ(null, this.mRoom.getId(), this.mSharedPlatform, 3, this.mRoom.getLabels());
        }
        this.compositeDisposable.clear();
    }

    public void setRecordResultDeliver(C07GS c07gs) {
        this.mRecordResultDeliver = c07gs;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(LiveRecordShareDialog liveRecordShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveRecordShareDialog, false);
        }
        liveRecordShareDialog.com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(LiveRecordShareDialog liveRecordShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveRecordShareDialog, true);
        }
        liveRecordShareDialog.com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(LiveRecordShareDialog liveRecordShareDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(liveRecordShareDialog, false);
        }
        liveRecordShareDialog.com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__onStop$___twin___();
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        if (!this.mIsViewValid) {
            return;
        }
        mediaPlayer.start();
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        if (!this.mIsViewValid) {
            return;
        }
        mediaPlayer.start();
    }

    private void updateMediaStore(File file) {
        final Context contextLJI = C1621630sBy.LJI();
        m305x89c27308(contextLJI, new String[]{file.getAbsolutePath()}, new String[]{MimeTypeMap.getSingleton().getMimeTypeFromExtension("3gp"), MimeTypeMap.getSingleton().getMimeTypeFromExtension("mp4")}, new MediaScannerConnection.OnScanCompletedListener() { // from class: X.0zSi
            @Override // android.media.MediaScannerConnection.OnScanCompletedListener
            public final void onScanCompleted(String str, Uri uri) {
                Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
                intent.setData(uri);
                contextLJI.sendBroadcast(intent);
                String str2 = LiveRecordShareDialog.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onScanCompleted,path=");
                sb.append(str);
                ALogger.d(str2, StringBuilderCache.release(sb));
            }
        });
    }

    private View getActionView(int i) {
        int i2;
        int i3;
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d42d4, (ViewGroup) null);
        viewInflate.setTag(Integer.valueOf(i));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, this);
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.image);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        switch (i) {
            case 1:
                i2 = R.drawable.__res_0x7f086cd2;
                i3 = R.string.__res_0x7f11a44d;
                break;
            case 2:
                i2 = R.drawable.__res_0x7f086cd1;
                i3 = R.string.__res_0x7f11a448;
                break;
            case 3:
                i2 = R.drawable.__res_0x7f086cc7;
                i3 = R.string.__res_0x7f11a44a;
                break;
            case 4:
                i2 = R.drawable.__res_0x7f086cce;
                i3 = R.string.__res_0x7f11b364;
                break;
            case 5:
                i2 = R.drawable.__res_0x7f086cc9;
                i3 = R.string.__res_0x7f11a44b;
                break;
            case 6:
                i2 = R.drawable.__res_0x7f086a45;
                i3 = R.string.__res_0x7f11a44c;
                break;
            case 7:
                i2 = R.drawable.__res_0x7f086a44;
                i3 = R.string.__res_0x7f11a449;
                break;
            default:
                return viewInflate;
        }
        imageView.setImageResource(i2);
        if (i3 != -1) {
            textView.setText(i3);
            return viewInflate;
        }
        return viewInflate;
    }

    private void logShareScreenshot(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", this.mRoom.getRequestId());
            jSONObject.put("log_pb", this.mRoom.getLog_pb());
            jSONObject.put("source", this.mRoom.getUserFrom());
            MobLogger.with(getContext()).send("share_cut", str, this.mRoom.getId(), this.mRoom.getId(), jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.liv320", "lshscr5", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    private void updateProgressView(boolean z) {
        if (!z) {
            Dialog dialog = this.mProgressDialog;
            if (dialog != null && dialog.isShowing()) {
                this.mProgressDialog.dismiss();
                return;
            }
            return;
        }
        Dialog dialog2 = this.mProgressDialog;
        if (dialog2 == null) {
            LiveRecordSaveDialog liveRecordSaveDialog = new LiveRecordSaveDialog(C1295704vQ.LIZ(getContext()));
            liveRecordSaveDialog.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a444));
            liveRecordSaveDialog.setCancelable(false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveRecordSaveDialog);
            this.mProgressDialog = liveRecordSaveDialog;
            return;
        }
        if (dialog2.isShowing()) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(this.mProgressDialog);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i == 2) {
                Object obj = message.obj;
                if (obj instanceof String) {
                    this.mThumbnailPath = (String) obj;
                    return;
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f11a438);
                    return;
                }
            }
            return;
        }
        this.mIsSaving = false;
        updateProgressView(false);
        Object obj2 = message.obj;
        if (obj2 instanceof File) {
            File file = (File) obj2;
            this.mFilePath = file.getAbsolutePath();
            updateMediaStore(file);
            ToastUtil.centerToast(R.string.__res_0x7f11a443);
            this.mHasSaved = true;
            C07GS c07gs = this.mRecordResultDeliver;
            if (c07gs == null) {
                return;
            }
            ((C1960907fQ) c07gs).LIZIZ();
            return;
        }
        ToastUtil.centerToast(R.string.__res_0x7f11a442);
        C07GS c07gs2 = this.mRecordResultDeliver;
        if (c07gs2 == null) {
            return;
        }
        ((C1960907fQ) c07gs2).LIZ(message.obj);
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        View viewFindViewById = findViewById(R.id.close);
        this.mImagePreviewView = (HSImageView) findViewById(R.id.image);
        this.mVideoPreviewView = (SurfaceView) findViewById(R.id._4aw_res_0x7f0ac4cc);
        this.mAnchorActionContainer = findViewById(R.id.alq);
        this.mAudienceActionContainer = findViewById(R.id.a6q);
        this.mImagePreviewView.getHierarchy().setActualImageFocusPoint(new PointF(0.5f, 0.0f));
        if (this.mType == 0) {
            this.mImagePreviewView.setVisibility(0);
            this.mVideoPreviewView.setVisibility(8);
        } else {
            this.mImagePreviewView.setVisibility(8);
            this.mVideoPreviewView.setVisibility(0);
            android_view_SurfaceHolder_fork_by_transmit_addCallback(this.mVideoPreviewView.getHolder(), this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, this);
        if (this.mIsAnchor) {
            initAnchorActionView();
        } else {
            initAudienceActionView();
        }
    }

    public void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__onClick$___twin___(View view) throws Throwable {
        if (R.id.close == view.getId()) {
            dismiss();
        } else if (R.id.alq == view.getId()) {
            saveBefore();
        }
        if (!(view.getTag() instanceof Integer)) {
        }
        int iIntValue = ((Integer) view.getTag()).intValue();
        switch (iIntValue) {
            case 1:
                share(iIntValue, "weixin", "user_weixin");
                break;
            case 2:
                share(iIntValue, "weixin_moment", "user_weixin_moment");
                break;
            case 3:
                share(iIntValue, "qq", "user_qq");
                break;
            case 4:
                if (!((ILiveShareService) ServiceManager.getService(ILiveShareService.class)).isShareAvailable(this.mActivity, "weibo")) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b365);
                    break;
                } else {
                    share(iIntValue, "weibo", "user_weibo");
                    break;
                }
            case 5:
                share(iIntValue, "qzone", "user_qzone");
                break;
            case 6:
                saveBefore();
                break;
            case 7:
                publish();
                break;
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(LiveRecordShareDialog liveRecordShareDialog, View view) throws Throwable {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveRecordShareDialog, view);
        } else {
            OperateMonitor.onClick(view, liveRecordShareDialog.getClass().getName());
            com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(liveRecordShareDialog, view);
        }
    }

    public static void com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(LiveRecordShareDialog liveRecordShareDialog, View view) throws Throwable {
        String simpleName;
        liveRecordShareDialog.com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(liveRecordShareDialog.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.liv320", "com_bytedance_android_livesdk_chatroom_widget_LiveRecordShareDialog_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaPlayer onError, what = ");
        sb.append(i);
        sb.append(" extra = ");
        sb.append(i2);
        sb.append(" ,fileExist=");
        sb.append(FileUtils.checkFileExists(this.mFilePath));
        ALogger.e(str, StringBuilderCache.release(sb));
        mediaPlayer.release();
        this.mMediaPlayer = null;
        ToastUtil.centerToast(R.string.__res_0x7f11a457);
        return false;
    }

    private void share(final int i, String str, String str2) throws Throwable {
        C1873907Fm c1873907Fm = new C1873907Fm();
        if (this.mType == 0) {
            ILiveShareService iLiveShareService = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
            C20675715oe c20675715oeBuilder = ShareParams.builder();
            c20675715oeBuilder.LIZ = str;
            c20675715oeBuilder.LJIJI = this.mFilePath;
            c1873907Fm.LIZLLL = c20675715oeBuilder.LIZ();
            c1873907Fm.LIZIZ = this.mActivity;
            Single<C1427140n8H> singleShare = iLiveShareService.share(c1873907Fm.LIZ(), TAG, LiveShareType.SHARE_THIRD, null);
            if (singleShare != null) {
                singleShare.observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<Object>() { // from class: X.1Ek5
                    @Override // io.reactivex.SingleObserver
                    public final void onSuccess(Object obj) {
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onError(Throwable th) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a447);
                    }

                    @Override // io.reactivex.SingleObserver
                    public final void onSubscribe(Disposable disposable) {
                        this.a.compositeDisposable.add(disposable);
                    }
                });
            }
            logShareScreenshot(str2);
            return;
        }
        if (TextUtils.isEmpty(this.mThumbnailPath)) {
            final WeakHandler weakHandler = this.mHandler;
            AsyncTaskHook.execute(new PthreadAsyncTask<String, Void, String>(weakHandler) { // from class: X.0KfL
                public final Handler h;
                public final int i = 2;

                {
                    this.h = weakHandler;
                }

                @Override // android.os.AsyncTask
                public final void onPostExecute(Object obj) {
                    this.h.obtainMessage(this.i, obj).sendToTarget();
                }

                /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
                @Override // android.os.AsyncTask
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object doInBackground(java.lang.Object[] r8) {
                    /*
                        r7 = this;
                        java.lang.String[] r8 = (java.lang.String[]) r8
                        r6 = 0
                        if (r8 == 0) goto La4
                        int r1 = r8.length
                        r0 = 1
                        if (r1 < r0) goto La4
                        r1 = 0
                        r0 = r8[r1]
                        boolean r0 = android.text.TextUtils.isEmpty(r0)
                        if (r0 != 0) goto La4
                        r1 = r8[r1]
                        r0 = 320(0x140, float:4.48E-43)
                        android.graphics.Bitmap r5 = android.media.ThumbnailUtils.createVideoThumbnail(r1, r0)
                        if (r5 == 0) goto La4
                        java.lang.StringBuilder r2 = new java.lang.StringBuilder
                        r2.<init>()
                        long r0 = java.lang.System.currentTimeMillis()
                        r2.append(r0)
                        java.lang.String r0 = ".png"
                        r2.append(r0)
                        java.lang.String r3 = r2.toString()
                        android.content.Context r0 = X.C1621630sBy.LJI()
                        if (r0 == 0) goto L74
                        java.io.File r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r0)
                        if (r0 == 0) goto L74
                        java.lang.String r0 = r0.getAbsolutePath()
                    L41:
                        if (r0 == 0) goto L72
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        r1.append(r0)
                        java.lang.String r2 = java.io.File.separator
                        r1.append(r2)
                        java.lang.String r0 = "thumbnail"
                        r1.append(r0)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        boolean r0 = X.C1952607e5.LIZIZ(r1)
                        if (r0 == 0) goto L72
                        java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
                        r0.append(r1)
                        r0.append(r2)
                        r0.append(r3)
                        java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
                    L6f:
                        if (r1 == 0) goto La4
                        goto L76
                    L72:
                        r1 = r6
                        goto L6f
                    L74:
                        r0 = r6
                        goto L41
                    L76:
                        X.C1952607e5.LIZ(r5, r1)     // Catch: java.io.IOException -> L83 java.lang.Throwable -> L99
                        boolean r0 = r5.isRecycled()
                        if (r0 != 0) goto L82
                        r5.recycle()
                    L82:
                        return r1
                    L83:
                        r4 = move-exception
                        java.lang.String r3 = "c.b.a.li.ch.rec.cre39"
                        java.lang.String r2 = "doinba"
                        java.lang.String r1 = "java/io/IOException"
                        java.lang.String r0 = "1"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L99
                        boolean r0 = r5.isRecycled()
                        if (r0 != 0) goto La4
                        r5.recycle()
                        return r6
                    L99:
                        r1 = move-exception
                        boolean r0 = r5.isRecycled()
                        if (r0 != 0) goto La3
                        r5.recycle()
                    La3:
                        throw r1
                    La4:
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.AsyncTaskC527280KfL.doInBackground(java.lang.Object[]):java.lang.Object");
                }
            }, this.mFilePath);
            return;
        }
        if (TextUtils.isEmpty(this.mVideoUrl)) {
            upload();
            return;
        }
        ILiveShareService iLiveShareService2 = (ILiveShareService) ServiceManager.getService(ILiveShareService.class);
        C20675715oe c20675715oeBuilder2 = ShareParams.builder();
        c20675715oeBuilder2.LIZ = str;
        c20675715oeBuilder2.LJIJI = this.mThumbnailPath;
        c1873907Fm.LIZLLL = c20675715oeBuilder2.LIZ();
        c1873907Fm.LIZIZ = this.mActivity;
        Single<C1427140n8H> singleShare2 = iLiveShareService2.share(c1873907Fm.LIZ(), TAG, LiveShareType.SHARE_THIRD, null);
        if (singleShare2 == null) {
            return;
        }
        singleShare2.observeOn(AndroidSchedulers.mainThread()).subscribe(new SingleObserver<C1427140n8H>() { // from class: X.1Ek4
            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                ToastUtil.centerToast(R.string.__res_0x7f11a447);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
                this.b.compositeDisposable.add(disposable);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(C1427140n8H c1427140n8H) {
                LiveRecordShareDialog liveRecordShareDialog = this.b;
                liveRecordShareDialog.mHasSharedVideo = true;
                liveRecordShareDialog.mSharedPlatform = i;
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        if (this.mType != 1) {
            return;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        } else {
            this.mMediaPlayer = RecordPreviewMediaPlayerWrapper.create(getContext());
        }
        this.mMediaPlayer.setSurface(surfaceHolder.getSurface());
        try {
            this.mMediaPlayer.setIntOption(36, 1);
            this.mMediaPlayer.setOnCompletionListener(this);
            this.mMediaPlayer.setOnPreparedListener(this);
            this.mMediaPlayer.setOnErrorListener(this);
            this.mMediaPlayer.setDataSource(this.mFilePath);
            this.mMediaPlayer.setVolume(0.0f, 0.0f);
            this.mMediaPlayer.prepareAsync();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.w.liv320", "surcha1", "java/io/IOException", ProfileManager.VERSION);
            this.mMediaPlayer = null;
            ToastUtil.centerToast(R.string.__res_0x7f11a457);
            ALogger.e(TAG, "surfaceChanged-exception", e);
        }
    }

    public LiveRecordShareDialog(Activity activity, Room room, boolean z, int i, String str) {
        super(activity, R.style.__res_0x7f120c18);
        this.compositeDisposable = new CompositeDisposable();
        setContentView(LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d3a14, (ViewGroup) null), new ViewGroup.LayoutParams((int) UIUtils.dip2Px(activity, 306.0f), (int) UIUtils.dip2Px(activity, 541.0f)));
        setCancelable(false);
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("Type is illegal");
        }
        if (!TextUtils.isEmpty(str)) {
            this.mRoom = room;
            this.mIsAnchor = z;
            this.mType = i;
            this.mFilePath = str;
            WeakHandler weakHandler = new WeakHandler(this);
            QmiHandler.setName2(weakHandler, "LiveRecordShareDialog_<init>_mHandler");
            this.mHandler = weakHandler;
            this.mActivity = activity;
            return;
        }
        throw new RuntimeException("File path is empty");
    }
}
