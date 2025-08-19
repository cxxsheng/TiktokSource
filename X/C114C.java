package X;

import com.bytedance.apm.ApmAgent;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.PublishRemindInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* renamed from: X.114C, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C114C {
    public static final C114C LIZ = new C114C();

    public static String LJ(Aweme aweme) {
        String requestId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("logid: ");
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        if (aweme != null) {
            requestId = aweme.getRequestId();
        } else {
            requestId = null;
        }
        sb.append(c882420Ycn.LIZIZ(requestId));
        return StringBuilderCache.release(sb);
    }

    public static Map LIZJ(List list, C114J c114j) {
        if (list == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        if (!RelationService.INSTANCE.appArchService().LIZLLL()) {
            return MapsKt__MapsKt.emptyMap();
        }
        return C114I.LIZIZ.LIZ(list, c114j);
    }

    public static boolean LIZLLL(int i, Aweme aweme) {
        boolean z;
        String uid;
        boolean z2;
        User author;
        PublishRemindInfo publishRemindInfo;
        User curUser = AccountProxyService.userService().getCurUser();
        if (i == 7) {
            z = true;
        } else {
            z = false;
        }
        if (aweme != null && curUser != null && !C1975207hj.LIZ(aweme) && !aweme.isAd() && aweme.getAuthor() != null && aweme.getStatus() != null) {
            User author2 = aweme.getAuthor();
            if (author2 != null) {
                uid = author2.getUid();
            } else {
                uid = null;
            }
            if (!Intrinsics.areEqual(uid, curUser.getUid())) {
                User author3 = aweme.getAuthor();
                if (author3 != null && (author3.isBlock || author3.isBlocked())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2 && !z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Feed过滤、拉黑用户消费、aid ");
                    sb.append(aweme.getAid());
                    sb.append(";当前用户uid ");
                    sb.append(curUser.getUid());
                    sb.append(' ');
                    sb.append(LJ(aweme));
                    LJI(i, 1, StringBuilderCache.release(sb));
                    return true;
                }
                if (aweme.isDelete()) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Aweme 被删除 aid ");
                    sb2.append(aweme.getAid());
                    sb2.append(";当前用户uid ");
                    sb2.append(curUser.getUid());
                    sb2.append(' ');
                    sb2.append(LJ(aweme));
                    LJI(i, 8, StringBuilderCache.release(sb2));
                    return true;
                }
                User author4 = aweme.getAuthor();
                if (author4 != null && (publishRemindInfo = author4.publishRemindInfo) != null && (publishRemindInfo.banType == 1 || publishRemindInfo.banType == 18 || publishRemindInfo.banType == 19)) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("作者被封禁、aid ");
                    sb3.append(aweme.getAid());
                    sb3.append(";当前用户uid ");
                    sb3.append(curUser.getUid());
                    sb3.append(' ');
                    sb3.append(LJ(aweme));
                    LJI(i, 7, StringBuilderCache.release(sb3));
                    return true;
                }
                User author5 = aweme.getAuthor();
                if (author5 != null && author5.userDeleted) {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("作者账号注销、aid ");
                    sb4.append(aweme.getAid());
                    sb4.append(";当前用户uid ");
                    sb4.append(curUser.getUid());
                    sb4.append(' ');
                    sb4.append(LJ(aweme));
                    LJI(i, 7, StringBuilderCache.release(sb4));
                    return true;
                }
                User author6 = aweme.getAuthor();
                if (author6 != null && author6.isSecret() && (author = aweme.getAuthor()) != null && author.getFollowStatus() == 0) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Feed过滤、私密账号公开视频被非粉丝消费、aid ");
                    sb5.append(aweme.getAid());
                    sb5.append(";当前用户uid ");
                    sb5.append(curUser.getUid());
                    sb5.append(' ');
                    sb5.append(LJ(aweme));
                    LJI(i, 4, StringBuilderCache.release(sb5));
                    return true;
                }
                PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                if (privacyPermissionService.LJIIJJI(aweme)) {
                    User author7 = aweme.getAuthor();
                    if (author7 == null || author7.getFollowStatus() == 2 || (AccountProxyService.userService().getCurUser() != null && Intrinsics.areEqual(AccountProxyService.userService().getCurUser().getUid(), author7.getUid()))) {
                        return false;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Feed过滤、朋友可见视频被非朋友消费、aid ");
                    sb6.append(aweme.getAid());
                    sb6.append(";当前用户uid ");
                    sb6.append(curUser.getUid());
                    sb6.append(' ');
                    sb6.append(LJ(aweme));
                    LJI(i, 2, StringBuilderCache.release(sb6));
                    return true;
                }
                if (privacyPermissionService.LIZ(aweme)) {
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("Feed过滤、私密视频被消费、aid ");
                    sb7.append(aweme.getAid());
                    sb7.append(";当前用户uid ");
                    sb7.append(curUser.getUid());
                    sb7.append(' ');
                    sb7.append(LJ(aweme));
                    LJI(i, 3, StringBuilderCache.release(sb7));
                    return true;
                }
            }
        }
        return false;
    }

    public static void LJI(int i, int i2, String str) {
        LJFF(i, i2, "awe_privacy_function_legacy_check", str);
    }

    public static void LIZIZ(InterfaceC1921550zzi interfaceC1921550zzi, String str, final Function2 function2) {
        Integer size;
        Integer size2;
        int iIntValue;
        String authorUid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start filterFeed monitorType:");
        final int i = 6;
        sb.append(6);
        sb.append(" size:");
        ArrayList arrayList = null;
        if (interfaceC1921550zzi != null) {
            size = interfaceC1921550zzi.size();
        } else {
            size = null;
        }
        sb.append(size);
        StringBuilderCache.release(sb);
        if (interfaceC1921550zzi != null && (size2 = interfaceC1921550zzi.size()) != null) {
            int iIntValue2 = size2.intValue();
            List<Aweme> awemeList = interfaceC1921550zzi.getAwemeList();
            if (awemeList != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(awemeList, 10));
                for (Aweme aweme : awemeList) {
                    if (aweme != null) {
                        authorUid = aweme.getAuthorUid();
                    } else {
                        authorUid = null;
                    }
                    arrayList2.add(authorUid);
                }
                arrayList = arrayList2;
            }
            final Map mapLIZJ = LIZJ(arrayList, C21019085e.LIZIZ("homepage_familiar"));
            interfaceC1921550zzi.LJJIL(new Function2<Integer, Aweme, Boolean>() { // from class: com.ss.android.ugc.aweme.privacy.utils.PrivacyUtil$filterFeed$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(2);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x003c  */
                @Override // kotlin.jvm.functions.Function2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ java.lang.Boolean invoke(java.lang.Integer r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
                    /*
                        r6 = this;
                        java.lang.Number r7 = (java.lang.Number) r7
                        int r5 = r7.intValue()
                        com.ss.android.ugc.aweme.feed.model.Aweme r8 = (com.ss.android.ugc.aweme.feed.model.Aweme) r8
                        r0 = 65280(0xff00, float:9.1477E-41)
                        r4 = 1
                        if (r5 != r0) goto L41
                        int r0 = r2
                        boolean r0 = X.C114C.LIZLLL(r0, r8)
                        if (r0 == 0) goto L41
                        r3 = 1
                    L17:
                        int r1 = r2
                        r0 = 6
                        if (r1 != r0) goto L3e
                        java.lang.String r1 = "homepage_familiar"
                    L1e:
                        java.util.Map<java.lang.String, java.util.List<java.lang.String>> r0 = r3
                        boolean r2 = X.C114C.LIZ(r8, r1, r0, r3)
                        if (r3 != 0) goto L28
                        if (r2 == 0) goto L3c
                    L28:
                        kotlin.jvm.functions.Function2<java.lang.Integer, com.ss.android.ugc.aweme.feed.model.Aweme, kotlin.Unit> r1 = r4
                        if (r1 == 0) goto L33
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r5)
                        r1.invoke(r0, r8)
                    L33:
                        if (r3 != 0) goto L37
                        if (r2 == 0) goto L3c
                    L37:
                        java.lang.Boolean r0 = java.lang.Boolean.valueOf(r4)
                        return r0
                    L3c:
                        r4 = 0
                        goto L37
                    L3e:
                        java.lang.String r1 = ""
                        goto L1e
                    L41:
                        r3 = 0
                        goto L17
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.privacy.utils.PrivacyUtil$filterFeed$1.invoke(java.lang.Object, java.lang.Object):java.lang.Object");
                }
            });
            Integer size3 = interfaceC1921550zzi.size();
            if (size3 != null) {
                iIntValue = size3.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue == 0) {
                if (iIntValue2 != 0) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("logId:");
                    sb2.append(str);
                    sb2.append(" originSize:");
                    sb2.append(iIntValue2);
                    LJFF(4, 2, "awe_privacy_filter", StringBuilderCache.release(sb2));
                    return;
                }
                return;
            }
            if (iIntValue >= iIntValue2) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("logId:");
            sb3.append(str);
            sb3.append(" originSize:");
            sb3.append(iIntValue2);
            sb3.append(" 过滤后size:");
            sb3.append(iIntValue);
            LJFF(4, 1, "awe_privacy_filter", StringBuilderCache.release(sb3));
        }
    }

    public static void LJFF(int i, int i2, String event, String str) {
        Intrinsics.checkNotNullParameter(event, "event");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("type", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("errorCode", Integer.valueOf(i2));
        eventJsonBuilderNewBuilder.addValuePair("errorMsg", str);
        ApmAgent.monitorStatusAndEvent(event, 1, eventJsonBuilderNewBuilder.build(), null, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                type: ");
        sb.append(i);
        sb.append("\n                errorCode:");
        sb.append(i2);
        sb.append("\n                errMsg: ");
        sb.append(str);
        sb.append("\n            ");
        CrashlyticsWrapper.log("privacyMap", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
    }

    public static boolean LIZ(Aweme aweme, String str, Map map, boolean z) {
        if (str.length() == 0 || aweme == null || !C381570Equ.LIZIZ.LIZLLL()) {
            return false;
        }
        boolean zContainsKey = map.containsKey(aweme.getAuthorUid());
        C114I c114i = C114I.LIZIZ;
        c114i.LJ(new C114H(str, aweme.getAuthor(), null, aweme.getAid(), z, zContainsKey, (List) map.get(aweme.getAuthorUid()), 4));
        if (c114i.LIZIZ(str)) {
            if (ABManager.getInstance().getBooleanValue(true, "enable_privacy_double_check", 31744, false)) {
                List list = (List) map.get(aweme.getAuthorUid());
                if (list == null) {
                    return false;
                }
                C381700Er7 c381700Er7 = C381700Er7.LIZIZ;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C382110Erm((String) it.next(), new C383910Eug(str, aweme.getAid(), aweme.getRequestId(), aweme.getAuthorUid(), aweme.is24Story)));
                }
                c381700Er7.LJIJI(arrayList, AFLambdaS360S0000000_8.get$arr$(283));
                return false;
            }
            return zContainsKey;
        }
        return false;
    }
}
