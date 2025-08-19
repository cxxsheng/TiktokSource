package X;

import android.text.TextUtils;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.im.abtest.IMReadStateDisplayPvExp;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0uPQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1706850uPQ {
    public static final Integer[] LIZ = {1, 1006, 1013, 1008, 15, 1001, 1002, 1004, 9995, 101, 103, 1010};

    public static Message LIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Message message = (Message) list.get(i);
                if (!message.isDeleted() && !ArraysKt___ArraysKt.contains(LIZ, Integer.valueOf(message.getMsgType())) && !LJ(message)) {
                    return message;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.bytedance.im.core.model.Message r4) {
        /*
            r3 = 1
            r2 = 0
            if (r4 == 0) goto L38
            int r1 = r4.getMsgType()
            r0 = 110(0x6e, float:1.54E-43)
            if (r1 != r0) goto L31
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ABReadStatusLabelFilter.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2f
            java.lang.Class<com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent> r0 = com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent.class
            java.lang.Object r0 = com.ss.android.ugc.aweme.im.compatible.CommonExtKt.LJJJZ(r4, r0, r3)
            com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent r0 = (com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent) r0
            if (r0 == 0) goto L2d
            java.lang.Boolean r0 = r0.isSystemType()
        L28:
            boolean r0 = X.C098S.LIZIZ(r0)
            return r0
        L2d:
            r0 = 0
            goto L28
        L2f:
            if (r4 == 0) goto L38
        L31:
            boolean r0 = X.C1709040uSx.LJIILL(r4)
            if (r0 != r3) goto L38
            return r3
        L38:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1706850uPQ.LJ(com.bytedance.im.core.model.Message):boolean");
    }

    public static Message LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        if (!list.isEmpty()) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Message message = (Message) list.get(i);
                if (message.isSelf() && !message.isDeleted() && !ArraysKt___ArraysKt.contains(LIZ, Integer.valueOf(message.getMsgType())) && !LJ(message)) {
                    return message;
                }
            }
            return null;
        }
        return null;
    }

    public static boolean LJFF(Boolean bool, IMUser iMUser) {
        boolean z;
        User userLIZ;
        if (iMUser != null && iMUser.getFollowStatus() == 2) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && !z && ((iMUser == null || !iMUser.isBusinessAccount()) && ((userLIZ = C1857550yKU.LIZ()) == null || !userLIZ.isBusinessAccount()))) {
            return true;
        }
        return false;
    }

    public static void LIZJ(String scene, String isGroup) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(isGroup, "isGroup");
        if (!((C967110bAI) IMReadStateDisplayPvExp.LIZIZ.getValue()).LIZIZ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("yyyyyyyyyyyy mob read scene ");
        sb.append(scene);
        sb.append(' ');
        sb.append(isGroup);
        IMLog.LIZ(StringBuilderCache.release(sb));
        C1866710yZG.LJFF("im_read_state_displayed", MapsKt__MapsKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, scene), TuplesKt.to("type", isGroup)));
    }

    public static void LIZLLL(final View view, String str) {
        final Conversation conversationLJII;
        try {
            Lazy lazy = IMReadStateDisplayPvExp.LIZIZ;
            if (!((C967110bAI) lazy.getValue()).LIZIZ() || view == null || str == null || (conversationLJII = C1723450uqC.LIZ().LJII(str)) == null) {
                return;
            }
            Message lastMessage = conversationLJII.getLastMessage();
            if (lastMessage != null && C539450Kyy.LIZLLL(lastMessage)) {
                return;
            }
            if (conversationLJII.isGroupChat()) {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0uPO
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (IMExtKt.LJIIIIZZ(view)) {
                            C1706850uPQ.LIZJ("msg", ProfileManager.VERSION);
                        }
                    }
                }, ((C967110bAI) lazy.getValue()).LIZ());
            } else {
                TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.0uPP
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (IMExtKt.LJIIIIZZ(view)) {
                            Conversation conversation = conversationLJII;
                            if (C1706850uPQ.LJII(null, conversation, "tab", conversation.getLastMessage())) {
                                C1706850uPQ.LIZJ("msg", "0");
                            }
                        }
                    }
                }, ((C967110bAI) lazy.getValue()).LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.rea21.rea22", "mreasta1dis1fotab", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static boolean LJI(List list, List cacheReadUids) {
        Intrinsics.checkNotNullParameter(cacheReadUids, "cacheReadUids");
        if (list == null || list.isEmpty() || cacheReadUids.isEmpty() || list.size() != cacheReadUids.size()) {
            return true;
        }
        Iterator it = cacheReadUids.iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (!list.contains(Long.valueOf(((Number) it.next()).longValue()))) {
                z = true;
            }
        }
        return z;
    }

    public static boolean LJII(SessionInfo sessionInfo, Conversation conversation, String from, Message message) {
        String conversationId;
        Intrinsics.checkNotNullParameter(from, "from");
        if (message == null || C539450Kyy.LIZLLL(message)) {
            return false;
        }
        if (sessionInfo == null || (conversationId = sessionInfo.getConversationId()) == null) {
            conversationId = message.getConversationId();
        }
        if (conversation == null && (conversation = C1723450uqC.LIZ().LJII(conversationId)) == null) {
            return false;
        }
        try {
            String localKV = conversation.getLocalKV("KEY_ALL_READ_INDEX_FOR_QPS_MOB");
            if (!TextUtils.isEmpty(localKV)) {
                Intrinsics.checkNotNull(localKV);
                if (Long.parseLong(localKV) >= message.getOrderIndex()) {
                    return false;
                }
            }
            String conversationId2 = conversation.getConversationId();
            if (conversationId2 == null) {
                conversationId2 = "";
            }
            C1754620veT.LIZ(conversationId2).LJIJI("KEY_ALL_READ_INDEX_FOR_QPS_MOB", String.valueOf(message.getOrderIndex()));
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.rea21.rea22", "trucon3alordind", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
