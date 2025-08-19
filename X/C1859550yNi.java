package X;

import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.IMMsgTabUIOptExp;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.interact.IMSessionInteract;
import com.ss.android.ugc.aweme.im.sdk.module.session.session.IMBaseSession;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImAbNewReportV3Experiment;
import com.ss.android.ugc.aweme.im.service.model.EnterChatParamsV2;
import com.ss.android.ugc.aweme.im.service.model.IMChatExt;
import com.ss.android.ugc.aweme.im.service.rips.SessionInteract;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yNi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1859550yNi {
    public static final IMBaseSession.Status LJFF(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Message lastMessage = conversation.getLastMessage();
        if (lastMessage == null) {
            return IMBaseSession.Status.SUCCESS;
        }
        if (13 == lastMessage.getMsgType()) {
            return IMBaseSession.Status.SUCCESS;
        }
        IMBaseSession.Status statusLJJJJZ = IMBaseSession.LJJJJZ(lastMessage.getMsgStatus());
        Intrinsics.checkNotNull(statusLJJJJZ);
        return statusLJJJJZ;
    }

    public static final C1860750yPe LJII(boolean z) {
        Integer numValueOf;
        Integer numValueOf2;
        boolean z2;
        if (z) {
            String str = C1720520ulT.LIZ;
            if (C1720520ulT.LIZJ) {
                numValueOf = Integer.valueOf(R.drawable.im_bg_high_priority_cell_ripple_new_v1);
                numValueOf2 = Integer.valueOf(R.color.__res_0x7f0610b4);
            } else {
                numValueOf = Integer.valueOf(R.drawable.im_bg_high_priority_cell_ripple);
                numValueOf2 = Integer.valueOf(R.color.__res_0x7f0610b4);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StickyTopState set stickyTop resId = ");
            sb.append(numValueOf);
            sb.append(" colorId = ");
            sb.append(numValueOf2);
            IMLog.i(StringBuilderCache.release(sb));
            z2 = true;
        } else {
            numValueOf = null;
            numValueOf2 = null;
            z2 = false;
        }
        return new C1860750yPe(z2, false, numValueOf, numValueOf2);
    }

    public static final boolean LJIIIIZZ(Conversation conversation) {
        if (conversation == null || conversation.getLastMessage() == null) {
            return false;
        }
        Message lastMessage = conversation.getLastMessage();
        int msgType = lastMessage.getMsgType();
        if (!lastMessage.isRecalled() && msgType != 1 && msgType != 13 && msgType != 103 && msgType != 121 && msgType != 1017 && msgType != 2000 && msgType != 9992 && msgType != 1001 && msgType != 1002 && msgType != 9995 && msgType != 9996) {
            switch (msgType) {
                case 1006:
                case 1007:
                case 1008:
                case 1009:
                case 1010:
                case 1011:
                case 1012:
                    return false;
                default:
                    switch (msgType) {
                        case 9987:
                        case 9988:
                        case 9989:
                            return false;
                        default:
                            return lastMessage.isSelf();
                    }
            }
        }
        return false;
    }

    public static final Collection<SessionInteract> LIZJ(Collection<? extends SessionInteract> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (C1859830yOA.LJIIIIZZ().k) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : source) {
                SessionInteract sessionInteract = (SessionInteract) obj;
                if (sessionInteract.c > C1859830yOA.LJIIIIZZ().l) {
                    arrayList.add(obj);
                } else {
                    IMLog2.LJIIJ(IMModuleTag.SESSION_LIST, "_filterValidSession", MapsKt__MapsKt.mapOf(TuplesKt.to("sortOrder", Long.valueOf(sessionInteract.c)), TuplesKt.to("cursor", Long.valueOf(C1859830yOA.LJIIIIZZ().l)), TuplesKt.to("conversationId", sessionInteract.a)));
                }
            }
            source = arrayList;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : source) {
            SessionInteract sessionInteract2 = (SessionInteract) obj2;
            if (!(sessionInteract2 instanceof IMSessionInteract) || !C1754270vdu.LJ().shouldBlockFormatEntry(((IMSessionInteract) sessionInteract2).LJIJI())) {
                arrayList2.add(obj2);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (PlatformAbility.LIZIZ.getSocialNotice().LJIIL(((SessionInteract) next).a)) {
                arrayList3.add(next);
            }
        }
        ArrayList arrayList4 = new ArrayList();
        Iterator it2 = arrayList3.iterator();
        while (it2.hasNext()) {
            Object next2 = it2.next();
            SessionInteract sessionInteract3 = (SessionInteract) next2;
            if (!(sessionInteract3 instanceof IMSessionInteract) || !ConversationExtKt.LLIILII(((IMSessionInteract) sessionInteract3).LJIJJ().LIZ)) {
                arrayList4.add(next2);
            }
        }
        return arrayList4;
    }

    public static final int LIZ(int i, boolean z) {
        int i2;
        if (!z) {
            return i;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("check resId ");
        sb.append(i);
        IMLog.i(StringBuilderCache.release(sb));
        String str = C1720520ulT.LIZ;
        if (C1720520ulT.LIZJ) {
            i2 = R.drawable.im_bg_high_priority_cell_ripple_new_v1;
        } else {
            i2 = R.drawable.im_bg_high_priority_cell_ripple;
        }
        if (i != i2) {
            Ensure.ensureNotReachHere(new Exception("sticky res check fail"), "res_check_fail");
            return i2;
        }
        return i;
    }

    public static final String LJI(long j, String str) {
        String createTimeDescriptionForSessionList = TimeUtils.getCreateTimeDescriptionForSessionList(C1740710vI2.LIZJ(), j);
        if (!TextUtils.isEmpty(createTimeDescriptionForSessionList)) {
            if (!TextUtils.isEmpty(str) && !IMMsgTabUIOptExp.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(" · ");
                sb.append(createTimeDescriptionForSessionList);
                return StringBuilderCache.release(sb);
            }
            return createTimeDescriptionForSessionList;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.im.service.model.EnterChatReadStateParams LIZLLL(com.bytedance.im.core.model.Conversation r8, com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel r9) {
        /*
            java.lang.String r0 = "conversation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "readStateViewModel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.im.service.model.EnterChatReadStateParams r4 = new com.ss.android.ugc.aweme.im.service.model.EnterChatReadStateParams
            r4.<init>()
            boolean r0 = LJIIIIZZ(r8)
            if (r0 == 0) goto L58
            java.lang.String r1 = r8.getConversationId()
            com.bytedance.im.core.model.Message r0 = r8.getLastMessage()
            if (r0 == 0) goto L79
            long r6 = r0.getMsgId()
        L23:
            r5 = 0
            if (r1 != 0) goto L66
            r9.getClass()
        L29:
            r2 = r5
        L2a:
            r4.setReaders(r2)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "enterChat cid:"
            r1.append(r0)
            java.lang.String r0 = r8.getConversationId()
            r1.append(r0)
            java.lang.String r0 = " readers:"
            r1.append(r0)
            if (r2 == 0) goto L4c
            int r0 = r2.size()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L4c:
            r1.append(r5)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "ReadState"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
        L58:
            com.bytedance.im.core.model.Message r0 = r8.getLastMessage()
            if (r0 == 0) goto L65
            long r0 = r0.getMsgId()
            r4.setLastMsgId(r0)
        L65:
            return r4
        L66:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.0yNj> r0 = r9.b
            java.lang.Object r3 = r0.get(r1)
            X.0yNj r3 = (X.C1859560yNj) r3
            if (r3 == 0) goto L29
            long r1 = r3.LJ
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L29
            java.util.List<java.lang.Long> r2 = r3.LIZLLL
            goto L2a
        L79:
            r6 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859550yNi.LIZLLL(com.bytedance.im.core.model.Conversation, com.ss.android.ugc.aweme.im.sdk.module.session.RipsSessionListMsgReadStateViewModel):com.ss.android.ugc.aweme.im.service.model.EnterChatReadStateParams");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LJ(com.bytedance.im.core.model.Conversation r6, java.lang.String r7) {
        /*
            java.lang.String r0 = "conversation"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.im.core.model.Message r0 = r6.getLastMessage()
            if (r0 == 0) goto L3d
            com.bytedance.im.core.model.Message r1 = r6.getLastMessage()
            java.util.Map<java.lang.String, java.lang.Boolean> r0 = com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper.LJIIIZ(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L3d
            long r2 = r6.getDraftTime()
            com.bytedance.im.core.model.Message r0 = r6.getLastMessage()
            long r0 = X.C1750780vYH.LIZ(r0)
            long r1 = kotlin.ranges.RangesKt.coerceAtLeast(r2, r0)
            long r5 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJLIL(r6)
            r3 = 0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 <= 0) goto L38
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L38
            r1 = r5
        L38:
            java.lang.String r0 = LJI(r1, r7)
            return r0
        L3d:
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.IMClearMsgExp.LIZ()
            if (r0 == 0) goto L48
            long r1 = r6.getOrderTimestamp()
            goto L38
        L48:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859550yNi.LJ(com.bytedance.im.core.model.Conversation, java.lang.String):java.lang.String");
    }

    public static final void LJIIIZ(long j, Conversation conversation, C0LKR c0lkr, EnterChatParamsV2.BusinessExtra businessExtra, Map<String, String> map, FragmentActivity fragmentActivity, boolean z) {
        String str;
        String strLIZ = C0FQE.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterChatRoomActivity(), curUid: ");
        sb.append(strLIZ);
        IMLog.i("IMSessionData", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual(String.valueOf(j), strLIZ) && z) {
            IMLog.i("IMSessionData", "enterChatRoomActivity(), uid != curUid");
            String str2 = map.get("enter_chat_enter_from");
            if (str2 != null) {
                businessExtra.setEnterFromEnum(0);
                c0lkr.LJI = str2;
            } else {
                c0lkr.LJI = "message";
            }
        }
        new C1854550yFe();
        C1854550yFe.LJJJJIZL((int) conversation.getUnreadCount(), "chat_notice_click");
        RipsSessionListMsgReadStateViewModel ripsSessionListMsgReadStateViewModelYk1 = RipsSessionListMsgReadStateViewModel.Yk1(fragmentActivity);
        Intrinsics.checkNotNull(ripsSessionListMsgReadStateViewModelYk1);
        businessExtra.setEnterChatReadStateParams(LIZLLL(conversation, ripsSessionListMsgReadStateViewModelYk1));
        if (!ImAbNewReportV3Experiment.LIZ()) {
            businessExtra.setPreviousPage("");
        }
        IMChatExt iMChatExt = new IMChatExt();
        iMChatExt.commerceScene = "msg_list";
        businessExtra.setChatExt(iMChatExt);
        c0lkr.LJIIIIZZ = businessExtra;
        HashMap map2 = new HashMap();
        if (ConversationExtKt.LLJJIJI(conversation)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("from_stranger_box", str);
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (!Intrinsics.areEqual("enter_from", key) && !Intrinsics.areEqual("enter_chat_enter_from", key)) {
                map2.put(key, value);
            }
        }
        map2.putAll(map);
        c0lkr.LIZIZ(map2);
        C1754270vdu.LIZIZ().LJJLIIIJJI(fragmentActivity, c0lkr.LIZ(), null);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x018b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(com.bytedance.im.core.model.Conversation r92, java.util.Map<java.lang.String, java.lang.String> r93, androidx.fragment.app.FragmentActivity r94, int r95, com.ss.android.ugc.aweme.im.service.model.IMUser r96, int r97, android.view.View r98) {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1859550yNi.LIZIZ(com.bytedance.im.core.model.Conversation, java.util.Map, androidx.fragment.app.FragmentActivity, int, com.ss.android.ugc.aweme.im.service.model.IMUser, int, android.view.View):void");
    }
}
