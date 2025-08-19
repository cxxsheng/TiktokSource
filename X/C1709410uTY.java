package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709410uTY implements State {
    public final boolean a;
    public final List<Message> b;

    public C1709410uTY() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.a), this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1709410uTY) {
            return CheckNpe.checkEqual(((C1709410uTY) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FormatBottomMsgPublishState:%s,%s", LIZIZ());
    }

    public /* synthetic */ C1709410uTY(int i) {
        this(false, CollectionsKt__CollectionsKt.emptyList());
    }

    public C1709410uTY(boolean z, List<Message> selectMsgList) {
        Intrinsics.checkNotNullParameter(selectMsgList, "selectMsgList");
        this.a = z;
        this.b = selectMsgList;
    }

    public static C1709410uTY LIZ(C1709410uTY c1709410uTY, boolean z, List selectMsgList, int i) {
        if ((i & 1) != 0) {
            z = c1709410uTY.a;
        }
        if ((i & 2) != 0) {
            selectMsgList = c1709410uTY.b;
        }
        c1709410uTY.getClass();
        Intrinsics.checkNotNullParameter(selectMsgList, "selectMsgList");
        return new C1709410uTY(z, selectMsgList);
    }
}
