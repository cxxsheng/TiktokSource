package X;

import Y.ACListenerS548S0100000_22;
import android.app.Dialog;
import android.content.Context;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.room.log.EndLogHelper;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.ss.android.ugc.aweme.R;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C919700Zvp extends AbstractC919760Zvv {
    public final AbstractC904960ZVj b;
    public final Map<String, Object> c;
    public int d;

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "RoomErrorTaskV1";
    }

    @Override // X.AbstractC919760Zvv, com.bytedance.android.logsdk.collect.data.ITrackData
    public final Map<String, Object> getPropertyParams() {
        this.c.put("room_id", Long.valueOf(this.b.LJIIL));
        return this.c;
    }

    public C919700Zvp(AbstractC904960ZVj session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.b = session;
        this.c = new LinkedHashMap();
    }

    public final void LIZJ(int i) {
        String strLJJIII;
        String strLJJIII2;
        Dialog dialog = this.b.LJJIJIL;
        if (dialog != null && dialog.isShowing()) {
            EndLogHelper.markRoomErrorSync(this.c, 3);
            return;
        }
        if (i == 4003063) {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119a32);
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119a35);
            if (i != 4003063) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a378);
            }
            this.b.LJ.LJIJI.setValue("show");
            AbstractC904960ZVj abstractC904960ZVj = this.b;
            LiveDialog.Builder builder = new LiveDialog.Builder(abstractC904960ZVj.LIZ, 0);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LJIIJJI = false;
            c297850BfA.LJIIJ = false;
            builder.LJI(R.string.__res_0x7f1194a9);
            builder.LIZ.LIZLLL = strLJJIII;
            builder.LIZJ(0, strLJJIII2, new ACListenerS548S0100000_22(this, 2));
            builder.LIZIZ(1, R.string.__res_0x7f11b10f, new ACListenerS548S0100000_22(this, 3));
            builder.LIZ();
            abstractC904960ZVj.LJJIJIL = builder.LJII();
        }
        strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a14c);
        this.b.LJ.LJIJI.setValue("show");
        AbstractC904960ZVj abstractC904960ZVj2 = this.b;
        LiveDialog.Builder builder2 = new LiveDialog.Builder(abstractC904960ZVj2.LIZ, 0);
        C297850BfA c297850BfA2 = builder2.LIZ;
        c297850BfA2.LJIIJJI = false;
        c297850BfA2.LJIIJ = false;
        builder2.LJI(R.string.__res_0x7f1194a9);
        builder2.LIZ.LIZLLL = strLJJIII;
        builder2.LIZJ(0, strLJJIII2, new ACListenerS548S0100000_22(this, 2));
        builder2.LIZIZ(1, R.string.__res_0x7f11b10f, new ACListenerS548S0100000_22(this, 3));
        builder2.LIZ();
        abstractC904960ZVj2.LJJIJIL = builder2.LJII();
    }

    public final void LIZLLL(int i) {
        int i2;
        if (C279740Ar3.LIZ(Integer.valueOf(i), 4003210, 4003201)) {
            Context context = this.b.LIZ;
            if (i == 4003210) {
                i2 = R.string.__res_0x7f11964b;
            } else {
                i2 = R.string.__res_0x7f11964c;
            }
            String strLJJIII = C1621630sBy.LJJIII(i2);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            ToastUtil.systemToast(context, strLJJIII);
            return;
        }
        ToastUtil.systemToast(this.b.LIZ, R.string.__res_0x7f1190b8);
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x0164  */
    @Override // X.AbstractC919760Zvv
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(java.util.Map<java.lang.String, ? extends java.lang.Object> r16) {
        /*
            Method dump skipped, instructions count: 651
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919700Zvp.LIZ(java.util.Map):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x024a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(com.bytedance.android.livesdk.room.data.RoomError r23, long r24, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 635
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C919700Zvp.LIZIZ(com.bytedance.android.livesdk.room.data.RoomError, long, java.lang.String):void");
    }
}
