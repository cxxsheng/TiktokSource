package X;

import com.bytedance.android.gamecp.business.gamedetail.base.model.GroupJoinStatus;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11uI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19691511uI implements InterfaceC19675511ri {
    public final GroupJoinStatus LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final List<C2511709m4> LJ;

    @Override // X.InterfaceC19675511ri
    public final boolean isGlobal() {
        return false;
    }

    public C19691511uI(GroupJoinStatus curStatus, String str, String str2, Long l, List<C2511709m4> list) {
        Intrinsics.checkNotNullParameter(curStatus, "curStatus");
        this.LIZ = curStatus;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = l;
        this.LJ = list;
    }
}
