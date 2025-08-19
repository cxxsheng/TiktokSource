package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.ChatRoomEnterType;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1837130xnY extends AbstractC1837100xnV {
    public static final /* synthetic */ int R = 0;
    public int N = -1;

    /* renamed from: O, reason: collision with root package name */
    public Map<String, String> f3810O;
    public Map<String, String> P;
    public Function1<? super Boolean, Unit> Q;

    @Override // X.AbstractC1837100xnV
    public final String LLLZZIL() {
        return "enterprise";
    }

    @Override // X.AbstractC1837100xnV
    public final String el1() {
        return "comment_page";
    }

    @Override // X.AbstractC1837100xnV
    public final void ll1() {
    }

    @Override // X.AbstractC1837100xnV
    public final void rl1() {
        String str = this.a;
        int i = this.N;
        Map<String, String> map = this.f3810O;
        C1836790xn0.LIZ.groupJoinEnterpriseVerification(str, i, map).continueWith(this.M, Task.UI_THREAD_EXECUTOR);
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
        c1854550yFe.LJIIZILJ(inviterUserId, string, "click_group_card", "", this.a, "");
    }

    @Override // X.AbstractC1837100xnV
    public final AddGroupMemberParams cl1() throws JSONException, NumberFormatException {
        String inviterUserId;
        GroupVerifyInfo groupVerifyInfo = this.D;
        HashMap mapLIZ = null;
        String ticket = null;
        mapLIZ = null;
        if (groupVerifyInfo != null && (inviterUserId = groupVerifyInfo.getInviterUserId()) != null) {
            long j = Long.parseLong(inviterUserId);
            int i = this.N;
            GroupVerifyInfo groupVerifyInfo2 = this.D;
            if (groupVerifyInfo2 != null) {
                ticket = groupVerifyInfo2.getTicket();
            }
            mapLIZ = C1836420xmP.LIZ(i, j, ticket);
        }
        Map<String, String> map = this.f3810O;
        if (map != null && (mapLIZ instanceof HashMap) && mapLIZ != null) {
            mapLIZ.putAll(map);
        }
        AddGroupMemberParams addGroupMemberParams = new AddGroupMemberParams(this.a);
        addGroupMemberParams.LIZLLL(CollectionsKt__CollectionsJVMKt.listOf(IMUser.Companion.fromUser(C0FQE.LIZIZ())));
        addGroupMemberParams.LJII("EnterpriseViewModel");
        addGroupMemberParams.LJI("enterprise");
        addGroupMemberParams.LIZ(mapLIZ);
        return addGroupMemberParams;
    }

    @Override // X.AbstractC1837100xnV
    public final void kl1() {
        String str;
        String inviterUserId;
        String conversationId;
        String groupType;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        int memberCount = 0;
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            str = "group";
        } else {
            str = "private";
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, String> map = this.P;
        if (map != null) {
            linkedHashMap.putAll(map);
        }
        GroupVerifyInfo groupVerifyInfo = this.D;
        String groupCreateType = null;
        if (groupVerifyInfo != null) {
            inviterUserId = groupVerifyInfo.getInviterUserId();
        } else {
            inviterUserId = null;
        }
        if (conversationLJII != null) {
            memberCount = conversationLJII.getMemberCount();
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
            groupCreateType = groupVerifyInfo4.getGroupCreateType();
        }
        C1854550yFe.LJJLJLI("", inviterUserId, str, conversationId, "", groupType, memberCount, groupCreateType, linkedHashMap);
    }

    @Override // X.AbstractC1837100xnV
    public final EnterChatParamsV2 bl1() throws JSONException {
        String string;
        String str;
        String str2;
        Bundle bundle = this.v;
        String str3 = null;
        if (bundle != null) {
            string = bundle.getString("enter_from");
        } else {
            string = null;
        }
        IMChatExt iMChatExt = new IMChatExt();
        Map<String, String> map = this.P;
        if (map != null) {
            str = map.get("video_id");
        } else {
            str = null;
        }
        iMChatExt.objectId = str;
        JSONObject jSONObject = new JSONObject();
        Map<String, String> map2 = this.P;
        if (map2 != null) {
            str2 = map2.get("component_id");
        } else {
            str2 = null;
        }
        JSONObject jSONObjectPut = jSONObject.put("component_id", str2);
        Map<String, String> map3 = this.P;
        if (map3 != null) {
            str3 = map3.get("component_name");
        }
        iMChatExt.adExtraData = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectPut.put("component_name", str3));
        C0LKR c0lkr = new C0LKR(ChatRoomEnterType.TypeGroup.getIntValue());
        c0lkr.LIZLLL = this.a;
        if (string == null || string.length() == 0) {
            string = "video_comment_link";
        }
        c0lkr.LJI = string;
        EnterChatParamsV2.BusinessExtra businessExtra = new EnterChatParamsV2.BusinessExtra(false, -1, 1.0f, false, 0L, false, -1, null, -1, false, 0, null, 0, -1, false, true, null, null, "", null, null, null, null, null, "", null, 0, null, "", null, null, null, null, 0L, "", null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, false, null, false, false, 0, null, null, null, null, 0, false, -1.0f, false, "", "", null, "", null, false, null, null, null, false, null, null, false, null);
        businessExtra.setEnterFromEnum(8);
        businessExtra.setChatExt(iMChatExt);
        c0lkr.LJIIIIZZ = businessExtra;
        c0lkr.LIZIZ(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("enter_chat_create_group_type", "233")));
        return c0lkr.LIZ();
    }

    @Override // X.AbstractC1837100xnV
    public final void fl1(boolean z) {
        Function1<? super Boolean, Unit> function1 = this.Q;
        if (function1 != null) {
            function1.invoke(Boolean.valueOf(z));
        }
    }

    @Override // X.AbstractC1837100xnV
    public final void pl1(String str) {
        String groupType;
        String str2;
        String str3;
        String str4;
        String str5;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.a);
        ol1(str);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("group_id", this.a);
        String strLIZ = C0FQE.LIZ();
        strLIZ.toString();
        c1849320y7D.LJJIFFI("to_user_id", strLIZ);
        c1849320y7D.LJI(this.E.getValue(), "status");
        GroupVerifyInfo groupVerifyInfo = this.D;
        String groupQuestion = null;
        if (groupVerifyInfo != null) {
            groupType = groupVerifyInfo.getGroupType();
        } else {
            groupType = null;
        }
        c1849320y7D.LJJIFFI("group_type", groupType);
        c1849320y7D.LJI(this.f3806m, "join_allowance");
        Map<String, String> map = this.P;
        if (map != null) {
            str2 = map.get("video_id");
        } else {
            str2 = null;
        }
        c1849320y7D.LJJIFFI("video_id", str2);
        Map<String, String> map2 = this.P;
        if (map2 != null) {
            str3 = map2.get("component_id");
        } else {
            str3 = null;
        }
        c1849320y7D.LJJIFFI("component_id", str3);
        Map<String, String> map3 = this.P;
        if (map3 != null) {
            str4 = map3.get("component_name");
        } else {
            str4 = null;
        }
        c1849320y7D.LJJIFFI("component_name", str4);
        GroupVerifyInfo groupVerifyInfo2 = this.D;
        if (groupVerifyInfo2 != null) {
            groupQuestion = groupVerifyInfo2.getGroupQuestion();
        }
        if (IMExtensionsKt.isNonNullOrEmpty(groupQuestion)) {
            str5 = ProfileManager.VERSION;
        } else {
            str5 = "0";
        }
        c1849320y7D.LJJIFFI("if_with_entry_question", str5);
        c1849320y7D.LJJIFFI("button_name", al1());
        if (conversationLJII != null) {
            c1849320y7D.LJIIZILJ(ConversationExtKt.LJJJJLI(conversationLJII));
        } else {
            c1849320y7D.LJIIZILJ(dl1());
        }
        C1866710yZG.LJFF("group_chat_show_invite", c1849320y7D.builder());
    }

    @Override // X.AbstractC1837100xnV
    public final void hl1(C1837050xnQ c1837050xnQ, FragmentActivity fragmentActivity) {
        String str;
        String str2;
        int i;
        Bundle bundle;
        IIMMainProxy proxy;
        String innerPushEnterFrom;
        String str3 = null;
        if (c1837050xnQ != null) {
            str = c1837050xnQ.LJJJ;
        } else {
            str = null;
        }
        this.f = str;
        if (c1837050xnQ != null) {
            str2 = c1837050xnQ.LJJIZ;
        } else {
            str2 = null;
        }
        this.g = str2;
        if (c1837050xnQ != null) {
            i = c1837050xnQ.LJJI;
        } else {
            i = 0;
        }
        this.c = i;
        if (c1837050xnQ != null) {
            str3 = c1837050xnQ.LJJJJ;
        }
        this.j = str3;
        if (c1837050xnQ != null) {
            Integer num = c1837050xnQ.LIZJ;
            String str4 = c1837050xnQ.LIZLLL;
            Bundle bundle2 = c1837050xnQ.LJFF;
            String str5 = c1837050xnQ.LIZ;
            int i2 = c1837050xnQ.LJIILIIL;
            Map<String, String> map = c1837050xnQ.LJIILJJIL;
            Map<String, String> map2 = c1837050xnQ.LJIILL;
            Function1<? super Boolean, Unit> function1 = c1837050xnQ.LJIILLIIL;
            Map<String, String> map3 = c1837050xnQ.LJIIJJI;
            this.f3807t = num;
            this.u = str4;
            this.a = str5;
            this.N = i2;
            this.f3810O = map;
            this.P = map2;
            this.Q = function1;
            this.z = map3;
            if (bundle2 == null) {
                bundle = new Bundle();
            } else {
                bundle = bundle2;
            }
            if ((bundle2 == null || (innerPushEnterFrom = bundle2.getString("enter_from")) == null) && ((proxy = C1754270vdu.LIZ().getProxy()) == null || (innerPushEnterFrom = proxy.getInnerPushEnterFrom()) == null)) {
                innerPushEnterFrom = "others";
            }
            bundle.putCharSequence("enter_from", innerPushEnterFrom);
            this.v = bundle;
        }
    }
}
