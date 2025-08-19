package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yp0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C889990Yp0 {
    @JvmStatic
    public static C889980Yoz LIZ(RecyclerView recyclerView, ViewGroup parent, AbstractC1023460cdB abstractC1023460cdB, boolean z) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C889980Yoz(recyclerView, new BulletWrapperView(context, false, z), abstractC1023460cdB);
    }
}
