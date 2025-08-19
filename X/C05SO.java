package X;

import android.text.InputFilter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05SO, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05SO {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public InputFilter[] LIZLLL;
    public Function1<? super String, Boolean> LJ;
    public Integer LJFF;
    public String LJI;
    public String LJII;

    public C05SO() {
        this(null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoInfoEditPanelData(dialogTitle=");
        sb.append(this.LIZ);
        sb.append(", hint=");
        sb.append(this.LIZIZ);
        sb.append(", originText=");
        sb.append(this.LIZJ);
        sb.append(", filters=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", callback=");
        sb.append(this.LJ);
        sb.append(", inputType=");
        sb.append(this.LJFF);
        sb.append(", pageName=");
        sb.append(this.LJI);
        sb.append(", recommendText=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.LIZLLL);
    }

    public C05SO(Object obj) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = "";
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = "";
        this.LJII = "";
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(C05SO.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.payment.VideoInfoEditPanelData");
        if (Arrays.equals(this.LIZLLL, ((C05SO) obj).LIZLLL)) {
            return true;
        }
        return false;
    }
}
