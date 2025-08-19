package X;

import Y.AConsumerS123S0100000_36;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonNetApiUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImTestReduceRecommendSetting;
import com.ss.android.ugc.aweme.im.sdk.setting.IMReduceRecommendOnlySkylightSettings;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImTask;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.ALambdaS509S0200000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0y7r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1849720y7r implements InterfaceC1082580eAX {
    public static final C1849720y7r LIZ = new C1849720y7r();

    public static Set LIZJ() {
        Set<String> stringSet = C1754050vdY.LJ().LIZ.getStringSet("key_reduce_recommend_user_list", null);
        if (stringSet == null) {
            return new LinkedHashSet();
        }
        return stringSet;
    }

    public static Set LIZLLL() {
        Set<String> stringSet = C1754050vdY.LJ().LIZ.getStringSet("key_reduce_recommend_user_list_v2", null);
        if (stringSet == null) {
            return new LinkedHashSet();
        }
        return stringSet;
    }

    public static boolean LJIIIIZZ() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        long j = jCurrentTimeMillis + jLongValue;
        Long lValueOf = Long.valueOf(C1754050vdY.LJ().LIZ.getLong("key_reduce_recommend_last_fetch_time", 0L));
        Intrinsics.checkNotNullExpressionValue(lValueOf, "getReduceRecommendLastFetchTime(...)");
        if (j - lValueOf.longValue() > ((Number) ABImTestReduceRecommendSetting.LIZIZ.getValue()).intValue()) {
            return true;
        }
        return false;
    }

    public static Set LIZIZ(boolean z) {
        if (z && IMReduceRecommendOnlySkylightSettings.LIZ()) {
            return LIZLLL();
        }
        return LIZJ();
    }

    public static void LJ(String str) {
        Set<String> setLIZJ = LIZJ();
        if (setLIZJ.contains(str)) {
            return;
        }
        setLIZJ.add(str);
        C1754050vdY.LJ().LIZ.storeStringSet("key_reduce_recommend_user_list", setLIZJ);
    }

    public static void LJIIJ(String str) {
        Set<String> setLIZJ = LIZJ();
        if (!setLIZJ.contains(str)) {
            return;
        }
        setLIZJ.remove(str);
        C1754050vdY.LJ().LIZ.storeStringSet("key_reduce_recommend_user_list", setLIZJ);
    }

    @Override // X.InterfaceC1082580eAX
    public final void LIZ(final String tag, final List list) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (list == null) {
            return;
        }
        ImTask.callInBackground("ReduceRecommendHelper_logImContractList", new Callable() { // from class: X.02Ic
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String conversationId;
                IMConversation iMConversation;
                IMUser iMUser;
                IMConversation iMConversation2;
                IMContact iMContact;
                String displayName;
                List<Object> list2 = list;
                List<Object> listSubList = list2.subList(0, Math.min(50, list2.size()));
                StringBuilder sb = new StringBuilder("Share panel ");
                sb.append(tag);
                sb.append(' ');
                sb.append(listSubList.size());
                sb.append(" list name ");
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                Iterator<T> it = listSubList.iterator();
                while (true) {
                    String conversationName = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    if ((next instanceof IMUser) && (iMContact = (IMContact) next) != null && (displayName = iMContact.getDisplayName()) != null) {
                        conversationName = displayName;
                    } else if ((next instanceof IMConversation) && (iMConversation2 = (IMConversation) next) != null) {
                        conversationName = iMConversation2.getConversationName();
                    }
                    sb2.append(conversationName);
                    sb2.append('#');
                    arrayList.add(StringBuilderCache.release(sb2));
                }
                sb.append(arrayList);
                sb.append(" list id ");
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSubList, 10));
                for (Object obj : listSubList) {
                    if (!(obj instanceof IMUser) || (iMUser = (IMUser) obj) == null || (conversationId = iMUser.getUid()) == null) {
                        if ((obj instanceof IMConversation) && (iMConversation = (IMConversation) obj) != null) {
                            conversationId = iMConversation.getConversationId();
                        } else {
                            conversationId = null;
                        }
                    }
                    arrayList2.add(conversationId);
                }
                sb.append(arrayList2);
                sb.append(' ');
                IMLog.i(sb.toString());
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJII(int i, String actionType, String str) {
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", actionType);
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJIL(i, "disrecommend_cnt");
        C1866710yZG.LJFF("disrecommend_list", c1849320y7D.builder());
    }

    public static void LJIIIZ(boolean z, IMContact imContact, InterfaceC1849730y7s interfaceC1849730y7s) {
        String uid;
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        if (imContact instanceof IMUser) {
            boolean z2 = false;
            if (z) {
                IMUser iMUser = (IMUser) imContact;
                if (iMUser.getSecUid() != null && iMUser.getUid() != null) {
                    Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                    String uid2 = iMUser.getUid();
                    if (uid2 != null) {
                        LJIIJ(uid2);
                        if (IMReduceRecommendOnlySkylightSettings.LIZ()) {
                            Set<String> setLIZLLL = LIZLLL();
                            if (setLIZLLL.contains(uid2)) {
                                setLIZLLL.remove(uid2);
                                C1754050vdY.LJ().LIZ.storeStringSet("key_reduce_recommend_user_list_v2", setLIZLLL);
                                z2 = true;
                            }
                        }
                        booleanRef.element = z2;
                    }
                    CommonNetApiUtil.LIZ.recoveryReduceRecommendUserRequest(iMUser.getSecUid(), "", "").subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS259S0300000_36(interfaceC1849730y7s, iMUser, booleanRef, 13), 63), new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(iMUser, interfaceC1849730y7s, 61), 63));
                    return;
                }
                return;
            }
            IMUser imUser = (IMUser) imContact;
            Intrinsics.checkNotNullParameter(imUser, "imUser");
            if (imUser.getSecUid() == null || imUser.getUid() == null || (uid = imUser.getUid()) == null || uid.length() == 0) {
                return;
            }
            String uid3 = imUser.getUid();
            if (uid3 != null) {
                LJ(uid3);
            }
            CommonNetApiUtil.LIZ.reduceRecommendUserRequset(imUser.getSecUid(), "", "").subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(interfaceC1849730y7s, imUser, 62), 63), new AConsumerS123S0100000_36((Function1) new ALambdaS509S0200000_36(imUser, interfaceC1849730y7s, 63), 63));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIJJI(com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo r9, java.lang.String r10, com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo r11) {
        /*
            if (r9 == 0) goto L70
            boolean r0 = r9.LIZ()
            if (r0 == 0) goto L70
            java.util.List r0 = r9.LIZIZ()
            if (r0 == 0) goto L70
            X.0vdY r4 = X.C1754050vdY.LJ()
            long r2 = java.lang.System.currentTimeMillis()
            X.0uJY r0 = X.C1730050v0q.LIZ()
            X.14qi r0 = (X.C20433714qi) r0
            java.lang.Long r0 = r0.LIZIZ()
            if (r0 == 0) goto Lda
            long r0 = r0.longValue()
        L26:
            long r2 = r2 + r0
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            com.bytedance.keva.Keva r3 = r4.LIZ
            java.lang.String r2 = "key_reduce_recommend_last_fetch_time"
            long r0 = r0.longValue()
            r3.storeLong(r2, r0)
            java.util.Set r2 = LIZJ()
            int r1 = r2.size()
            java.util.List r0 = r9.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r0 = r0.size()
            if (r1 != r0) goto L58
            java.util.List r0 = r9.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r2.containsAll(r0)
            if (r0 != 0) goto L70
        L58:
            r2.clear()
            java.util.List r0 = r9.LIZIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            r2.addAll(r0)
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "key_reduce_recommend_user_list"
            r1.storeStringSet(r0, r2)
        L70:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r10)
            java.lang.String r0 = " update:"
            r1.append(r0)
            if (r11 == 0) goto Ld8
            java.util.List r2 = r11.LIZIZ()
            if (r2 == 0) goto Ld8
            r3 = 0
            r6 = 0
            r0 = 389(0x185, float:5.45E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r8 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r8 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r8
            r9 = 31
            r4 = r3
            r5 = r3
            r7 = r3
            r10 = r3
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
        L98:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "updateReduceRecommendUidsV2"
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0, r1)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.setting.IMReduceRecommendOnlySkylightSettings.LIZ()
            if (r0 == 0) goto Ld7
            if (r11 == 0) goto Ld7
            java.util.List r3 = r11.LIZIZ()
            if (r3 == 0) goto Ld7
            java.util.Set r2 = LIZLLL()
            int r1 = r2.size()
            int r0 = r3.size()
            if (r1 != r0) goto Lc6
            boolean r0 = r2.containsAll(r3)
            if (r0 != 0) goto Ld7
        Lc6:
            r2.clear()
            r2.addAll(r3)
            X.0vdY r0 = X.C1754050vdY.LJ()
            com.bytedance.keva.Keva r1 = r0.LIZ
            java.lang.String r0 = "key_reduce_recommend_user_list_v2"
            r1.storeStringSet(r0, r2)
        Ld7:
            return
        Ld8:
            r0 = 0
            goto L98
        Lda:
            r0 = 0
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1849720y7r.LJIIJJI(com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo, java.lang.String, com.ss.android.ugc.aweme.im.sdk.relations.core.reduce.ReduceRecommendInfo):void");
    }

    public static void LJFF(String str, String str2, String str3, String str4) {
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (str == null) {
            str = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("to_user_id", str);
        c1849320y7D.LJJIFFI("enter_from", str2);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("chat_type", str4);
        c1849320y7D.LJJIFFI("action_type", null);
        C1866710yZG.LJFF("cancel_disrecommend", c1849320y7D.builder());
    }

    public static void LJI(String str, String enter_method, String str2, String str3, String str4) {
        Intrinsics.checkNotNullParameter(enter_method, "enter_method");
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (str2 == null) {
            str2 = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("to_user_id", str2);
        c1849320y7D.LJJIFFI("enter_from", str);
        c1849320y7D.LJJIFFI("enter_method", enter_method);
        c1849320y7D.LJJIFFI("conversation_id", str3);
        c1849320y7D.LJJIFFI("chat_type", str4);
        C1866710yZG.LJFF("click_disrecommend", c1849320y7D.builder());
    }
}
