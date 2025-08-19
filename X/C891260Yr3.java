package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yr3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891260Yr3 extends RecyclerView.ViewHolder implements InterfaceC891270Yr4 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C891260Yr3(View itemView) {
        FragmentActivity fragmentActivity;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Context context = itemView.getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C891590Yra c891590YraLIZ = C891280Yr5.LIZ(fragmentActivity);
        if (c891590YraLIZ != null) {
            c891590YraLIZ.Yk1(this);
        }
    }
}
