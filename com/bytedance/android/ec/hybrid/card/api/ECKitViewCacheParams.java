package com.bytedance.android.ec.hybrid.card.api;

import X.C593900NAz;
import com.bytedance.android.ec.hybrid.card.bridge.ECBridgeMethodFinder;
import com.bytedance.android.ec.hybrid.card.impl.HybridKitLifeCycleImpl;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.lynx.hybrid.base.IKitView;
import com.bytedance.lynx.hybrid.param.HybridContext;
import com.bytedance.lynx.service.model.ILynxKitInitParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECKitViewCacheParams {
    public final IKitView LIZ;
    public final HybridKitLifeCycleImpl LIZIZ;
    public final HybridContext LIZJ;
    public final ILynxKitInitParam LIZLLL;
    public final C593900NAz LJ;
    public final ECLynxCardPerfSession LJFF;
    public final ECBridgeMethodFinder LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;
    public final String LJIIJ;
    public final String LJIIJJI;
    public final int LJIIL;
    public final String LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECKitViewCacheParams)) {
            return false;
        }
        ECKitViewCacheParams eCKitViewCacheParams = (ECKitViewCacheParams) obj;
        return Intrinsics.areEqual(this.LIZ, eCKitViewCacheParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCKitViewCacheParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCKitViewCacheParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, eCKitViewCacheParams.LIZLLL) && Intrinsics.areEqual(this.LJ, eCKitViewCacheParams.LJ) && Intrinsics.areEqual(this.LJFF, eCKitViewCacheParams.LJFF) && Intrinsics.areEqual(this.LJI, eCKitViewCacheParams.LJI) && this.LJII == eCKitViewCacheParams.LJII && this.LJIIIIZZ == eCKitViewCacheParams.LJIIIIZZ && this.LJIIIZ == eCKitViewCacheParams.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, eCKitViewCacheParams.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, eCKitViewCacheParams.LJIIJJI) && this.LJIIL == eCKitViewCacheParams.LJIIL && Intrinsics.areEqual(this.LJIILIIL, eCKitViewCacheParams.LJIILIIL);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        ECLynxCardPerfSession eCLynxCardPerfSession = this.LJFF;
        int iHashCode2 = (((((((((((((((iHashCode + (eCLynxCardPerfSession == null ? 0 : eCLynxCardPerfSession.hashCode())) * 31) + this.LJI.hashCode()) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ.hashCode()) * 31) + this.LJIIJJI.hashCode()) * 31) + this.LJIIL) * 31;
        String str = this.LJIILIIL;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        return "ECKitViewCacheParams(kitView=" + this.LIZ + ", hybridKitLifeCycle=" + this.LIZIZ + ", hybridContext=" + this.LIZJ + ", kitInitParam=" + this.LIZLLL + ", session=" + this.LJ + ", perfSession=" + this.LJFF + ", jsbFinder=" + this.LJI + ", enableJSRuntime=" + this.LJII + ", enableStrictMode=" + this.LJIIIIZZ + ", lynxThreadStrategy=" + this.LJIIIZ + ", alreadySetData=" + this.LJIIJ + ", loadSchema=" + this.LJIIJJI + ", itemType=" + this.LJIIL + ", sceneId=" + this.LJIILIIL + ')';
    }

    public final String getLoadSchema() {
        return this.LJIIJJI;
    }

    public ECKitViewCacheParams(IKitView kitView, HybridKitLifeCycleImpl hybridKitLifeCycle, HybridContext hybridContext, ILynxKitInitParam kitInitParam, C593900NAz session, ECLynxCardPerfSession eCLynxCardPerfSession, ECBridgeMethodFinder jsbFinder, boolean z, boolean z2, int i, String alreadySetData, String loadSchema, int i2, String str) {
        Intrinsics.checkNotNullParameter(kitView, "kitView");
        Intrinsics.checkNotNullParameter(hybridKitLifeCycle, "hybridKitLifeCycle");
        Intrinsics.checkNotNullParameter(hybridContext, "hybridContext");
        Intrinsics.checkNotNullParameter(kitInitParam, "kitInitParam");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(jsbFinder, "jsbFinder");
        Intrinsics.checkNotNullParameter(alreadySetData, "alreadySetData");
        Intrinsics.checkNotNullParameter(loadSchema, "loadSchema");
        this.LIZ = kitView;
        this.LIZIZ = hybridKitLifeCycle;
        this.LIZJ = hybridContext;
        this.LIZLLL = kitInitParam;
        this.LJ = session;
        this.LJFF = eCLynxCardPerfSession;
        this.LJI = jsbFinder;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = i;
        this.LJIIJ = alreadySetData;
        this.LJIIJJI = loadSchema;
        this.LJIIL = i2;
        this.LJIILIIL = str;
    }
}
