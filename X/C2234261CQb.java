package X;

import android.content.Context;
import android.view.ViewGroup;
import com.ss.android.ugc.exview.ImImageView;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CQb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2234261CQb {
    public static void LIZ(String attr, C2234351CQk type, ImImageView view, ViewGroup.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(attr, "attr");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Context context = view.getContext();
        if (Intrinsics.areEqual(attr, "app:src2")) {
            Intrinsics.checkNotNull(context);
            view.setImageResource(C2234381CQn.LJ(context, type));
        } else if (Intrinsics.areEqual(attr, "app:from2")) {
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNullParameter(context, "context");
            view.setFrom2(type.LIZ);
        }
    }
}
