package X;

import androidx.compose.runtime.ParcelableSnapshotMutableState;
import io.github.alexzhirkevich.compottie.LottieComposition;
import io.github.alexzhirkevich.compottie.internal.Animation;
import io.github.alexzhirkevich.compottie.internal.assets.ImageAsset;
import io.github.alexzhirkevich.compottie.internal.assets.LottieAsset;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.time.Duration;

/* renamed from: X.0EV2, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EV2 {
    public final LottieComposition LIZ;
    public final Map<String, LottieAsset> LIZIZ;
    public final Map<String, C0FOV> LIZJ;
    public float LIZLLL;
    public final float LJ;
    public final ParcelableSnapshotMutableState LJFF;
    public final ParcelableSnapshotMutableState LJI;
    public final ParcelableSnapshotMutableState LJII;
    public final ParcelableSnapshotMutableState LJIIIIZZ;
    public final ParcelableSnapshotMutableState LJIIIZ;
    public final ParcelableSnapshotMutableState LJIIJ;
    public final ParcelableSnapshotMutableState LJIIJJI;
    public C0EUM LJIIL;
    public C0EVQ LJIILIIL;

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZ() {
        return ((Boolean) this.LJI.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ() {
        return ((Boolean) this.LJFF.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ() {
        return ((Boolean) this.LJIIIZ.getValue()).booleanValue();
    }

    public final long LIZLLL() {
        LottieComposition lottieComposition = this.LIZ;
        long j = lottieComposition.LIZIZ;
        float f = this.LIZLLL;
        float f2 = lottieComposition.LIZ.LIZLLL;
        return Duration.m3378timesUwyO8pc(j, RangesKt___RangesKt.coerceIn((f - f2) / (r0.LJ - f2), 0.0f, 1.0f));
    }

    public final int hashCode() {
        int i;
        int i2;
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        int i3 = 1231;
        if (LIZIZ()) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i4 = (iHashCode + i) * 31;
        if (LIZ()) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int iHashCode2 = (((i4 + i2) * 31) + this.LJII.getValue().hashCode()) * 31;
        if (!LIZJ()) {
            i3 = 1237;
        }
        return iHashCode2 + i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0EV2.class != obj.getClass()) {
            return false;
        }
        C0EV2 c0ev2 = (C0EV2) obj;
        if (Intrinsics.areEqual(this.LIZ, c0ev2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ev2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ev2.LIZJ) && this.LIZLLL == c0ev2.LIZLLL && LIZIZ() == c0ev2.LIZIZ() && LIZ() == c0ev2.LIZ() && Intrinsics.areEqual(this.LJII.getValue(), c0ev2.LJII.getValue()) && LIZJ() == c0ev2.LIZJ()) {
            return true;
        }
        return false;
    }

    public final <R> R LJ(float f, Function1<? super C0EV2, ? extends R> block) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(block, "block");
        try {
            objCreateFailure = Float.valueOf(this.LJIILIIL.getStartTime());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            Animation animation = this.LIZ.LIZ;
            objCreateFailure = Float.valueOf(animation.LIZLLL / animation.LIZ);
        }
        float fFloatValue = (f - ((Number) objCreateFailure).floatValue()) * this.LIZ.LIZ.LIZ;
        float f2 = this.LIZLLL;
        try {
            this.LIZLLL = fFloatValue;
            return block.invoke(this);
        } finally {
            this.LIZLLL = f2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0EV2(LottieComposition composition, Map<String, ? extends LottieAsset> assets, Map<String, ? extends C0FOV> fonts, float f, InterfaceC376370EiW fontFamilyResolver, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, C0EUM layer) {
        Intrinsics.checkNotNullParameter(composition, "composition");
        Intrinsics.checkNotNullParameter(assets, "assets");
        Intrinsics.checkNotNullParameter(fonts, "fonts");
        Intrinsics.checkNotNullParameter(fontFamilyResolver, "fontFamilyResolver");
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.LIZ = composition;
        this.LIZIZ = assets;
        this.LIZJ = fonts;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) assets).entrySet()) {
            LottieAsset lottieAsset = (LottieAsset) entry.getValue();
            if ((lottieAsset instanceof ImageAsset) && ((ImageAsset) lottieAsset).LJIIIIZZ != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            Object key = entry2.getKey();
            Object value = entry2.getValue();
            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type io.github.alexzhirkevich.compottie.internal.assets.ImageAsset");
            C0EV3 c0ev3 = ((ImageAsset) value).LJIIIIZZ;
            Intrinsics.checkNotNull(c0ev3);
            linkedHashMap2.put(key, c0ev3);
        }
        this.LIZLLL = f;
        this.LJ = f;
        Boolean boolValueOf = Boolean.valueOf(z2);
        C388910F6o.LJIILIIL();
        this.LJFF = C388910F6o.LJ(boolValueOf, C385960Exz.LIZ);
        Boolean boolValueOf2 = Boolean.valueOf(z3);
        C388910F6o.LJIILIIL();
        this.LJI = C388910F6o.LJ(boolValueOf2, C385960Exz.LIZ);
        C388910F6o.LJIILIIL();
        this.LJII = C388910F6o.LJ(fontFamilyResolver, C385960Exz.LIZ);
        Boolean boolValueOf3 = Boolean.valueOf(z);
        C388910F6o.LJIILIIL();
        this.LJIIIIZZ = C388910F6o.LJ(boolValueOf3, C385960Exz.LIZ);
        Boolean boolValueOf4 = Boolean.valueOf(z5);
        C388910F6o.LJIILIIL();
        this.LJIIIZ = C388910F6o.LJ(boolValueOf4, C385960Exz.LIZ);
        Boolean boolValueOf5 = Boolean.valueOf(z6);
        C388910F6o.LJIILIIL();
        this.LJIIJ = C388910F6o.LJ(boolValueOf5, C385960Exz.LIZ);
        Boolean boolValueOf6 = Boolean.valueOf(z4);
        C388910F6o.LJIILIIL();
        this.LJIIJJI = C388910F6o.LJ(boolValueOf6, C385960Exz.LIZ);
        this.LJIIL = layer;
        this.LJIILIIL = this.LIZ.LJ;
    }
}
