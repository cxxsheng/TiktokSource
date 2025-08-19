package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0xnW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1837110xnW extends AbstractC1837100xnV {
    public static final /* synthetic */ int T = 0;
    public String N;

    /* renamed from: O, reason: collision with root package name */
    public Map<String, String> f3808O;
    public Map<String, String> P;
    public Boolean Q;
    public String R;
    public String S = "";

    public Map<String, String> sl1() {
        return null;
    }

    public Map<String, String> tl1() {
        return null;
    }

    public HashMap<String, String> ul1() {
        return null;
    }

    @Override // X.AbstractC1837100xnV
    public HashMap<String, String> Zk1() {
        Map<String, String> map = this.f3808O;
        if (map != null) {
            return new HashMap<>(map);
        }
        return null;
    }

    @Override // X.AbstractC1837100xnV
    public String LLLZZIL() {
        if (TextUtils.isEmpty(this.d)) {
            return "group_card";
        }
        String str = this.d;
        if (str != null) {
            return str;
        }
        return "";
    }

    public int vl1() {
        if (Intrinsics.areEqual("general_search", this.d)) {
            this.c = 70;
        }
        int i = this.c;
        if (i == 0) {
            return 5;
        }
        return i;
    }

    @Override // X.AbstractC1837100xnV
    public final void ll1() {
        Integer value = this.E.getValue();
        if (value != null) {
            if (value.intValue() == 7819 || value.intValue() == 7821 || value.intValue() == 7840) {
                HashMap map = new HashMap();
                map.put("enter_from", "group_share_card");
                C1866710yZG.LJFF("enter_fans_group_reserve_show", map);
            }
        }
    }

    @Override // X.AbstractC1837100xnV
    public final void ml1() {
        Bundle bundle;
        String string = this.d;
        String inviterUserId = null;
        if (string == null && ((bundle = this.v) == null || (string = bundle.getString("enter_from")) == null)) {
            string = "";
        }
        C1854550yFe c1854550yFe = new C1854550yFe();
        GroupVerifyInfo groupVerifyInfo = this.D;
        if (groupVerifyInfo != null) {
            inviterUserId = groupVerifyInfo.getInviterUserId();
        }
        c1854550yFe.LJIIZILJ(inviterUserId, string, "click_group_card", this.b, this.a, "");
    }

    @Override // X.AbstractC1837100xnV
    public final AddGroupMemberParams cl1() throws JSONException, NumberFormatException {
        HashMap mapLIZ;
        String inviterUserId;
        String ticket;
        GroupVerifyInfo groupVerifyInfo = this.D;
        String str = null;
        if (groupVerifyInfo != null && (inviterUserId = groupVerifyInfo.getInviterUserId()) != null) {
            long j = Long.parseLong(inviterUserId);
            int iVl1 = vl1();
            GroupVerifyInfo groupVerifyInfo2 = this.D;
            if (groupVerifyInfo2 != null) {
                ticket = groupVerifyInfo2.getTicket();
            } else {
                ticket = null;
            }
            mapLIZ = C1836420xmP.LIZ(iVl1, j, ticket);
            if (mapLIZ != null) {
                mapLIZ.put("only_follow_status", ProfileManager.VERSION);
            }
        } else {
            mapLIZ = null;
        }
        Map<String, String> mapSl1 = sl1();
        if (mapSl1 != null && (!mapSl1.isEmpty()) && mapLIZ != null) {
            mapLIZ.putAll(mapSl1);
        }
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(this.a);
        addGroupMemberParams.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(IMUser.Companion.fromUser(C0FQE.LIZIZ())));
        addGroupMemberParams.LJI(LLLZZIL());
        addGroupMemberParams.LJII("ConfirmViewModel");
        Map<String, String> map = this.f3808O;
        if (map != null) {
            str = map.get("token_type");
        }
        addGroupMemberParams.LJIILIIL = str;
        addGroupMemberParams.LIZ(mapLIZ);
        return addGroupMemberParams;
    }

    @Override // X.AbstractC1837100xnV
    public EnterChatParamsV2 bl1() {
        String string;
        Bundle bundle = this.v;
        if (bundle != null) {
            string = bundle.getString("enter_from");
        } else {
            string = null;
        }
        HashMap map = new HashMap();
        Map<String, String> map2 = this.f3808O;
        if (map2 != null) {
            map.putAll(map2);
        }
        map.put("enter_chat_create_group_type", "235");
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
        c0lkr.LIZLLL = this.a;
        if (string == null || string.length() == 0) {
            string = "video_comment_link";
        }
        c0lkr.LJI = string;
        String str = this.S;
        if (str.length() == 0) {
            str = "comment_link";
        }
        c0lkr.LJII = str;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(8);
        businessExtra.setNeedHalfScreen(this.K);
        c0lkr.LJIIIIZZ = businessExtra;
        c0lkr.LIZIZ(map);
        return c0lkr.LIZ();
    }

    @Override // X.AbstractC1837100xnV
    public final void kl1() {
        String str;
        String inviterUserId;
        int memberCount;
        String conversationId;
        String groupType;
        String groupCreateType;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        int memberCount2 = 0;
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        String str2 = this.S;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.f3808O;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        Map<String, String> map2 = this.P;
        if (map2 != null) {
            linkedHashMap.putAll(map2);
        }
        Map<String, String> mapTl1 = tl1();
        if (mapTl1 != null) {
            linkedHashMap.putAll(mapTl1);
        }
        String str3 = this.b;
        GroupVerifyInfo groupVerifyInfo = this.D;
        String groupCreateType2 = null;
        if (groupVerifyInfo != null) {
            inviterUserId = groupVerifyInfo.getInviterUserId();
        } else {
            inviterUserId = null;
        }
        if (conversationLJII != null) {
            memberCount = conversationLJII.getMemberCount();
        } else {
            memberCount = 0;
        }
        GroupVerifyInfo groupVerifyInfo2 = this.D;
        if (groupVerifyInfo2 != null) {
            conversationId = groupVerifyInfo2.getConversationId();
        } else {
            conversationId = null;
        }
        GroupVerifyInfo groupVerifyInfo3 = this.D;
        if (groupVerifyInfo3 != null) {
            groupType = groupVerifyInfo3.getGroupType();
        } else {
            groupType = null;
        }
        GroupVerifyInfo groupVerifyInfo4 = this.D;
        if (groupVerifyInfo4 != null) {
            groupCreateType2 = groupVerifyInfo4.getGroupCreateType();
        }
        C1854550yFe.LJJLJLI(str3, inviterUserId, str, conversationId, str2, groupType, memberCount, groupCreateType2, linkedHashMap);
        String str4 = this.n;
        if (str4 != null) {
            String str5 = this.a;
            if (conversationLJII != null) {
                memberCount2 = conversationLJII.getMemberCount();
            }
            GroupVerifyInfo groupVerifyInfo5 = this.D;
            if (groupVerifyInfo5 == null || (groupCreateType = groupVerifyInfo5.getGroupCreateType()) == null) {
                groupCreateType = "0";
            }
            C1854550yFe.LJJLIIJ(str5, memberCount2, groupCreateType, this.l, this.P, this.e, this.R, str4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0196  */
    @Override // X.AbstractC1837100xnV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pl1(java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1837110xnW.pl1(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8  */
    @Override // X.AbstractC1837100xnV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void hl1(X.C1837050xnQ r4, androidx.fragment.app.FragmentActivity r5) {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1837110xnW.hl1(X.0xnQ, androidx.fragment.app.FragmentActivity):void");
    }

    @Override // X.AbstractC1837100xnV
    public final void il1(Integer num, String confirmBtnText, String joinMethod) {
        String str;
        Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
        Intrinsics.checkNotNullParameter(joinMethod, "joinMethod");
        if (num != null) {
            num.intValue();
            if (num.intValue() == 0 || num.intValue() == 7601 || num.intValue() == 7602) {
                nl1(confirmBtnText, this, joinMethod);
                if (!Intrinsics.areEqual(this.Q, Boolean.TRUE)) {
                    return;
                }
                InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
                Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
                if (conversationLJII != null && conversationLJII.isGroupChat()) {
                    str = "group";
                } else {
                    str = "private";
                }
                C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
                c1849320y7D.LJJIFFI("chat_type", str);
                c1849320y7D.LJJIFFI("enter_group_status", num.toString());
                Map<String, String> map = this.f3808O;
                if (map != null) {
                    for (Map.Entry<String, String> entry : map.entrySet()) {
                        c1849320y7D.LJJIFFI(entry.getKey(), entry.getValue());
                    }
                }
                C1866710yZG.LJFF("send_group_invite_succ", c1849320y7D.builder());
            }
        }
    }
}
