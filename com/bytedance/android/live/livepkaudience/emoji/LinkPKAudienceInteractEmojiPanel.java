package com.bytedance.android.live.livepkaudience.emoji;

import X.C05F4;
import X.C07KC;
import X.C0C58;
import X.C0CNE;
import X.C0CNG;
import X.C0CNI;
import X.C0CNK;
import X.C0CNT;
import X.C0CNU;
import X.C0CNV;
import X.C0CNW;
import X.C0CNX;
import X.C0CNY;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C267220ASn;
import X.C294560BZr;
import X.C312600C7b;
import X.C316590CMk;
import X.InterfaceC294550BZq;
import X.InterfaceC316670CMs;
import Y.ACListenerS535S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.INTERACT_AUDIENCE_SWITCH_CAMERA;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkPKAudienceInteractEmojiPanel extends BaseInteractEmojiPanel {
    public static final C0CNI Companion = new C0CNI();

    @JvmStatic
    public static final LinkPKAudienceInteractEmojiPanel newInstance(Context context, DataCenter dataCenter, LinkPlayerInfo linkPlayerInfo, String str, boolean z) {
        Companion.getClass();
        return C0CNI.LIZ(context, dataCenter, linkPlayerInfo, str, z);
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    public int getEmojiCategories() {
        return 1;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    public String obtainTitle() {
        return "控制者";
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void disconnect() {
        String nickName;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a1f1);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11921e);
        Object[] objArr = new Object[1];
        IBaseUser user = getUserInfo().getUser();
        if (user != null) {
            nickName = user.getNickName();
        } else {
            nickName = null;
        }
        objArr[0] = LinkPlayerInfo.getUserNameWithCut(nickName);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f11a412, objArr);
        if (!isAnchor() && !C267220ASn.LIZLLL()) {
            return;
        }
        ACListenerS535S0100000_6 aCListenerS535S0100000_6 = new ACListenerS535S0100000_6(this, 56);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C07KC c07kc = new C07KC(context);
        c07kc.LIZIZ = strLJJIIJ;
        Intrinsics.checkNotNull(strLJJIII2);
        c07kc.LIZIZ(strLJJIII2, new DialogInterface.OnClickListener() { // from class: X.0COA
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        });
        Intrinsics.checkNotNull(strLJJIII);
        c07kc.LIZ(strLJJIII, aCListenerS535S0100000_6);
        c07kc.LIZJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0067  */
    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean isTargetUserOnline() {
        /*
            r6 = this;
            boolean r0 = r6.isAnchor()
            r5 = 0
            if (r0 == 0) goto L53
            X.0CMk r0 = X.InterfaceC316670CMs.r2
            r0.getClass()
            X.0CMs r0 = X.C316590CMk.LIZ()
            if (r0 == 0) goto L67
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L67
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r1 = r0.d
        L1a:
            r4 = 1
            r3 = 0
            if (r1 == 0) goto L6a
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L6a
            java.util.Iterator r2 = r1.iterator()
        L28:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L69
            java.lang.Object r0 = r2.next()
            com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo r0 = (com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo) r0
            com.bytedance.android.live.base.model.user.IBaseUser r0 = r0.getUser()
            if (r0 == 0) goto L51
            java.lang.String r1 = r0.getIdString()
        L3e:
            com.bytedance.android.live.base.model.user.User r0 = r6.getTargetUser()
            if (r0 == 0) goto L4f
            java.lang.String r0 = r0.getIdStr()
        L48:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L28
            return r4
        L4f:
            r0 = r5
            goto L48
        L51:
            r1 = r5
            goto L3e
        L53:
            X.0CMl r0 = X.InterfaceC316610CMm.t2
            r0.getClass()
            X.0CMm r0 = X.C316600CMl.LIZ()
            if (r0 == 0) goto L67
            com.bytedance.android.live.livepkaudience.base.LinkPkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L67
            java.util.concurrent.CopyOnWriteArrayList<com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo> r1 = r0.d
            goto L1a
        L67:
            r1 = r5
            goto L1a
        L69:
            return r3
        L6a:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.livepkaudience.emoji.LinkPKAudienceInteractEmojiPanel.isTargetUserOnline():boolean");
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel
    public List<C05F4> getPanelItems() {
        C05F4 c0cnw;
        C05F4 c0cnv;
        C05F4 c0cnv2;
        ArrayList arrayList = new ArrayList();
        if (!isAnchor() && !C267220ASn.LIZLLL()) {
            arrayList.add(new C0CNK(this, ""));
            User targetUser = getTargetUser();
            if (targetUser != null && targetUser.isFollowing()) {
                c0cnv2 = new C0CNX(this);
            } else {
                c0cnv2 = new C0CNV(this);
            }
            arrayList.add(c0cnv2);
        } else {
            User targetUser2 = getTargetUser();
            if (targetUser2 != null && !targetUser2.isMysteryMan()) {
                arrayList.add(new C0CNK(this, ""));
            }
            if (isSilence()) {
                c0cnw = new C0CNY(this);
            } else {
                c0cnw = new C0CNW(this);
            }
            arrayList.add(c0cnw);
            addGuestCameraOperation(arrayList);
            arrayList.add(new C0CNU(this));
            User targetUser3 = getTargetUser();
            if (targetUser3 != null && !targetUser3.isMysteryMan()) {
                User targetUser4 = getTargetUser();
                if (targetUser4 != null && targetUser4.isFollowing()) {
                    c0cnv = new C0CNX(this);
                } else {
                    c0cnv = new C0CNV(this);
                }
                arrayList.add(c0cnv);
                return arrayList;
            }
        }
        return arrayList;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void silence() {
        String idString;
        String idString2;
        String idString3;
        String idString4;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        String str = "0";
        if (isAnchor()) {
            IBaseUser user = getUserInfo().getUser();
            if (user != null && (idString4 = user.getIdString()) != null) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ != null) {
                    interfaceC316670CMsLIZ.t1(idString4, false);
                }
            }
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 != null && (idString3 = user2.getIdString()) != null) {
                str = idString3;
            }
            C312600C7b.LJFF(str, true);
        } else if (C267220ASn.LIZLLL()) {
            IBaseUser user3 = getUserInfo().getUser();
            if (user3 != null && (idString2 = user3.getIdString()) != null) {
                InterfaceC294550BZq.q2.getClass();
                InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
                if (interfaceC294550BZqLIZ != null) {
                    interfaceC294550BZqLIZ.t1(idString2, false);
                }
            }
            IBaseUser user4 = getUserInfo().getUser();
            if (user4 != null && (idString = user4.getIdString()) != null) {
                str = idString;
            }
            C312600C7b.LJFF(str, true);
        }
        dismiss();
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void unSilence() {
        String idString;
        String idString2;
        String idString3;
        String idString4;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        String str = "0";
        if (isAnchor()) {
            IBaseUser user = getUserInfo().getUser();
            if (user != null && (idString4 = user.getIdString()) != null) {
                InterfaceC316670CMs.r2.getClass();
                InterfaceC316670CMs interfaceC316670CMsLIZ = C316590CMk.LIZ();
                if (interfaceC316670CMsLIZ != null) {
                    interfaceC316670CMsLIZ.s1(idString4, false);
                }
            }
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 != null && (idString3 = user2.getIdString()) != null) {
                str = idString3;
            }
            C312600C7b.LJFF(str, false);
        } else if (C267220ASn.LIZLLL()) {
            IBaseUser user3 = getUserInfo().getUser();
            if (user3 != null && (idString2 = user3.getIdString()) != null) {
                InterfaceC294550BZq.q2.getClass();
                InterfaceC294550BZq interfaceC294550BZqLIZ = C294560BZr.LIZ();
                if (interfaceC294550BZqLIZ != null) {
                    interfaceC294550BZqLIZ.s1(idString2, false);
                }
            }
            IBaseUser user4 = getUserInfo().getUser();
            if (user4 != null && (idString = user4.getIdString()) != null) {
                str = idString;
            }
            C312600C7b.LJFF(str, false);
        }
        dismiss();
    }

    private final void addGuestCameraOperation(List<C05F4> list) {
        if (isSupportCamera(isAnchor(), C0C58.LJIIL().LJJIIZ) && INTERACT_AUDIENCE_SWITCH_CAMERA.INSTANCE.getValue().booleanValue()) {
            C0CNT.LJJJJLL.getClass();
            C0CNT c0cntLIZ = C0CNG.LIZ();
            String str = "";
            boolean zLIZLLL = false;
            if (c0cntLIZ != null) {
                String interactId = getUserInfo().getInteractId();
                if (interactId == null) {
                    interactId = "";
                }
                if (c0cntLIZ.LIZJ(interactId) == 3) {
                    return;
                }
            }
            C0CNT c0cntLIZ2 = C0CNG.LIZ();
            if (c0cntLIZ2 != null) {
                String interactId2 = getUserInfo().getInteractId();
                if (interactId2 != null) {
                    str = interactId2;
                }
                zLIZLLL = c0cntLIZ2.LIZLLL(str);
            }
            list.add(new C0CNE(this, zLIZLLL));
        }
    }

    private final boolean isSupportCamera(boolean z, boolean z2) {
        Integer value;
        if (!z) {
            if (z2 && (value = new SSettingKey<Integer>() { // from class: X.0CAu
            }.getValue()) != null && value.intValue() == 2) {
                return true;
            }
            return false;
        }
        return z2;
    }

    @Override // com.bytedance.android.live.livepkaudience.emoji.BaseInteractEmojiPanel, X.InterfaceC316800CNf
    public void switchCamera(boolean z, boolean z2) {
        String idString;
        String idString2;
        String str;
        if (!isTargetUserOnline()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0c2);
            dismiss();
            return;
        }
        C0CNT.LJJJJLL.getClass();
        C0CNT c0cntLIZ = C0CNG.LIZ();
        if (c0cntLIZ != null) {
            IBaseUser user = getUserInfo().getUser();
            String str2 = "0";
            if (user == null || (idString = user.getIdString()) == null) {
                idString = "0";
            }
            String interactId = getUserInfo().getInteractId();
            String strLJ = "";
            if (interactId == null) {
                interactId = "";
            }
            c0cntLIZ.LIZIZ(idString, !c0cntLIZ.LIZLLL(interactId));
            HashMap map = new HashMap();
            map.put("live_type", "video_live");
            IBaseUser user2 = getUserInfo().getUser();
            if (user2 == null || (idString2 = user2.getIdString()) == null) {
                idString2 = "";
            }
            map.put("to_user_id", idString2);
            String interactId2 = getUserInfo().getInteractId();
            if (interactId2 == null) {
                interactId2 = "";
            }
            if (c0cntLIZ.LIZLLL(interactId2)) {
                str = "on";
            } else {
                str = "off";
            }
            map.put("button_type", str);
            map.put("pk_id", String.valueOf(((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getMultiDataHolder().LJJJJLL()));
            map.put("is_in_pk", ProfileManager.VERSION);
            if (C267220ASn.LIZLLL()) {
                str2 = ProfileManager.VERSION;
            }
            map.put("is_admin", str2);
            if (C267220ASn.LIZLLL()) {
                strLJ = C267220ASn.LJ();
            }
            map.put("admin_id", strLJ);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_audience_connection_user_camera_open_click", map, Room.class);
            dismiss();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LinkPKAudienceInteractEmojiPanel(Context context, DataCenter dataCenter, LinkPlayerInfo userInfo, boolean z) {
        super(context, dataCenter, userInfo, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
    }
}
