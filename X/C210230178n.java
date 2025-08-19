package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.pk.dialog.PkFeedbackDialog;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210230178n {
    @JvmStatic
    public static PkFeedbackDialog LIZ(boolean z, IRoom iRoom, String scene, DataCenter dataCenter, IBattleRecord iBattleRecord) {
        String strLIZ;
        long jLIZJ;
        IBaseUser owner;
        Intrinsics.checkNotNullParameter(scene, "scene");
        PkFeedbackDialog pkFeedbackDialog = new PkFeedbackDialog();
        pkFeedbackDialog.setFinishPk(z);
        pkFeedbackDialog.setRoom(iRoom);
        if (iRoom != null && (owner = iRoom.getOwner()) != null) {
            strLIZ = C1639270seQ.LIZ(owner);
        } else {
            strLIZ = null;
        }
        pkFeedbackDialog.setAnchor(Intrinsics.areEqual(strLIZ, C1639270seQ.LIZ(((C17PT) C658270Pl8.LIZ(C17PT.class)).getCurrentUser())));
        pkFeedbackDialog.setDataCenter(dataCenter);
        pkFeedbackDialog.setBattleRecord(iBattleRecord);
        if (iBattleRecord != null) {
            pkFeedbackDialog.setChannelId(iBattleRecord.getChannelId());
            return pkFeedbackDialog;
        }
        C20903816kL c20903816kLLJIIIZ = C20901916k2.LJIIIZ();
        if (c20903816kLLJIIIZ != null) {
            jLIZJ = c20903816kLLJIIIZ.LIZJ();
        } else {
            jLIZJ = 0;
        }
        pkFeedbackDialog.setChannelId(jLIZJ);
        return pkFeedbackDialog;
    }
}
