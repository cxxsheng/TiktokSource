package X;

import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FS6, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FS6 {
    public static final void LIZLLL(String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        LJ(msg, e);
    }

    public static final List<IMUser> LIZIZ(C380880Epn<List<IMUser>> c380880Epn) {
        Intrinsics.checkNotNullParameter(c380880Epn, "<this>");
        List<IMUser> list = c380880Epn.LIZ;
        if (list == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return list;
    }

    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2.LIZ(IMModuleTag.UC_MIGRATE, msg, null);
    }

    public static final void LJFF(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2.LJIIJ(IMModuleTag.UC_MIGRATE, msg, null);
    }

    public static final IMUser LIZ(C380880Epn<List<IMUser>> c380880Epn) {
        Intrinsics.checkNotNullParameter(c380880Epn, "<this>");
        List<IMUser> list = c380880Epn.LIZ;
        if (list != null) {
            return (IMUser) CollectionsKt___CollectionsKt.firstOrNull((List) list);
        }
        return null;
    }

    public static void LJ(String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        IMLog2.LIZLLL(IMModuleTag.UC_MIGRATE, msg, e);
        C559630LqQ.LJI(e, true, false, 12);
    }
}
