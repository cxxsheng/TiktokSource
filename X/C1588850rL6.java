package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.chatroom.ui.NoMoreSpaceTextView;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.ui.DispatchCallbackLinearLayout;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rL6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1588850rL6 {
    public final View LIZ;
    public final TextView LIZIZ;
    public final View LIZJ;
    public final InterfaceC1589330rLs LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1588850rL6)) {
            return false;
        }
        C1588850rL6 c1588850rL6 = (C1588850rL6) obj;
        return Intrinsics.areEqual(this.LIZ, c1588850rL6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1588850rL6.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1588850rL6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1588850rL6.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        View view = this.LIZJ;
        int iHashCode2 = (iHashCode + (view == null ? 0 : view.hashCode())) * 31;
        InterfaceC1589330rLs interfaceC1589330rLs = this.LIZLLL;
        return iHashCode2 + (interfaceC1589330rLs != null ? interfaceC1589330rLs.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CompositeView(rootView=");
        sb.append(this.LIZ);
        sb.append(", textView=");
        sb.append(this.LIZIZ);
        sb.append(", backgroundView=");
        sb.append(this.LIZJ);
        sb.append(", dispatchCallbackView=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1588850rL6(View rootView, NoMoreSpaceTextView textView, View view, DispatchCallbackLinearLayout dispatchCallbackLinearLayout) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(textView, "textView");
        this.LIZ = rootView;
        this.LIZIZ = textView;
        this.LIZJ = view;
        this.LIZLLL = dispatchCallbackLinearLayout;
    }
}
