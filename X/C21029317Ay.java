package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.link.player.DeviceType;
import com.bytedance.android.live.revenue.common.player.vendor.link.RevSeiFrame;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revlink.impl.multianchor.player.layoutmanager.StreamLayoutManager;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Ay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21029317Ay implements C0ZKU {
    public RevenueDataScope LIZ;
    public final StreamLayoutManager LIZIZ = new StreamLayoutManager(new AObjectS332S0100000_43(this, 378));
    public boolean LIZJ;
    public String LIZLLL;
    public C0ZP8 LJ;
    public AbsLivePlayerView LJFF;
    public C903170ZOm LJI;
    public C903170ZOm LJII;
    public IRoom LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public final Lazy LJIILJJIL;

    @Override // X.C0ZKU
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.C0ZKU
    public final void LIZJ() {
        this.LJIIIZ.clear();
    }

    public final InterfaceC20896516jA LJIIIZ() {
        RevenueDataScope revenueDataScope = this.LIZ;
        if (revenueDataScope != null) {
            ScopeManager.LIZ.getClass();
            return (InterfaceC20896516jA) ScopeManager.LJFF(revenueDataScope, InterfaceC20896516jA.class);
        }
        return null;
    }

    public C21029317Ay() {
        TuplesKt.to(0, 0);
        this.LJIIIZ = new CompositeDisposable();
        C21000716zy c21000716zy = C21000716zy.LIZ;
        this.LJIIJ = c21000716zy.LJIIIZ();
        this.LJIIJJI = c21000716zy.LJIIIIZZ();
        this.LJIILJJIL = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(326));
    }

    @Override // X.C0ZKU
    public final void LJ() {
        InterfaceC20896516jA interfaceC20896516jALJIIIZ = LJIIIZ();
        if (interfaceC20896516jALJIIIZ == null) {
            return;
        }
        RxUtilKt.LIZIZ(C1614380s0H.LIZ(interfaceC20896516jALJIIIZ.eh1()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 377), 693)), this.LJIIIZ);
    }

    @Override // X.C0ZKU
    public final Pair<Integer, Integer> LJII() {
        C0ZN8 c0zn8LJFF;
        String str = this.LIZLLL;
        if (str == null) {
            return null;
        }
        Lazy<RevSeiFrame> lazy = RevSeiFrame.LJJIIJ;
        RevSeiFrame revSeiFrameLIZ = C284150AyA.LIZ(str, false, 6);
        if (!((Boolean) revSeiFrameLIZ.LJIILJJIL.getValue()).booleanValue() || (c0zn8LJFF = revSeiFrameLIZ.LJFF()) == null) {
            return null;
        }
        return TuplesKt.to(Integer.valueOf(c0zn8LJFF.LJFF()), Integer.valueOf(c0zn8LJFF.LJ()));
    }

    @Override // X.C0ZKU
    public final void LIZ(AbsLivePlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        if (!(playerView instanceof AbsLivePlayerView)) {
            return;
        }
        MultiFeedUtils.LIZIZ(playerView);
        this.LIZIZ.Oi();
    }

    @Override // X.C0ZKU
    public final void LJJIII(LivePlayScope livePlayScope) {
        RevenueDataScope revenueDataScopeD4;
        if (livePlayScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1650830sx4 interfaceC1650830sx4 = (InterfaceC1650830sx4) ScopeManager.LJFF(livePlayScope, InterfaceC1650830sx4.class);
            if (interfaceC1650830sx4 != null && (revenueDataScopeD4 = interfaceC1650830sx4.d4()) != null) {
                this.LIZ = revenueDataScopeD4;
            }
        }
        this.LIZIZ.LJJIII(livePlayScope);
    }

    @Override // X.C0ZKU
    public final void LIZLLL(AbsLivePlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        this.LIZIZ.Oi();
        this.LJII = null;
        this.LJI = null;
        LJIIJ(playerView, false, false, null);
        this.LJFF = null;
        this.LIZJ = false;
        this.LIZLLL = null;
        this.LJ = null;
        TuplesKt.to(0, 0);
    }

    public final void LJIIJJI(AbsLivePlayerView absLivePlayerView, C903170ZOm c903170ZOm) {
        FrameLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = absLivePlayerView.getRenderView().getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            C21000716zy c21000716zy = C21000716zy.LIZ;
            c21000716zy.getClass();
            if (((Boolean) C21000716zy.LJIILLIIL.getValue(c21000716zy, C21000716zy.LIZIZ[14])).booleanValue() && Intrinsics.areEqual(c903170ZOm, this.LJI)) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do updateLayout ");
            sb.append(c903170ZOm);
            C21223317um.LIZJ(4, "PkPlayerProxy", StringBuilderCache.release(sb), null);
            absLivePlayerView.getRenderView().setScaleType(4);
            absLivePlayerView.getRenderView().setStrictMeasureData(new C0ZR4(c903170ZOm.LIZ, c903170ZOm.LIZIZ));
            layoutParams.width = c903170ZOm.LIZ;
            layoutParams.height = c903170ZOm.LIZIZ;
            layoutParams.gravity = 51;
            layoutParams.topMargin = c903170ZOm.LIZLLL;
            layoutParams.leftMargin = c903170ZOm.LIZJ;
            absLivePlayerView.getRenderView().setLayoutParams(layoutParams);
            this.LJI = c903170ZOm;
        }
    }

    @Override // X.C0ZKU
    public final void LJFF(C0ZP8 param, IRoom iRoom, Pair<Integer, Integer> videoSize) {
        AbsLivePlayerView absLivePlayerView;
        C903170ZOm c903170ZOmLIZIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        C0ZP0 c0zp0LJIIIIZZ = LJIIIIZZ(param.LJIIJJI, param.LIZ, param.LIZJ, iRoom, videoSize);
        View view = param.LIZIZ;
        if (!(view instanceof AbsLivePlayerView) || (absLivePlayerView = (AbsLivePlayerView) view) == null || (c903170ZOmLIZIZ = this.LIZIZ.LIZIZ(param.LIZLLL, c0zp0LJIIIIZZ)) == null) {
            return;
        }
        LJIIJJI(absLivePlayerView, c903170ZOmLIZIZ);
        this.LIZJ = true;
        this.LIZLLL = param.LIZLLL;
        this.LJ = param;
        this.LJIIIIZZ = iRoom;
        this.LJFF = absLivePlayerView;
    }

    public final void LJIIJ(View view, boolean z, boolean z2, C903170ZOm c903170ZOm) {
        NextLiveData<C21031117Bq> nextLiveDataYe0;
        C21031117Bq value;
        if (!(view instanceof AbsLivePlayerView)) {
            return;
        }
        if (z && ((Boolean) this.LJIILJJIL.getValue()).booleanValue()) {
            InterfaceC20896516jA interfaceC20896516jALJIIIZ = LJIIIZ();
            if (c903170ZOm == null || Intrinsics.areEqual(this.LJII, c903170ZOm)) {
                return;
            }
            if (PadConfigUtils.LIZJ() && interfaceC20896516jALJIIIZ != null && (nextLiveDataYe0 = interfaceC20896516jALJIIIZ.Ye0()) != null && (value = nextLiveDataYe0.getValue()) != null && !value.LIZLLL) {
                int i = c903170ZOm.LIZJ;
                MultiFeedUtils.LJFF((FrameLayout) view, i, c903170ZOm.LIZ + i, MultiFeedUtils.ViewIndex.INDEX_FRONT);
            } else {
                int i2 = c903170ZOm.LIZLLL;
                MultiFeedUtils.LIZLLL((FrameLayout) view, i2, i2 + c903170ZOm.LIZIZ, MultiFeedUtils.ViewIndex.INDEX_FRONT, this.LJIIJ, this.LJIIJJI, z2, this.LJIILIIL, this.LJIIL);
            }
            this.LJII = c903170ZOm;
            return;
        }
        MultiFeedUtils.LIZIZ((FrameLayout) view);
    }

    public static C0ZP0 LJIIIIZZ(Context context, boolean z, LiveMode liveMode, IRoom iRoom, Pair pair) {
        boolean z2;
        int i;
        DeviceType deviceTypeLIZ = C17CL.LIZ();
        int iLJJI = C1621630sBy.LJJI();
        int iLIZ = C17CM.LIZ(context, z, true);
        boolean z3 = false;
        if (iLIZ > iLJJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z != z2) {
            i = iLIZ;
        } else {
            i = iLJJI;
            iLJJI = iLIZ;
        }
        boolean zLIZ = C17DP.LIZ(deviceTypeLIZ);
        Intrinsics.checkNotNullParameter(deviceTypeLIZ, "<this>");
        if (deviceTypeLIZ == DeviceType.FOLD_FULL) {
            z3 = true;
        }
        return new C0ZP0(null, null, zLIZ, z3, z, iRoom, false, i, iLJJI, ((Number) pair.getFirst()).intValue(), ((Number) pair.getSecond()).intValue(), liveMode, context, null, 24576);
    }

    @Override // X.C0ZKU
    public final boolean LJI(Context context, String sei, LiveMode liveMode, boolean z, IRoom iRoom, Pair<Integer, Integer> videoSize) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sei, "sei");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(videoSize, "videoSize");
        return this.LIZIZ.LIZ(sei, LJIIIIZZ(context, z, liveMode, iRoom, videoSize));
    }
}
