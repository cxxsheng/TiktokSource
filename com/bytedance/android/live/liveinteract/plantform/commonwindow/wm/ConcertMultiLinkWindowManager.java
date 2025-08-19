package com.bytedance.android.live.liveinteract.plantform.commonwindow.wm;

import X.C0C5M;
import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0CCE;
import X.C0CCV;
import X.C0CFF;
import X.C0CFH;
import X.C0CFM;
import X.C0CHZ;
import X.C0CIM;
import X.C304610Bq4;
import X.C309430Bxq;
import X.C313650CBc;
import X.C313670CBe;
import X.InterfaceC1702406ep;
import X.InterfaceC639450Ovs;
import android.content.Context;
import android.opengl.GLSurfaceView;
import android.os.Handler;
import android.view.SurfaceView;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.liveinteract.plantform.commonwindow.LinkWindowLayoutConfig;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import java.nio.ByteBuffer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class ConcertMultiLinkWindowManager extends CommonMultiLinkWindowManager {
    public final Lazy S;
    public final Lazy T;
    public final Lazy U;
    public final C313650CBc V;

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void q() {
        LJJLJLI();
        SurfaceView surfaceViewLLLLLL = this.g.LLLLLL();
        if (surfaceViewLLLLLL != null) {
            surfaceViewLLLLLL.setVisibility(8);
        }
        ALogger.i("ConcertMultiLinkWindowManager", "[chorus_concert]  onStartRtcSuccess");
    }

    public final void LJL() {
        DataCenter dataCenter;
        SurfaceView surfaceViewLLLLLL = this.g.LLLLLL();
        if (surfaceViewLLLLLL != null) {
            surfaceViewLLLLLL.setVisibility(0);
        }
        if (C309430Bxq.LJJIIZI() && ((Boolean) this.U.getValue()).booleanValue() && (dataCenter = this.f) != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void P() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[chorus_concert]  onStopRtcSuccess，delay: ");
        sb.append(this.S.getValue());
        ALogger.i("ConcertMultiLinkWindowManager", StringBuilderCache.release(sb));
        Handler handlerLIZIZ = GlobalHandler.LIZIZ();
        Runnable runnable = new Runnable() { // from class: X.0CCQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLL();
                this.a.g.q8().clear();
            }
        };
        Long l = (Long) this.S.getValue();
        Intrinsics.checkNotNullExpressionValue(l, "<get-mRemoveSurfaceViewDelayTime>(...)");
        handlerLIZIZ.postDelayed(runnable, l.longValue());
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void end() {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        super.end();
        C0C8C c0c8c = this.j;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJJLJ(this.V);
        }
        ALogger.i("ConcertMultiLinkWindowManager", "[chorus_concert] end");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void LLZZZZ(LiveCore liveCore) {
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        TransmitHandler transmitHandler = C0CFH.LIZ;
        C0CFF.LIZIZ(liveCore);
        ALogger.i("SingleView", "multi_link_service ConcertMultiLinkWindowManager  onRtcAdvanceStartSuccess ConcertMultiLinkWindowManager");
        LJJLJLI();
        if (!((Boolean) this.U.getValue()).booleanValue() && (interfaceC1702406epLLIIZ = C313670CBe.LJ().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && c0c5mLJJIII.LIZJ == 63) {
            SurfaceView surfaceViewLLLLLL = this.g.LLLLLL();
            if (surfaceViewLLLLLL != null) {
                surfaceViewLLLLLL.setVisibility(0);
            }
        } else {
            SurfaceView surfaceViewLLLLLL2 = this.g.LLLLLL();
            if (surfaceViewLLLLLL2 != null) {
                surfaceViewLLLLLL2.setVisibility(8);
            }
        }
        ALogger.i("ConcertMultiLinkWindowManager", "[chorus_concert] onRtcAdvanceStartSuccess");
    }

    @Override // com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.CommonMultiLinkWindowManager, com.bytedance.android.live.liveinteract.plantform.commonwindow.wm.BaseMultiLinkWindowManager, X.C0CAV
    public final void v(Pair livePlayerVideoSize, Pair livePlayerLayoutSize, boolean z) {
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Intrinsics.checkNotNullParameter(livePlayerVideoSize, "livePlayerVideoSize");
        Intrinsics.checkNotNullParameter(livePlayerLayoutSize, "livePlayerLayoutSize");
        super.v(livePlayerVideoSize, livePlayerLayoutSize, z);
        C0C8C c0c8c = this.j;
        if (c0c8c != null && (c0c8g = (C0C8G) c0c8c.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null) {
            c0cbiLJLJLJ.LJIILJJIL(this.V);
        }
        ALogger.i("ConcertMultiLinkWindowManager", "[chorus_concert] start");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.0CBc] */
    public ConcertMultiLinkWindowManager(Context context, ConstraintLayout containerView, LinkWindowLayoutConfig layoutConfig, C0CCV c0ccv, C0CHZ dataMergeCenter, DataCenter dataCenter, C0CFM callBack, LifecycleOwner lifecycleOwner, View interactEmojiLayout, GLSurfaceView renderContainer, InterfaceC639450Ovs interfaceC639450Ovs, C0C8C c0c8c) {
        super(context, containerView, layoutConfig, c0ccv, dataMergeCenter, dataCenter, callBack, lifecycleOwner, interactEmojiLayout, renderContainer, interfaceC639450Ovs, c0c8c);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        Intrinsics.checkNotNullParameter(layoutConfig, "layoutConfig");
        Intrinsics.checkNotNullParameter(dataMergeCenter, "dataMergeCenter");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(interactEmojiLayout, "interactEmojiLayout");
        Intrinsics.checkNotNullParameter(renderContainer, "renderContainer");
        this.S = LazyKt__LazyJVMKt.lazy(AFLambdaS298S0000000_2.get$arr$(35));
        this.T = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(142));
        this.U = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(141));
        this.V = new C0CIM() { // from class: X.0CBc
            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void C7() {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void E7(int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void Ed(int i, int i2) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2) {
                C0PAR.LIZIZ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLJLL(String str) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLI(String str, String str2) {
                C0PAR.LIZ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLJL(String str, int i) {
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo) {
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2) {
                C0PAR.LIZJ(str, str2);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Nb(int i, String deviceId, int i2) {
                Intrinsics.checkNotNullParameter(deviceId, "deviceId");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer) {
                C0PAR.LJ(remoteStreamKey, syncInfoStreamType, byteBuffer);
            }

            @Override // X.C0CIM, X.C0CL2
            public void Yd(int i, int i2, String taskId) {
                Intrinsics.checkNotNullParameter(taskId, "taskId");
            }

            @Override // X.C0CIM, X.C0CL2
            public void eg(NetworkDetectionLinkType type, int i, int i2, double d, int i3, int i4) {
                Intrinsics.checkNotNullParameter(type, "type");
            }

            @Override // X.C0CIM, X.C0CL2
            public /* bridge */ /* synthetic */ void i4() {
                C0C8Z.LJIJI(this);
            }

            @Override // X.C0CIM, X.C0CL2
            /* renamed from: if */
            public /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr) {
                C0PAR.LIZLLL(networkQualityStats, networkQualityStatsArr);
            }

            @Override // X.C0CIM, X.C0CL2
            public void n6(String interactId, int i) {
                Intrinsics.checkNotNullParameter(interactId, "interactId");
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
                if (((Boolean) this.a.T.getValue()).booleanValue()) {
                    this.a.LJL();
                }
                ALogger.i("ConcertMultiLinkWindowManager", "[chorus_concert] onFirstRemoteVideoFrameRender");
            }

            @Override // X.C0CIM, X.C0CL2, X.C0CL8
            public void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2) {
                if (!((Boolean) this.a.T.getValue()).booleanValue() || new SSettingKey<Boolean>() { // from class: X.0CCu
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    this.a.LJL();
                }
                ALogger.i("ConcertMultiLinkWindowManager", "[chorus_concert] onFirstRemoteVideoFrame");
            }
        };
    }
}
