package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Pd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20556615Pd implements InterfaceC20556715Pe {
    public final String LIZ;
    public final View LIZIZ;
    public final C15PA LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20556615Pd)) {
            return false;
        }
        C20556615Pd c20556615Pd = (C20556615Pd) obj;
        return Intrinsics.areEqual(this.LIZ, c20556615Pd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20556615Pd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20556615Pd.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        View view = this.LIZIZ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        C15PA c15pa = this.LIZJ;
        return iHashCode2 + (c15pa != null ? c15pa.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentTitleState(titleText=");
        sb.append(this.LIZ);
        sb.append(", injectView=");
        sb.append(this.LIZIZ);
        sb.append(", commentSkuV0=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20556615Pd(String titleText, View view, C15PA c15pa) {
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        this.LIZ = titleText;
        this.LIZIZ = view;
        this.LIZJ = c15pa;
    }

    public static C20556615Pd LIZ(C20556615Pd c20556615Pd, String titleText, View view, C15PA c15pa, int i) {
        if ((i & 1) != 0) {
            titleText = c20556615Pd.LIZ;
        }
        if ((i & 2) != 0) {
            view = c20556615Pd.LIZIZ;
        }
        if ((i & 4) != 0) {
            c15pa = c20556615Pd.LIZJ;
        }
        c20556615Pd.getClass();
        Intrinsics.checkNotNullParameter(titleText, "titleText");
        return new C20556615Pd(titleText, view, c15pa);
    }
}
