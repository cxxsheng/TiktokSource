package X;

import com.ss.android.ugc.aweme.listen.v2.widget.SlideViewConfig$1;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13uT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20202213uT {
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final List<Float> LJ;
    public final boolean LJFF;
    public final Function1<Float, String> LJI;

    public C20202213uT() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Float.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), this.LJ, Boolean.valueOf(this.LJFF), this.LJI};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20202213uT) {
            return CheckNpe.checkEqual(((C20202213uT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SlideViewConfig:%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C20202213uT(int i) {
        this(1.0f, 10.0f, 1.0f, 1.0f, CollectionsKt__CollectionsJVMKt.listOf(Float.valueOf(5.0f)), false, (SlideViewConfig$1) new Function1<Float, String>() { // from class: com.ss.android.ugc.aweme.listen.v2.widget.SlideViewConfig$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ String invoke(Float f) {
                return String.valueOf(f.floatValue());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C20202213uT(float f, float f2, float f3, float f4, List<Float> highlightScales, boolean z, Function1<? super Float, String> scaleToText) {
        Intrinsics.checkNotNullParameter(highlightScales, "highlightScales");
        Intrinsics.checkNotNullParameter(scaleToText, "scaleToText");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = f3;
        this.LIZLLL = f4;
        this.LJ = highlightScales;
        this.LJFF = z;
        this.LJI = scaleToText;
    }
}
