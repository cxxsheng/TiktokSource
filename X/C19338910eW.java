package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.userview.dislike.RecommendMateNegativeComponentUI;
import com.ss.android.ugc.aweme.userview.dislike.RecommendMateNegativeLogic;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10eW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19338910eW {
    public static final C19338910eW LIZ = new C19338910eW();

    public final RecommendMateNegativeLogic LIZ(C19368510jI context, C19357310hU config) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
        return new RecommendMateNegativeLogic(context, config);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.10eY] */
    public final C19339110eY LIZJ(Context context, final View view) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        return new InterfaceC19371610jn(view) { // from class: X.10eY
            public final View a;

            @Override // X.InterfaceC19371610jn
            public final View asView() {
                return this.a;
            }

            public final int hashCode() {
                return Objects.hash(this.a);
            }

            public final String toString() {
                return CheckNpe.toStringFormat("RecommendMataNegativeView:%s", this.a);
            }

            {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a = view;
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C19339110eY)) {
                    return false;
                }
                return CheckNpe.checkEqual(new Object[]{((C19339110eY) obj).a}, new Object[]{this.a});
            }
        };
    }

    public final RecommendMateNegativeComponentUI LIZIZ(C19368510jI context, InterfaceC19371610jn view, InterfaceC19371110ji logic) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(logic, "logic");
        return new RecommendMateNegativeComponentUI(context, view, logic);
    }
}
