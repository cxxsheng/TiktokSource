package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uUL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709900uUL implements State {
    public final boolean a;
    public final List<Message> b;

    public C1709900uUL() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1709900uUL) {
            return CheckNpe.checkEqual(((C1709900uUL) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomMsgPublishState:%s,%s", LIZIZ());
    }

    public /* synthetic */ C1709900uUL(int i) {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1709900uUL(boolean z, List<Message> selectMsgList) {
        Intrinsics.checkNotNullParameter(selectMsgList, "selectMsgList");
        this.a = z;
        this.b = selectMsgList;
    }

    public static C1709900uUL LIZ(C1709900uUL c1709900uUL, boolean z, List selectMsgList, int i) {
        if ((i & 1) != 0) {
            z = c1709900uUL.a;
        }
        if ((i & 2) != 0) {
            selectMsgList = c1709900uUL.b;
        }
        c1709900uUL.getClass();
        Intrinsics.checkNotNullParameter(selectMsgList, "selectMsgList");
        return new C1709900uUL(z, selectMsgList);
    }
}
