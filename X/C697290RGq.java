package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RGq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C697290RGq {
    public Function1<? super Boolean, Boolean> LIZ;
    public Function0<Boolean> LIZIZ;
    public InterfaceC697320RGt LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public int LJI;

    public C697290RGq() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C697290RGq)) {
            return false;
        }
        C697290RGq c697290RGq = (C697290RGq) obj;
        return Intrinsics.areEqual(this.LIZ, c697290RGq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c697290RGq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c697290RGq.LIZJ) && this.LIZLLL == c697290RGq.LIZLLL && this.LJ == c697290RGq.LJ && this.LJFF == c697290RGq.LJFF && this.LJI == c697290RGq.LJI;
    }

    public final int hashCode() {
        Function1<? super Boolean, Boolean> function1 = this.LIZ;
        int iHashCode = (function1 == null ? 0 : function1.hashCode()) * 31;
        Function0<Boolean> function0 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (function0 == null ? 0 : function0.hashCode())) * 31;
        InterfaceC697320RGt interfaceC697320RGt = this.LIZJ;
        return ((((((((iHashCode2 + (interfaceC697320RGt != null ? interfaceC697320RGt.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config(onShowHideInterceptor=");
        sb.append(this.LIZ);
        sb.append(", onBackKeyInterceptor=");
        sb.append(this.LIZIZ);
        sb.append(", stickerPanelSceneFactory=");
        sb.append(this.LIZJ);
        sb.append(", ensureSetupOnRecordFirstFrameDone=");
        sb.append(this.LIZLLL);
        sb.append(", enablePreloadStickerPanel=");
        sb.append(this.LJ);
        sb.append(", shootReuseNotDelayPanel=");
        sb.append(this.LJFF);
        sb.append(", preloadStickerPanelSceneConfig=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C697290RGq(Object obj) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = false;
        this.LJ = true;
        this.LJFF = false;
        this.LJI = 0;
    }
}
