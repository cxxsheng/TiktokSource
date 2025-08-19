package X;

import android.content.res.TypedArray;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import org.xmlpull.v1.XmlPullParser;

/* renamed from: X.0FPT, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPT {
    public final XmlPullParser LIZ;
    public int LIZIZ = 0;

    public final Object[] LIZIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0FPT) {
            return CheckNpe.checkEqual(((C0FPT) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AndroidVectorParser:%s,%s", LIZIZ());
    }

    public final void LIZLLL(int i) {
        this.LIZIZ = i | this.LIZIZ;
    }

    public C0FPT(XmlPullParser xmlPullParser) {
        this.LIZ = xmlPullParser;
    }

    public final String LIZJ(TypedArray typedArray, int i) {
        String string = typedArray.getString(i);
        LIZLLL(typedArray.getChangingConfigurations());
        return string;
    }

    public final float LIZ(TypedArray typedArray, String str, int i, float f) {
        float fLIZJ = C2232091CHs.LIZJ(typedArray, this.LIZ, str, i, f);
        LIZLLL(typedArray.getChangingConfigurations());
        return fLIZJ;
    }
}
