package X;

import com.bytedance.android.live.link.constants.UserListInviteType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.179o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210257179o implements InterfaceC20935916pW {
    public final C210259179q LIZ = new C210259179q();

    @Override // X.InterfaceC20935916pW
    public final C210259179q getInstance() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20935916pW
    public final void LJ() {
        C210259179q c210259179q = this.LIZ;
        c210259179q.getClass();
        c210259179q.LJFF = "0";
    }

    @Override // X.InterfaceC20935916pW
    public final void LJI(int i) {
        this.LIZ.LJIIIIZZ = i;
    }

    @Override // X.InterfaceC20935916pW
    public final void LIZ(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZ.LJII = title;
    }

    @Override // X.InterfaceC20935916pW
    public final void LIZIZ(String connectionTime) {
        Intrinsics.checkNotNullParameter(connectionTime, "connectionTime");
        this.LIZ.LIZLLL = connectionTime;
    }

    @Override // X.InterfaceC20935916pW
    public final void LIZJ(long j) {
        C210259179q c210259179q = this.LIZ;
        c210259179q.getClass();
        c210259179q.LJ = UserListInviteType.LIZ((int) j, null);
    }

    @Override // X.InterfaceC20935916pW
    public final void LJII(String endType) {
        Intrinsics.checkNotNullParameter(endType, "endType");
        this.LIZ.LIZJ = endType;
    }

    @Override // X.InterfaceC20935916pW
    public final void LJIIIIZZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ.LJI = type;
    }

    @Override // X.InterfaceC20935916pW
    public final void LIZLLL(String str) {
        long jLongValue;
        Long longOrNull;
        C210259179q c210259179q = this.LIZ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c210259179q.LIZ = jLongValue;
    }

    @Override // X.InterfaceC20935916pW
    public final void LJFF(String str) {
        long jLongValue;
        Long longOrNull;
        C210259179q c210259179q = this.LIZ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c210259179q.LIZIZ = jLongValue;
    }
}
