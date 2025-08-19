package X;

import com.google.common.collect.Ordering;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannel;
import java.util.Comparator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088270eJi {
    public static final /* synthetic */ int LIZ = 0;

    static {
        Intrinsics.checkNotNullExpressionValue(Ordering.from(new Comparator<DefaultChannel>() { // from class: X.0eJh
            @Override // java.util.Comparator
            public final int compare(DefaultChannel defaultChannel, DefaultChannel defaultChannel2) {
                DefaultChannel lhs = defaultChannel;
                DefaultChannel rhs = defaultChannel2;
                Intrinsics.checkNotNullParameter(lhs, "lhs");
                Intrinsics.checkNotNullParameter(rhs, "rhs");
                return lhs.getSortMethod().getInt("priorityKey", 0) - rhs.getSortMethod().getInt("priorityKey", 0);
            }
        }), "from(...)");
    }
}
