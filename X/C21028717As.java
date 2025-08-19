package X;

import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.link.player.MultiPlayerScene;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17As, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028717As extends FrameLayout implements C17M1 {
    public final int a;
    public final Lazy b;
    public final Lazy c;
    public final C0ZML d;
    public String e;
    public IRenderView f;
    public IRoom g;
    public final InterfaceC654510Pf4 h;
    public boolean i;

    @Override // X.C17M1
    public final void LIZ(C21042117Fw c21042117Fw) {
    }

    @Override // X.C17M1
    public final void LIZIZ() {
    }

    @Override // X.C17M1
    public final void LJ() {
    }

    @Override // X.C17M1
    public final void LJIIIZ() {
    }

    @Override // X.C17M1
    public final void LJIJI() {
    }

    @Override // X.C17M1
    public final Observable<C17C4> LJJIJIL() {
        return null;
    }

    @Override // X.C17M1
    public final void LJJJJJ() {
    }

    @Override // X.C17M1
    public final void LJJJLZIJ(HashMap<String, Boolean> talkStateMap) {
        Intrinsics.checkNotNullParameter(talkStateMap, "talkStateMap");
    }

    @Override // X.C17M1
    public String getFeedViewName() {
        return "RevMultiAnchorFeedView";
    }

    public C17EZ getIMultiFeedView() {
        return null;
    }

    @Override // X.C17M1
    public C04QN getIPkFeedView() {
        return null;
    }

    @Override // X.C17M1
    public List<String> getImCacheTags() {
        return null;
    }

    @Override // X.C17M1
    public final void onViewHolderUnSelected() {
    }

    @Override // X.C17M1
    public InterfaceC654510Pf4 getKtvComponentFeedView() {
        return this.h;
    }

    public final int getShowFrom() {
        return this.a;
    }

    public List<ILinkPlayerInfoBridge> getOnlineList() {
        return new ArrayList();
    }

    private final C17DQ getMultiPlayerMonitor() {
        return (C17DQ) this.c.getValue();
    }

    private final C17B6 getTransfer() {
        return (C17B6) this.b.getValue();
    }

    public final boolean LJII() {
        return ((InterfaceC20897316jI) C658270Pl8.LIZ(InterfaceC20897316jI.class)).SA(this.a);
    }

    private final AbsLivePlayerView getPlayerView() {
        ViewParent parent;
        IRenderView iRenderView = this.f;
        if (iRenderView != null) {
            parent = iRenderView.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof AbsLivePlayerView)) {
            return null;
        }
        return (AbsLivePlayerView) parent;
    }

    @Override // X.C17M1
    public final void reset() {
        Object parent;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        View view;
        FrameLayout.LayoutParams layoutParams4;
        Pair<Integer, Integer> pair;
        ILivePlayerClient client;
        View view2;
        Object parent2 = null;
        C21223317um.LIZJ(4, "MultiAnchorFeedView", "reset", null);
        if (!this.i) {
            return;
        }
        C17B6 transfer = getTransfer();
        Disposable disposable = transfer.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        transfer.LJFF = null;
        AbsLivePlayerView playerView = getPlayerView();
        if (playerView != null) {
            MultiFeedUtils.LIZIZ(playerView);
        }
        AbsLivePlayerView playerView2 = getPlayerView();
        if (playerView2 != null) {
            parent = playerView2.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof ViewGroup) && (view2 = (View) parent) != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if (layoutParams instanceof FrameLayout.LayoutParams) {
            layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        } else {
            layoutParams2 = null;
        }
        if (LJII()) {
            if (layoutParams2 != null) {
                layoutParams2.gravity = 17;
            }
            if (PadConfigUtils.LIZ() && OrientationUtils.LJIIL()) {
                if (playerView2 == null || (client = playerView2.getClient()) == null || (pair = client.getVideoSize()) == null) {
                    pair = new Pair<>(0, 0);
                }
                int iIntValue = pair.getFirst().intValue();
                int iIntValue2 = pair.getSecond().intValue();
                if (iIntValue2 != 0 && layoutParams2 != null) {
                    layoutParams2.width = (int) ((C1621630sBy.LJIL() * iIntValue) / iIntValue2);
                }
            }
            if (playerView2 != null) {
                layoutParams3 = playerView2.getLayoutParams();
            } else {
                layoutParams3 = null;
            }
            if ((layoutParams3 instanceof FrameLayout.LayoutParams) && (layoutParams4 = (FrameLayout.LayoutParams) layoutParams3) != null) {
                layoutParams4.gravity = 17;
            }
            if (layoutParams2 != null) {
                if (playerView2 != null) {
                    parent2 = playerView2.getParent();
                }
                if ((parent2 instanceof ViewGroup) && (view = (View) parent2) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                }
            }
        }
        IRenderView iRenderView = this.f;
        if (iRenderView != null) {
            iRenderView.setScaleType(2);
        }
        IRenderView iRenderView2 = this.f;
        if (iRenderView2 != null) {
            FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-1, -1);
            layoutParams5.gravity = 17;
            iRenderView2.setLayoutParams(layoutParams5);
        }
        getMultiPlayerMonitor().LIZIZ();
        this.i = false;
        InterfaceC654510Pf4 interfaceC654510Pf4 = this.h;
        if (interfaceC654510Pf4 != null) {
            interfaceC654510Pf4.reset();
        }
    }

    @Override // X.C17M1
    public final void LIZLLL(C17M3 caller) {
        Intrinsics.checkNotNullParameter(caller, "caller");
    }

    @Override // X.C17M1
    public final void LJFF(C17M4 hub) {
        Intrinsics.checkNotNullParameter(hub, "hub");
    }

    @Override // X.C17M1
    public final void LJJJJI(List<? extends InterfaceC1638720sdX> msgList) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
    }

    @Override // X.C17M1
    public final void LJJJJL(Map<String, ? extends InterfaceC21057717Lw> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // X.C17M1
    public void setJsBridgeMap(Map<String, ? extends BaseStatefulMethod.Provider> map) {
        Intrinsics.checkNotNullParameter(map, "map");
    }

    @Override // X.C17M1
    public final void LIZJ(Room room) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.g = room;
        InterfaceC654510Pf4 interfaceC654510Pf4 = this.h;
        if (interfaceC654510Pf4 != null) {
            interfaceC654510Pf4.updateRoom(room);
        }
    }

    @Override // X.C17M1
    public void setLivePlayerView(Object obj) {
        IRenderView iRenderView;
        if (obj instanceof IRenderView) {
            iRenderView = (IRenderView) obj;
        } else {
            iRenderView = null;
        }
        this.f = iRenderView;
        String str = this.e;
        if (str != null) {
            LJIILJJIL(str);
        }
    }

    @Override // X.C17M1
    public final void LJJIJLIJ(String str) {
        AbsLivePlayerView playerView;
        this.d.getClass();
        if (!C0ZML.LIZ(str) || !LJII() || str == null || (playerView = getPlayerView()) == null) {
            return;
        }
        getMultiPlayerMonitor().LIZJ(new C17CO(MultiPlayerScene.PREVIEW_FEED_FULL_SCREEN, playerView, str));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.mul1.f.MultiAnchorFeedView", "com_bytedance_android_live_revlink_impl_multianchor_feed_MultiAnchorFeedView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01f8 A[PHI: r10 r11
      0x01f8: PHI (r10v3 int) = (r10v2 int), (r10v6 int) binds: [B:61:0x00fd, B:72:0x0128] A[DONT_GENERATE, DONT_INLINE]
      0x01f8: PHI (r11v4 int) = (r11v3 int), (r11v9 int) binds: [B:61:0x00fd, B:72:0x0128] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00c3  */
    @Override // X.C17M1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 535
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028717As.LJIILJJIL(java.lang.String):void");
    }

    public static ViewGroup.LayoutParams LJI(View view, AbsLivePlayerView absLivePlayerView) {
        ViewParent parent = absLivePlayerView;
        if (absLivePlayerView == null) {
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
        }
        if (parent instanceof FrameLayout) {
            return new FrameLayout.LayoutParams(-1, -1);
        }
        if (!(parent instanceof RelativeLayout)) {
            return null;
        }
        return new RelativeLayout.LayoutParams(-1, -1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21028717As(Context context, int i) {
        C668960Q5r c668960Q5rLIZ;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = i;
        this.b = LazyKt__LazyJVMKt.lazy(new AObjectS521S0100000_43(this, 229));
        this.c = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(358));
        this.d = new C0ZML();
        C670200QAl ktvComponentFeedViewService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getKtvComponentFeedViewService();
        if (ktvComponentFeedViewService != null) {
            c668960Q5rLIZ = ktvComponentFeedViewService.LIZ();
        } else {
            c668960Q5rLIZ = null;
        }
        this.h = c668960Q5rLIZ;
        if (c668960Q5rLIZ != null) {
            c668960Q5rLIZ.LJJLJ(this, new FrameLayout.LayoutParams(-1, -2));
        }
    }
}
