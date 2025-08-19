package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uZY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1713130uZY implements InterfaceC1713170uZc {
    public final C1713150uZa a;
    public final int b;
    public final List<String> c;

    public C1713130uZY() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{this.a, Integer.valueOf(this.b), this.c};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1713130uZY) {
            return CheckNpe.checkEqual(((C1713130uZY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InputFaqRecommendState:%s,%s,%s", LIZIZ());
    }

    @Override // X.InterfaceC1713170uZc
    public final C1713150uZa LIZJ() {
        return this.a;
    }

    public /* synthetic */ C1713130uZY(int i) {
        this(new C1713150uZa(false, false), 0, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1713130uZY(C1713150uZa visibleState, int i, List<String> questionList) {
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        Intrinsics.checkNotNullParameter(questionList, "questionList");
        this.a = visibleState;
        this.b = i;
        this.c = questionList;
    }

    public static C1713130uZY LIZ(C1713130uZY c1713130uZY, C1713150uZa visibleState, List questionList, int i) {
        int i2;
        if ((i & 1) != 0) {
            visibleState = c1713130uZY.a;
        }
        if ((i & 2) != 0) {
            i2 = c1713130uZY.b;
        } else {
            i2 = 0;
        }
        if ((i & 4) != 0) {
            questionList = c1713130uZY.c;
        }
        c1713130uZY.getClass();
        Intrinsics.checkNotNullParameter(visibleState, "visibleState");
        Intrinsics.checkNotNullParameter(questionList, "questionList");
        return new C1713130uZY(visibleState, i2, questionList);
    }
}
