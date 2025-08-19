package X;

import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.module.digg.MultEmojiStruct;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0v3T, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731680v3T {
    public static final C1731680v3T LIZ = new C1731680v3T();
    public static final Map<String, C1731700v3V> LIZIZ = new LinkedHashMap();
    public static C1731700v3V LIZJ;

    public static C1731700v3V LJ(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Map<String, C1731700v3V> map = LIZIZ;
        C1731700v3V c1731700v3V = (C1731700v3V) ((LinkedHashMap) map).get(conversationId);
        if (c1731700v3V == null) {
            C1731700v3V c1731700v3V2 = new C1731700v3V();
            map.put(conversationId, c1731700v3V2);
            return c1731700v3V2;
        }
        return c1731700v3V;
    }

    public final void LJIILIIL(Message message) {
        if (message != null) {
            long index = message.getIndex();
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            LJIIJJI(index, conversationId);
        }
    }

    public final void LJIILJJIL(Message message) {
        if (message != null) {
            long index = message.getIndex();
            String conversationId = message.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            LJIIL(index, conversationId);
        }
    }

    public static void LIZ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        long index = msg.getIndex();
        String conversationId = msg.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        if (index == LJ(conversationId).LJFF) {
            String conversationId2 = msg.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
            LIZIZ(conversationId2, true);
        }
    }

    public static void LIZJ(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        String conversationId = msg.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1731700v3V c1731700v3VLJ = LJ(conversationId);
        if (!msg.isRecalled() && !msg.isSelf()) {
            c1731700v3VLJ.LJFF = msg.getIndex();
            c1731700v3VLJ.LJII = msg;
            c1731700v3VLJ.LIZ = true;
            c1731700v3VLJ.LJI = 2;
        }
    }

    public static boolean LJI(Message message) {
        List<LocalPropertyItem> list;
        C1731720v3X.LIZ.getClass();
        MultEmojiStruct multEmojiStructLIZLLL = C1731720v3X.LIZJ.LIZLLL();
        Map<String, List<LocalPropertyItem>> propertyItemListMap = message.getPropertyItemListMap();
        if (propertyItemListMap == null || (list = propertyItemListMap.get(multEmojiStructLIZLLL.getKey())) == null) {
            return false;
        }
        for (Object obj : list) {
            Long l = ((LocalPropertyItem) obj).uid;
            long jLIZLLL = C568800MCl.LIZLLL();
            if (l != null && l.longValue() == jLIZLLL) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(com.bytedance.im.core.model.Message r9) {
        /*
            java.lang.String r0 = "curMessage"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = r9.getConversationId()
            java.lang.String r6 = "getConversationId(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            X.0v3V r5 = LJ(r0)
            android.app.Activity r3 = X.C1740710vI2.LJ()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            r8 = 0
            if (r0 == 0) goto L1f
            androidx.core.app.ComponentActivity r3 = (androidx.core.app.ComponentActivity) r3
            if (r3 != 0) goto L2b
        L1f:
            com.bytedance.ies.ugc.aha.util.component.ActivityUtil r0 = com.bytedance.ies.ugc.aha.util.component.ActivityUtil.INSTANCE
            android.app.Activity r3 = r0.LIZIZ()
            boolean r0 = r3 instanceof androidx.fragment.app.FragmentActivity
            if (r0 == 0) goto Lb7
            androidx.core.app.ComponentActivity r3 = (androidx.core.app.ComponentActivity) r3
        L2b:
            r1 = -1
            if (r3 == 0) goto Lba
            androidx.lifecycle.Lifecycle r4 = r3.getLifecycle()
            X.0v3U r3 = new X.0v3U
            java.lang.String r0 = r9.getConversationId()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r6)
            r3.<init>(r0)
            r4.addObserver(r3)
            r4 = 1
            r3 = 0
            LIZLLL(r5, r4, r3)
            X.0v3W r0 = r5.LIZIZ
            r6 = 0
            r0.LIZIZ = r6
            r0.LIZJ = r6
            r0.LIZ = r6
            r0.LIZLLL = r3
            boolean r0 = r9.isSelf()
            if (r0 != 0) goto L89
            int r6 = r9.getMsgType()
            r0 = 83
            if (r6 == r0) goto L89
            boolean r0 = LJI(r9)
            if (r0 != 0) goto L89
            X.14qf r6 = X.C1723450uqC.LIZ()
            java.lang.String r0 = r9.getConversationId()
            com.bytedance.im.core.model.Conversation r6 = r6.LJII(r0)
            com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LIZ
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager.LJLJLJ(r6)
            if (r0 == 0) goto L89
            java.lang.String r0 = "BackMediaReplyManager"
            com.ss.android.ugc.aweme.im.service.model.IMUser r0 = com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt.LJIJJLI(r6, r0)
            if (r0 == 0) goto L95
            boolean r0 = r0.isEnterpriseIMMenuPermission()
            if (r0 != r4) goto L95
        L89:
            java.lang.String r0 = "can not show"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            r5.LJFF = r1
            r5.LJII = r8
        L92:
            r5.LIZ = r3
            return
        L95:
            long r0 = r9.getIndex()
            r5.LJFF = r0
            r5.LJII = r9
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "clickMsgIndex = "
            r2.append(r0)
            long r0 = r5.LJFF
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            r5.LIZJ = r3
            r5.LJIIIIZZ = r4
            goto L92
        Lb7:
            r3 = r8
            goto L2b
        Lba:
            r5.LJFF = r1
            r5.LJII = r8
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1731680v3T.LJFF(com.bytedance.im.core.model.Message):void");
    }

    public static boolean LJII(Message message) {
        long createdAt;
        if (message == null || message.isSelf()) {
            return false;
        }
        String conversationId = message.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
        C1731700v3V c1731700v3VLJ = LJ(conversationId);
        if (message.getMsgType() == 108) {
            if (message.isRecalled() || !C1732790v5G.LJIIIIZZ(message)) {
                return false;
            }
            if (c1731700v3VLJ.LJFF == message.getIndex()) {
                c1731700v3VLJ.LIZ = true;
                return true;
            }
            if (!c1731700v3VLJ.LIZ && !c1731700v3VLJ.LJ) {
                c1731700v3VLJ.LJFF = message.getIndex();
                c1731700v3VLJ.LJII = message;
                c1731700v3VLJ.LIZ = true;
                c1731700v3VLJ.LJI = 1;
                return true;
            }
            Message message2 = c1731700v3VLJ.LJII;
            if (message2 != null && message2.getMsgType() == 108 && 1 >= c1731700v3VLJ.LJI) {
                long createdAt2 = message.getCreatedAt();
                Message message3 = c1731700v3VLJ.LJII;
                if (message3 != null) {
                    createdAt = message3.getCreatedAt();
                } else {
                    createdAt = 0;
                }
                if (createdAt2 > createdAt && c1731700v3VLJ.LIZ) {
                    LIZLLL(c1731700v3VLJ, true, false);
                    c1731700v3VLJ.LJFF = message.getIndex();
                    c1731700v3VLJ.LJII = message;
                    c1731700v3VLJ.LIZ = true;
                    c1731700v3VLJ.LJI = 1;
                    return true;
                }
            }
        } else if (CommonExtKt.LJIJ(message)) {
            if (!message.isRecalled() && !message.isDeleted() && !message.isSelf()) {
                if (CommonExtKt.LJIILIIL(message)) {
                    IMLog.i("changeReplyButton has changed");
                    return false;
                }
                Object obj = C581660Mkr.LIZ;
                return true;
            }
            IMLog.i("changeReplyButton msg is not enable");
            return false;
        }
        long index = message.getIndex();
        long j = c1731700v3VLJ.LJFF;
        if (index != j || c1731700v3VLJ.LIZLLL != j) {
            return false;
        }
        if (LJI(message) || message.isRecalled() || CommonExtKt.LJJJLL(message)) {
            c1731700v3VLJ.LIZ = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isShowReplay = ");
        sb.append(c1731700v3VLJ.LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        boolean z = c1731700v3VLJ.LIZ;
        if (z) {
            c1731700v3VLJ.LJI = 2;
        }
        return z;
    }

    public static void LIZIZ(String conversationId, boolean z) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1731700v3V c1731700v3VLJ = LIZJ;
        if (c1731700v3VLJ == null) {
            c1731700v3VLJ = LJ(conversationId);
        }
        LIZLLL(c1731700v3VLJ, z, true);
        if (LIZJ == null && !z) {
            LIZIZ.remove(conversationId);
        } else {
            c1731700v3VLJ.LJFF = -1L;
            c1731700v3VLJ.LJII = null;
            c1731700v3VLJ.LJ = true;
            c1731700v3VLJ.LIZ = false;
        }
        LIZJ = null;
    }

    public static boolean LJIIIIZZ(Boolean bool, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1731700v3V c1731700v3VLJ = LJ(conversationId);
        if (c1731700v3VLJ.LJII != null) {
            return true;
        }
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C1731710v3W c1731710v3W = c1731700v3VLJ.LIZIZ;
            if (c1731710v3W.LIZLLL && c1731710v3W.LIZIZ > 5000) {
                return true;
            }
            return false;
        }
        C1731710v3W c1731710v3W2 = c1731700v3VLJ.LIZIZ;
        if (c1731710v3W2.LIZLLL && c1731710v3W2.LIZJ > 5000) {
            return true;
        }
        return false;
    }

    public static void LJIIJ(String conversationId, List list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((Message) it.next()).getMsgType() == 108) {
                    LJ(conversationId).LJ = false;
                    return;
                }
            }
        }
    }

    public static void LJIIJJI(long j, String str) {
        C1731700v3V c1731700v3VLJ = LJ(str);
        if (j == c1731700v3VLJ.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msgIndex = ");
            sb.append(j);
            IMLog.i(StringBuilderCache.release(sb));
            c1731700v3VLJ.LIZJ = true;
        }
    }

    public static void LJIIL(long j, String str) {
        C1731700v3V c1731700v3VLJ = LJ(str);
        if (j == c1731700v3VLJ.LJFF) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("msgIndex = ");
            sb.append(j);
            IMLog.i(StringBuilderCache.release(sb));
            C1731710v3W c1731710v3W = c1731700v3VLJ.LIZIZ;
            c1731710v3W.LIZIZ = 0L;
            c1731710v3W.LIZJ = 0L;
            c1731710v3W.LIZ = System.currentTimeMillis();
            c1731710v3W.LIZLLL = true;
        }
    }

    public static void LIZLLL(C1731700v3V c1731700v3V, boolean z, boolean z2) {
        Function2<? super Long, ? super Boolean, Unit> function2;
        if (z && (function2 = c1731700v3V.LJIIIZ) != null) {
            function2.invoke(Long.valueOf(c1731700v3V.LJFF), Boolean.valueOf(z2));
        }
        c1731700v3V.LJIIIZ = null;
    }

    public static void LJIIIZ(long j, long j2, String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C1731700v3V c1731700v3VLJ = LJ(conversationId);
        c1731700v3VLJ.LIZLLL = j2;
        if (j != j2 && j == c1731700v3VLJ.LJFF) {
            C1731710v3W c1731710v3W = c1731700v3VLJ.LIZIZ;
            long j3 = 0;
            if (c1731710v3W.LIZLLL && c1731710v3W.LIZ != 0) {
                c1731710v3W.LIZJ = (c1731710v3W.LIZIZ + System.currentTimeMillis()) - c1731710v3W.LIZ;
                c1731710v3W.LIZ = 0L;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isPlayCompleted = ");
            sb.append(c1731700v3VLJ.LIZJ);
            sb.append(' ');
            C1731710v3W c1731710v3W2 = c1731700v3VLJ.LIZIZ;
            if (c1731710v3W2.LIZLLL) {
                j3 = c1731710v3W2.LIZJ;
            }
            sb.append(j3);
            IMLog.LIZ(StringBuilderCache.release(sb));
            if (c1731700v3VLJ.LIZJ || LJIIIIZZ(Boolean.FALSE, conversationId)) {
                c1731700v3VLJ.LIZ = true;
            }
            c1731700v3VLJ.LIZJ = false;
        }
    }
}
