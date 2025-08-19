package X;

import android.view.KeyEvent;
import android.widget.TextView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2309308uW extends AbstractC2309208uV {
    public final TextView LIZ;
    public final Integer LIZIZ;
    public final KeyEvent LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309308uW)) {
            return false;
        }
        C2309308uW c2309308uW = (C2309308uW) obj;
        return Intrinsics.areEqual(this.LIZ, c2309308uW.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2309308uW.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2309308uW.LIZJ);
    }

    public final int hashCode() {
        TextView textView = this.LIZ;
        int iHashCode = (textView == null ? 0 : textView.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        KeyEvent keyEvent = this.LIZJ;
        return iHashCode2 + (keyEvent != null ? keyEvent.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnEditorActionEvent(textView=");
        sb.append(this.LIZ);
        sb.append(", actionId=");
        sb.append(this.LIZIZ);
        sb.append(", keyEvent=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2309308uW(TextView textView, Integer num, KeyEvent keyEvent) {
        this.LIZ = textView;
        this.LIZIZ = num;
        this.LIZJ = keyEvent;
    }
}
