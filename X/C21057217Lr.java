package X;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.17Lr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21057217Lr implements InterfaceC21057517Lu {
    public final C21057317Ls LIZ = new C21057317Ls();

    @Override // X.InterfaceC21057517Lu
    public final C21057317Ls getInstance() {
        return this.LIZ;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LJ() {
        this.LIZ.LJIIIIZZ = 0;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LJIIIIZZ() {
        this.LIZ.LJFF = 1;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LJIIIZ() {
        this.LIZ.LJIIIZ = 0L;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LIZ(String str) {
        this.LIZ.LJI = str;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LIZJ(long j) {
        this.LIZ.LIZJ = j;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LIZIZ(String connectionType) {
        Intrinsics.checkNotNullParameter(connectionType, "connectionType");
        this.LIZ.LIZ = connectionType;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LJI(boolean z) {
        String str;
        C21057317Ls c21057317Ls = this.LIZ;
        c21057317Ls.getClass();
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c21057317Ls.LIZIZ = str;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LJII(String inviteeList) {
        Intrinsics.checkNotNullParameter(inviteeList, "inviteeList");
        this.LIZ.LJ = inviteeList;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LIZLLL(String str) {
        long jLongValue;
        Long longOrNull;
        C21057317Ls c21057317Ls = this.LIZ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c21057317Ls.LJII = jLongValue;
    }

    @Override // X.InterfaceC21057517Lu
    public final void LJFF(String str) {
        long jLongValue;
        Long longOrNull;
        C21057317Ls c21057317Ls = this.LIZ;
        if (str != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c21057317Ls.LIZLLL = jLongValue;
    }
}
