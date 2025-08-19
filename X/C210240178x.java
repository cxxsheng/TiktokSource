package X;

import com.bytedance.android.live.revlink.impl.pk.dialog.PkUserBanSettingDialog;
import com.bytedance.android.livesdk.link.model.IBattleRecord;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.178x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210240178x {
    @JvmStatic
    public static PkUserBanSettingDialog LIZ(IRoom iRoom, DataCenter dataCenter, IBattleRecord battleRecord, C179U c179u) {
        int followType;
        int increaseOrDecreaseInvite;
        boolean inviteRejectPermanent;
        Intrinsics.checkNotNullParameter(battleRecord, "battleRecord");
        PkUserBanSettingDialog pkUserBanSettingDialog = new PkUserBanSettingDialog();
        pkUserBanSettingDialog.setRoom(iRoom);
        pkUserBanSettingDialog.setDataCenter(dataCenter);
        pkUserBanSettingDialog.battleRecord = battleRecord;
        pkUserBanSettingDialog.cache = c179u;
        if (c179u != null) {
            followType = c179u.LIZJ;
        } else {
            followType = battleRecord.getFollowType();
        }
        pkUserBanSettingDialog.followType = followType;
        if (c179u != null) {
            increaseOrDecreaseInvite = c179u.LIZ;
        } else {
            increaseOrDecreaseInvite = battleRecord.getIncreaseOrDecreaseInvite();
        }
        pkUserBanSettingDialog.increaseOrDecreaseInvite = increaseOrDecreaseInvite;
        if (c179u != null) {
            inviteRejectPermanent = c179u.LIZIZ;
        } else {
            inviteRejectPermanent = battleRecord.getInviteRejectPermanent();
        }
        pkUserBanSettingDialog.inviteRejectPermanent = inviteRejectPermanent;
        return pkUserBanSettingDialog;
    }
}
