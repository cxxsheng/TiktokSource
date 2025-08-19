package X;

import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.bdp.serviceapi.defaults.ui.widgetinterface.IContactView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J8r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C491380J8r extends RecyclerView.ViewHolder {
    public final IContactView a;
    public final /* synthetic */ C491370J8q b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C491380J8r(C491370J8q c491370J8q, IContactView contactView) {
        super(contactView.getView());
        Intrinsics.checkNotNullParameter(contactView, "contactView");
        this.b = c491370J8q;
        this.a = contactView;
    }
}
