package X;

import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountBackupDialogSettings;
import com.ss.android.ugc.aweme.account.business.popview.SubAccountConfigData;
import com.ss.android.ugc.aweme.account.service.IAccountRedDotService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VhN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808820VhN {
    public static final C808820VhN LIZ = new C808820VhN();
    public static final Map<String, Integer> LIZIZ;

    public static C807370Vf2 LIZIZ() {
        IAccountRedDotService.LIZ.getClass();
        return C808880VhT.LIZ().LJ();
    }

    public static C807380Vf3 LJ() {
        C807370Vf2 c807370Vf2LIZIZ = LIZIZ();
        if (c807370Vf2LIZIZ != null) {
            return c807370Vf2LIZIZ.LIZLLL();
        }
        return null;
    }

    public static boolean LJIIIIZZ() {
        String strLIZ;
        C807540VfJ c807540VfJLIZIZ;
        C807370Vf2 c807370Vf2LIZIZ = LIZIZ();
        if (c807370Vf2LIZIZ != null && (c807540VfJLIZIZ = c807370Vf2LIZIZ.LIZIZ()) != null) {
            strLIZ = c807540VfJLIZIZ.LIZ();
        } else {
            strLIZ = null;
        }
        return TextUtils.equals(strLIZ, "account_safety_status");
    }

    public static List LIZJ() {
        List<C807540VfJ> listLIZ;
        C807380Vf3 c807380Vf3LJ = LJ();
        if (c807380Vf3LJ != null && (listLIZ = c807380Vf3LJ.LIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listLIZ) {
                if (StringExtKt.isNotNullOrEmpty(((C807540VfJ) obj).LIZ())) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String strLIZ = ((C807540VfJ) it.next()).LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                arrayList2.add(strLIZ);
            }
            return arrayList2;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static boolean LJFF() {
        List listLIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            C808830VhO.LIZ.getClass();
            if (C808830VhO.LIZ((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (!arrayList.isEmpty()) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                IAccountRedDotService.LIZ.getClass();
                IAccountRedDotService iAccountRedDotServiceLIZ = C808880VhT.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append("_red_dot");
                if (!iAccountRedDotServiceLIZ.LIZJ(StringBuilderCache.release(sb))) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public static boolean LJIIIZ() {
        List listLIZJ = LIZJ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLIZJ) {
            C808830VhO.LIZ.getClass();
            if (C808830VhO.LIZ((String) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty() || arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            IAccountRedDotService.LIZ.getClass();
            IAccountRedDotService iAccountRedDotServiceLIZ = C808880VhT.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_red_dot");
            if (iAccountRedDotServiceLIZ.LIZLLL(StringBuilderCache.release(sb))) {
                return true;
            }
        }
        return false;
    }

    public static boolean LJIIJ() {
        boolean z;
        boolean zLIZ = C808940VhZ.LIZ();
        boolean zIsAccountAssistRegister = AccountProxyService.userService().isAccountAssistRegister(AccountProxyService.userService().getCurUserId());
        AccountProxyService.get().accountExperimentService().getClass();
        SubAccountConfigData subAccountConfigDataLIZ = SubAccountBackupDialogSettings.LIZ();
        if (subAccountConfigDataLIZ != null && subAccountConfigDataLIZ.getUnbindSafePhoneEnable() && StringExtKt.isNotNullOrEmpty(AccountProxyService.userService().getSafeMobileInfo())) {
            z = true;
        } else {
            z = false;
        }
        if (!zLIZ && (!zIsAccountAssistRegister || z)) {
            return false;
        }
        return true;
    }

    static {
        Pair[] pairArr = new Pair[21];
        pairArr[0] = TuplesKt.to("switch_account", Integer.valueOf(R.drawable.__res_0x7f08573f));
        pairArr[1] = TuplesKt.to("aweme_id", Integer.valueOf(R.drawable.__res_0x7f082e7a));
        pairArr[2] = TuplesKt.to("my_qr_code", Integer.valueOf(R.drawable.__res_0x7f082e6b));
        pairArr[3] = TuplesKt.to("my_auth_code", Integer.valueOf(R.drawable.__res_0x7f082e7c));
        int i = R.drawable.__res_0x7f082e1d;
        pairArr[4] = TuplesKt.to("bind_mobile", Integer.valueOf(R.drawable.__res_0x7f082e1d));
        if (!AccountProxyService.userService().getCurUser().isBusinessAccount()) {
            i = R.drawable.__res_0x7f082e1e;
        }
        pairArr[5] = TuplesKt.to("bind_safe_mobile", Integer.valueOf(i));
        pairArr[6] = TuplesKt.to("bind_email", Integer.valueOf(R.drawable.__res_0x7f082d91));
        pairArr[7] = TuplesKt.to("bind_third_account", Integer.valueOf(R.drawable.__res_0x7f082fa5));
        pairArr[8] = TuplesKt.to("auth_management", Integer.valueOf(R.drawable.__res_0x7f082bfc));
        pairArr[9] = TuplesKt.to("save_login_info", Integer.valueOf(R.drawable.__res_0x7f082bea));
        pairArr[10] = TuplesKt.to("aweme_pwd", Integer.valueOf(R.drawable.__res_0x7f082c2d));
        pairArr[11] = TuplesKt.to("certification", Integer.valueOf(R.drawable.__res_0x7f082b71));
        pairArr[12] = TuplesKt.to("device_manager", Integer.valueOf(R.drawable.__res_0x7f082de7));
        pairArr[13] = TuplesKt.to("personal_auth", Integer.valueOf(R.drawable.__res_0x7f082d28));
        pairArr[14] = TuplesKt.to("virtual_report", Integer.valueOf(R.drawable.__res_0x7f082e79));
        pairArr[15] = TuplesKt.to("retrieve_account", Integer.valueOf(R.drawable.__res_0x7f082fa9));
        pairArr[16] = TuplesKt.to("remove_account", Integer.valueOf(R.drawable.__res_0x7f082fb0));
        pairArr[17] = TuplesKt.to("aweme_safety_center", Integer.valueOf(R.drawable.__res_0x7f082ec6));
        pairArr[18] = TuplesKt.to("vcd_auth", Integer.valueOf(R.drawable.__res_0x7f082fc5));
        pairArr[19] = TuplesKt.to("account_fallback", Integer.valueOf(R.drawable.__res_0x7f082f89));
        pairArr[20] = TuplesKt.to("account_safety_status", Integer.valueOf(R.drawable.__res_0x7f082e1b));
        LIZIZ = MapsKt__MapsKt.mapOf(pairArr);
    }

    public static int LIZLLL(CommonItemView itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        int badgeViewMode = itemView.getBadgeViewMode();
        if (badgeViewMode == 1) {
            return 1;
        }
        if (badgeViewMode != 3) {
            return 0;
        }
        return 2;
    }

    public static C807540VfJ LIZ(String str) {
        String strLIZ;
        C807370Vf2 c807370Vf2LIZIZ;
        C807540VfJ c807540VfJLIZIZ;
        List<C807540VfJ> listLIZ;
        Object obj = null;
        if (str == null) {
            return null;
        }
        if (LJIIIZ() && LIZJ().contains(str)) {
            C807380Vf3 c807380Vf3LJ = LJ();
            if (c807380Vf3LJ == null || (listLIZ = c807380Vf3LJ.LIZ()) == null) {
                return null;
            }
            Iterator<T> it = listLIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(((C807540VfJ) next).LIZ(), str)) {
                    obj = next;
                    break;
                }
            }
            return (C807540VfJ) obj;
        }
        C807370Vf2 c807370Vf2LIZIZ2 = LIZIZ();
        if (c807370Vf2LIZIZ2 != null && (c807540VfJLIZIZ = c807370Vf2LIZIZ2.LIZIZ()) != null) {
            strLIZ = c807540VfJLIZIZ.LIZ();
        } else {
            strLIZ = null;
        }
        if (!TextUtils.equals(strLIZ, str) || (c807370Vf2LIZIZ = LIZIZ()) == null) {
            return null;
        }
        return c807370Vf2LIZIZ.LIZIZ();
    }

    public static void LJII(CommonItemView itemView, C807540VfJ c807540VfJ) {
        Drawable drawableMutate;
        DuxBadgeView duxBadgeView;
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        itemView.setRightText(c807540VfJ.LIZLLL());
        Integer numLIZJ = c807540VfJ.LIZJ();
        if (numLIZJ != null && numLIZJ.intValue() == 1) {
            itemView.setYellowDotMode(3);
            itemView.setDotMode(1);
            itemView.G = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f06001c);
            itemView.LJIILL();
            int i = itemView.G;
            if (i != 0 && (duxBadgeView = itemView.j) != null) {
                duxBadgeView.setBadgeColor(i);
                return;
            }
            return;
        }
        Integer numLIZJ2 = c807540VfJ.LIZJ();
        if (numLIZJ2 != null && numLIZJ2.intValue() == 2) {
            Drawable drawable = ContextCompat.getDrawable(itemView.getContext(), R.drawable.__res_0x7f0858a8);
            if (drawable != null) {
                drawableMutate = drawable.mutate();
            } else {
                drawableMutate = null;
            }
            itemView.LJIIJ(drawableMutate);
            return;
        }
        itemView.LJFF();
    }

    public static void LJI(String itemTag, Boolean bool, Map map) {
        Intrinsics.checkNotNullParameter(itemTag, "itemTag");
        Intrinsics.checkNotNullParameter(map, "map");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("click_button", itemTag);
        eventMapBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilder.appendParam((Map<? extends String, ? extends String>) map);
        if (bool != null) {
            eventMapBuilder.appendParam("is_switch_on", bool.booleanValue() ? 1 : 0);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_security_page_click", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.setting.utils.AccountAndSafetyUtils", "com.ss.android.ugc.aweme.setting.utils.AccountAndSafetyUtils", "mobAccountSecurityPageClick", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/Map;)V", "0");
    }
}
