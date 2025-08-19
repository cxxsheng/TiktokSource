package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import androidx.appcompat.content.res.AppCompatResources;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.scene.Scene;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContactSelectNightModeColorFix;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMVerticalSharePanelDisallowExpandSettings;
import com.ss.android.ugc.aweme.im.sdk.abtest.SelectionPanelMaxSelectCountSettings;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.model.GroupActiveInfo;
import com.ss.android.ugc.aweme.im.service.model.ContactParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ListParams;
import com.ss.android.ugc.aweme.im.service.model.PanelEvent;
import com.ss.android.ugc.aweme.im.service.model.SearchHeightType;
import com.ss.android.ugc.aweme.im.service.model.SearchParams;
import com.ss.android.ugc.aweme.im.service.model.SheetAnimate;
import com.ss.android.ugc.aweme.im.service.model.ShowType;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS449S0000000_36;
import kotlin.jvm.internal.AFLambdaS491S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xs4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1839930xs4 {
    public static final String LIZLLL(IMContact iMContact) {
        String conversationId;
        if (iMContact == null) {
            return null;
        }
        if (iMContact instanceof IMUser) {
            String secUid = iMContact.getSecUid();
            if (secUid != null) {
                UserActiveStatusManager userActiveStatusManager = UserActiveStatusManager.LIZ;
                Long lLJIIJ = UserActiveStatusManager.LJIIJ(secUid);
                if (lLJIIJ != null && lLJIIJ.longValue() > 0) {
                    return UserActiveStatusManager.LJJIFFI(lLJIIJ.longValue()).getSecond();
                }
            }
            return null;
        }
        if (!(iMContact instanceof IMConversation) || (conversationId = ((IMConversation) iMContact).getConversationId()) == null) {
            return null;
        }
        UserActiveStatusManager userActiveStatusManager2 = UserActiveStatusManager.LIZ;
        GroupActiveInfo groupActiveInfoLJIIIZ = UserActiveStatusManager.LJIIIZ(UserActiveFetchScene.SHARE_PULL, conversationId);
        if (groupActiveInfoLJIIIZ == null) {
            return null;
        }
        return groupActiveInfoLJIIIZ.getToastContent();
    }

    public static final void LIZIZ(ListParams.Builder builder, boolean z) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (ABTestSelectPanelUIRefactor.LIZLLL(z)) {
            builder.LJIJJ = new C1839950xs6(AFLambdaS491S0000000_36.get$arr$(2), AFLambdaS449S0000000_36.get$arr$(43));
        }
    }

    public static final void LIZJ(String str, InterfaceC1838970xqW interfaceC1838970xqW) {
        String str2;
        C1840170xsS pageData;
        ContactParams contactParams;
        HashMap<String, String> map;
        if (interfaceC1838970xqW != null && (pageData = interfaceC1838970xqW.getPageData()) != null && (contactParams = pageData.LIZ.r) != null && (map = contactParams.LJIIJJI) != null) {
            str2 = map.get("enter_method");
        } else {
            str2 = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("action_type", str);
        c1849320y7D.LJJIFFI("enter_method", str2);
        C561100Lsn.LIZ(c1849320y7D, "share_to_group_entrance_action");
    }

    public static final void LJIILIIL(SharePackage sharePackage, boolean z) {
        if (ABTestSelectPanelUIRefactor.LIZIZ(z) && sharePackage != null) {
            Bundle extras = sharePackage.getExtras();
            if (extras != null) {
                extras.putString("select_panel_v2", "select_panel_v2");
            }
            Bundle extras2 = sharePackage.getExtras();
            if (extras2 != null) {
                extras2.putString("platform", "chat_list");
            }
            Bundle extras3 = sharePackage.getExtras();
            if (extras3 != null) {
                extras3.putString("enter_method", LJ(sharePackage, z));
            }
        }
    }

    public static final String LJ(SharePackage sharePackage, boolean z) {
        String string;
        Bundle extras;
        if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
            string = extras.getString("enter_method");
        } else {
            string = null;
        }
        if (ABTestSelectPanelUIRefactor.LIZIZ(z)) {
            if (Intrinsics.areEqual(string, "click_share_button")) {
                if (Intrinsics.areEqual(sharePackage.getExtras().getString(Scene.SCENE_SERVICE), UGCMonitor.EVENT_COMMENT) && C1748690vUu.LIZ(sharePackage.getExtras().getString("emoji_id"))) {
                    return "click_share_comment_emoji";
                }
                return "click_share_button_more";
            }
            if (Intrinsics.areEqual(string, "click_share_comment")) {
                return "click_share_comment_more";
            }
            if (string != null) {
                return string;
            }
            return "";
        }
        return string;
    }

    public static void LJIIJ(ContactParams.Builder builder, Context context) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        if (ABTestSelectPanelUIRefactor.LIZ()) {
            C1839600xrX c1839600xrX = new C1839600xrX();
            if (ContactSelectNightModeColorFix.LIZ()) {
                c1839600xrX.LIZ = AppCompatResources.getDrawable(context, R.drawable.im_bg_contact_select_fragment_radius_20);
            } else {
                c1839600xrX.LIZ = ResUtilKt.getDrawable(R.drawable.im_bg_contact_select_fragment_radius_20);
            }
            C1839610xrY backgroundParams = c1839600xrX.LIZ();
            Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
            builder.LIZ.LIZIZ = backgroundParams;
            builder.LIZ.LIZ = new C1839570xrU(null, Integer.valueOf((int) (ScreenUtil.INSTANCE.getScreenHeight() * 0.825d)), true, false, false, false, !((Boolean) IMVerticalSharePanelDisallowExpandSettings.LIZ.getValue()).booleanValue(), BuildConfig.VERSION_CODE);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:13:0x003d A[PHI: r10
      0x003d: PHI (r10v1 java.lang.String) = (r10v0 java.lang.String), (r10v3 java.lang.String), (r10v3 java.lang.String) binds: [B:47:0x00c1, B:10:0x0033, B:12:0x003b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(com.ss.android.ugc.aweme.im.service.model.PanelEvent r11, boolean r12) {
        /*
            java.lang.String r0 = "panelEvent"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.ABTestSelectPanelUIRefactor.LIZIZ(r12)
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.sharer.ui.SharePackage r3 = r11.LIZJ
            java.lang.String r0 = X.C1848800y6N.LIZ
            java.lang.Integer r6 = r11.LJII
            com.ss.android.ugc.aweme.im.service.model.IMContact r7 = r11.getImContact()
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            com.im.platform.aweme.ug.IShareAbility r0 = r0.getShare()
            com.ss.android.ugc.aweme.feed.model.Aweme r8 = r0.extractAwemeFromSharePackage(r3)
            r9 = 0
            r4 = 0
            if (r3 == 0) goto Lc0
            android.os.Bundle r1 = r3.getExtras()
            if (r1 == 0) goto Lc0
            java.lang.String r0 = "enter_from"
            java.lang.String r10 = r1.getString(r0)
        L2f:
            android.os.Bundle r1 = r3.getExtras()
            if (r1 == 0) goto L3d
            java.lang.String r0 = "enter_method"
            java.lang.String r11 = r1.getString(r0)
            if (r11 != 0) goto L3f
        L3d:
            java.lang.String r11 = "click_share_button"
        L3f:
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.String r1 = "show_type"
            java.lang.String r0 = "vertical_recent_chat"
            r5.<init>(r1, r0)
            r2[r9] = r5
            kotlin.Pair r1 = new kotlin.Pair
            if (r3 == 0) goto L64
            java.lang.String r5 = r3.getItemType()
            if (r5 == 0) goto L5e
            int r0 = r5.hashCode()
            switch(r0) {
                case -1724877616: goto L74;
                case -1106436609: goto L7f;
                case 102340: goto L88;
                case 3322092: goto L93;
                case 93227207: goto L9e;
                case 401060824: goto La9;
                case 1801713807: goto Lb4;
                default: goto L5e;
            }
        L5e:
            if (r3 == 0) goto L64
            java.lang.String r4 = r3.getItemType()
        L64:
            java.lang.String r0 = "share_content_type"
            r1.<init>(r0, r4)
            r0 = 1
            r2[r0] = r1
            java.util.HashMap r12 = kotlin.collections.MapsKt.hashMapOf(r2)
            X.C1848800y6N.LJLJL(r6, r7, r8, r9, r10, r11, r12)
        L73:
            return
        L74:
            java.lang.String r0 = "share_by_single"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L5e
            java.lang.String r4 = "single_forward"
            goto L64
        L7f:
            java.lang.String r0 = "comment_share"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto Lbd
            goto L5e
        L88:
            java.lang.String r0 = "gif"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L5e
            java.lang.String r4 = "emoji"
            goto L64
        L93:
            java.lang.String r0 = "live"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L5e
            java.lang.String r4 = "live_card"
            goto L64
        L9e:
            java.lang.String r0 = "aweme"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L5e
            java.lang.String r4 = "share_video"
            goto L64
        La9:
            java.lang.String r0 = "share_merge"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L5e
            java.lang.String r4 = "combine_forward"
            goto L64
        Lb4:
            java.lang.String r0 = "hotspot_comment_share"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto Lbd
            goto L5e
        Lbd:
            java.lang.String r4 = "share_comment"
            goto L64
        Lc0:
            r10 = r4
            if (r3 == 0) goto L3d
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1839930xs4.LJFF(com.ss.android.ugc.aweme.im.service.model.PanelEvent, boolean):void");
    }

    public static final void LJIIJJI(ContactParams.Builder builder, boolean z, Function0<Unit> postscriptLogic) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(postscriptLogic, "postscriptLogic");
        if (ABTestSelectPanelUIRefactor.LIZIZ(z)) {
            postscriptLogic.invoke();
        }
    }

    public static final void LJII(ListParams.Builder builder, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        if (ABTestSelectPanelUIRefactor.LIZIZ(z)) {
            builder.showGroupMemberCount(true);
            builder.chooseMode(C1839590xrW.LIZIZ);
            builder.LJIL = z2;
            builder.LJJII = true;
            builder.LJJIFFI = ABTestSelectPanelUIRefactor.LIZJ(z);
            builder.showType(ShowType.HIGH);
            AFLambdaS449S0000000_36 detailProvider = AFLambdaS449S0000000_36.get$arr$(44);
            Intrinsics.checkNotNullParameter(detailProvider, "detailProvider");
            builder.LJIILL = detailProvider;
        }
    }

    public static final void LJIIL(SearchParams.Builder builder, boolean z, Function0<Unit> oldLogic) {
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(oldLogic, "oldLogic");
        if (ABTestSelectPanelUIRefactor.LIZIZ(z)) {
            Integer numValueOf = Integer.valueOf(ABTestSelectPanelUIRefactor.LIZ);
            Boolean bool = Boolean.FALSE;
            builder.LIZ = new C1840050xsG(numValueOf, bool, bool);
            if (!z) {
                builder.LIZLLL = Integer.valueOf(R.color.__res_0x7f06010b);
            }
            builder.searchHeightType(SearchHeightType.HIGH);
            builder.LJII = true;
            return;
        }
        oldLogic.invoke();
    }

    public static final void LIZ(ContactParams.Builder builder, int i, SheetAnimate sheetAnim, Context context) {
        Drawable drawable;
        Intrinsics.checkNotNullParameter(builder, "<this>");
        Intrinsics.checkNotNullParameter(sheetAnim, "sheetAnim");
        Intrinsics.checkNotNullParameter(context, "context");
        new C1839510xrO();
        Integer numValueOf = Integer.valueOf(i);
        C1839500xrN c1839500xrN = new C1839500xrN();
        c1839500xrN.LIZ = numValueOf;
        builder.LIZ.LIZJ = c1839500xrN;
        new C1839530xrQ();
        C1839520xrP c1839520xrP = new C1839520xrP();
        c1839520xrP.LIZ = false;
        builder.LIZ.LIZLLL = c1839520xrP;
        builder.LIZ.LIZ = new C1839570xrU(sheetAnim, null, true, false, false, false, false, 248);
        C1839600xrX c1839600xrX = new C1839600xrX();
        if (ContactSelectNightModeColorFix.LIZ()) {
            drawable = AppCompatResources.getDrawable(context, R.color.__res_0x7f060f8d);
        } else {
            drawable = ResUtilKt.getDrawable(R.color.__res_0x7f060f8d);
        }
        c1839600xrX.LIZ = drawable;
        C1839610xrY backgroundParams = c1839600xrX.LIZ();
        Intrinsics.checkNotNullParameter(backgroundParams, "backgroundParams");
        builder.LIZ.LIZIZ = backgroundParams;
    }

    public static boolean LJI(Context context, PanelEvent panelEventBeforeInterceptor, boolean z, int i) {
        boolean z2;
        C1839960xs7 c1839960xs7;
        List<IMContact> list;
        if ((i & 4) != 0) {
            z = true;
        }
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(panelEventBeforeInterceptor, "panelEventBeforeInterceptor");
        if (ABTestSelectPanelUIRefactor.LIZIZ(z)) {
            Boolean bool = panelEventBeforeInterceptor.LJ;
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                if ((panelEventBeforeInterceptor instanceof C1839960xs7) && (c1839960xs7 = (C1839960xs7) panelEventBeforeInterceptor) != null && (list = c1839960xs7.LJIIIIZZ) != null) {
                    linkedHashSet.addAll(list);
                }
                if (linkedHashSet.size() + 1 > SelectionPanelMaxSelectCountSettings.LIZ()) {
                    DuxToast.showText(context, C1740710vI2.LIZJ().getString(R.string.__res_0x7f1149f6, Integer.valueOf(SelectionPanelMaxSelectCountSettings.LIZ())));
                    return true;
                }
            }
            if (z2 && !Intrinsics.areEqual(panelEventBeforeInterceptor.LJ, bool2)) {
                LJIIIZ(panelEventBeforeInterceptor.getImContact(), panelEventBeforeInterceptor.LIZJ, "vertical_recent_chat", z);
                return false;
            }
            return false;
        }
        return false;
    }

    public static final void LJIIIZ(IMContact iMContact, SharePackage sharePackage, String str, boolean z) {
        String itemType;
        Bundle extras;
        String itemType2;
        if (ABTestSelectPanelUIRefactor.LIZIZ(z)) {
            String itemType3 = null;
            if (sharePackage != null) {
                itemType = sharePackage.getItemType();
            } else {
                itemType = null;
            }
            if (!Intrinsics.areEqual(itemType, "aweme")) {
                if (sharePackage != null) {
                    itemType2 = sharePackage.getItemType();
                } else {
                    itemType2 = null;
                }
                if (!Intrinsics.areEqual(itemType2, "close_friend")) {
                    if (sharePackage != null) {
                        itemType3 = sharePackage.getItemType();
                    }
                    if (!Intrinsics.areEqual(itemType3, "music_card")) {
                        return;
                    }
                }
            }
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null) {
                extras.putString("show_type", str);
            }
            C1754270vdu.LJFF().LJJIIJZLJL(sharePackage, iMContact, false, false, "chat_list", "select_panel_v2");
        }
    }
}
