package X;

import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1945407cv extends C1904207Rd {
    /* JADX WARN: Illegal instructions before constructor call */
    public C1945407cv() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b114);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        super(C647340PKn.LIZIZ(), false, false, strLJJIII, null, null, 122);
    }

    @Override // X.C1904207Rd
    public final void LIZLLL(C07RT holder, boolean z) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        LiveRoomManageAppLogger.LIZLLL(z, false);
        C289870BHq.LIZ("tt_live_sdk").edit().putBoolean(C647340PKn.LIZJ(), z).apply();
        C647340PKn.LJII(z);
        C647340PKn.LJIIIIZZ();
    }
}
