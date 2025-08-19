package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.room.view.InterceptFrameLayout;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605310rle {
    public static final InterceptFrameLayout LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof InterceptFrameLayout) {
            return (InterceptFrameLayout) view;
        }
        return null;
    }

    public static final C1605420rlp LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams instanceof C1605420rlp) {
            return (C1605420rlp) layoutParams;
        }
        return null;
    }

    public static final C1605160rlP LIZJ(InterfaceC1605390rlm interfaceC1605390rlm) {
        Object obj;
        Intrinsics.checkNotNullParameter(interfaceC1605390rlm, "<this>");
        C1605420rlp c1605420rlpLIZ = LIZ(interfaceC1605390rlm.getItemView());
        if (c1605420rlpLIZ != null) {
            obj = c1605420rlpLIZ.LIZIZ;
        } else {
            obj = null;
        }
        if (!(obj instanceof C1605160rlP)) {
            return null;
        }
        return (C1605160rlP) obj;
    }

    public static final Object LIZLLL(int i, List list) {
        if (list == null || i < 0 || i >= list.size()) {
            return null;
        }
        return list.get(i);
    }
}
