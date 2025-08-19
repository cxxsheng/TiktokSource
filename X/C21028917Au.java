package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.view.View;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.17Au, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21028917Au implements C0ZKW {
    public final DataCenter LIZ;
    public final C17B6 LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public C0ZP8 LJ;
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(283));
    public View LJI;
    public String LJII;
    public String LJIIIIZZ;
    public boolean LJIIIZ;
    public String LJIIJ;
    public String LJIIJJI;
    public final CompositeDisposable LJIIL;
    public RevenueDataScope LJIILIIL;

    @Override // X.C0ZKW
    public final boolean LIZIZ() {
        return this.LIZJ;
    }

    @Override // X.C0ZKW
    public final void LIZJ() {
        this.LJIIL.clear();
    }

    @Override // X.C0ZKW
    public final C776810USm LJI() {
        C17B7 c17b7 = this.LIZIZ.LJ;
        if (c17b7 == null) {
            return null;
        }
        return new C776810USm(c17b7.LIZ, c17b7.LIZIZ, c17b7.LIZJ, c17b7.LIZLLL);
    }

    @Override // X.C0ZKW
    public final void LJ() {
        RevenueDataScope revenueDataScope;
        NextLiveData<C17C9> nextLiveDataSQ;
        Observable observableLIZ;
        Disposable disposableSubscribe;
        if (this.LIZ != null && (revenueDataScope = this.LJIILIIL) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC20896516jA interfaceC20896516jA = (InterfaceC20896516jA) ScopeManager.LJFF(revenueDataScope, InterfaceC20896516jA.class);
            if (interfaceC20896516jA != null && (nextLiveDataSQ = interfaceC20896516jA.sQ()) != null && (observableLIZ = C1614380s0H.LIZ(nextLiveDataSQ)) != null && (disposableSubscribe = observableLIZ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 316), 583))) != null) {
                this.LJIIL.add(disposableSubscribe);
            }
        }
    }

    @Override // X.C0ZKW
    public final void LIZ(AbsLivePlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        if (!(playerView instanceof AbsLivePlayerView)) {
            return;
        }
        MultiFeedUtils.LIZIZ(playerView);
        this.LJ = null;
        this.LIZLLL = null;
        C21223317um.LIZJ(4, "ttlive_anchor_link_player", "MultiPlayerProxy detach", null);
    }

    @Override // X.C0ZKW
    public final void LJJIII(LivePlayScope livePlayScope) {
        RevenueDataScope revenueDataScopeD4;
        if (livePlayScope != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1650830sx4 interfaceC1650830sx4 = (InterfaceC1650830sx4) ScopeManager.LJFF(livePlayScope, InterfaceC1650830sx4.class);
            if (interfaceC1650830sx4 != null && (revenueDataScopeD4 = interfaceC1650830sx4.d4()) != null) {
                this.LJIILIIL = revenueDataScopeD4;
            }
        }
    }

    @Override // X.C0ZKW
    public final void LIZLLL(AbsLivePlayerView playerView) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        if (!(playerView instanceof AbsLivePlayerView) || !this.LIZJ) {
            return;
        }
        C17B6 c17b6 = this.LIZIZ;
        Disposable disposable = c17b6.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        c17b6.LJFF = null;
        LJIIIIZZ(playerView, false, false);
        C210139175a.LIZ().LIZIZ("");
        this.LIZJ = false;
        this.LJI = null;
        this.LJ = null;
        this.LIZLLL = null;
        C21223317um.LIZJ(4, "ttlive_anchor_link_player", "MultiPlayerProxy reset", null);
    }

    @Override // X.C0ZKW
    public final void LJII(C0ZP8 param) {
        String str;
        boolean z;
        int iLIZ;
        boolean z2;
        boolean z3;
        JSONArray jSONArrayLIZIZ;
        JSONArray jSONArrayLIZJ;
        boolean z4;
        Intrinsics.checkNotNullParameter(param, "param");
        Context context = param.LJIIJJI;
        boolean z5 = param.LIZ;
        View view = param.LIZIZ;
        LiveMode liveMode = param.LIZJ;
        String str2 = param.LIZLLL;
        boolean z6 = param.LJFF;
        int i = param.LJI;
        C902250ZKy c902250ZKy = param.LJ;
        if (c902250ZKy != null) {
            str = c902250ZKy.LIZ;
            z = true;
        } else {
            str = null;
            z = false;
        }
        boolean z7 = param.LJII;
        int i2 = param.LJIIIIZZ;
        if (z) {
            C0ZP8 c0zp8 = this.LJ;
            if (c0zp8 != null && c0zp8.LJI == i && c0zp8.LJFF == z6 && c0zp8.LIZ == z5 && Intrinsics.areEqual(c0zp8.LIZIZ, view) && c0zp8.LJIIIZ == param.LJIIIZ) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (z4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("need adjust stream, old=");
                sb.append(this.LJ);
                sb.append(" new=");
                sb.append(param);
                C21223317um.LIZJ(4, "ttlive_anchor_link_player", StringBuilderCache.release(sb), null);
                this.LJ = param;
                this.LIZLLL = str;
            } else if (str != null && str.length() != 0) {
                String strReplace = new Regex("\"talk\":[012]").replace(str, "");
                if (Intrinsics.areEqual(strReplace, this.LIZLLL) && strReplace.length() > 0) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("trimmed app_data sei diff old: ");
                sb2.append(this.LIZLLL);
                sb2.append(" param=");
                sb2.append(this.LJ);
                C21223317um.LIZJ(4, "ttlive_anchor_link_player", StringBuilderCache.release(sb2), null);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("trimmed app_data sei diff new: ");
                sb3.append(str);
                sb3.append(" param=");
                sb3.append(param);
                C21223317um.LIZJ(4, "ttlive_anchor_link_player", StringBuilderCache.release(sb3), null);
                this.LJ = param;
                this.LIZLLL = strReplace;
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("no app_data adjust stream, param=");
                sb4.append(param);
                C21223317um.LIZJ(4, "ttlive_anchor_link_player", StringBuilderCache.release(sb4), null);
            }
        }
        int iLJJI = C1621630sBy.LJJI();
        if (z && z5) {
            iLIZ = ((Number) this.LJFF.getValue()).intValue();
        } else {
            iLIZ = C17CM.LIZ(context, z5, true);
        }
        if (iLIZ > iLJJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z5 == z2) {
            iLJJI = iLIZ;
            iLIZ = iLJJI;
        }
        JSONObject jSONObject = null;
        C17BE c17be = new C17BE(iLIZ, iLJJI, true, view, z5, liveMode, str2, param.LJ, new C17CN(C17CM.LIZJ(z5, C17CM.LIZIZ(context), true), C1621630sBy.LJJII()), new C21031617Bv(new C903360ZPf(z6, Integer.valueOf(i)), new C21031317Bs(z7, i2)), param.LJIIIZ);
        String str3 = c17be.LJI;
        if (str3 != null) {
            View view2 = c17be.LIZLLL;
            if (view2 instanceof AbsLivePlayerView) {
                C902250ZKy c902250ZKy2 = c17be.LJIIIIZZ;
                if (c902250ZKy2 != null) {
                    z3 = true;
                    jSONObject = c902250ZKy2.LIZIZ;
                } else {
                    z3 = false;
                }
                if ((z3 && jSONObject != null && (jSONArrayLIZJ = C0ZPS.LIZJ(jSONObject)) != null && jSONArrayLIZJ.length() < 2) || (jSONArrayLIZIZ = C0ZPS.LIZIZ(str3)) == null || jSONArrayLIZIZ.length() < 2) {
                    return;
                }
                this.LIZIZ.LIZ(c17be);
                C17B7 c17b7 = this.LIZIZ.LJ;
                LJIIIIZZ(view2, true, false);
                C210139175a.LIZ().LIZJ("");
                this.LIZJ = true;
                this.LJI = view2;
            }
        }
    }

    @Override // X.C0ZKW
    public final boolean LJFF(boolean z, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        return this.LIZIZ.LIZIZ(liveMode, z);
    }

    public C21028917Au(DataCenter dataCenter, Boolean bool) {
        this.LIZ = dataCenter;
        this.LIZIZ = new C17B6(false, bool);
        C21000716zy c21000716zy = C21000716zy.LIZ;
        this.LJII = c21000716zy.LJIIIZ();
        this.LJIIIIZZ = c21000716zy.LJIIIIZZ();
        this.LJIIJ = c21000716zy.LJIIIZ();
        this.LJIIJJI = c21000716zy.LJIIIIZZ();
        this.LJIIL = new CompositeDisposable();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0046 A[PHI: r3 r9
      0x0046: PHI (r3v6 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig) = 
      (r3v1 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
      (r3v7 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
     binds: [B:20:0x0044, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE]
      0x0046: PHI (r9v7 'topBgUrl' java.lang.String) = (r9v2 'topBgUrl' java.lang.String), (r9v9 'topBgUrl' java.lang.String) binds: [B:20:0x0044, B:18:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005a A[PHI: r3 r9
      0x005a: PHI (r3v2 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig) = 
      (r3v1 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
      (r3v6 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
      (r3v6 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
      (r3v6 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
     binds: [B:20:0x0044, B:22:0x004a, B:24:0x0050, B:26:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x005a: PHI (r9v3 'topBgUrl' java.lang.String) = 
      (r9v2 'topBgUrl' java.lang.String)
      (r9v7 'topBgUrl' java.lang.String)
      (r9v7 'topBgUrl' java.lang.String)
      (r9v7 'topBgUrl' java.lang.String)
     binds: [B:20:0x0044, B:22:0x004a, B:24:0x0050, B:26:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x005e A[PHI: r3 r9 r10
      0x005e: PHI (r3v5 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig) = 
      (r3v2 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
      (r3v6 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
     binds: [B:28:0x005c, B:26:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r9v6 'topBgUrl' java.lang.String) = (r9v3 'topBgUrl' java.lang.String), (r9v7 'topBgUrl' java.lang.String) binds: [B:28:0x005c, B:26:0x0058] A[DONT_GENERATE, DONT_INLINE]
      0x005e: PHI (r10v5 'bottomBgUrl' java.lang.String) = (r10v2 'bottomBgUrl' java.lang.String), (r10v7 'bottomBgUrl' java.lang.String) binds: [B:28:0x005c, B:26:0x0058] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00ab A[PHI: r3 r9 r10
      0x00ab: PHI (r3v3 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig) = 
      (r3v2 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
      (r3v5 com.bytedance.android.livesdk.link.model.ILinkmicUIConfig)
     binds: [B:28:0x005c, B:30:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r9v4 'topBgUrl' java.lang.String) = (r9v3 'topBgUrl' java.lang.String), (r9v6 'topBgUrl' java.lang.String) binds: [B:28:0x005c, B:30:0x0062] A[DONT_GENERATE, DONT_INLINE]
      0x00ab: PHI (r10v3 'bottomBgUrl' java.lang.String) = (r10v2 'bottomBgUrl' java.lang.String), (r10v5 'bottomBgUrl' java.lang.String) binds: [B:28:0x005c, B:30:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(android.view.View r14, boolean r15, boolean r16) {
        /*
            r13 = this;
            r5 = r14
            r11 = r16
            boolean r0 = r5 instanceof com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
            if (r0 != 0) goto L8
            return
        L8:
            X.17B6 r0 = r13.LIZIZ
            X.17B7 r1 = r0.LJ
            java.lang.String r9 = r13.LJII
            java.lang.String r10 = r13.LJIIIIZZ
            boolean r12 = r13.LJIIIZ
            X.16zz r0 = X.C21000816zz.LIZ
            boolean r0 = r0.LJ()
            r2 = 1
            r4 = 0
            if (r0 == 0) goto L82
            X.16fF r0 = X.C20901916k2.LJJII()
            if (r0 == 0) goto Lae
            X.16qO r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto Lae
            com.bytedance.android.livesdk.link.model.ILinkmicUIConfig r3 = r0.LJIILIIL()
            if (r3 == 0) goto L42
            com.bytedance.android.live.api.IImageModel r0 = r3.getRoomBgTopImage()
            if (r0 == 0) goto L42
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto L42
            java.lang.Object r9 = r0.get(r4)
            java.lang.String r9 = (java.lang.String) r9
            if (r9 != 0) goto L46
        L42:
            java.lang.String r9 = r13.LJII
            if (r3 == 0) goto L5a
        L46:
            com.bytedance.android.live.api.IImageModel r0 = r3.getRoomBgBottomImage()
            if (r0 == 0) goto L5a
            java.util.List r0 = r0.getUrls()
            if (r0 == 0) goto L5a
            java.lang.Object r10 = r0.get(r4)
            java.lang.String r10 = (java.lang.String) r10
            if (r10 != 0) goto L5e
        L5a:
            java.lang.String r10 = r13.LJIIIIZZ
            if (r3 == 0) goto Lab
        L5e:
            com.bytedance.android.live.api.IImageModel r0 = r3.getRoomBgTopImage()
            if (r0 == 0) goto Lab
            boolean r12 = r0.isAnimated()
        L68:
            java.lang.String r0 = r13.LJIIJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r9)
            if (r0 == 0) goto La9
            java.lang.String r0 = r13.LJIIJJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r10)
            if (r0 == 0) goto La9
            r0 = 1
        L79:
            if (r3 == 0) goto L7e
            if (r0 != 0) goto La7
            r11 = 1
        L7e:
            r13.LJIIJ = r9
            r13.LJIIJJI = r10
        L82:
            if (r15 == 0) goto Lb0
            if (r1 == 0) goto Lb0
            boolean r0 = r1.LJ
            if (r0 == r2) goto Lb0
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            java.lang.String r0 = "playerView"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "topBgUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "bottomBgUrl"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            int r6 = r1.LIZJ
            int r0 = r1.LIZIZ
            int r7 = r6 + r0
            com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils$ViewIndex r8 = com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils.ViewIndex.INDEX_FRONT
            com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils.LIZJ(r5, r6, r7, r8, r9, r10, r11, r12)
            return
        La7:
            r11 = 0
            goto L7e
        La9:
            r0 = 0
            goto L79
        Lab:
            boolean r12 = r13.LJIIIZ
            goto L68
        Lae:
            r3 = 0
            goto L42
        Lb0:
            android.widget.FrameLayout r5 = (android.widget.FrameLayout) r5
            com.bytedance.android.live.revlink.impl.multianchor.utils.MultiFeedUtils.LIZIZ(r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21028917Au.LJIIIIZZ(android.view.View, boolean, boolean):void");
    }
}
