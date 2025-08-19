package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1354830lFe {
    public final TextView LIZ;
    public final View LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1354830lFe)) {
            return false;
        }
        C1354830lFe c1354830lFe = (C1354830lFe) obj;
        return Intrinsics.areEqual(this.LIZ, c1354830lFe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1354830lFe.LIZIZ);
    }

    public final int hashCode() {
        TextView textView = this.LIZ;
        int iHashCode = (textView == null ? 0 : textView.hashCode()) * 31;
        View view = this.LIZIZ;
        return iHashCode + (view != null ? view.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WhoCanSeeStoryView(contentTv=");
        sb.append(this.LIZ);
        sb.append(", containerView=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1354830lFe(TextView textView, View view) {
        this.LIZ = textView;
        this.LIZIZ = view;
    }
}
