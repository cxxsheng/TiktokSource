package com.bytedance.android.livesdk.audiencerecord;

import X.C05BI;
import X.C0C7G;
import X.C1122704Ko;
import X.C15B2;
import X.C15B3;
import X.C1621630sBy;
import X.C1752906my;
import X.C1769906pi;
import X.C184D;
import X.C1HOJ;
import X.C20521815Bt;
import X.C2294081Ek7;
import X.C2294091Ek8;
import X.C2294201EkJ;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C918110ZtG;
import X.InterfaceC1295804vR;
import X.InterfaceC2294141EkD;
import X.InterfaceC2294171EkG;
import X.RunnableC2294101Ek9;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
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
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.audiencerecord.LiveAudienceBacktrackCancelDialog;
import com.bytedance.android.livesdk.audiencerecord.LiveAudienceBacktrackPreviewDialog;
import com.bytedance.android.livesdk.audiencerecord.api.BacktrackState;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.chatroom.record.RecordPreviewMediaPlayerWrapper;
import com.bytedance.android.livesdk.chatroom.widget.LiveCircleProgressView;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.pannel.SheetBaseDialog;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.TimeUtil;
import com.bytedance.android.livesdk.widget.LiveBottomSheetDialog;
import com.bytedance.android.livesdk.widget.LiveStandardSheetDialog;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttm.player.MediaPlayer;
import java.io.IOException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveAudienceBacktrackPreviewDialog extends LiveDialogFragment implements SurfaceHolder.Callback, WeakHandler.IHandler, InterfaceC2294171EkG, Observer<KVData> {
    public static final C2294081Ek7 Companion = new C2294081Ek7();
    public AsyncContext _async_context;
    public int firstPosition;
    public DataCenter mDataCenter;
    public MediaPlayer mMediaPlayer;
    public Room mRoom;
    public InterfaceC2294141EkD mService;
    public int mTotalDuration;
    public boolean playerPrepared;
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public boolean mIsPortrait = true;
    public final Lazy handler$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 72));
    public String enterFrom = "";
    public final RunnableC2294101Ek9 changeProgressRunnable = new Runnable() { // from class: X.1Ek9
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            boolean z;
            int currentPosition;
            MediaPlayer mediaPlayer = this.a.mMediaPlayer;
            if (mediaPlayer != null && mediaPlayer.isPlaying()) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                MediaPlayer mediaPlayer2 = this.a.mMediaPlayer;
                if (mediaPlayer2 != null) {
                    currentPosition = mediaPlayer2.getCurrentPosition();
                } else {
                    currentPosition = 0;
                }
                LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog = this.a;
                if (liveAudienceBacktrackPreviewDialog.firstPosition == 0) {
                    liveAudienceBacktrackPreviewDialog.firstPosition = currentPosition;
                }
                liveAudienceBacktrackPreviewDialog.changeProgress(currentPosition);
                this.a.getHandler().postDelayed(this, 500L);
                return;
            }
            this.a.getHandler().postDelayed(this, 500L);
        }
    };

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    @JvmStatic
    public static final void open(Context context, DataCenter dataCenter) {
        Companion.getClass();
        C2294081Ek7.LIZ(context, dataCenter);
    }

    @JvmStatic
    public static final void open(Context context, DataCenter dataCenter, String str, DialogInterface.OnDismissListener onDismissListener) {
        Companion.getClass();
        C2294081Ek7.LIZIZ(context, dataCenter, str, onDismissListener);
    }

    public void com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackPreviewDialog_fork_by_transmit_surfaceCreated(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_android_livesdk_audiencerecord_LiveAudienceBacktrackPreviewDialog_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* loaded from: classes23.dex */
    public final class BacktrackDialog extends LiveBottomSheetDialog {
        public final Context ctx;
        public final /* synthetic */ LiveAudienceBacktrackPreviewDialog this$0;

        public final Context getCtx() {
            return this.ctx;
        }

        public final void internalOnCancel() {
            super.cancel();
        }

        @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialog, android.app.Dialog, android.content.DialogInterface
        public void cancel() {
            C2294091Ek8 c2294091Ek8LIZLLL;
            BacktrackState backtrackState;
            InterfaceC2294141EkD interfaceC2294141EkD = this.this$0.mService;
            if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null && (backtrackState = c2294091Ek8LIZLLL.LIZ) != null) {
                int i = C05BI.LIZ[backtrackState.ordinal()];
                if (i != 1 && i != 2 && i != 3) {
                    internalOnCancel();
                    return;
                } else {
                    final LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog = this.this$0;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAudienceBacktrackCancelDialog(liveAudienceBacktrackPreviewDialog.mDataCenter, this.ctx, new InterfaceC1295804vR() { // from class: X.05BG
                        @Override // X.InterfaceC1295804vR
                        public final void LIZIZ() {
                        }

                        @Override // X.InterfaceC1295804vR
                        public final void LIZ() {
                            this.LIZ.internalOnCancel();
                            InterfaceC2294141EkD interfaceC2294141EkD2 = liveAudienceBacktrackPreviewDialog.mService;
                            if (interfaceC2294141EkD2 != null) {
                                interfaceC2294141EkD2.cancel();
                            }
                        }
                    }));
                    return;
                }
            }
            internalOnCancel();
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BacktrackDialog(LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog, Context ctx, int i) {
            super(ctx, i);
            Intrinsics.checkNotNullParameter(ctx, "ctx");
            this.this$0 = liveAudienceBacktrackPreviewDialog;
            this.ctx = ctx;
        }
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        pauseVideo();
    }

    public final WeakHandler getHandler() {
        return (WeakHandler) this.handler$delegate.getValue();
    }

    public final void onSaveDraft() {
        checkImportVideo(new ALambdaS880S0100000_49(this, 82));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        C2294091Ek8 c2294091Ek8LIZLLL;
        super.onDestroyView();
        pauseVideo();
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.release();
        }
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            c2294091Ek8LIZLLL.LIZLLL(this);
        }
        _$_clearFindViewByIdCache();
    }

    public final void onPublishVideo() {
        if (!((IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class)).videoIsPublishable()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad0e);
        } else {
            checkImportVideo(new ALambdaS880S0100000_49(this, 81));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        SurfaceHolder holder;
        super.onResume();
        SurfaceView surfaceView = (SurfaceView) _$_findCachedViewById(R.id._4aw_res_0x7f0ac4cc);
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            android_view_SurfaceHolder_fork_by_transmit_addCallback(holder, this);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment
    public void dismiss() {
        C2294091Ek8 c2294091Ek8LIZLLL;
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_backtrack_preview_dialog_show", Boolean.FALSE);
        }
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            c2294091Ek8LIZLLL.LIZLLL(this);
        }
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            dataCenter2.removeObserver(this);
        }
        super.dismiss();
    }

    public final void pauseVideo() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.pause();
        }
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iro);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
    }

    public final void playVideo() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null && this.playerPrepared && isVisible()) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iro);
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view_$_findCachedViewById = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
            if (view_$_findCachedViewById != null) {
                view_$_findCachedViewById.setVisibility(8);
            }
            SurfaceView surfaceView = (SurfaceView) _$_findCachedViewById(R.id._4aw_res_0x7f0ac4cc);
            if (surfaceView != null) {
                surfaceView.setVisibility(0);
            }
            mediaPlayer.start();
        }
    }

    public final void logCancelClick() {
        Object obj;
        BacktrackState backtrackState;
        C2294091Ek8 c2294091Ek8LIZLLL;
        HashMap map = new HashMap();
        Room room = this.mRoom;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
        }
        map.put("request_page", this.enterFrom);
        String str = "0";
        if (this.mIsPortrait) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("room_orientation", obj);
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            backtrackState = c2294091Ek8LIZLLL.LIZ;
        } else {
            backtrackState = null;
        }
        if (backtrackState == BacktrackState.DONE) {
            str = ProfileManager.VERSION;
        }
        map.put("is_record_finish", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_cancel_click", map, Room.class, C274780Aj3.class);
    }

    public final void logPublish() {
        String str;
        HashMap map = new HashMap();
        Room room = this.mRoom;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
            if (this.mIsPortrait) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
        }
        map.put("request_page", this.enterFrom);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_publish", map, Room.class, C274780Aj3.class);
    }

    public final void logRecordCancel() {
        Object obj;
        BacktrackState backtrackState;
        C2294091Ek8 c2294091Ek8LIZLLL;
        HashMap map = new HashMap();
        Room room = this.mRoom;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
        }
        map.put("request_page", this.enterFrom);
        String str = "0";
        if (this.mIsPortrait) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("room_orientation", obj);
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            backtrackState = c2294091Ek8LIZLLL.LIZ;
        } else {
            backtrackState = null;
        }
        if (backtrackState == BacktrackState.DONE) {
            str = ProfileManager.VERSION;
        }
        map.put("is_record_finish", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_cancel_confirm", map, Room.class, C274780Aj3.class);
    }

    public final void logRecordContinue() {
        Object obj;
        BacktrackState backtrackState;
        C2294091Ek8 c2294091Ek8LIZLLL;
        HashMap map = new HashMap();
        Room room = this.mRoom;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
        }
        map.put("request_page", this.enterFrom);
        String str = "0";
        if (this.mIsPortrait) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("room_orientation", obj);
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            backtrackState = c2294091Ek8LIZLLL.LIZ;
        } else {
            backtrackState = null;
        }
        if (backtrackState == BacktrackState.DONE) {
            str = ProfileManager.VERSION;
        }
        map.put("is_record_finish", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_continue", map, Room.class, C274780Aj3.class);
    }

    public final void logSaveDraft() {
        String str;
        HashMap map = new HashMap();
        Room room = this.mRoom;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
            if (this.mIsPortrait) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
        }
        map.put("request_page", this.enterFrom);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_finish_save", map, Room.class, C274780Aj3.class);
    }

    public final void logShow() {
        String str;
        HashMap map = new HashMap();
        Room room = this.mRoom;
        if (room != null) {
            map.put("live_type", C0C7G.LIZ(room.getStreamType()));
            if (this.mIsPortrait) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            map.put("room_orientation", str);
        }
        map.put("request_page", this.enterFrom);
        C2359291HGy.LIZLLL().sendLog("livesdk_watched_record_pannel_show", map, Room.class, C274780Aj3.class);
    }

    private final void initView() {
        int i;
        C1122704Ko c1122704Ko;
        C2294091Ek8 c2294091Ek8LIZLLL;
        ImageView imageView = (ImageView) _$_findCachedViewById(R.id.iro);
        if (imageView != null) {
            imageView.setVisibility(0);
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
        if (view_$_findCachedViewById != null) {
            view_$_findCachedViewById.setVisibility(0);
        }
        LiveRectProgressView liveRectProgressView = (LiveRectProgressView) _$_findCachedViewById(R.id.video_background);
        if (liveRectProgressView != null) {
            liveRectProgressView.setProgress(100.0f);
        }
        LiveCircleProgressView liveCircleProgressView = (LiveCircleProgressView) _$_findCachedViewById(R.id.dmb);
        if (liveCircleProgressView != null) {
            liveCircleProgressView.setProgressColor(-1);
        }
        LiveCircleProgressView liveCircleProgressView2 = (LiveCircleProgressView) _$_findCachedViewById(R.id.dmb);
        if (liveCircleProgressView2 != null) {
            liveCircleProgressView2.setBgCircleColor(C1621630sBy.LJ(R.color.__res_0x7f0623ac));
        }
        LiveCircleProgressView liveCircleProgressView3 = (LiveCircleProgressView) _$_findCachedViewById(R.id.dmb);
        if (liveCircleProgressView3 != null) {
            liveCircleProgressView3.setCircleWidth(UtilityKotlinExtentionsKt.LJIIJ(3));
        }
        LiveCircleProgressView liveCircleProgressView4 = (LiveCircleProgressView) _$_findCachedViewById(R.id.dmb);
        if (liveCircleProgressView4 != null) {
            liveCircleProgressView4.setBgCircleWidth(UtilityKotlinExtentionsKt.LJIIJ(3));
        }
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            i = (int) c2294091Ek8LIZLLL.LIZIZ;
        } else {
            i = 0;
        }
        LiveCircleProgressView liveCircleProgressView5 = (LiveCircleProgressView) _$_findCachedViewById(R.id.dmb);
        if (liveCircleProgressView5 != null) {
            liveCircleProgressView5.setProgress(i);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.vov);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
        DataCenter dataCenter = this.mDataCenter;
        Resources resources = null;
        if (dataCenter != null && (c1122704Ko = (C1122704Ko) dataCenter.get("data_save_back_record_preview_info")) != null) {
            if (c1122704Ko.LIZ != null) {
                Context context = getContext();
                if (context != null) {
                    resources = context.getResources();
                }
                BitmapDrawable bitmapDrawable = new BitmapDrawable(resources, c1122704Ko.LIZ);
                ImageView imageView2 = (ImageView) _$_findCachedViewById(R.id.iro);
                if (imageView2 != null) {
                    imageView2.setImageDrawable(bitmapDrawable);
                }
            }
            if (c1122704Ko.LIZJ > 0 && c1122704Ko.LIZIZ > 0 && this.mIsPortrait) {
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.iro);
                if (view_$_findCachedViewById2 != null && c1122704Ko.LIZJ < c1122704Ko.LIZIZ) {
                    ViewGroup.LayoutParams layoutParams = view_$_findCachedViewById2.getLayoutParams();
                    float f = 104;
                    layoutParams.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(f);
                    layoutParams.height = (int) ((UtilityKotlinExtentionsKt.LJIIIZ(f) * c1122704Ko.LIZJ) / c1122704Ko.LIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, layoutParams);
                }
                View view_$_findCachedViewById3 = _$_findCachedViewById(R.id._4aw_res_0x7f0ac4cc);
                if (view_$_findCachedViewById3 != null && c1122704Ko.LIZJ < c1122704Ko.LIZIZ) {
                    ViewGroup.LayoutParams layoutParams2 = view_$_findCachedViewById3.getLayoutParams();
                    float f2 = 104;
                    layoutParams2.width = (int) UtilityKotlinExtentionsKt.LJIIIZ(f2);
                    layoutParams2.height = (int) ((UtilityKotlinExtentionsKt.LJIIIZ(f2) * c1122704Ko.LIZJ) / c1122704Ko.LIZIZ);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById3, layoutParams2);
                }
            }
        }
        TextView textView2 = (TextView) _$_findCachedViewById(R.id.title);
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1190d7, C1769906pi.LIZ.getValue()));
        }
        getHandler().post(this.changeProgressRunnable);
    }

    private final void updateViewStatus() {
        C2294091Ek8 c2294091Ek8LIZLLL;
        BacktrackState backtrackState;
        String strLJFF;
        String str;
        C1HOJ c1hojLIZJ;
        C1HOJ c1hojLIZJ2;
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && interfaceC2294141EkD.LIZLLL() != null) {
            InterfaceC2294141EkD interfaceC2294141EkD2 = this.mService;
            String strLJFF2 = null;
            if (interfaceC2294141EkD2 != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD2.LIZLLL()) != null && (backtrackState = c2294091Ek8LIZLLL.LIZ) != null) {
                int i = C2294201EkJ.LIZ[backtrackState.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    View view_$_findCachedViewById = _$_findCachedViewById(R.id.u5h);
                                    if (view_$_findCachedViewById != null) {
                                        view_$_findCachedViewById.setAlpha(0.5f);
                                    }
                                    View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.wss);
                                    if (view_$_findCachedViewById2 != null) {
                                        view_$_findCachedViewById2.setAlpha(0.5f);
                                    }
                                    View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.u5h);
                                    if (view_$_findCachedViewById3 != null) {
                                        view_$_findCachedViewById3.setEnabled(false);
                                    }
                                    View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.wss);
                                    if (view_$_findCachedViewById4 != null) {
                                        view_$_findCachedViewById4.setEnabled(false);
                                    }
                                    View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.wss);
                                    if (view_$_findCachedViewById5 != null) {
                                        view_$_findCachedViewById5.setVisibility(0);
                                    }
                                    View view_$_findCachedViewById6 = _$_findCachedViewById(R.id.u5h);
                                    if (view_$_findCachedViewById6 != null) {
                                        view_$_findCachedViewById6.setVisibility(0);
                                    }
                                    View view_$_findCachedViewById7 = _$_findCachedViewById(R.id.r2x);
                                    if (view_$_findCachedViewById7 != null) {
                                        view_$_findCachedViewById7.setVisibility(4);
                                    }
                                    View view_$_findCachedViewById8 = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
                                    if (view_$_findCachedViewById8 != null) {
                                        view_$_findCachedViewById8.setVisibility(0);
                                    }
                                    View view_$_findCachedViewById9 = _$_findCachedViewById(R.id.q3_);
                                    if (view_$_findCachedViewById9 != null) {
                                        view_$_findCachedViewById9.setVisibility(4);
                                    }
                                    InterfaceC2294141EkD interfaceC2294141EkD3 = this.mService;
                                    if (interfaceC2294141EkD3 != null) {
                                        strLJFF = interfaceC2294141EkD3.LJFF();
                                    } else {
                                        strLJFF = null;
                                    }
                                    if (!TextUtils.isEmpty(strLJFF)) {
                                        MediaPlayer mediaPlayer = this.mMediaPlayer;
                                        if (mediaPlayer != null) {
                                            InterfaceC2294141EkD interfaceC2294141EkD4 = this.mService;
                                            if (interfaceC2294141EkD4 != null) {
                                                strLJFF2 = interfaceC2294141EkD4.LJFF();
                                            }
                                            mediaPlayer.setDataSource(strLJFF2);
                                        }
                                        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
                                        if (mediaPlayer2 != null) {
                                            mediaPlayer2.prepareAsync();
                                            return;
                                        }
                                        return;
                                    }
                                    InterfaceC2294141EkD interfaceC2294141EkD5 = this.mService;
                                    if (interfaceC2294141EkD5 != null && (c1hojLIZJ2 = interfaceC2294141EkD5.LIZJ()) != null) {
                                        str = c1hojLIZJ2.LIZ;
                                    } else {
                                        str = null;
                                    }
                                    if (TextUtils.isEmpty(str)) {
                                        return;
                                    }
                                    MediaPlayer mediaPlayer3 = this.mMediaPlayer;
                                    if (mediaPlayer3 != null) {
                                        Context contextLJI = C1621630sBy.LJI();
                                        InterfaceC2294141EkD interfaceC2294141EkD6 = this.mService;
                                        if (interfaceC2294141EkD6 != null && (c1hojLIZJ = interfaceC2294141EkD6.LIZJ()) != null) {
                                            strLJFF2 = c1hojLIZJ.LIZ;
                                        }
                                        mediaPlayer3.setDataSource(contextLJI, Uri.parse(strLJFF2));
                                    }
                                    MediaPlayer mediaPlayer4 = this.mMediaPlayer;
                                    if (mediaPlayer4 == null) {
                                        return;
                                    }
                                    mediaPlayer4.prepareAsync();
                                    return;
                                }
                                return;
                            }
                            View view_$_findCachedViewById10 = _$_findCachedViewById(R.id.wss);
                            if (view_$_findCachedViewById10 != null) {
                                view_$_findCachedViewById10.setVisibility(4);
                            }
                            View view_$_findCachedViewById11 = _$_findCachedViewById(R.id.u5h);
                            if (view_$_findCachedViewById11 != null) {
                                view_$_findCachedViewById11.setVisibility(4);
                            }
                            View view_$_findCachedViewById12 = _$_findCachedViewById(R.id.r2x);
                            if (view_$_findCachedViewById12 != null) {
                                view_$_findCachedViewById12.setVisibility(0);
                            }
                            View view_$_findCachedViewById13 = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
                            if (view_$_findCachedViewById13 != null) {
                                view_$_findCachedViewById13.setVisibility(0);
                            }
                            View view_$_findCachedViewById14 = _$_findCachedViewById(R.id.q3_);
                            if (view_$_findCachedViewById14 == null) {
                                return;
                            }
                            view_$_findCachedViewById14.setVisibility(4);
                            return;
                        }
                        View view_$_findCachedViewById15 = _$_findCachedViewById(R.id.wss);
                        if (view_$_findCachedViewById15 != null) {
                            view_$_findCachedViewById15.setVisibility(4);
                        }
                        View view_$_findCachedViewById16 = _$_findCachedViewById(R.id.u5h);
                        if (view_$_findCachedViewById16 != null) {
                            view_$_findCachedViewById16.setVisibility(4);
                        }
                        View view_$_findCachedViewById17 = _$_findCachedViewById(R.id.r2x);
                        if (view_$_findCachedViewById17 != null) {
                            view_$_findCachedViewById17.setVisibility(0);
                        }
                        View view_$_findCachedViewById18 = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
                        if (view_$_findCachedViewById18 != null) {
                            view_$_findCachedViewById18.setVisibility(0);
                        }
                        View view_$_findCachedViewById19 = _$_findCachedViewById(R.id.q3_);
                        if (view_$_findCachedViewById19 == null) {
                            return;
                        }
                        view_$_findCachedViewById19.setVisibility(4);
                        return;
                    }
                    View view_$_findCachedViewById20 = _$_findCachedViewById(R.id.u5h);
                    if (view_$_findCachedViewById20 != null) {
                        view_$_findCachedViewById20.setAlpha(0.5f);
                    }
                    View view_$_findCachedViewById21 = _$_findCachedViewById(R.id.wss);
                    if (view_$_findCachedViewById21 != null) {
                        view_$_findCachedViewById21.setAlpha(0.5f);
                    }
                    View view_$_findCachedViewById22 = _$_findCachedViewById(R.id.u5h);
                    if (view_$_findCachedViewById22 != null) {
                        view_$_findCachedViewById22.setEnabled(false);
                    }
                    View view_$_findCachedViewById23 = _$_findCachedViewById(R.id.wss);
                    if (view_$_findCachedViewById23 != null) {
                        view_$_findCachedViewById23.setEnabled(false);
                    }
                    View view_$_findCachedViewById24 = _$_findCachedViewById(R.id.wss);
                    if (view_$_findCachedViewById24 != null) {
                        view_$_findCachedViewById24.setVisibility(0);
                    }
                    View view_$_findCachedViewById25 = _$_findCachedViewById(R.id.u5h);
                    if (view_$_findCachedViewById25 != null) {
                        view_$_findCachedViewById25.setVisibility(0);
                    }
                    View view_$_findCachedViewById26 = _$_findCachedViewById(R.id.r2x);
                    if (view_$_findCachedViewById26 != null) {
                        view_$_findCachedViewById26.setVisibility(4);
                    }
                    View view_$_findCachedViewById27 = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
                    if (view_$_findCachedViewById27 != null) {
                        view_$_findCachedViewById27.setVisibility(4);
                    }
                    View view_$_findCachedViewById28 = _$_findCachedViewById(R.id.q3_);
                    if (view_$_findCachedViewById28 == null) {
                        return;
                    }
                    view_$_findCachedViewById28.setVisibility(0);
                    return;
                }
                View view_$_findCachedViewById29 = _$_findCachedViewById(R.id.u5h);
                if (view_$_findCachedViewById29 != null) {
                    view_$_findCachedViewById29.setAlpha(1.0f);
                }
                View view_$_findCachedViewById30 = _$_findCachedViewById(R.id.wss);
                if (view_$_findCachedViewById30 != null) {
                    view_$_findCachedViewById30.setAlpha(1.0f);
                }
                View view_$_findCachedViewById31 = _$_findCachedViewById(R.id.u5h);
                if (view_$_findCachedViewById31 != null) {
                    view_$_findCachedViewById31.setEnabled(true);
                }
                View view_$_findCachedViewById32 = _$_findCachedViewById(R.id.wss);
                if (view_$_findCachedViewById32 != null) {
                    view_$_findCachedViewById32.setEnabled(true);
                }
                View view_$_findCachedViewById33 = _$_findCachedViewById(R.id.wss);
                if (view_$_findCachedViewById33 != null) {
                    view_$_findCachedViewById33.setVisibility(0);
                }
                View view_$_findCachedViewById34 = _$_findCachedViewById(R.id.u5h);
                if (view_$_findCachedViewById34 != null) {
                    view_$_findCachedViewById34.setVisibility(0);
                }
                View view_$_findCachedViewById35 = _$_findCachedViewById(R.id.r2x);
                if (view_$_findCachedViewById35 != null) {
                    view_$_findCachedViewById35.setVisibility(4);
                }
                View view_$_findCachedViewById36 = _$_findCachedViewById(R.id._4hf_res_0x7f0ac5d6);
                if (view_$_findCachedViewById36 != null) {
                    view_$_findCachedViewById36.setVisibility(0);
                }
                View view_$_findCachedViewById37 = _$_findCachedViewById(R.id.q3_);
                if (view_$_findCachedViewById37 != null) {
                    view_$_findCachedViewById37.setVisibility(4);
                }
                TextView textView = (TextView) _$_findCachedViewById(R.id.title);
                if (textView == null) {
                    return;
                }
                textView.setText("已完成录制");
            }
        }
    }

    @Override // X.InterfaceC2294171EkG
    public void onStatusChange(BacktrackState state) {
        Intrinsics.checkNotNullParameter(state, "state");
        updateViewStatus();
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.stop();
        }
    }

    @Override // androidx.lifecycle.Observer
    public void onChanged(KVData kVData) {
        String key;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_on_live_end_fragment_show")) {
            InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
            if (interfaceC2294141EkD != null) {
                interfaceC2294141EkD.release();
            }
            dismiss();
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        int i;
        super.onCreate(bundle);
        if (this.mIsPortrait) {
            i = R.style.__res_0x7f120b77;
        } else {
            i = R.style.__res_0x7f120b7d;
        }
        setStyle(1, i);
    }

    private final void checkImportVideo(final Function0<Unit> function0) {
        String strLJFF;
        if (getContext() == null) {
            return;
        }
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD == null || (strLJFF = interfaceC2294141EkD.LJFF()) == null) {
            strLJFF = "";
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
        Context context = getContext();
        C20521815Bt c20521815Bt = new C20521815Bt();
        c20521815Bt.LIZJ = strLJFF;
        iHostBusiness.checkImportVideo(context, c20521815Bt, new C15B2() { // from class: X.15CZ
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
                ALogger.e("LiveAudienceBacktrackPreviewDialog", StringBuilderCache.release(sb));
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

    @Override // X.InterfaceC2294171EkG
    public void onProgressChange(float f) {
        LiveCircleProgressView liveCircleProgressView = (LiveCircleProgressView) _$_findCachedViewById(R.id.dmb);
        if (liveCircleProgressView != null) {
            liveCircleProgressView.setProgress((int) f);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.vov);
        if (textView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append((int) f);
            sb.append('%');
            textView.setText(StringBuilderCache.release(sb));
        }
    }

    public final void setData(DataCenter dataCenter) {
        boolean zBooleanValue;
        Boolean bool;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.mDataCenter = dataCenter;
        InterfaceC2294141EkD interfaceC2294141EkD = null;
        this.mRoom = (Room) dataCenter.get("data_room");
        DataCenter dataCenter2 = this.mDataCenter;
        if (dataCenter2 != null) {
            interfaceC2294141EkD = (InterfaceC2294141EkD) dataCenter2.get("data_audience_backtrace_service");
        }
        this.mService = interfaceC2294141EkD;
        DataCenter dataCenter3 = this.mDataCenter;
        if (dataCenter3 != null && (bool = (Boolean) dataCenter3.get("data_is_portrait", (String) Boolean.TRUE)) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.mIsPortrait = zBooleanValue;
    }

    public final void changeProgress(int i) {
        int duration;
        if (!isVisible()) {
            return;
        }
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            duration = mediaPlayer.getDuration();
        } else {
            duration = 0;
        }
        this.mTotalDuration = duration;
        int i2 = this.firstPosition;
        if (i >= i2) {
            i -= i2;
        }
        String strLIZ = TimeUtil.LIZ(i / 1000);
        String strLIZ2 = TimeUtil.LIZ(this.mTotalDuration / 1000);
        TextView textView = (TextView) _$_findCachedViewById(R.id._4j__res_0x7f0ac645);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZ);
        sb.append('/');
        sb.append(strLIZ2);
        textView.setText(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setBackgroundDrawable(new ColorDrawable(0));
            if (!PadConfigUtils.LIZJ()) {
                if (this.mIsPortrait) {
                    window.setLayout(-1, (int) (C1752906my.LIZJ(window.getContext()) * 0.98933333f));
                    window.setGravity(80);
                } else {
                    window.setLayout((int) UtilityKotlinExtentionsKt.LJIIIZ(480), -1);
                    window.setGravity(8388613);
                    View view = getView();
                    if (view != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        layoutParams.height = C1621630sBy.LJIL();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                }
            }
            window.setDimAmount(0.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog liveStandardSheetDialog;
        if (!PadConfigUtils.LIZJ() && !C918110ZtG.LIZ.getValue().booleanValue()) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            liveStandardSheetDialog = new BacktrackDialog(this, activity, getTheme());
        } else {
            FragmentActivity activity2 = getActivity();
            Intrinsics.checkNotNull(activity2);
            liveStandardSheetDialog = new LiveStandardSheetDialog(activity2, false, false, false, false);
        }
        if ((liveStandardSheetDialog instanceof SheetBaseDialog) && getActivity() != null) {
            ((SheetBaseDialog) liveStandardSheetDialog).setCancelConfirm(new C184D() { // from class: X.05BE
                @Override // X.C184D
                public final void LIZ(final Function0<Unit> onConfirm) {
                    C2294091Ek8 c2294091Ek8LIZLLL;
                    BacktrackState backtrackState;
                    Intrinsics.checkNotNullParameter(onConfirm, "onConfirm");
                    InterfaceC2294141EkD interfaceC2294141EkD = this.LIZ.mService;
                    if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null && (backtrackState = c2294091Ek8LIZLLL.LIZ) != null) {
                        int i = C05BJ.LIZ[backtrackState.ordinal()];
                        if (i != 1 && i != 2 && i != 3) {
                            onConfirm.invoke();
                            return;
                        }
                        LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog = this.LIZ;
                        DataCenter dataCenter = liveAudienceBacktrackPreviewDialog.mDataCenter;
                        Context context = liveAudienceBacktrackPreviewDialog.getContext();
                        Intrinsics.checkNotNull(context);
                        final LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog2 = this.LIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveAudienceBacktrackCancelDialog(dataCenter, context, new InterfaceC1295804vR() { // from class: X.05BF
                            @Override // X.InterfaceC1295804vR
                            public final void LIZIZ() {
                            }

                            @Override // X.InterfaceC1295804vR
                            public final void LIZ() {
                                InterfaceC2294141EkD interfaceC2294141EkD2 = liveAudienceBacktrackPreviewDialog2.mService;
                                if (interfaceC2294141EkD2 != null) {
                                    interfaceC2294141EkD2.cancel();
                                }
                                onConfirm.invoke();
                            }
                        }));
                    }
                }
            });
        }
        liveStandardSheetDialog.requestWindowFeature(1);
        liveStandardSheetDialog.setCanceledOnTouchOutside(true);
        return liveStandardSheetDialog;
    }

    public final void publishVideo(int i) {
        Room room;
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD == null) {
            return;
        }
        Intrinsics.checkNotNull(interfaceC2294141EkD);
        String strLJFF = interfaceC2294141EkD.LJFF();
        if (i == 1) {
            RxBus.LIZJ().LIZ(new LiveEvent(32));
            InterfaceC2294141EkD interfaceC2294141EkD2 = this.mService;
            if (interfaceC2294141EkD2 != null) {
                interfaceC2294141EkD2.LIZ();
            }
        }
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.LJIIJ(IHostBusiness.class);
        Context context = getContext();
        C20521815Bt c20521815Bt = new C20521815Bt();
        DataCenter dataCenter = this.mDataCenter;
        User owner = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room");
        } else {
            room = null;
        }
        if (strLJFF == null) {
            strLJFF = "";
        }
        c20521815Bt.LIZJ = strLJFF;
        if (room != null) {
            owner = room.getOwner();
        }
        c20521815Bt.LIZ = owner;
        c20521815Bt.LIZIZ = i;
        c20521815Bt.LJ = new RectF();
        c20521815Bt.LJFF = room;
        c20521815Bt.LJI = false;
        c20521815Bt.LJIIIZ = true;
        c20521815Bt.LJIIJ = 3;
        iHostBusiness.publishVideo(context, c20521815Bt, new C15B3() { // from class: X.15Ca
            @Override // X.C15B3
            public final void LIZ() {
                this.LIZ.getHandler().post(new Runnable() { // from class: X.0mpH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ToastUtil.centerToast(R.string.__res_0x7f11ad21);
                    }
                });
            }

            @Override // X.C15B3
            public final void onDraftSaveSuccess() {
                WeakHandler handler = this.LIZ.getHandler();
                final LiveAudienceBacktrackPreviewDialog liveAudienceBacktrackPreviewDialog = this.LIZ;
                handler.post(new Runnable() { // from class: X.05BH
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC2294141EkD interfaceC2294141EkD3 = liveAudienceBacktrackPreviewDialog.mService;
                        if (interfaceC2294141EkD3 != null) {
                            interfaceC2294141EkD3.cancel();
                        }
                        ToastUtil.centerToast(R.string.__res_0x7f11ad22);
                    }
                });
            }
        });
        dismiss();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        C2294091Ek8 c2294091Ek8LIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initView();
        updateViewStatus();
        if ((!this.mIsPortrait) && getView() != null) {
            UIUtils.setViewVisibility(_$_findCachedViewById(R.id.r9d), 0);
            View view2 = getView();
            if (view2 != null) {
                view2.setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f0860cf));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.r9d), new ACListenerS40S0100000_2(this, 532));
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._4aw_res_0x7f0ac4cc);
        if (view_$_findCachedViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById, new ACListenerS57S0100000_20(this, 29));
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.u5h);
        if (view_$_findCachedViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById2, new ACListenerS40S0100000_2(this, 533));
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.wss);
        if (view_$_findCachedViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById3, new ACListenerS40S0100000_2(this, 534));
        }
        View view_$_findCachedViewById4 = _$_findCachedViewById(R.id.b5b);
        if (view_$_findCachedViewById4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById4, new ACListenerS40S0100000_2(this, 535));
        }
        View view_$_findCachedViewById5 = _$_findCachedViewById(R.id.r2x);
        if (view_$_findCachedViewById5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view_$_findCachedViewById5, new ACListenerS40S0100000_2(this, 536));
        }
        InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
        if (interfaceC2294141EkD != null && (c2294091Ek8LIZLLL = interfaceC2294141EkD.LIZLLL()) != null) {
            c2294091Ek8LIZLLL.LIZIZ(this);
        }
        DataCenter dataCenter = this.mDataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_on_live_end_fragment_show", this);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (PadConfigUtils.LIZJ()) {
            i = R.layout.__res_0x7f0d3a03;
        } else if (this.mIsPortrait) {
            i = R.layout.__res_0x7f0d3a02;
        } else {
            i = R.layout.__res_0x7f0d3a04;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, i, viewGroup, false);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        String strLJFF;
        String str;
        String str2;
        C1HOJ c1hojLIZJ;
        C1HOJ c1hojLIZJ2;
        String strLJFF2;
        Intrinsics.checkNotNullParameter(holder, "holder");
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.reset();
        } else {
            this.mMediaPlayer = RecordPreviewMediaPlayerWrapper.create(getContext());
        }
        MediaPlayer mediaPlayer2 = this.mMediaPlayer;
        if (mediaPlayer2 != null) {
            mediaPlayer2.setSurface(holder.getSurface());
        }
        MediaPlayer mediaPlayer3 = this.mMediaPlayer;
        if (mediaPlayer3 != null) {
            mediaPlayer3.setIsMute(true);
        }
        try {
            MediaPlayer mediaPlayer4 = this.mMediaPlayer;
            if (mediaPlayer4 != null) {
                mediaPlayer4.setIntOption(36, 1);
            }
            MediaPlayer mediaPlayer5 = this.mMediaPlayer;
            if (mediaPlayer5 != null) {
                mediaPlayer5.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: X.1EkB
                    @Override // com.ss.ttm.player.MediaPlayer.OnCompletionListener
                    public final void onCompletion(MediaPlayer mediaPlayer6) {
                        if (this.a.isVisible()) {
                            this.a.firstPosition = 0;
                            mediaPlayer6.start();
                        }
                    }
                });
            }
            MediaPlayer mediaPlayer6 = this.mMediaPlayer;
            if (mediaPlayer6 != null) {
                mediaPlayer6.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: X.1EkF
                    @Override // com.ss.ttm.player.MediaPlayer.OnPreparedListener
                    public final void onPrepared(MediaPlayer mediaPlayer7) {
                        this.a.playerPrepared = true;
                    }
                });
            }
            MediaPlayer mediaPlayer7 = this.mMediaPlayer;
            if (mediaPlayer7 != null) {
                mediaPlayer7.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1EkE
                    @Override // com.ss.ttm.player.MediaPlayer.OnErrorListener
                    public final boolean onError(MediaPlayer mediaPlayer8, int i4, int i5) {
                        if (mediaPlayer8 != null) {
                            mediaPlayer8.release();
                        }
                        ToastUtil.centerToast(R.string.__res_0x7f11a457);
                        return false;
                    }
                });
            }
            InterfaceC2294141EkD interfaceC2294141EkD = this.mService;
            if (interfaceC2294141EkD != null) {
                strLJFF = interfaceC2294141EkD.LJFF();
            } else {
                strLJFF = null;
            }
            if (!TextUtils.isEmpty(strLJFF)) {
                MediaPlayer mediaPlayer8 = this.mMediaPlayer;
                if (mediaPlayer8 != null) {
                    InterfaceC2294141EkD interfaceC2294141EkD2 = this.mService;
                    if (interfaceC2294141EkD2 != null) {
                        strLJFF2 = interfaceC2294141EkD2.LJFF();
                    } else {
                        strLJFF2 = null;
                    }
                    mediaPlayer8.setDataSource(strLJFF2);
                }
                MediaPlayer mediaPlayer9 = this.mMediaPlayer;
                if (mediaPlayer9 != null) {
                    mediaPlayer9.prepareAsync();
                    return;
                }
                return;
            }
            InterfaceC2294141EkD interfaceC2294141EkD3 = this.mService;
            if (interfaceC2294141EkD3 != null && (c1hojLIZJ2 = interfaceC2294141EkD3.LIZJ()) != null) {
                str = c1hojLIZJ2.LIZ;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                MediaPlayer mediaPlayer10 = this.mMediaPlayer;
                if (mediaPlayer10 != null) {
                    Context context = getContext();
                    InterfaceC2294141EkD interfaceC2294141EkD4 = this.mService;
                    if (interfaceC2294141EkD4 != null && (c1hojLIZJ = interfaceC2294141EkD4.LIZJ()) != null) {
                        str2 = c1hojLIZJ.LIZ;
                    } else {
                        str2 = null;
                    }
                    mediaPlayer10.setDataSource(context, Uri.parse(str2));
                }
                MediaPlayer mediaPlayer11 = this.mMediaPlayer;
                if (mediaPlayer11 != null) {
                    mediaPlayer11.prepareAsync();
                }
            }
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.aud18.liv421", "surcha1", "java/io/IOException", ProfileManager.VERSION);
            this.mMediaPlayer = null;
            ToastUtil.centerToast(R.string.__res_0x7f11a457);
            ALogger.e("LiveAudienceBacktrackPreviewDialog", "surfaceChanged-exception", e);
        }
    }
}
