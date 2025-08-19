package X;

import Y.AContinuationS681S0100000_36;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupOwnerInfo;
import com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo;
import com.ss.android.ugc.aweme.im.service.model.AddGroupMemberParams;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.EntryInfo;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0xnV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public abstract class AbstractC1837100xnV extends ViewModel {
    public int A;
    public String B;
    public Throwable C;
    public GroupVerifyInfo D;
    public final MutableLiveData<Integer> E;
    public final MutableLiveData<Boolean> F;
    public final MutableLiveData<Boolean> G;
    public final MutableLiveData<Boolean> H;
    public Long I;

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<Boolean> f3805J;
    public boolean K;
    public Map<String, String> L;
    public final AContinuationS681S0100000_36 M;
    public String a;
    public String b;
    public int c;
    public String d;
    public String e;
    public String f;
    public String g;
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public Integer f3806m;
    public String n;
    public boolean o;
    public boolean p = true;
    public boolean q = true;
    public final TransmitHandler r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Integer f3807t;
    public String u;
    public Bundle v;
    public Map<String, String> w;
    public String x;
    public int y;
    public Map<String, String> z;

    public String LLLZZIL() {
        return "";
    }

    public HashMap<String, String> Zk1() {
        return null;
    }

    public abstract EnterChatParamsV2 bl1();

    public abstract AddGroupMemberParams cl1();

    public String el1() {
        return "chat";
    }

    public void fl1(boolean z) {
    }

    public abstract void hl1(C1837050xnQ c1837050xnQ, FragmentActivity fragmentActivity);

    public abstract void kl1();

    public abstract void ll1();

    public abstract void ml1();

    public abstract void pl1(String str);

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        QmiHandler.removeCallbacksAndMessages2(this.r, null);
        super.onCleared();
    }

    public final boolean gl1() {
        List<EntryInfo> entryLimit;
        GroupVerifyInfo groupVerifyInfo = this.D;
        if (groupVerifyInfo != null && (entryLimit = groupVerifyInfo.getEntryLimit()) != null && (!(entryLimit instanceof Collection) || !entryLimit.isEmpty())) {
            Iterator<T> it = entryLimit.iterator();
            while (it.hasNext()) {
                Integer status = ((EntryInfo) it.next()).getStatus();
                if (status == null || status.intValue() != 1) {
                    return true;
                }
            }
        }
        return false;
    }

    public AbstractC1837100xnV() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "IMBaseEnterGroupViewModel_<init>_handler");
        this.r = transmitHandler;
        this.x = "";
        this.A = -1;
        this.E = new MutableLiveData<>(1);
        this.F = new MutableLiveData<>();
        this.G = new MutableLiveData<>();
        this.H = new MutableLiveData<>();
        this.f3805J = new MutableLiveData<>();
        this.M = new AContinuationS681S0100000_36(this, 32);
    }

    public final Map<String, String> dl1() {
        String groupCategory;
        String groupCreateType;
        String groupTypeNew;
        String conversationId;
        Pair[] pairArr = new Pair[4];
        GroupVerifyInfo groupVerifyInfo = this.D;
        String str = "";
        if (groupVerifyInfo == null || (groupCategory = groupVerifyInfo.getGroupCategory()) == null) {
            groupCategory = "";
        }
        pairArr[0] = TuplesKt.to("group_category", groupCategory);
        GroupVerifyInfo groupVerifyInfo2 = this.D;
        if (groupVerifyInfo2 == null || (groupCreateType = groupVerifyInfo2.getGroupCreateType()) == null) {
            groupCreateType = "";
        }
        pairArr[1] = TuplesKt.to("group_create_type", groupCreateType);
        GroupVerifyInfo groupVerifyInfo3 = this.D;
        if (groupVerifyInfo3 == null || (groupTypeNew = groupVerifyInfo3.getGroupTypeNew()) == null) {
            groupTypeNew = "";
        }
        pairArr[2] = TuplesKt.to("group_create_type_new", groupTypeNew);
        GroupVerifyInfo groupVerifyInfo4 = this.D;
        if (groupVerifyInfo4 != null && (conversationId = groupVerifyInfo4.getConversationId()) != null) {
            str = conversationId;
        }
        pairArr[3] = TuplesKt.to("conversation_id", str);
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str2 = this.e;
        if (str2 != null && str2.length() > 0) {
            mapMutableMapOf.put("enter_method", str2);
        }
        return mapMutableMapOf;
    }

    public void rl1() throws JSONException {
        String str;
        int iIntValue;
        Map<String, String> mapEmptyMap = this.z;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        JSONObject jSONObject = new JSONObject(mapEmptyMap);
        jSONObject.put("group_reserve_v2_ab", "2");
        if (!TextUtils.isEmpty(this.x)) {
            jSONObject.put("inviter_sec_uid", this.x);
        }
        Map<String, String> map = this.z;
        String str2 = "";
        if (map == null || (str = map.get("req_scene")) == null) {
            str = "";
        }
        String str3 = this.u;
        if (str3 != null) {
            str2 = str3;
        }
        Integer num = this.f3807t;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = -1;
        }
        C1836790xn0.LIZ.groupShareVerification(str2, iIntValue, this.a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), this.y, str).continueWith(this.M, Task.UI_THREAD_EXECUTOR);
    }

    public final String al1() {
        Integer value;
        MutableLiveData<Integer> mutableLiveData = this.E;
        if (mutableLiveData != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        boolean zGl1 = gl1();
        if (value == null) {
            return "other";
        }
        if (value.intValue() != 8 && value.intValue() != 0 && value.intValue() != 2 && value.intValue() != 7) {
            if (value.intValue() == 1) {
                if (!zGl1) {
                    return "join";
                }
            } else {
                if (value.intValue() == 4) {
                    return "full_group";
                }
                if (value.intValue() != 9 && value.intValue() != 7826) {
                    if (value.intValue() == 10) {
                        return "applied";
                    }
                    if (value.intValue() != 12 && value.intValue() != 3) {
                        if (value.intValue() != 7822 && value.intValue() != 7824 && value.intValue() != 7823 && value.intValue() != 7825 && value.intValue() != 7606 && value.intValue() != 7821 && value.intValue() != 7840 && value.intValue() != 7841) {
                            return "other";
                        }
                        return "not_qualified";
                    }
                    return "enter_chat";
                }
                if (!zGl1) {
                    return "apply";
                }
            }
            return "not_qualified";
        }
        return "expired";
    }

    public final void ol1(String str) {
        HashMap map = new HashMap();
        Yk1(map);
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("button_name", str);
        InterfaceC1836900xnB interfaceC1836900xnBLIZIZ = C1838840xqJ.LIZIZ.LIZIZ();
        String str3 = this.f;
        if (str3 == null) {
            str3 = "";
        }
        String str4 = this.g;
        if (str4 != null) {
            str2 = str4;
        }
        interfaceC1836900xnBLIZIZ.LIZLLL(str3, str2, map);
    }

    public final void Yk1(Map<String, String> map) {
        String ownerUid;
        String groupCategory;
        String groupTypeNew;
        String groupEntryLimit;
        String string;
        String groupName;
        Integer groupMemberCount;
        GroupOwnerInfo groupOwner;
        String str = this.a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        map.put("conversation_id", str);
        GroupVerifyInfo groupVerifyInfo = this.D;
        if (groupVerifyInfo == null || (groupOwner = groupVerifyInfo.getGroupOwner()) == null || (ownerUid = groupOwner.getOwnerUid()) == null) {
            ownerUid = "";
        }
        map.put("group_owner_user_id", ownerUid);
        GroupVerifyInfo groupVerifyInfo2 = this.D;
        if (groupVerifyInfo2 == null || (groupCategory = groupVerifyInfo2.getGroupCategory()) == null) {
            groupCategory = "";
        }
        map.put("group_category", groupCategory);
        GroupVerifyInfo groupVerifyInfo3 = this.D;
        if (groupVerifyInfo3 == null || (groupTypeNew = groupVerifyInfo3.getGroupTypeNew()) == null) {
            groupTypeNew = "";
        }
        map.put("group_create_type_new", groupTypeNew);
        GroupVerifyInfo groupVerifyInfo4 = this.D;
        if (groupVerifyInfo4 == null || (groupEntryLimit = groupVerifyInfo4.getGroupEntryLimit()) == null) {
            groupEntryLimit = "";
        }
        map.put("group_threshold", groupEntryLimit);
        GroupVerifyInfo groupVerifyInfo5 = this.D;
        if (groupVerifyInfo5 == null || (groupMemberCount = groupVerifyInfo5.getGroupMemberCount()) == null || (string = groupMemberCount.toString()) == null) {
            string = "";
        }
        map.put("group_user_cnt", string);
        GroupVerifyInfo groupVerifyInfo6 = this.D;
        if (groupVerifyInfo6 == null || (groupName = groupVerifyInfo6.getGroupName()) == null) {
            groupName = "";
        }
        map.put("group_name", groupName);
        if (C1748690vUu.LIZ(this.h)) {
            String str3 = this.h;
            if (str3 == null) {
                str3 = "";
            }
            map.put("previous_page", str3);
        }
        if (C1748690vUu.LIZ(this.i)) {
            String str4 = this.i;
            if (str4 == null) {
                str4 = "";
            }
            map.put("last_group_id", str4);
        }
        if (C1748690vUu.LIZ(this.j)) {
            String str5 = this.j;
            if (str5 == null) {
                str5 = "";
            }
            map.put("group_id", str5);
        }
        if (C1748690vUu.LIZ(this.k)) {
            String str6 = this.k;
            if (str6 != null) {
                str2 = str6;
            }
            map.put("room_id", str2);
        }
        Map<String, String> map2 = this.L;
        if (map2 != null) {
            map.putAll(map2);
        }
    }

    public final void jl1(Integer num, String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (num != null && num.intValue() == 19) {
            new C1854550yFe();
            String str = this.a;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LJJIFFI("conversation_id", str);
            c1849320y7D.LJJIFFI("chat_type", "group");
            c1849320y7D.LJJIFFI("status", status);
            C1866710yZG.LJFF("im_group_inner_command_copy_click", c1849320y7D.builder());
        }
    }

    public final void ql1(boolean z, boolean z2) {
        if (z && this.q) {
            this.q = false;
            return;
        }
        if (this.o) {
            return;
        }
        this.o = true;
        MutableLiveData<Boolean> mutableLiveData = this.H;
        Boolean bool = Boolean.TRUE;
        IMExtKt.setValueSafely(mutableLiveData, bool);
        if (this.p || z2) {
            this.f3805J.setValue(bool);
        }
        this.p = false;
        this.I = Long.valueOf(SystemClock.elapsedRealtime());
        rl1();
    }

    public void il1(Integer num, String confirmBtnText, String joinMethod) {
        String str;
        Intrinsics.checkNotNullParameter(confirmBtnText, "confirmBtnText");
        Intrinsics.checkNotNullParameter(joinMethod, "joinMethod");
        if (num != null) {
            num.intValue();
            if (num.intValue() == 0 || num.intValue() == 7601 || num.intValue() == 7602) {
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
                C1866710yZG.LJFF("send_group_invite_succ", c1849320y7D.builder());
                nl1(confirmBtnText, this, joinMethod);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x004a A[PHI: r1
      0x004a: PHI (r1v5 java.lang.String) = (r1v3 java.lang.String), (r1v6 java.lang.String) binds: [B:14:0x0048, B:12:0x0045] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void nl1(java.lang.String r6, X.AbstractC1837100xnV r7, java.lang.String r8) {
        /*
            r5 = this;
            java.lang.String r0 = "confirmBtnText"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "joinMethod"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r4.<init>()
            r5.Yk1(r4)
            java.lang.String r3 = ""
            if (r7 == 0) goto L20
            com.ss.android.ugc.aweme.im.group.impl.business.join.model.GroupVerifyInfo r0 = r7.D
            if (r0 == 0) goto L20
            java.lang.String r1 = r0.getGroupName()
            if (r1 != 0) goto L21
        L20:
            r1 = r3
        L21:
            java.lang.String r0 = "group_name"
            r4.put(r0, r1)
            java.lang.String r0 = "join_group_method"
            r4.put(r0, r8)
            int r0 = r5.c
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "source_type"
            r4.put(r0, r1)
            java.lang.String r0 = "button_name"
            r4.put(r0, r6)
            X.0xqJ r0 = X.C1838840xqJ.LIZIZ
            X.0xnB r2 = r0.LIZIZ()
            if (r7 == 0) goto L47
            java.lang.String r1 = r7.f
            if (r1 != 0) goto L4a
        L47:
            r1 = r3
            if (r7 == 0) goto L4f
        L4a:
            java.lang.String r0 = r7.g
            if (r0 == 0) goto L4f
            r3 = r0
        L4f:
            r2.LIZIZ(r1, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1837100xnV.nl1(java.lang.String, X.0xnV, java.lang.String):void");
    }
}
