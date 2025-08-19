package X;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import com.facebook.imagepipeline.image.ImageInfo;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mS0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1400930mS0 {
    public final String LIZ;
    public final Map<String, Uri> LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final InterfaceC1400890mRw LJI;
    public final View.OnTouchListener LJII;
    public final Function2<Drawable, ImageInfo, Unit> LJIIIIZZ;
    public final Function1<Throwable, Unit> LJIIIZ;
    public final Function0<Unit> LJIIJ;
    public final Function0<Boolean> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1400930mS0)) {
            return false;
        }
        C1400930mS0 c1400930mS0 = (C1400930mS0) obj;
        return Intrinsics.areEqual(this.LIZ, c1400930mS0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1400930mS0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1400930mS0.LIZJ) && this.LIZLLL == c1400930mS0.LIZLLL && this.LJ == c1400930mS0.LJ && Intrinsics.areEqual(this.LJFF, c1400930mS0.LJFF) && Intrinsics.areEqual(this.LJI, c1400930mS0.LJI) && Intrinsics.areEqual(this.LJII, c1400930mS0.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1400930mS0.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1400930mS0.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1400930mS0.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1400930mS0.LJIIJJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, Uri> map = this.LIZIZ;
        int iHashCode2 = (((((((iHashCode + (map == null ? 0 : map.hashCode())) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        InterfaceC1400890mRw interfaceC1400890mRw = this.LJI;
        int iHashCode4 = (iHashCode3 + (interfaceC1400890mRw == null ? 0 : interfaceC1400890mRw.hashCode())) * 31;
        View.OnTouchListener onTouchListener = this.LJII;
        int iHashCode5 = (iHashCode4 + (onTouchListener == null ? 0 : onTouchListener.hashCode())) * 31;
        Function2<Drawable, ImageInfo, Unit> function2 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function1<Throwable, Unit> function1 = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.LJIIJ;
        int iHashCode8 = (iHashCode7 + (function0 == null ? 0 : function0.hashCode())) * 31;
        Function0<Boolean> function02 = this.LJIIJJI;
        return iHashCode8 + (function02 != null ? function02.hashCode() : 0);
    }

    public final String toString() {
        return "ComposeViewBindModel(id=" + this.LIZ + ", uriMap=" + this.LIZIZ + ", scene=" + this.LIZJ + ", position=" + this.LIZLLL + ", isShowMask=" + this.LJ + ", enterFrom=" + this.LJFF + ", onDoubleClickListener=" + this.LJI + ", backGroundViewClickListener=" + this.LJII + ", loadResourceSuccessCallback=" + this.LJIIIIZZ + ", loadResourceFailedCallback=" + this.LJIIIZ + ", dragViewClickCallback=" + this.LJIIJ + ", onlyCanClick=" + this.LJIIJJI + ')';
    }

    public C1400930mS0() {
        this(null, null, "_moment_feed", -1, false, "", null, null, null, null, null, AFLambdaS327S0000000_29.get$arr$(182));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1400930mS0(String str, Map<String, ? extends Uri> map, String scene, int i, boolean z, String str2, InterfaceC1400890mRw interfaceC1400890mRw, View.OnTouchListener onTouchListener, Function2<? super Drawable, ? super ImageInfo, Unit> function2, Function1<? super Throwable, Unit> function1, Function0<Unit> function0, Function0<Boolean> function02) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = scene;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = str2;
        this.LJI = interfaceC1400890mRw;
        this.LJII = onTouchListener;
        this.LJIIIIZZ = function2;
        this.LJIIIZ = function1;
        this.LJIIJ = function0;
        this.LJIIJJI = function02;
    }
}
