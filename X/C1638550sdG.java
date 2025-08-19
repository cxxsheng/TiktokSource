package X;

import android.content.res.Resources;
import android.text.TextUtils;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdk.gift.platform.business.normal.model.NormalGiftMessage;
import com.bytedance.android.livesdk.message.model.IAssetMessage;
import com.bytedance.android.livesdk.message.model.IGiftMessage;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;

/* renamed from: X.0sdG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1638550sdG {
    public final boolean LIZ = ((C406640FqF) C1638650sdQ.LIZLLL.getValue(null, C1638650sdQ.LIZ[2])).LIZ();
    public final boolean LIZIZ = ((C1638620sdN) C1646420spx.LJJII.getValue(null, C1646420spx.LIZ[25])).LIZ();

    public static C1638530sdE LIZIZ(IAssetMessage iAssetMessage, IBaseUser iBaseUser) throws Resources.NotFoundException {
        String json;
        String describe = iAssetMessage.getCommonData().getDescribe();
        if (iAssetMessage.getToUser() != null && iAssetMessage.getToUser().getIdString().isEmpty() && (iBaseUser == null || !iAssetMessage.getToUser().getIdString().equals(iBaseUser.getIdString()))) {
            iBaseUser = iAssetMessage.getToUser();
            describe = C1621630sBy.LJI().getResources().getString(R.string.__res_0x7f11996e, iBaseUser.getNickName());
        }
        C1638530sdE c1638530sdE = new C1638530sdE(iAssetMessage.getCommonData().getMessageId(), 0L, false);
        c1638530sdE.f6520t = iAssetMessage;
        if (iAssetMessage.getFromUser() != null) {
            json = GsonProtectorUtils.toJson(GsonHelper.get(), iAssetMessage.getFromUser());
        } else {
            json = "";
        }
        c1638530sdE.r = json;
        c1638530sdE.c = describe;
        c1638530sdE.f = iBaseUser;
        c1638530sdE.e = iAssetMessage.getFromUser();
        c1638530sdE.v = false;
        return c1638530sdE;
    }

    public final NormalGiftMessage LIZ(IGiftMessage iGiftMessage, ILiteGiftProtocol iLiteGiftProtocol, IBaseUser iBaseUser, boolean z) throws Resources.NotFoundException {
        String describe;
        NormalGiftMessage c1638530sdE;
        IBaseUser toUser = iBaseUser;
        String describe2 = iLiteGiftProtocol.getDescribe();
        long comboCount = iGiftMessage.getComboCount();
        long groupCount = iGiftMessage.getGroupCount();
        String json = null;
        boolean z2 = true;
        if (iGiftMessage.getRepeatEnd() == 1) {
            if (!this.LIZIZ) {
                json = GsonProtectorUtils.toJson(GsonHelper.get(), iGiftMessage.getFromUser());
            }
            describe = iGiftMessage.getCommonData().getDescribe();
            if (describe != null) {
                String[] strArrSplit = describe.split(Constants.COLON_SEPARATOR);
                if (strArrSplit.length > 1) {
                    describe = strArrSplit[1];
                }
            }
        } else {
            describe = null;
        }
        if (json == null) {
            json = "";
        }
        if (describe == null) {
            describe = "";
        }
        if (iGiftMessage.getToUser() != null && !TextUtils.isEmpty(iGiftMessage.getToUser().getIdString()) && (toUser == null || !TextUtils.equals(iGiftMessage.getToUser().getIdString(), toUser.getIdString()))) {
            toUser = iGiftMessage.getToUser();
            describe2 = C1621630sBy.LJI().getResources().getString(R.string.__res_0x7f11996e, toUser.getNickName());
        }
        long messageId = iGiftMessage.getCommonData().getMessageId();
        iGiftMessage.getGroupCount();
        ArrayList arrayList = new ArrayList();
        if (iGiftMessage.getToUserIdStrings().size() > 0) {
            arrayList.addAll(iGiftMessage.getToUserIdStrings());
        } else if (toUser != null) {
            arrayList.add(toUser.getIdString());
        }
        if (z) {
            c1638530sdE = new NormalGiftMessage(messageId, iGiftMessage.getGiftId());
        } else {
            c1638530sdE = new C1638530sdE(messageId, iGiftMessage.getGiftId(), true);
        }
        c1638530sdE.r = json;
        c1638530sdE.q = describe;
        if (iGiftMessage.getRepeatEnd() != 1) {
            z2 = false;
        }
        c1638530sdE.p = z2;
        c1638530sdE.LJIL(comboCount);
        c1638530sdE.k = groupCount;
        c1638530sdE.l = iGiftMessage.getGroupId();
        c1638530sdE.o = iLiteGiftProtocol.getImage();
        c1638530sdE.c = describe2;
        c1638530sdE.e = iGiftMessage.getFromUser();
        c1638530sdE.f = toUser;
        c1638530sdE.g = iLiteGiftProtocol.getDiamondCount();
        c1638530sdE.s = iLiteGiftProtocol.getSpecialEffects();
        c1638530sdE.f6520t = iGiftMessage;
        c1638530sdE.d = iGiftMessage.getTrayDisplayText();
        c1638530sdE.v = iGiftMessage.isLocal();
        c1638530sdE.u = iGiftMessage.getGiftIMPriority();
        c1638530sdE.j = iGiftMessage.getMaps();
        c1638530sdE.w = iLiteGiftProtocol;
        c1638530sdE.C = arrayList;
        c1638530sdE.G = iGiftMessage.getSendGiftTime();
        c1638530sdE.D = iGiftMessage.getSendTogetherInfo();
        c1638530sdE.E = iGiftMessage.getExtraEffectInfo();
        if (!(c1638530sdE instanceof C1638530sdE)) {
            c1638530sdE.I = c1638530sdE.LJIJI();
        }
        c1638530sdE.f6517J = this.LIZ;
        c1638530sdE.F = iGiftMessage.getSeriesGiftData();
        return c1638530sdE;
    }
}
