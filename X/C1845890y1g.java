package X;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper;
import com.ss.android.ugc.aweme.im.sdk.widget.bottomtoast.BottomToast;
import com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.share.model.IncentiveFeedShareTask;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1845890y1g implements InterfaceC1846000y1r {
    @Override // X.InterfaceC1846000y1r
    public boolean LIZIZ(C1845920y1j tipContext) {
        Intrinsics.checkNotNullParameter(tipContext, "tipContext");
        return tipContext.LIZLLL instanceof FloatingTipsParams;
    }

    public InterfaceC1846360y2R LJ(C1845920y1j tipContext) {
        Intrinsics.checkNotNullParameter(tipContext, "tipContext");
        IMChatShareHelper.LIZ.getClass();
        return new C1844950y0A();
    }

    public static String LJFF(C1845920y1j c1845920y1j) {
        Object obj;
        Bundle extras;
        if (TextUtils.equals(LJI(c1845920y1j, "postscript_type"), "share_live")) {
            SharePackage sharePackage = c1845920y1j.LIZJ;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                obj = extras.get("group_id");
            } else {
                obj = null;
            }
            return String.valueOf(obj);
        }
        return LJI(c1845920y1j, "aid");
    }

    public static String LJII(C1845920y1j c1845920y1j) {
        if (StringExtKt.isNotNullOrEmpty(LJI(c1845920y1j, "postscript_type"))) {
            return LJI(c1845920y1j, "postscript_type");
        }
        if (StringExtKt.isNotNullOrEmpty(LJI(c1845920y1j, "aid"))) {
            return "share_video";
        }
        return "";
    }

    public void LJIIJ(C1845920y1j shareTipContext) {
        Intrinsics.checkNotNullParameter(shareTipContext, "shareTipContext");
        Context context = shareTipContext.LIZ;
        List<IMContact> list = shareTipContext.LIZIZ;
        String strLJI = LJI(shareTipContext, "enter_from");
        String strLJI2 = LJI(shareTipContext, "enter_method");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLJI3 = LJI(shareTipContext, "is_share_to_story");
        String str = "";
        if (strLJI3 == null) {
            strLJI3 = "";
        }
        linkedHashMap.put("is_share_to_story", strLJI3);
        String strLJI4 = LJI(shareTipContext, "content_type");
        if (strLJI4 == null) {
            strLJI4 = "";
        }
        linkedHashMap.put("content_type", strLJI4);
        String strLJFF = LJFF(shareTipContext);
        if (strLJFF != null) {
            str = strLJFF;
        }
        linkedHashMap.put("group_id", str);
        IMChatShareHelper.LJIIJ(IMChatShareHelper.LIZ, context, list, strLJI2, strLJI, null, linkedHashMap, 16);
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bf  */
    @Override // X.InterfaceC1846000y1r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LIZ(X.C1845920y1j r12) {
        /*
            r11 = this;
            java.lang.String r0 = "tipContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            android.content.Context r5 = r12.LIZ
            if (r5 != 0) goto La
            return
        La:
            java.util.List<com.ss.android.ugc.aweme.im.service.model.IMContact> r3 = r12.LIZIZ
            com.ss.android.ugc.aweme.sharer.ui.ITipParams r8 = r12.LIZLLL
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams
            r4 = 0
            if (r0 == 0) goto Le6
            com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams r8 = (com.ss.android.ugc.aweme.im.service.model.FloatingTipsParams) r8
            if (r8 == 0) goto Le6
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r6 = r12.LIZJ
            int r0 = r3.size()
            r10 = 0
            r7 = 1
            if (r0 <= r7) goto Le3
            r1 = 1
        L22:
            com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper r0 = com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper.LIZ
            r0.getClass()
            java.lang.String r9 = com.ss.android.ugc.aweme.im.sdk.share.helper.IMChatShareHelper.LJFF(r5, r1)
            java.lang.String r0 = "enter_from"
            LJI(r12, r0)
            java.lang.Object r0 = kotlin.collections.CollectionsKt.getOrNull(r3, r10)
            com.ss.android.ugc.aweme.im.service.model.IMContact r0 = (com.ss.android.ugc.aweme.im.service.model.IMContact) r0
            if (r0 == 0) goto Le0
            java.lang.String r1 = com.ss.android.ugc.aweme.im.service.security.IMSecurityUtils.LIZ(r0)
        L3c:
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            java.lang.String r0 = "contact_list"
            r2.put(r0, r3)
            java.lang.String r0 = r8.LIZLLL
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            java.lang.String r3 = "content_text"
            if (r0 == 0) goto Lca
            java.lang.String r0 = r8.LIZLLL
            r2.put(r3, r0)
        L55:
            java.lang.String r1 = "share_type"
            java.lang.String r0 = "message"
            r2.put(r1, r0)
            java.lang.String r0 = r8.LJ
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r0)
            java.lang.String r3 = "rightarea_text"
            if (r0 == 0) goto L6f
            java.lang.String r0 = r8.LJ
            r2.put(r3, r0)
        L6b:
            r11.LIZLLL(r12, r2)
            return
        L6f:
            if (r6 == 0) goto Lac
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto La0
            java.lang.String r0 = "incentive_chat_snackbar_progress_success"
            boolean r0 = r1.getBoolean(r0)
            if (r0 != r7) goto La0
            X.0yGU r0 = X.C1855070yGU.LIZIZ
            X.0xzl r0 = r0.LJ()
            java.lang.String r0 = r0.LJIIIIZZ()
            r2.put(r3, r0)
            if (r6 == 0) goto L9a
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto L9a
            java.lang.String r0 = "incentive_chat_snackbar_progress_success_tips_text"
            java.lang.String r4 = r1.getString(r0)
        L9a:
            java.lang.String r0 = "tips_text"
            r2.put(r0, r4)
            goto L6b
        La0:
            android.os.Bundle r1 = r6.getExtras()
            if (r1 == 0) goto Lac
            java.lang.String r0 = "share_success_right_tip"
            java.lang.String r4 = r1.getString(r0)
        Lac:
            java.lang.String r0 = "see"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto Lbf
            r0 = 2131835602(0x7f113ad2, float:1.9304347E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            r2.put(r3, r0)
            goto L6b
        Lbf:
            r0 = 2131827488(0x7f111b20, float:1.928789E38)
            java.lang.CharSequence r0 = r5.getText(r0)
            r2.put(r3, r0)
            goto L6b
        Lca:
            java.lang.Object[] r0 = new java.lang.Object[r7]
            r0[r10] = r1
            java.lang.Object[] r0 = java.util.Arrays.copyOf(r0, r7)
            java.lang.String r1 = java.lang.String.format(r9, r0)
            java.lang.String r0 = "format(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r2.put(r3, r1)
            goto L55
        Le0:
            r1 = r4
            goto L3c
        Le3:
            r1 = 0
            goto L22
        Le6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1845890y1g.LIZ(X.0y1j):void");
    }

    public static void LIZJ(C1845920y1j c1845920y1j, HashMap map) {
        List<Long> listEmptyList;
        String strLIZIZ;
        C1082410eAG c1082410eAG = IncentiveFeedShareTask.Companion;
        SharePackage sharePackage = c1845920y1j.LIZJ;
        c1082410eAG.getClass();
        IncentiveFeedShareTask incentiveFeedShareTaskLIZ = C1082410eAG.LIZ(sharePackage);
        if (incentiveFeedShareTaskLIZ == null || (listEmptyList = incentiveFeedShareTaskLIZ.getFriendWhiteList()) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) c1845920y1j.LIZIZ);
        if (objFirstOrNull != null) {
            strLIZIZ = C1749190vVi.LIZIZ(objFirstOrNull);
        } else {
            strLIZIZ = null;
        }
        if (listEmptyList.contains(Long.valueOf(C522410KUa.LJ(strLIZIZ)))) {
            map.put("is_incentive_share", ProfileManager.VERSION);
        }
    }

    public static String LJI(C1845920y1j shareTipContext, String key) {
        Bundle extras;
        String string;
        Intrinsics.checkNotNullParameter(shareTipContext, "shareTipContext");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = shareTipContext.LJ;
        SharePackage sharePackage = shareTipContext.LIZJ;
        if (bundle == null || (string = bundle.getString(key)) == null) {
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                return extras.getString(key);
            }
            return null;
        }
        return string;
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [X.0y1o] */
    public final void LIZLLL(final C1845920y1j tipContext, final HashMap<String, Object> params) {
        final FloatingTipsParams floatingTipsParams;
        final Context context;
        Intrinsics.checkNotNullParameter(tipContext, "tipContext");
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIIIZZ(tipContext, params);
        ITipParams iTipParams = tipContext.LIZLLL;
        if (!(iTipParams instanceof FloatingTipsParams) || (floatingTipsParams = (FloatingTipsParams) iTipParams) == null || (context = tipContext.LIZ) == null) {
            return;
        }
        final ?? r6 = new C06U6() { // from class: X.0y1o
            @Override // X.C06U6
            public final void LIZ(BottomToast bottomToast, View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                if (!NoDoubleClickUtils.isDoubleClick(view)) {
                    this.LIZ.LJIIIZ(tipContext, bottomToast, view, params);
                }
            }
        };
        Task.delay(500L).continueWith(new Continuation() { // from class: X.0y2C
            /* JADX WARN: Removed duplicated region for block: B:41:0x014a  */
            @Override // bolts.Continuation
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object then(bolts.Task<java.lang.Void> r15) {
                /*
                    Method dump skipped, instructions count: 387
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1846210y2C.then(bolts.Task):java.lang.Object");
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    public void LJIIIIZZ(C1845920y1j tipContext, HashMap<String, Object> map) {
        String string;
        String str;
        Bundle extras;
        Intrinsics.checkNotNullParameter(tipContext, "tipContext");
        String strLJI = LJI(tipContext, "enter_from");
        String strLJI2 = LJI(tipContext, "enter_method");
        String strLJII = LJII(tipContext);
        String strLJI3 = LJI(tipContext, "button_type");
        if (StringExtKt.isNotNullOrEmpty(LJI(tipContext, "button_name"))) {
            string = LJI(tipContext, "button_name");
        } else {
            string = FormatExtensionKtKt.getString(map, "rightarea_text");
        }
        HashMap map2 = new HashMap();
        map2.put("button_type", strLJI3);
        map2.put("button_name", string);
        SharePackage sharePackage = tipContext.LIZJ;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("incentive_chat_snackbar_progress_success", false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_red_packet_show", str);
        map2.put("group_id", LJFF(tipContext));
        LIZJ(tipContext, map2);
        IMChatShareHelper.LIZ.getClass();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", strLJI);
        c1849320y7D.LJJIFFI("enter_method", strLJI2);
        String str2 = "";
        if (strLJII == null) {
            strLJII = "";
        }
        c1849320y7D.LJJIFFI("postscript_type", strLJII);
        String str3 = (String) map2.get("button_type");
        if (str3 == null) {
            str3 = "share_toast";
        }
        c1849320y7D.LJJIFFI("button_type", str3);
        String str4 = (String) map2.get("button_name");
        if (str4 != null) {
            str2 = str4;
        }
        c1849320y7D.LJJIFFI("button_name", str2);
        Object obj = map2.get("group_id");
        if (obj == null) {
            obj = 0;
        }
        c1849320y7D.LJI(obj, "group_id");
        c1849320y7D.LJJ("is_red_packet_show", (String) map2.get("is_red_packet_show"));
        c1849320y7D.LJJ("is_incentive_share", (String) map2.get("is_incentive_share"));
        C1866710yZG.LJFF("show_postscript", c1849320y7D.builder());
    }

    public void LJIIIZ(C1845920y1j shareTipContext, BottomToast bottomToast, View view, HashMap map) {
        String string;
        String str;
        Bundle extras;
        Intrinsics.checkNotNullParameter(shareTipContext, "shareTipContext");
        Intrinsics.checkNotNullParameter(view, "view");
        LJIIJ(shareTipContext);
        String strLJI = LJI(shareTipContext, "enter_from");
        String strLJI2 = LJI(shareTipContext, "enter_method");
        String strLJII = LJII(shareTipContext);
        String strLJFF = LJFF(shareTipContext);
        String strLJI3 = LJI(shareTipContext, "author_id");
        HashMap map2 = new HashMap();
        map2.put("button_type", LJI(shareTipContext, "button_type"));
        if (StringExtKt.isNotNullOrEmpty(LJI(shareTipContext, "button_name"))) {
            string = LJI(shareTipContext, "button_name");
        } else if (map != null) {
            string = FormatExtensionKtKt.getString(map, "rightarea_text");
        } else {
            string = null;
        }
        map2.put("button_name", string);
        map2.put("postscript_type", LJI(shareTipContext, "postscript_type"));
        SharePackage sharePackage = shareTipContext.LIZJ;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("incentive_chat_snackbar_progress_success", false)) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_red_packet_show", str);
        LIZJ(shareTipContext, map2);
        IMChatShareHelper.LIZ.getClass();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", strLJI);
        c1849320y7D.LJJIFFI("group_id", strLJFF);
        c1849320y7D.LJJIFFI("author_id", strLJI3);
        c1849320y7D.LJJIFFI("enter_method", strLJI2);
        String str2 = "";
        if (strLJII == null && (strLJII = (String) map2.get("postscript_type")) == null) {
            strLJII = "";
        }
        c1849320y7D.LJJIFFI("postscript_type", strLJII);
        String str3 = (String) map2.get("button_type");
        if (str3 == null) {
            str3 = "share_toast";
        }
        c1849320y7D.LJJIFFI("button_type", str3);
        String str4 = (String) map2.get("button_name");
        if (str4 != null) {
            str2 = str4;
        }
        c1849320y7D.LJJIFFI("button_name", str2);
        c1849320y7D.LJJ("is_red_packet_show", (String) map2.get("is_red_packet_show"));
        C1866710yZG.LJFF("click_postscript", c1849320y7D.builder());
        if (bottomToast != null) {
            bottomToast.dismiss(false);
        }
    }
}
