package X;

import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03zP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public class C1065603zP extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int c = 0;
    public Function4<? super View, ? super Boolean, ? super Runnable, ? super String, Unit> a;
    public LifecycleOwner b;

    public void h2(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
    }

    public void j2(LifecycleOwner lifecycleOwner) {
        this.b = lifecycleOwner;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1065603zP(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    public void i2(View view, boolean z, Runnable runnable) {
        Intrinsics.checkNotNullParameter(view, "view");
        Function4<? super View, ? super Boolean, ? super Runnable, ? super String, Unit> function4 = this.a;
        if (function4 != null) {
            function4.invoke(view, Boolean.valueOf(z), runnable, "button");
        }
    }
}
