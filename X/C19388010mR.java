package X;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.security.IMSendMessageLinkUtils;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS163S1100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10mR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19388010mR {
    public static final C19388010mR LIZ = new C19388010mR();

    public static void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d("GuideSendMsgAfterFollowManager", msg);
    }

    public final int LIZ(int i, int i2, String str) {
        boolean z;
        String str2;
        User curUser;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getExpState: uid=");
        sb.append(str);
        sb.append(", followStatus=");
        sb.append(i);
        LIZLLL(StringBuilderCache.release(sb));
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return 0;
        }
        if (i2 == 0) {
            z = true;
        } else {
            z = false;
        }
        if (RelationService.INSTANCE.getRelationUtils().LJFF().contains(str) && z) {
            LIZLLL("getExpState: uid in un followed set");
            return 0;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 4) {
                    LIZLLL("兜底值,DEFAULT");
                    return 0;
                }
                LIZLLL("请求关注, DEFAULT");
                return 0;
            }
            if (!z) {
                LIZLLL("getExpState: 未命中实验 ShowLightInteractionAfterFollowBack");
                return 0;
            }
            if (IMProxy.get().getExperimentService().LIZIZ(IMProxy.get().getContactService().LJJIJIIJIL(str))) {
                LIZLLL("getExpState: 未命中实验 isLightReverse");
                return 0;
            }
            if (IMProxy.get().getExperimentService().LLIIIILZ() && (curUser = AccountProxyService.userService().getCurUser()) != null && curUser.isBusinessAccount()) {
                LIZLLL("getExpState: B类账号不展示轻互动");
                return 0;
            }
            EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = IMProxy.get().getInteractionService().LJIIIIZZ("follow_card_item", IMProxy.get().getContactService().LJJIJIIJIL(str));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getExpState: confName=");
            String str3 = null;
            if (entryLightInteractionConfLJIIIIZZ != null) {
                str3 = entryLightInteractionConfLJIIIIZZ.a;
            }
            sb2.append(str3);
            LIZLLL(StringBuilderCache.release(sb2));
            if (entryLightInteractionConfLJIIIIZZ != null && (str2 = entryLightInteractionConfLJIIIIZZ.a) != null && !StringsKt__StringsKt.isBlank(str2)) {
                LIZLLL("双关: LIGHT_INTERACTION");
                return 1;
            }
            LIZLLL("configName 为 null");
            return 0;
        }
        if (!z) {
            LIZLLL("getExpState: 未命中实验 ShowGreetDialogAfterFollow");
            return 0;
        }
        return 2;
    }

    public final boolean LIZJ(Context context, View view, User user, String str, int i) {
        String uid;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(view, "view");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("interceptByInteract: context=");
        sb.append(context);
        sb.append(", uid=");
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        sb.append(uid);
        sb.append(", followStatus=");
        if (user != null) {
            numValueOf = Integer.valueOf(user.getFollowStatus());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LIZLLL(StringBuilderCache.release(sb));
        if (context == null || user == null) {
            return false;
        }
        int iLIZ = LIZ(user.getFollowStatus(), i, user.getUid());
        if (iLIZ != 1) {
            if (iLIZ != 2) {
                return false;
            }
            LIZLLL("interceptByInteract-GREET");
            InterfaceC19339010eX interfaceC19339010eXRecommendService = RelationService.INSTANCE.recommendService();
            ALambdaS163S1100000_38 aLambdaS163S1100000_38 = new ALambdaS163S1100000_38(str, user, 2);
            C19314710ac c19314710ac = new C19314710ac();
            aLambdaS163S1100000_38.invoke(c19314710ac);
            interfaceC19339010eXRecommendService.LJII(context, user, new C19314610ab(c19314710ac));
        } else {
            LIZLLL("interceptByInteract-LIGHT_INTERACTION");
            String str2 = "follow_card_item";
            EntryLightInteractionConf entryLightInteractionConfLIZ = IMProxy.get().getInteractionService().LIZ("follow_card_item", null, null, false);
            if (entryLightInteractionConfLIZ != null) {
                LIZLLL("start sendLightInteractionMsg");
                C1735060v8v c1735060v8v = new C1735060v8v();
                c1735060v8v.LJFF(entryLightInteractionConfLIZ);
                String uid2 = user.getUid();
                String str3 = "";
                if (uid2 == null) {
                    uid2 = "";
                }
                c1735060v8v.LJIILIIL(uid2);
                C1734970v8m c1734970v8m = new C1734970v8m((String) null, (String) null, 7);
                if (i != 0) {
                    str2 = "click_greeting_button";
                }
                c1734970v8m.LIZ = str2;
                c1734970v8m.LIZIZ = str;
                c1735060v8v.LJI(c1734970v8m);
                c1735060v8v.LJII(new C1382170lxk(true, 2));
                C1735050v8u c1735050v8uLIZ = c1735060v8v.LIZ();
                Lazy lazy = IMSendMessageLinkUtils.LIZ;
                IMSendMessageLinkUtils.LIZ(view, c1735050v8uLIZ, LinkScene.LIGHT_INTERACT);
                IMProxy.get().getInteractionService().LIZJ(c1735050v8uLIZ);
                Bundle bundle = new Bundle();
                if (str != null) {
                    str3 = str;
                }
                bundle.putString("enter_from", str3);
                IMProxy.get().getShareService().LJJLJ(context, CollectionsKt__CollectionsJVMKt.listOf(IMUser.Companion.fromUser(user)), IMProxy.get().getShareService().LJLJLLL(context), bundle, null);
            }
        }
        return true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:47:0x012e, code lost:
    
        if (kotlin.text.StringsKt__StringsKt.contains$default((java.lang.CharSequence) r11, (java.lang.CharSequence) r5, false, 2, (java.lang.Object) null) != false) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.CharSequence LIZIZ(android.content.Context r14, int r15, java.lang.String r16, int r17, java.lang.CharSequence r18, boolean r19, int r20) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19388010mR.LIZIZ(android.content.Context, int, java.lang.String, int, java.lang.CharSequence, boolean, int):java.lang.CharSequence");
    }
}
