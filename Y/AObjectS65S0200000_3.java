package Y;

import X.AnonymousClass0701;
import X.C061W;
import X.C06VI;
import X.C075K;
import X.C075M;
import X.C07NL;
import X.C07NM;
import X.C07VQ;
import X.C1560805x5;
import X.InterfaceC1162204Zt;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.interact.AudienceLandscapeInteractionFragment;
import com.bytedance.android.livesdk.chatroom.replay.castscreen.bytecast.ReplayCastScreenToolbarBehaviorForByteCast;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayLoadingWidget;
import com.bytedance.android.livesdk.chatroom.tetris.vr.VrAudienceCursorView;
import com.bytedance.android.livesdk.chatroom.tetris.vr.viewmodel.LiveVrContext;
import com.bytedance.android.livesdk.chatroom.ui.VideoViewParams;
import com.bytedance.android.livesdk.chatroom.vs_base.view.ReplayLoadingView;
import com.bytedance.android.livesdk.chatroom.widget.landscape.LandscapeRestoreTetris;
import com.bytedance.android.livesdk.player.listen.ListenLiveOnlyView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomSpecificSceneTypeInfo;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.common.utility.Logger;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.context.VideoContext;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class AObjectS65S0200000_3 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
        }
    }

    public static final void onChanged$10(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        ((LandscapeRestoreTetris) aObjectS65S0200000_3.l0).LJJJJ((TextView) aObjectS65S0200000_3.l1);
    }

    public static final void onChanged$2(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE)) {
            ((ReplayCastScreenToolbarBehaviorForByteCast) aObjectS65S0200000_3.l0).LIZIZ((View) aObjectS65S0200000_3.l1);
        }
    }

    public static final void onChanged$6(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        C075M c075m = (C075M) aObjectS65S0200000_3.l0;
        if (c075m != null) {
            c075m.LIZ();
        }
        C075K c075k = (C075K) aObjectS65S0200000_3.l1;
        c075k.LIZ.removeObserver(c075k.LJFF);
        C075K c075k2 = (C075K) aObjectS65S0200000_3.l1;
        c075k2.LIZ.removeObserver(c075k2.LJI);
    }

    public static final void onChanged$7(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        C075M c075m = (C075M) aObjectS65S0200000_3.l0;
        if (c075m != null) {
            c075m.LIZ();
        }
        C075K c075k = (C075K) aObjectS65S0200000_3.l1;
        c075k.LIZ.removeObserver(c075k.LJFF);
        C075K c075k2 = (C075K) aObjectS65S0200000_3.l1;
        c075k2.LIZ.removeObserver(c075k2.LJI);
    }

    public static final void onChanged$0(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        Room room;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        VideoViewParams videoViewParams = (VideoViewParams) obj;
        if (videoViewParams != null && (room = ((AudienceLandscapeInteractionFragment) aObjectS65S0200000_3.l1).mRoom) != null && (roomSpecificSceneTypeInfo = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            ViewGroup.LayoutParams layoutParams = ((View) aObjectS65S0200000_3.l0).getLayoutParams();
            layoutParams.width = videoViewParams.a + Math.round(UtilityKotlinExtentionsKt.LJIIIZ(1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aObjectS65S0200000_3.l0, layoutParams);
        }
    }

    public static final void onChanged$1(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        Room room;
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        VideoViewParams videoViewParams = (VideoViewParams) obj;
        if (videoViewParams != null && (room = ((AudienceLandscapeInteractionFragment) aObjectS65S0200000_3.l1).mRoom) != null && (roomSpecificSceneTypeInfo = room.sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            ViewGroup.LayoutParams layoutParams = ((View) aObjectS65S0200000_3.l0).getLayoutParams();
            layoutParams.width = videoViewParams.a + Math.round(UtilityKotlinExtentionsKt.LJIIIZ(1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aObjectS65S0200000_3.l0, layoutParams);
        }
    }

    public static final void onChanged$12(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        ((C07VQ) aObjectS65S0200000_3.l0).LIZIZ("changeToPaidResolution error");
        ((C07VQ) aObjectS65S0200000_3.l0).getDataCenter().removeObserver(((C07VQ) aObjectS65S0200000_3.l0).d);
        ((C07VQ) aObjectS65S0200000_3.l0).getDataCenter().removeObserver(((C07VQ) aObjectS65S0200000_3.l0).e);
        C07NM c07nm = (C07NM) aObjectS65S0200000_3.l1;
        if (c07nm != null) {
            c07nm.LIZ();
        }
    }

    public static final void onChanged$13(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        ((C07VQ) aObjectS65S0200000_3.l0).LIZIZ("returnToOriginResolution failed");
        ((C07VQ) aObjectS65S0200000_3.l0).getDataCenter().removeObserver(((C07VQ) aObjectS65S0200000_3.l0).d);
        ((C07VQ) aObjectS65S0200000_3.l0).getDataCenter().removeObserver(((C07VQ) aObjectS65S0200000_3.l0).e);
        C07NM c07nm = (C07NM) aObjectS65S0200000_3.l1;
        if (c07nm != null) {
            c07nm.LIZ();
        }
    }

    public static final void onChanged$15(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        C07NM c07nm = (C07NM) aObjectS65S0200000_3.l0;
        if (c07nm != null) {
            c07nm.LIZ();
        }
        ((C07NL) aObjectS65S0200000_3.l1).getDataCenter().removeObserver(((C07NL) aObjectS65S0200000_3.l1).e);
        ((C07NL) aObjectS65S0200000_3.l1).getDataCenter().removeObserver(((C07NL) aObjectS65S0200000_3.l1).f);
    }

    public static final void onChanged$16(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        C07NM c07nm = (C07NM) aObjectS65S0200000_3.l0;
        if (c07nm != null) {
            c07nm.LIZ();
        }
        ((C07NL) aObjectS65S0200000_3.l1).getDataCenter().removeObserver(((C07NL) aObjectS65S0200000_3.l1).e);
        ((C07NL) aObjectS65S0200000_3.l1).getDataCenter().removeObserver(((C07NL) aObjectS65S0200000_3.l1).f);
    }

    public static final void onChanged$5(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        Object data;
        C075M c075m;
        KVData kVData = (KVData) obj;
        if (kVData != null && (data = kVData.getData()) != null && Intrinsics.areEqual(data, ((C075K) aObjectS65S0200000_3.l0).LIZLLL) && (c075m = (C075M) aObjectS65S0200000_3.l1) != null) {
            c075m.LIZIZ();
        }
        C075K c075k = (C075K) aObjectS65S0200000_3.l0;
        c075k.LIZ.removeObserver(c075k.LJFF);
        C075K c075k2 = (C075K) aObjectS65S0200000_3.l0;
        c075k2.LIZ.removeObserver(c075k2.LJI);
    }

    public static final void onChanged$9(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        RoomSpecificSceneTypeInfo roomSpecificSceneTypeInfo;
        VideoViewParams videoViewParams = (VideoViewParams) obj;
        if (videoViewParams != null && (roomSpecificSceneTypeInfo = ((C061W) aObjectS65S0200000_3.l0).LIZLLL().LIZJ().sceneTypeInfo) != null && roomSpecificSceneTypeInfo.isCommentaryRoom()) {
            ViewGroup.LayoutParams layoutParams = ((View) aObjectS65S0200000_3.l1).getLayoutParams();
            layoutParams.width = videoViewParams.a + MathKt__MathJVMKt.roundToInt(UtilityKotlinExtentionsKt.LJIIIZ(1));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams((View) aObjectS65S0200000_3.l1, layoutParams);
        }
    }

    public static final void onChanged$11(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        String str;
        ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) aObjectS65S0200000_3.l0;
        HashMap<String, String> map = new HashMap<>();
        if (((ILivePlayerClient) aObjectS65S0200000_3.l0).isSupportResolutionSwitch(((ListenLiveOnlyView) aObjectS65S0200000_3.l1).getListenConfig().LIZ())) {
            str = "true";
        } else {
            str = "false";
        }
        map.put("is_support_ao", str);
        iLivePlayerClient.injectAppLoggerParams("live_player_play_end", map);
        ((ILivePlayerClient) aObjectS65S0200000_3.l0).getEventHub().getSwitchResolutionResult().observe(((ILivePlayerClient) aObjectS65S0200000_3.l0).getLifecycleOwner(), ((ListenLiveOnlyView) aObjectS65S0200000_3.l1).f);
    }

    public static final void onChanged$14(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        Object data;
        C07NM c07nm;
        KVData kVData = (KVData) obj;
        if (kVData != null && (data = kVData.getData()) != null && Intrinsics.areEqual(data, ((C07NL) aObjectS65S0200000_3.l0).c) && (c07nm = (C07NM) aObjectS65S0200000_3.l1) != null) {
            c07nm.LIZIZ();
        }
        ((C07NL) aObjectS65S0200000_3.l0).getDataCenter().removeObserver(((C07NL) aObjectS65S0200000_3.l0).e);
        ((C07NL) aObjectS65S0200000_3.l0).getDataCenter().removeObserver(((C07NL) aObjectS65S0200000_3.l0).f);
    }

    public static final void onChanged$4(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode;
        ReplayLoadingWidget.AnonymousClass5 anonymousClass5 = null;
        if (!Intrinsics.areEqual(obj, Boolean.TRUE) || !((ReplayLoadingWidget) aObjectS65S0200000_3.l0).th() || ((interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(((ReplayLoadingWidget) aObjectS65S0200000_3.l0).dataCenter)) != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue())) {
            ReplayLoadingView replayLoadingView = ((ReplayLoadingWidget) aObjectS65S0200000_3.l0).b;
            if (replayLoadingView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView = null;
            }
            com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt.LJIIIIZZ(replayLoadingView);
            VideoContext videoContext = (VideoContext) aObjectS65S0200000_3.l1;
            ReplayLoadingWidget.AnonymousClass5 anonymousClass52 = ((ReplayLoadingWidget) aObjectS65S0200000_3.l0).f;
            if (anonymousClass52 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playerListener");
            } else {
                anonymousClass5 = anonymousClass52;
            }
            videoContext.unregisterVideoPlayListener(anonymousClass5);
            return;
        }
        ((ReplayLoadingWidget) aObjectS65S0200000_3.l0).xh();
        VideoContext videoContext2 = (VideoContext) aObjectS65S0200000_3.l1;
        ReplayLoadingWidget.AnonymousClass5 anonymousClass53 = ((ReplayLoadingWidget) aObjectS65S0200000_3.l0).f;
        if (anonymousClass53 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("playerListener");
        } else {
            anonymousClass5 = anonymousClass53;
        }
        videoContext2.registerVideoPlayListener(anonymousClass5);
    }

    public static final void onChanged$8(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        List list = (List) obj;
        if (list != null) {
            Ref.IntRef intRef = (Ref.IntRef) aObjectS65S0200000_3.l0;
            int i = intRef.element + 1;
            intRef.element = i;
            if (i % 2 == 0) {
                ((VrAudienceCursorView) aObjectS65S0200000_3.l1).setVrAngle(-((Number) list.get(1)).floatValue());
                if (list.size() > 2 && ((Number) list.get(2)).floatValue() > 60.0f) {
                    LiveVrContext.z.getClass();
                    C06VI c06viLIZ = C1560805x5.LIZ();
                    if (c06viLIZ != null) {
                        c06viLIZ.zY();
                    }
                }
            }
        }
    }

    public static final void onChanged$3(AObjectS65S0200000_3 aObjectS65S0200000_3, Object obj) {
        if (Intrinsics.areEqual(obj, Boolean.TRUE) && !((VideoContext) aObjectS65S0200000_3.l0).isPlaying() && ((ReplayLoadingWidget) aObjectS65S0200000_3.l1).th() && !((ReplayLoadingWidget) aObjectS65S0200000_3.l1).a.LJIILLIIL) {
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtCastScreenMode = AnonymousClass0701.LIZIZ().castScreenMode(((ReplayLoadingWidget) aObjectS65S0200000_3.l1).dataCenter);
            boolean z = true;
            if (interfaceC1162204ZtCastScreenMode != null && interfaceC1162204ZtCastScreenMode.getValue().booleanValue()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("session.eventHub.showLoading visibility = ");
            ReplayLoadingView replayLoadingView = ((ReplayLoadingWidget) aObjectS65S0200000_3.l1).b;
            ReplayLoadingView replayLoadingView2 = null;
            if (replayLoadingView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
                replayLoadingView = null;
            }
            if (replayLoadingView.getVisibility() != 0) {
                z = false;
            }
            sb.append(z);
            Logger.d("VSLoading", StringBuilderCache.release(sb));
            ((ReplayLoadingWidget) aObjectS65S0200000_3.l1).xh();
            ReplayLoadingView replayLoadingView3 = ((ReplayLoadingWidget) aObjectS65S0200000_3.l1).b;
            if (replayLoadingView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            } else {
                replayLoadingView2 = replayLoadingView3;
            }
            final ReplayLoadingWidget replayLoadingWidget = (ReplayLoadingWidget) aObjectS65S0200000_3.l1;
            TimonTransmit.android_view_View_post(replayLoadingView2, new Runnable() { // from class: X.072f
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    replayLoadingWidget.uh();
                }
            });
        }
    }

    public AObjectS65S0200000_3(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l0 = obj2;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS65S0200000_3(X.C075H r2, X.C075K r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 5 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S0200000_3.<init>(X.075H, X.075K, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS65S0200000_3(X.C07NM r2, X.C07NL r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 14 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S0200000_3.<init>(X.07NM, X.07NL, int):void");
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AObjectS65S0200000_3(com.bytedance.android.livesdk.chatroom.replay.element.ReplayLoadingWidget r2, com.ss.android.videoshop.context.VideoContext r3, int r4) {
        /*
            r1 = this;
            r1.$t = r4
            int r4 = 3 - r4
            if (r4 == 0) goto Lf
            r0 = r1
            r0.l0 = r2
            r0.l1 = r3
        Lb:
            r0.<init>()
            return
        Lf:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r2
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS65S0200000_3.<init>(com.bytedance.android.livesdk.chatroom.replay.element.ReplayLoadingWidget, com.ss.android.videoshop.context.VideoContext, int):void");
    }
}
