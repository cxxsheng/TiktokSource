package com.bytedance.android.livesdk.chatroom.record;

import X.AsyncTaskC532060Kn3;
import X.C04T1;
import X.C07GS;
import X.C0WW3;
import X.C0XNL;
import X.C1263404qD;
import X.C1295704vQ;
import X.C1439060nRV;
import X.C1566205xx;
import X.C15941065w;
import X.C15B2;
import X.C15B3;
import X.C1621630sBy;
import X.C1646680sqN;
import X.C1713006gX;
import X.C184D;
import X.C1872707Fa;
import X.C1960907fQ;
import X.C20521815Bt;
import X.C21244117y8;
import X.C2294181EkH;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C918110ZtG;
import X.C941030aUE;
import X.InterfaceC1461790o2A;
import X.InterfaceC1774330wAG;
import X.InterfaceC1818706xa;
import X.InterfaceC1962007fb;
import X.RunnableC2294111EkA;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS47S0100000_10;
import Y.AConsumerS129S0100000_42;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserAttr;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveHashTag;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.ui.LiveRecordSaveDialog;
import com.bytedance.android.livesdk.config.LIVE_FANS_GROUP_GUIDE_SHARE;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.android.livesdk.pluggableinterface.IShareGuideService;
import com.bytedance.android.livesdk.record.admin.AdminRecordManager;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.uicomponent.modaldialog.CommonAlertDialog;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.permission.storage.TimonMedia;
import com.bytedance.timon.permission.storage.manager.TimonMediaInternal;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.hook.AsyncTaskHook;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.ttm.player.MediaPlayer;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.ALambdaS133S0201000_49;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public final class LiveRecordPreviewDialog extends LiveDialogFragment implements InterfaceC1962007fb, SurfaceHolder.Callback, MediaPlayer.OnCompletionListener, MediaPlayer.OnPreparedListener, MediaPlayer.OnErrorListener, WeakHandler.IHandler {
    public static final C2294181EkH Companion = new Object() { // from class: X.1EkH
    };
    public AsyncContext _async_context;
    public boolean clearScreen;
    public DataCenter dataCenter;
    public long endTime;
    public Bitmap firstFrameBitmap;
    public boolean hasSaved;
    public int height;
    public boolean isSaving;
    public boolean isShareFansGroup;
    public MediaPlayer mediaPlayer;
    public boolean playerPrepared;
    public C07GS recordResultDeliver;
    public Room room;
    public long startTime;
    public int totalDuration;
    public int width;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy progressDialog$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 107));
    public String filePath = "";
    public RectF userInfoRectF = new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    public boolean orientationPortrait = true;
    public boolean isAnchor = true;
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 82));
    public boolean showFirstFrame = true;
    public Boolean fromPromoteLive = Boolean.FALSE;
    public CompositeDisposable cd = new CompositeDisposable();
    public final RunnableC2294111EkA changeProgressRunnable = new Runnable() { // from class: X.1EkA
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            MediaPlayer mediaPlayer = this.a.mediaPlayer;
            int currentPosition = 0;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                MediaPlayer mediaPlayer2 = this.a.mediaPlayer;
                if (mediaPlayer2 != null) {
                    currentPosition = mediaPlayer2.getCurrentPosition();
                }
                this.a.changeProgress(currentPosition);
                this.a.getHandler().postDelayed(this, 1000L);
            }
        }
    };

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    public void com_bytedance_android_livesdk_chatroom_record_LiveRecordPreviewDialog_fork_by_transmit_surfaceCreated(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_android_livesdk_chatroom_record_LiveRecordPreviewDialog_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* loaded from: classes34.dex */
    public static final class RecordDialog extends LiveBottomSheetDialog {
        public final Context ctx;

        public final Context getCtx() {
            return this.ctx;
        }

        public final void internalOnCancel() {
            super.cancel();
        }

        @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.content.DialogInterface
        public void cancel() {
            C1872707Fa c1872707Fa = new C1872707Fa(this.ctx);
            c1872707Fa.LIZIZ = this.ctx.getString(R.string.__res_0x7f11ad06);
            c1872707Fa.LIZJ = this.ctx.getString(R.string.__res_0x7f11ad04);
            C1263404qD c1263404qD = new C1263404qD();
            c1263404qD.LIZIZ = this.ctx.getString(R.string.__res_0x7f11ad03);
            c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.07a0
                @Override // X.InterfaceC1818706xa
                public final void LIZ(CommonAlertDialog commonAlertDialog) {
                    this.LIZIZ.internalOnCancel();
                }
            };
            C1263404qD c1263404qD2 = new C1263404qD();
            c1263404qD2.LIZIZ = this.ctx.getString(R.string.__res_0x7f11ad05);
            c1263404qD2.LIZJ = InterfaceC1818706xa.LIZ;
            c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
            c1872707Fa.LIZ();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public RecordDialog(Context ctx, int i) {
            super(ctx, i);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.ctx = ctx;
        }
    }

    public final boolean isShareFansGroup() {
        return this.isShareFansGroup;
    }

    private final boolean isScreenPortrait() {
        return !OrientationUtils.LJIIL();
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    private final LiveRecordSaveDialog getProgressDialog() {
        return (LiveRecordSaveDialog) this.progressDialog$delegate.getValue();
    }

    public final WeakHandler getHandler() {
        return (WeakHandler) this.handler$delegate.getValue();
    }

    @Override // X.InterfaceC1962007fb
    public boolean isDialogShowing() {
        if (!isShowing() && !isAdded()) {
            return false;
        }
        return true;
    }

    private final void doTemplatePublishVideo() {
        IBaseLiveActionHandler iBaseLiveActionHandler = (IBaseLiveActionHandler) ServiceManager.getService(ILiveActionHandler.class);
        if (iBaseLiveActionHandler != null) {
            iBaseLiveActionHandler.handle(getContext(), "sslocal://webcast_webview?type=fullscreen&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fanchor_center_pages%2Ftemplate%2Findex.html?enter_from=audience_live_record&hide_nav_bar=1&hide_status_bar=0&status_bar_color=white");
        }
    }

    private final void saveVideoForTemplateSuccess() {
        doTemplatePublishVideo();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0mpI
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ToastUtil.centerToast(R.string.__res_0x7f11ad20);
                }
            }, 300L);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        this.cd.clear();
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.release();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        pauseVideo();
        _$_findCachedViewById(R.id.iro).setVisibility(0);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        android_view_SurfaceHolder_fork_by_transmit_addCallback(((SurfaceView) _$_findCachedViewById(R.id._4aw_res_0x7f0ac4cc)).getHolder(), this);
    }

    public final void pauseVideo() {
        _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6).setVisibility(0);
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
    }

    private final Bitmap getFirstFrame() {
        Bitmap bitmap = this.firstFrameBitmap;
        if (bitmap != null) {
            return bitmap;
        }
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            mediaMetadataRetriever.setDataSource(this.filePath);
            this.firstFrameBitmap = mediaMetadataRetriever.getFrameAtTime(0L, 3);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.rec.liv250", "gfirfra", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return this.firstFrameBitmap;
    }

    private final void setupNewStyleSecondaryButton() {
        _$_findCachedViewById(R.id.xk__res_0x7f0a9a38).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id._0dl_res_0x7f0aabf5)).setText(R.string.__res_0x7f11af38);
        ((ImageView) _$_findCachedViewById(R.id.k1n)).setImageResource(R.drawable.__res_0x7f086b8f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xk__res_0x7f0a9a38), new ACListenerS40S0100000_2(this, 558));
    }

    private final void setupPrimaryButtonPublish() {
        if (Intrinsics.areEqual(this.fromPromoteLive, Boolean.TRUE)) {
            ((TextView) _$_findCachedViewById(R.id._0c1_res_0x7f0aabdc)).setText(R.string.__res_0x7f11ad00);
            ((ImageView) _$_findCachedViewById(R.id.k0__res_0x7f0a4ab4)).setImageResource(R.drawable.__res_0x7f086b30);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.um7), new ACListenerS40S0100000_2(this, 561));
        } else {
            ((TextView) _$_findCachedViewById(R.id._0c1_res_0x7f0aabdc)).setText(R.string.__res_0x7f11ad1c);
            ((ImageView) _$_findCachedViewById(R.id.k0__res_0x7f0a4ab4)).setImageResource(R.drawable.__res_0x7f086b2e);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.um7), new ACListenerS40S0100000_2(this, 562));
        }
    }

    public final void doDirectPublishVideo() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("publish video file:");
        sb.append(this.filePath);
        ALogger.d("LiveRecordPreviewDialog", StringBuilderCache.release(sb));
        if (!((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).videoIsPublishable()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad0e);
            return;
        }
        Pair[] pairArr = new Pair[1];
        if (isScreenPortrait()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("room_orientation", str);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        AdminRecordManager.LJIIIZ(mapHashMapOf);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_record_publish", mapHashMapOf, Room.class, new C274780Aj3());
        checkImportVideo(new ALambdaS880S0100000_49(this, 83));
    }

    public final void doSaveDraft() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save draft file:");
        sb.append(this.filePath);
        ALogger.d("LiveRecordPreviewDialog", StringBuilderCache.release(sb));
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        AdminRecordManager.LJIIIZ(map);
        if (isScreenPortrait()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("room_orientation", str);
        iLiveLoggerLIZLLL.sendLog("livesdk_draft_save", map, Room.class, new C274780Aj3());
        checkImportVideo(new ALambdaS880S0100000_49(this, 84));
    }

    public final void playVideo() {
        int duration;
        if (this.mediaPlayer != null && this.playerPrepared && isVisible()) {
            _$_findCachedViewById(R.id.iro).setVisibility(8);
            _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6).setVisibility(8);
            MediaPlayer mediaPlayer = this.mediaPlayer;
            if (mediaPlayer != null) {
                mediaPlayer.start();
            }
            MediaPlayer mediaPlayer2 = this.mediaPlayer;
            if (mediaPlayer2 != null) {
                duration = mediaPlayer2.getDuration();
            } else {
                duration = 0;
            }
            this.totalDuration = duration;
            getHandler().post(this.changeProgressRunnable);
        }
    }

    private final void initView() {
        int i;
        if (!PadConfigUtils.LIZJ() && (!isScreenPortrait())) {
            _$_findCachedViewById(R.id.iq1).setVisibility(0);
            _$_findCachedViewById(R.id.iq1).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860cf));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.iq1), new ACListenerS40S0100000_2(this, 556));
        }
        setupPrimaryButton();
        setupSecondaryButton();
        AdminRecordManager.LIZ.getClass();
        if (LiveFlavorUtils.isDouyin && LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue()) {
            if (this.isAnchor || AdminRecordManager.LJFF(this.dataCenter)) {
                setupNewStyleSecondaryButton();
            }
            if (AdminRecordManager.LJFF(this.dataCenter)) {
                setupPrimaryButtonPublish();
            }
        }
        setupMiscViews();
        if (this.orientationPortrait) {
            i = 108;
        } else {
            i = 249;
        }
        _$_findCachedViewById(R.id.video_background).getLayoutParams().height = C1621630sBy.LIZJ(i * (this.height / this.width));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._4aw_res_0x7f0ac4cc), new ACListenerS47S0100000_10(this, 0));
    }

    private final void setupMiscViews() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.wsz);
        boolean z = true;
        if (!this.isAnchor || !LiveFlavorUtils.isDouyin) {
            AdminRecordManager.LIZ.getClass();
            if (!LiveFlavorUtils.isDouyin || !LIVE_FANS_GROUP_GUIDE_SHARE.INSTANCE.getValue().booleanValue() || !AdminRecordManager.LJFF(this.dataCenter)) {
                z = false;
            }
        }
        UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById, z);
        if (_$_findCachedViewById(R.id.wsz).getVisibility() == 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wsz), new ACListenerS40S0100000_2(this, 557));
        }
        if (Intrinsics.areEqual(this.fromPromoteLive, Boolean.TRUE)) {
            _$_findCachedViewById(R.id._0ev_res_0x7f0aac27).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id._0ev_res_0x7f0aac27)).setText(getString(R.string.__res_0x7f11ad24));
            ((TextView) _$_findCachedViewById(R.id._0ev_res_0x7f0aac27)).setTextSize(13.0f);
            getContext();
            TextView textView = (TextView) _$_findCachedViewById(R.id._0ev_res_0x7f0aac27);
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            _$_findCachedViewById(R.id.wsz).setVisibility(8);
        }
    }

    private final void setupPrimaryButton() {
        if (Intrinsics.areEqual(this.fromPromoteLive, Boolean.TRUE)) {
            ((TextView) _$_findCachedViewById(R.id._0c1_res_0x7f0aabdc)).setText(R.string.__res_0x7f11ad00);
            ((ImageView) _$_findCachedViewById(R.id.k0__res_0x7f0a4ab4)).setImageResource(R.drawable.__res_0x7f086b30);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.um7), new ACListenerS40S0100000_2(this, 559));
        } else if (this.isAnchor) {
            ((TextView) _$_findCachedViewById(R.id._0c1_res_0x7f0aabdc)).setText(R.string.__res_0x7f11ad23);
            ((ImageView) _$_findCachedViewById(R.id.k0__res_0x7f0a4ab4)).setImageResource(R.drawable.__res_0x7f086b31);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.um7), new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog.setupPrimaryButton.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2428012.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2428012 viewOnClickListenerC2428012, View view) {
                    String simpleName;
                    LiveRecordPreviewDialog.this.doSaveVideoBefore(0, AFLambdaS298S0000000_2.get$arr$(57));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2428012.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.LiveRecordPreviewDialog$setupPrimaryButton$2", "com_bytedance_android_livesdk_chatroom_record_LiveRecordPreviewDialog$setupPrimaryButton$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            if (LiveFlavorUtils.isDouyin) {
                ((TextView) _$_findCachedViewById(R.id._0c1_res_0x7f0aabdc)).setText(R.string.__res_0x7f11b113);
                ((ImageView) _$_findCachedViewById(R.id.k0__res_0x7f0a4ab4)).setImageResource(R.drawable.__res_0x7f086b2e);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.um7), new ACListenerS40S0100000_2(this, 560));
                return;
            }
            setupPrimaryButtonPublish();
        }
    }

    private final void setupSecondaryButton() {
        if (this.isAnchor && (!LiveFlavorUtils.isDouyin || !new SSettingKey<Boolean>() { // from class: X.17rX
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue())) {
            _$_findCachedViewById(R.id.xk__res_0x7f0a9a38).setVisibility(8);
            return;
        }
        if (!this.isAnchor && LiveFlavorUtils.isDouyin) {
            _$_findCachedViewById(R.id.xk__res_0x7f0a9a38).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id._0dl_res_0x7f0aabf5)).setText(R.string.__res_0x7f11ad08);
            ((ImageView) _$_findCachedViewById(R.id.k1n)).setImageResource(R.drawable.__res_0x7f086b30);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xk__res_0x7f0a9a38), new ACListenerS40S0100000_2(this, 563));
            return;
        }
        if (Intrinsics.areEqual(this.fromPromoteLive, Boolean.TRUE)) {
            _$_findCachedViewById(R.id.xk__res_0x7f0a9a38).setVisibility(0);
            ((TextView) _$_findCachedViewById(R.id._0dl_res_0x7f0aabf5)).setText(R.string.__res_0x7f11ad23);
            ((ImageView) _$_findCachedViewById(R.id.k1n)).setImageResource(R.drawable.__res_0x7f086b31);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xk__res_0x7f0a9a38), new View.OnClickListener() { // from class: com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog.setupSecondaryButton.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, ViewOnClickListenerC2428022.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(ViewOnClickListenerC2428022 viewOnClickListenerC2428022, View view) {
                    String simpleName;
                    LiveRecordPreviewDialog.this.doSaveVideoBefore(0, AFLambdaS298S0000000_2.get$arr$(58));
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(viewOnClickListenerC2428022.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.LiveRecordPreviewDialog$setupSecondaryButton$2", "com_bytedance_android_livesdk_chatroom_record_LiveRecordPreviewDialog$setupSecondaryButton$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            return;
        }
        _$_findCachedViewById(R.id.xk__res_0x7f0a9a38).setVisibility(0);
        ((TextView) _$_findCachedViewById(R.id._0dl_res_0x7f0aabf5)).setText(R.string.__res_0x7f11ad00);
        ((ImageView) _$_findCachedViewById(R.id.k1n)).setImageResource(R.drawable.__res_0x7f086b30);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.xk__res_0x7f0a9a38), new ACListenerS40S0100000_2(this, 564));
    }

    public final void shareFansGroup() {
        Dialog fansGroupDialog;
        String idStr;
        String string;
        User owner;
        IShareGuideService iShareGuideService;
        C04T1 c04t1LIZIZ = C1713006gX.LIZLLL().LIZIZ();
        String str = "";
        if (c04t1LIZIZ != null && (iShareGuideService = (IShareGuideService) c04t1LIZIZ.LIZ(IShareGuideService.class)) != null) {
            fansGroupDialog = iShareGuideService.getFansGroupDialog(getContext(), this.filePath, "");
        } else {
            fansGroupDialog = null;
        }
        if (fansGroupDialog != null) {
            if (getContext() instanceof Activity) {
                Context context = getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                if (!((Activity) context).isFinishing()) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(fansGroupDialog);
                    this.isShareFansGroup = true;
                }
            }
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11af39);
        }
        dismiss();
        HashMap map = new HashMap();
        Room room = this.room;
        if (room == null || (owner = room.getOwner()) == null || (idStr = owner.getIdStr()) == null) {
            idStr = "";
        }
        map.put("anchor_id", idStr);
        Room room2 = this.room;
        if (room2 != null && (string = Long.valueOf(room2.getId()).toString()) != null) {
            str = string;
        }
        map.put("room_id", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_fan_group_normal_recording_share_click", map, new C274780Aj3(), Room.class);
    }

    public final void setShareFansGroup(boolean z) {
        this.isShareFansGroup = z;
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    public final void notifyCommerceDraftSave(int i) {
        DataCenter dataCenter;
        Boolean bool = this.fromPromoteLive;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && i == 2 && (dataCenter = this.dataCenter) != null) {
            dataCenter.lambda$put$1("cmd_commerce_record_save", bool2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
    public void onCompletion(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null || !isVisible()) {
            return;
        }
        mediaPlayer.start();
        this.totalDuration = mediaPlayer.getDuration();
        getHandler().post(this.changeProgressRunnable);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (!this.isShareFansGroup) {
            C1713006gX.LIZLLL().LJ().LJFF();
        }
        super.onDismiss(dialog);
    }

    private final void checkImportVideo(final Function0<Unit> function0) {
        if (getContext() == null) {
            return;
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
        Context context = getContext();
        C20521815Bt c20521815Bt = new C20521815Bt();
        String str = this.filePath;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20521815Bt.LIZJ = str;
        c20521815Bt.LIZLLL = 360000;
        iHostBusiness.checkImportVideo(context, c20521815Bt, new C15B2() { // from class: X.15CY
            @Override // X.C15B2
            public final void LIZ() {
                if (this.LIZ.isVisible()) {
                    function0.invoke();
                }
            }

            @Override // X.C15B2
            public final void LIZIZ(int i, String errorMsg) {
                Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                if (!this.LIZ.isVisible()) {
                    return;
                }
                C1713006gX.LIZLLL().LJ().LJFF();
                ToastUtil.centerToast(R.string.__res_0x7f11ad01);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("import check error code:");
                sb.append(i);
                sb.append(" msg:");
                sb.append(errorMsg);
                ALogger.e("LiveRecordPreviewDialog", StringBuilderCache.release(sb));
            }
        });
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void changeProgress(int i) {
        if (!isVisible()) {
            return;
        }
        String strLIZ = TimeUtil.LIZ(i / 1000);
        String strLIZ2 = TimeUtil.LIZ(this.totalDuration / 1000);
        TextView textView = (TextView) _$_findCachedViewById(R.id._4j__res_0x7f0ac645);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append('/');
        sb.append(strLIZ2);
        textView.setText(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Boolean bool;
        super.onCreate(bundle);
        if (this.orientationPortrait) {
            setStyle(1, R.style.__res_0x7f120c48);
        } else {
            setStyle(1, R.style.__res_0x7f120c49);
        }
        this.isShareFansGroup = false;
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            bool = (Boolean) dataCenter.get("from_promote_live", (String) Boolean.FALSE);
        } else {
            bool = null;
        }
        this.fromPromoteLive = bool;
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
    public void onPrepared(MediaPlayer mediaPlayer) {
        if (mediaPlayer == null || !isVisible()) {
            return;
        }
        getFirstFrame();
        if (this.firstFrameBitmap != null && this.showFirstFrame) {
            _$_findCachedViewById(R.id.iro).setBackground(new BitmapDrawable(getResources(), this.firstFrameBitmap));
            _$_findCachedViewById(R.id.iro).setVisibility(0);
        }
        this.showFirstFrame = false;
        this.playerPrepared = true;
    }

    public final void updateProgressView(boolean z) {
        if (!z) {
            if (getProgressDialog().isShowing()) {
                getProgressDialog().dismiss();
            }
        } else if (!getProgressDialog().isShowing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(getProgressDialog());
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (!PadConfigUtils.LIZJ()) {
                if (this.orientationPortrait) {
                    window.setLayout(-1, -2);
                    window.setGravity(80);
                    return;
                }
                if (!isScreenPortrait()) {
                    window.setLayout((int) UtilityKotlinExtentionsKt.LJIIIZ(480.0f), -1);
                } else {
                    window.setLayout((int) UtilityKotlinExtentionsKt.LJIIIZ(375.0f), -1);
                }
                window.setGravity(8388613);
                setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.1EkI
                    @Override // X.InterfaceC1461790o2A
                    public final /* synthetic */ boolean LIZ(int i) {
                        return true;
                    }

                    @Override // X.InterfaceC1461790o2A
                    public final boolean LIZIZ() {
                        return true;
                    }
                });
                View view = getView();
                if (view == null) {
                    return;
                }
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                layoutParams.height = C1621630sBy.LJIL();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog liveStandardSheetDialog;
        final FragmentActivity activity;
        if (!PadConfigUtils.LIZJ() && !C918110ZtG.LIZ.getValue().booleanValue()) {
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            liveStandardSheetDialog = new RecordDialog(activity2, getTheme());
        } else {
            FragmentActivity activity3 = getActivity();
            Intrinsics.checkNotNull(activity3);
            liveStandardSheetDialog = new LiveStandardSheetDialog(activity3, false, false, false, false);
        }
        if ((liveStandardSheetDialog instanceof SheetBaseDialog) && (activity = getActivity()) != null) {
            ((SheetBaseDialog) liveStandardSheetDialog).setCancelConfirm(new C184D() { // from class: X.0nqW
                @Override // X.C184D
                public final void LIZ(final Function0<Unit> onConfirm) {
                    Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
                    C1872707Fa c1872707Fa = new C1872707Fa(activity);
                    c1872707Fa.LIZIZ = activity.getString(R.string.__res_0x7f11ad06);
                    c1872707Fa.LIZJ = activity.getString(R.string.__res_0x7f11ad04);
                    C1263404qD c1263404qD = new C1263404qD();
                    c1263404qD.LIZIZ = activity.getString(R.string.__res_0x7f11ad03);
                    c1263404qD.LIZJ = new InterfaceC1818706xa() { // from class: X.0nqX
                        @Override // X.InterfaceC1818706xa
                        public final void LIZ(CommonAlertDialog commonAlertDialog) {
                            onConfirm.invoke();
                        }
                    };
                    C1263404qD c1263404qD2 = new C1263404qD();
                    c1263404qD2.LIZIZ = activity.getString(R.string.__res_0x7f11ad05);
                    c1263404qD2.LIZJ = InterfaceC1818706xa.LIZ;
                    c1872707Fa.LJFF = CollectionsKt__CollectionsKt.listOf((Object[]) new C1263404qD[]{c1263404qD, c1263404qD2});
                    c1872707Fa.LIZ();
                }
            });
        }
        liveStandardSheetDialog.requestWindowFeature(1);
        liveStandardSheetDialog.setCanceledOnTouchOutside(true);
        return liveStandardSheetDialog;
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public void handleMsg(Message message) {
        Object obj;
        String absolutePath;
        File file;
        Object obj2;
        Uri uri;
        Integer numValueOf;
        if (message != null && (message.what == 0 || message.what == 1)) {
            this.isSaving = false;
            updateProgressView(false);
        }
        Integer numValueOf2 = null;
        if (C1646680sqN.LIZ.getValue().booleanValue()) {
            if (message != null) {
                obj2 = message.obj;
            } else {
                obj2 = null;
            }
            if (obj2 instanceof Uri) {
                uri = (Uri) obj2;
            } else {
                uri = null;
            }
            if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
                if (numValueOf.intValue() == 0) {
                    if (uri == null) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a442);
                        C07GS c07gs = this.recordResultDeliver;
                        if (c07gs != null) {
                            ((C1960907fQ) c07gs).LIZ(message.obj);
                            return;
                        }
                        return;
                    }
                    Context context = getContext();
                    if (context != null) {
                        context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11a443);
                    this.hasSaved = true;
                    C07GS c07gs2 = this.recordResultDeliver;
                    if (c07gs2 != null) {
                        ((C1960907fQ) c07gs2).LIZIZ();
                        return;
                    }
                    return;
                }
                if (numValueOf.intValue() == 1) {
                    if (uri == null) {
                        C07GS c07gs3 = this.recordResultDeliver;
                        if (c07gs3 != null) {
                            ((C1960907fQ) c07gs3).LIZ(message.obj);
                            return;
                        }
                        return;
                    }
                    Context context2 = getContext();
                    if (context2 != null) {
                        context2.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uri));
                    }
                    this.hasSaved = true;
                    saveVideoForTemplateSuccess();
                    return;
                }
                return;
            }
            return;
        }
        if (message != null) {
            obj = message.obj;
        } else {
            obj = null;
        }
        if ((obj instanceof File) && (file = (File) obj) != null) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = null;
        }
        if (message != null) {
            numValueOf2 = Integer.valueOf(message.what);
        }
        if (numValueOf2 != null) {
            if (numValueOf2.intValue() == 0) {
                if (absolutePath != null && !StringsKt__StringsKt.isBlank(absolutePath)) {
                    this.filePath = absolutePath;
                    Context context3 = getContext();
                    if (context3 != null) {
                        Object obj3 = message.obj;
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type java.io.File");
                        context3.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile((File) obj3)));
                    }
                    ToastUtil.centerToast(R.string.__res_0x7f11a443);
                    this.hasSaved = true;
                    C1713006gX.LIZLLL().LJ().LJFF();
                    C07GS c07gs4 = this.recordResultDeliver;
                    if (c07gs4 != null) {
                        ((C1960907fQ) c07gs4).LIZIZ();
                        return;
                    }
                    return;
                }
                ToastUtil.centerToast(R.string.__res_0x7f11a442);
                C07GS c07gs5 = this.recordResultDeliver;
                if (c07gs5 != null) {
                    ((C1960907fQ) c07gs5).LIZ(message.obj);
                    return;
                }
                return;
            }
            if (numValueOf2.intValue() == 1) {
                if (absolutePath != null && !StringsKt__StringsKt.isBlank(absolutePath)) {
                    this.filePath = absolutePath;
                    Context context4 = getContext();
                    if (context4 != null) {
                        Object obj4 = message.obj;
                        Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type java.io.File");
                        context4.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", Uri.fromFile((File) obj4)));
                    }
                    this.hasSaved = true;
                    saveVideoForTemplateSuccess();
                    C1713006gX.LIZLLL().LJ().LJFF();
                    return;
                }
                C07GS c07gs6 = this.recordResultDeliver;
                if (c07gs6 != null) {
                    ((C1960907fQ) c07gs6).LIZ(message.obj);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
    }

    public final void doSaveVideo(final int i, Function0<Unit> function0) {
        long id;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("save local file:");
        sb.append(this.filePath);
        ALogger.d("LiveRecordPreviewDialog", StringBuilderCache.release(sb));
        if (this.isSaving) {
            return;
        }
        if (this.hasSaved) {
            function0.invoke();
            return;
        }
        this.isSaving = true;
        updateProgressView(true);
        if (C15941065w.LIZ.getValue().booleanValue()) {
            C1439060nRV c1439060nRV = new C1439060nRV();
            String str = this.filePath;
            Room room = this.room;
            if (room != null) {
                id = room.getId();
            } else {
                id = -1;
            }
            Disposable disposableLIZIZ = c1439060nRV.LIZIZ(str, id, this.startTime, this.endTime, new Function2<String, Boolean, Unit>() { // from class: com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog.doSaveVideo.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(String str2, Boolean bool) {
                    String path = str2;
                    boolean zBooleanValue = bool.booleanValue();
                    Intrinsics.checkNotNullParameter(path, "path");
                    if (zBooleanValue) {
                        AsyncTaskHook.execute(new AsyncTaskC532060Kn3(i, LiveRecordPreviewDialog.this.getHandler()), path);
                    } else {
                        AsyncTaskHook.execute(new AsyncTaskC532060Kn3(LiveRecordPreviewDialog.this.getHandler(), i), LiveRecordPreviewDialog.this.filePath);
                    }
                    return Unit.INSTANCE;
                }
            });
            if (disposableLIZIZ != null) {
                RxUtilKt.LIZIZ(disposableLIZIZ, this.cd);
                return;
            }
            return;
        }
        AsyncTaskHook.execute(new AsyncTaskC532060Kn3(getHandler(), i), this.filePath);
    }

    public final void doSaveVideoBefore(final int i, final Function0<Unit> function0) {
        if (Build.VERSION.SDK_INT >= 33) {
            doSaveVideo(i, function0);
            return;
        }
        if (C1646680sqN.LIZ.getValue().booleanValue()) {
            if (new SSettingKey<Boolean>() { // from class: X.0Q6s
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                Activity activityLIZ = C1295704vQ.LIZ(getContext());
                if (activityLIZ != null) {
                    TimonMedia.withWritePermission(activityLIZ, new TimonMedia.ExtraInfo("bpea-live_LiveRecordPreviewDialog_doSaveVideoBefore", true, true, null, false), TimonMediaInternal.LIZIZ.getNO_OP_CALLBACK$permission_keeper_storage_release(), new ALambdaS133S0201000_49(this, (LiveRecordPreviewDialog) i, (int) function0, (Function0<Unit>) 0));
                    return;
                }
                return;
            }
            Activity activityLIZ2 = C1295704vQ.LIZ(getContext());
            SettingKey<Boolean> settingKey = C0WW3.LIZ;
            new C21244117y8(activityLIZ2).LIZIZ(new InterfaceC1774330wAG() { // from class: X.1EkC
                @Override // X.InterfaceC1774330wAG
                public final void LIZ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                }

                @Override // X.InterfaceC1774330wAG
                public final void LIZJ(String... permissions) {
                    Intrinsics.checkNotNullParameter(permissions, "permissions");
                    this.LIZ.doSaveVideo(i, function0);
                }
            }, null, TokenCert.Companion.with("bpea-live_LiveRecordPreviewDialog_doSaveVideoBefore"), "android.permission.WRITE_EXTERNAL_STORAGE");
            return;
        }
        doSaveVideo(i, function0);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (PadConfigUtils.LIZJ()) {
            i = R.layout.__res_0x7f0d3a10;
        } else if (this.orientationPortrait) {
            i = R.layout.__res_0x7f0d3a0f;
        } else {
            i = R.layout.__res_0x7f0d3a11;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
        if (!PadConfigUtils.LIZJ() && (!isScreenPortrait()) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860cf));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
    public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaPlayer onError, what = ");
        sb.append(i);
        sb.append(" extra = ");
        sb.append(i2);
        sb.append(" ,fileExist=");
        sb.append(FileUtils.checkFileExists(this.filePath));
        ALogger.e("LiveRecordPreviewDialog", StringBuilderCache.release(sb));
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        this.mediaPlayer = null;
        ToastUtil.centerToast(R.string.__res_0x7f11a457);
        return false;
    }

    public final void publishVideo(final int i, String str, final boolean z) {
        String str2;
        User owner;
        LiveMode liveMode;
        int i2;
        LiveHashTag liveHashTag;
        String name;
        String taskId;
        String name2;
        User user;
        UserAttr userAttr;
        C1713006gX.LIZLLL().LJ().LJIIIIZZ(str);
        if (i == 1) {
            RxBus.LIZJ().LIZ(new LiveEvent(32));
        }
        DataCenter dataCenter = this.dataCenter;
        String taskId2 = null;
        if (dataCenter != null) {
            str2 = (String) dataCenter.get("data_enter_extra_public_mission", "");
        } else {
            str2 = null;
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
        Context context = getContext();
        C20521815Bt c20521815Bt = new C20521815Bt();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c20521815Bt.LIZJ = str;
        Room room = this.room;
        if (room != null) {
            owner = room.getOwner();
        } else {
            owner = null;
        }
        c20521815Bt.LIZ = owner;
        c20521815Bt.LIZIZ = i;
        RectF rectF = this.userInfoRectF;
        Intrinsics.checkNotNullParameter(rectF, "<set-?>");
        c20521815Bt.LJ = rectF;
        c20521815Bt.LJFF = this.room;
        c20521815Bt.LJI = this.isAnchor;
        c20521815Bt.LJII = this.startTime;
        c20521815Bt.LJIIIIZZ = this.endTime;
        c20521815Bt.LIZLLL = 360000;
        AdminRecordManager adminRecordManager = AdminRecordManager.LIZ;
        DataCenter dataCenter2 = this.dataCenter;
        adminRecordManager.getClass();
        if (dataCenter2 != null) {
            liveMode = (LiveMode) dataCenter2.get("data_live_mode", (String) null);
        } else {
            liveMode = null;
        }
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{LiveMode.VIDEO.logStreamingType, LiveMode.AUDIO.logStreamingType, LiveMode.THIRD_PARTY.logStreamingType});
        if (liveMode != null && listListOf.contains(liveMode.logStreamingType) && dataCenter2 != null && (user = (User) dataCenter2.get("data_user_in_room", (String) null)) != null && (userAttr = user.getUserAttr()) != null && userAttr.isAdmin()) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        c20521815Bt.LJIIJJI = i2;
        if (str2 != null && str2.length() != 0) {
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            c20521815Bt.LJIILLIIL = str2;
        }
        if (Intrinsics.areEqual(this.fromPromoteLive, Boolean.TRUE) && i == 2) {
            DataCenter dataCenter3 = this.dataCenter;
            if (dataCenter3 != null) {
                liveHashTag = (LiveHashTag) dataCenter3.get("cmd_update_live_challenge", (String) null);
            } else {
                liveHashTag = null;
            }
            StringBuilder sb = new StringBuilder();
            if (liveHashTag != null) {
                name = liveHashTag.getName();
            } else {
                name = null;
            }
            if (!TextUtils.isEmpty(name)) {
                sb.append("#");
                StringBuilder sb2 = StringBuilderCache.get();
                if (liveHashTag != null) {
                    name2 = liveHashTag.getName();
                } else {
                    name2 = null;
                }
                sb2.append(name2);
                sb2.append(' ');
                sb.append(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(getString(R.string.__res_0x7f119d58));
            sb3.append(',');
            sb.append(StringBuilderCache.release(sb3));
            sb.append(getString(R.string.__res_0x7f11b386));
            JSONObject jSONObject = new JSONObject();
            if (liveHashTag != null) {
                taskId = liveHashTag.getTaskId();
            } else {
                taskId = null;
            }
            jSONObject.putOpt("task_id", String.valueOf(taskId));
            if (liveHashTag != null) {
                taskId2 = liveHashTag.getTaskId();
            }
            jSONObject.putOpt("mission_id", String.valueOf(taskId2));
            jSONObject.putOpt("mission_type", "3");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            c20521815Bt.LJIILLIIL = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            c20521815Bt.LJIILJJIL = string;
            c20521815Bt.LJIIZILJ = true;
        }
        iHostBusiness.publishVideo(context, c20521815Bt, new C15B3() { // from class: com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog.publishVideo.2
            @Override // X.C15B3
            public final void LIZ() {
                WeakHandler handler = LiveRecordPreviewDialog.this.getHandler();
                final LiveRecordPreviewDialog liveRecordPreviewDialog = LiveRecordPreviewDialog.this;
                handler.post(new Runnable() { // from class: X.15CX
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        liveRecordPreviewDialog.updateProgressView(false);
                        ToastUtil.centerToast(R.string.__res_0x7f11ad21);
                    }
                });
            }

            @Override // X.C15B3
            public final void onDraftSaveSuccess() {
                WeakHandler handler = LiveRecordPreviewDialog.this.getHandler();
                final LiveRecordPreviewDialog liveRecordPreviewDialog = LiveRecordPreviewDialog.this;
                final boolean z2 = z;
                final int i3 = i;
                handler.post(new Runnable() { // from class: com.bytedance.android.livesdk.chatroom.record.LiveRecordPreviewDialog$publishVideo$2$onDraftSaveSuccess$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Observable<C941030aUE<Object>> observableReportRoomEvent;
                        if (liveRecordPreviewDialog.isAnchor) {
                            IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
                            if (iBroadcastService != null && (observableReportRoomEvent = iBroadcastService.reportRoomEvent(3, 0L, 4, "")) != null) {
                                observableReportRoomEvent.subscribe(new AConsumerS129S0100000_42((Function1) AFLambdaS401S0000000_42.get$arr$(6), 1), new AConsumerS129S0100000_42((Function1) AFLambdaS401S0000000_42.get$arr$(7), 1));
                            }
                            if (z2) {
                                C1713006gX.LIZLLL().LJ().LJFF();
                            }
                        }
                        liveRecordPreviewDialog.updateProgressView(false);
                        ToastUtil.centerToast(R.string.__res_0x7f11ad22);
                        liveRecordPreviewDialog.notifyCommerceDraftSave(i3);
                    }
                });
            }
        });
        dismiss();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MediaPlayer mediaPlayer = this.mediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        } else {
            this.mediaPlayer = RecordPreviewMediaPlayerWrapper.create(getContext());
        }
        MediaPlayer mediaPlayer2 = this.mediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setSurface(holder.getSurface());
        }
        try {
            MediaPlayer mediaPlayer3 = this.mediaPlayer;
            if (mediaPlayer3 != null) {
                mediaPlayer3.setIntOption(36, 1);
            }
            MediaPlayer mediaPlayer4 = this.mediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.setOnCompletionListener(this);
            }
            MediaPlayer mediaPlayer5 = this.mediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.setOnPreparedListener(this);
            }
            MediaPlayer mediaPlayer6 = this.mediaPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.setOnErrorListener(this);
            }
            MediaPlayer mediaPlayer7 = this.mediaPlayer;
            if (mediaPlayer7 != null) {
                mediaPlayer7.setDataSource(this.filePath);
            }
            MediaPlayer mediaPlayer8 = this.mediaPlayer;
            if (mediaPlayer8 != null) {
                mediaPlayer8.prepareAsync();
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rec.liv250", "surcha1", "java/io/IOException", ProfileManager.VERSION);
            this.mediaPlayer = null;
            ToastUtil.centerToast(R.string.__res_0x7f11a457);
            ALogger.e("LiveRecordPreviewDialog", "surfaceChanged-exception", e);
        }
    }

    @JvmStatic
    public static final LiveRecordPreviewDialog newInstance(String filePath, RectF rectF, C07GS c07gs, boolean z, Room room, boolean z2, DataCenter dataCenter, int i, int i2, long j, long j2, boolean z3) {
        Companion.getClass();
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        LiveRecordPreviewDialog liveRecordPreviewDialog = new LiveRecordPreviewDialog();
        liveRecordPreviewDialog.filePath = filePath;
        liveRecordPreviewDialog.isAnchor = z;
        liveRecordPreviewDialog.room = room;
        liveRecordPreviewDialog.dataCenter = dataCenter;
        liveRecordPreviewDialog.recordResultDeliver = c07gs;
        if (rectF != null) {
            liveRecordPreviewDialog.userInfoRectF = rectF;
        }
        liveRecordPreviewDialog.orientationPortrait = z2;
        liveRecordPreviewDialog.showFirstFrame = true;
        liveRecordPreviewDialog.width = i;
        liveRecordPreviewDialog.height = i2;
        liveRecordPreviewDialog.startTime = j;
        liveRecordPreviewDialog.endTime = j2;
        liveRecordPreviewDialog.clearScreen = z3;
        return liveRecordPreviewDialog;
    }
}
