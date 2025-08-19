package X;

import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0xnX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837120xnX extends AbstractC1837100xnV {
    public static final /* synthetic */ int R = 0;
    public Function0<Unit> N;

    /* renamed from: O, reason: collision with root package name */
    public Map<String, ? extends Object> f3809O;
    public Map<String, String> P;
    public String Q;

    @Override // X.AbstractC1837100xnV
    public final String LLLZZIL() {
        if (IMExtensionsKt.isNonNullOrEmpty(this.d)) {
            String str = this.d;
            Intrinsics.checkNotNull(str);
            return str;
        }
        return "inner_command";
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
        String string;
        String inviterUserId;
        Bundle bundle = this.v;
        if (bundle == null || (string = bundle.getString("enter_from")) == null) {
            string = "";
        }
        C1854550yFe c1854550yFe = new C1854550yFe();
        GroupVerifyInfo groupVerifyInfo = this.D;
        if (groupVerifyInfo != null) {
            inviterUserId = groupVerifyInfo.getInviterUserId();
        } else {
            inviterUserId = null;
        }
        c1854550yFe.LJIIZILJ(inviterUserId, string, "click_inner_command", "", this.a, "");
    }

    @Override // X.AbstractC1837100xnV
    public final AddGroupMemberParams cl1() throws JSONException, NumberFormatException {
        String inviterUserId;
        Bundle bundle = this.v;
        if (bundle != null) {
            bundle.getString("enter_from");
        }
        GroupVerifyInfo groupVerifyInfo = this.D;
        HashMap mapLIZ = null;
        String ticket = null;
        mapLIZ = null;
        if (groupVerifyInfo != null && (inviterUserId = groupVerifyInfo.getInviterUserId()) != null) {
            long j = Long.parseLong(inviterUserId);
            int i = this.c;
            if (i == 0) {
                i = 2;
            }
            GroupVerifyInfo groupVerifyInfo2 = this.D;
            if (groupVerifyInfo2 != null) {
                ticket = groupVerifyInfo2.getTicket();
            }
            mapLIZ = C1836420xmP.LIZ(i, j, ticket);
        }
        Map<String, String> map = this.w;
        if (map != null && mapLIZ != null) {
            mapLIZ.putAll(map);
        }
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(this.a);
        addGroupMemberParams.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(IMUser.Companion.fromUser(C0FQE.LIZIZ())));
        addGroupMemberParams.LJII("CommandViewModel");
        addGroupMemberParams.LJI(LLLZZIL());
        addGroupMemberParams.LIZ(mapLIZ);
        return addGroupMemberParams;
    }

    @Override // X.AbstractC1837100xnV
    public final EnterChatParamsV2 bl1() {
        String string;
        Bundle bundle = this.v;
        if (bundle != null) {
            string = bundle.getString("enter_from");
        } else {
            string = null;
        }
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
        c0lkr.LIZLLL = this.a;
        if (string == null || string.length() == 0) {
            string = "video_comment_link";
        }
        c0lkr.LJI = string;
        c0lkr.LJII = MiPushCommandMessage.KEY_COMMAND;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(8);
        businessExtra.setNeedHalfScreen(this.K);
        businessExtra.setHalfContainerType(2);
        c0lkr.LJIIIIZZ = businessExtra;
        c0lkr.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_chat_create_group_type", "234")));
        return c0lkr.LIZ();
    }

    @Override // X.AbstractC1837100xnV
    public final void kl1() {
        int memberCount;
        String groupCreateType;
        String str;
        String inviterUserId;
        String conversationId;
        String groupType;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        String str2 = this.a;
        int memberCount2 = 0;
        if (conversationLJII != null) {
            memberCount = conversationLJII.getMemberCount();
        } else {
            memberCount = 0;
        }
        GroupVerifyInfo groupVerifyInfo = this.D;
        if (groupVerifyInfo == null || (groupCreateType = groupVerifyInfo.getGroupCreateType()) == null) {
            groupCreateType = "0";
        }
        C1854550yFe.LJJLIIJ(str2, memberCount, groupCreateType, this.l, this.f3809O, this.e, this.Q, this.n);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.P;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        String str3 = this.b;
        if (str3 == null) {
            str3 = this.a;
        }
        GroupVerifyInfo groupVerifyInfo2 = this.D;
        String groupCreateType2 = null;
        if (groupVerifyInfo2 != null) {
            inviterUserId = groupVerifyInfo2.getInviterUserId();
        } else {
            inviterUserId = null;
        }
        if (conversationLJII != null) {
            memberCount2 = conversationLJII.getMemberCount();
        }
        GroupVerifyInfo groupVerifyInfo3 = this.D;
        if (groupVerifyInfo3 != null) {
            conversationId = groupVerifyInfo3.getConversationId();
        } else {
            conversationId = null;
        }
        GroupVerifyInfo groupVerifyInfo4 = this.D;
        if (groupVerifyInfo4 != null) {
            groupType = groupVerifyInfo4.getGroupType();
        } else {
            groupType = null;
        }
        GroupVerifyInfo groupVerifyInfo5 = this.D;
        if (groupVerifyInfo5 != null) {
            groupCreateType2 = groupVerifyInfo5.getGroupCreateType();
        }
        C1854550yFe.LJJLJLI(str3, inviterUserId, str, conversationId, "", groupType, memberCount2, groupCreateType2, linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x01c2  */
    @Override // X.AbstractC1837100xnV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void pl1(java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1837120xnX.pl1(java.lang.String):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00db  */
    @Override // X.AbstractC1837100xnV
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hl1(X.C1837050xnQ r5, androidx.fragment.app.FragmentActivity r6) {
        /*
            Method dump skipped, instructions count: 252
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1837120xnX.hl1(X.0xnQ, androidx.fragment.app.FragmentActivity):void");
    }
}
