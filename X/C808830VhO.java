package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.view.ViewKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.setting.ab.AccountSourceDefaultValueEnabledSettings;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS474S0200000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

@SettingsKey("account_manage_with_group_settings")
/* renamed from: X.0VhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808830VhO {
    public static final C808830VhO LIZ = new C808830VhO();

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, ArrayList<Map<String, Object>>> LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to(LiveAudienceAvatarConfig.DEFAULT, CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mapOf(TuplesKt.to("group", "account_management"), TuplesKt.to("group_name", "账号管理"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"switch_account", "aweme_id", "my_qr_code", "bind_mobile", "bind_email", "aweme_pwd", "device_manager", "save_login_info"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "bind_auth"), TuplesKt.to("group_name", "绑定与授权"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"bind_third_account", "vcd_auth"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "certification_filing"), TuplesKt.to("group_name", "认证与备案"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"certification", "personal_auth"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "retrieval_remove"), TuplesKt.to("group_name", "找回与注销"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"retrieve_account", "remove_account", "aweme_safety_center"}))))), TuplesKt.to("lark", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mapOf(TuplesKt.to("group", "account_management"), TuplesKt.to("group_name", "账号管理"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"switch_account", "aweme_id", "my_qr_code", "bind_mobile", "device_manager"}))))), TuplesKt.to("business", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mapOf(TuplesKt.to("group", "account_management"), TuplesKt.to("group_name", "账号管理"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"switch_account", "aweme_id", "my_qr_code", "device_manager", "save_login_info"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "business_operation"), TuplesKt.to("group_name", "抖音企业机构账号运营"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"certification", "bind_safe_mobile", "aweme_pwd", "personal_auth"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "retrieval_remove"), TuplesKt.to("group_name", "找回与注销"), TuplesKt.to("items", CollectionsKt__CollectionsJVMKt.listOf("remove_account"))))), TuplesKt.to("multi_qual_business_account", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mapOf(TuplesKt.to("group", "account_management"), TuplesKt.to("group_name", "账号管理"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"switch_account", "aweme_id", "my_qr_code", "device_manager", "save_login_info"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "business_operation"), TuplesKt.to("group_name", "抖音企业机构账号运营"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"certification", "bind_safe_mobile", "aweme_pwd", "personal_auth"}))))), TuplesKt.to("others", CollectionsKt__CollectionsKt.arrayListOf(MapsKt__MapsKt.mapOf(TuplesKt.to("group", "account_management"), TuplesKt.to("group_name", "账号管理"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"switch_account", "aweme_id", "my_qr_code", "bind_safe_mobile", "bind_email", "aweme_pwd", "device_manager", "save_login_info"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "certification_filing"), TuplesKt.to("group_name", "认证与备案"), TuplesKt.to("items", CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"certification", "personal_auth"}))), MapsKt__MapsKt.mapOf(TuplesKt.to("group", "retrieval_remove"), TuplesKt.to("group_name", "找回与注销"), TuplesKt.to("items", CollectionsKt__CollectionsJVMKt.listOf("retrieve_account"))))));

    public static Map LIZIZ() {
        Map map;
        try {
            map = (Map) SettingsManager.getInstance().getValueSafely("account_manage_with_group_settings", Map.class, LIZIZ);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.set.ab.SafeAccountItemWhiteListV2Settings", "getItemSettings", "java/lang/Exception", ProfileManager.VERSION);
            map = null;
        }
        if (map == null) {
            return LIZIZ;
        }
        return map;
    }

    public static List LIZJ() {
        List listLIZLLL = LIZLLL();
        if (listLIZLLL != null && !((ArrayList) listLIZLLL).isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = ((ArrayList) listLIZLLL).iterator();
            while (it.hasNext()) {
                List<String> list = ((C808870VhS) it.next()).LIZIZ;
                if (list != null) {
                    arrayList.addAll(list);
                }
            }
            return arrayList;
        }
        return null;
    }

    public static List LIZLLL() {
        String str;
        List list;
        String str2;
        String str3;
        String commonEnterpriseAccountSource = AccountProxyService.userService().getCommonEnterpriseAccountSource();
        if (commonEnterpriseAccountSource == null || StringsKt__StringsKt.isBlank(commonEnterpriseAccountSource)) {
            if (((Boolean) AccountSourceDefaultValueEnabledSettings.LIZ.getValue()).booleanValue()) {
                commonEnterpriseAccountSource = LiveAudienceAvatarConfig.DEFAULT;
            } else {
                commonEnterpriseAccountSource = "";
            }
        }
        ArrayList<Map<String, Object>> arrayList = (ArrayList) LIZIZ().get(commonEnterpriseAccountSource);
        if (arrayList == null && (arrayList = (ArrayList) LIZIZ().get("others")) == null && (arrayList = LIZIZ.get(commonEnterpriseAccountSource)) == null) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator<Map<String, Object>> it = arrayList.iterator();
        while (it.hasNext()) {
            Map<String, Object> next = it.next();
            Object obj = next.get("group");
            if (obj instanceof String) {
                str = (String) obj;
            } else {
                str = null;
            }
            Object obj2 = next.get("items");
            if (obj2 instanceof List) {
                list = (List) obj2;
            } else {
                list = null;
            }
            Object obj3 = next.get("group_name");
            if (obj3 instanceof String) {
                str2 = (String) obj3;
            } else {
                str2 = null;
            }
            Object obj4 = next.get(MiPushMessage.KEY_DESC);
            if (obj4 instanceof String) {
                str3 = (String) obj4;
            } else {
                str3 = null;
            }
            arrayList2.add(new C808870VhS(str, list, str2, str3));
        }
        return arrayList2;
    }

    public static boolean LIZ(String tag) {
        List<String> list;
        Intrinsics.checkNotNullParameter(tag, "tag");
        List listLIZLLL = LIZLLL();
        if (listLIZLLL == null || ((ArrayList) listLIZLLL).isEmpty()) {
            return false;
        }
        Iterator it = ((ArrayList) listLIZLLL).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            C808870VhS c808870VhS = (C808870VhS) next;
            if (c808870VhS.LIZ != null && C1748690vUu.LIZIZ(c808870VhS.LIZIZ) && c808870VhS.LIZJ != null && (list = c808870VhS.LIZIZ) != null && list.contains(tag)) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public static void LJ(List list, ViewGroup viewGroup) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        List listLIZLLL = LIZLLL();
        if (listLIZLLL != null && !((ArrayList) listLIZLLL).isEmpty()) {
            List<View> children = ViewKt.getChildren(viewGroup);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
            if (C1748690vUu.LIZIZ(list) && list != null) {
                for (Object obj : list) {
                    Iterator<T> it = children.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next2 = it.next();
                            if (Intrinsics.areEqual(((View) next2).getTag(), obj)) {
                                break;
                            }
                        } else {
                            next2 = null;
                            break;
                        }
                    }
                    ObjectExtKt.doIfNotNull(next2, new ALambdaS885S0100000_1(viewGroup, 269));
                }
            }
            Iterator it2 = ((ArrayList) listLIZLLL).iterator();
            while (it2.hasNext()) {
                C808870VhS c808870VhS = (C808870VhS) it2.next();
                if (c808870VhS.LIZ != null && C1748690vUu.LIZIZ(c808870VhS.LIZIZ) && c808870VhS.LIZJ != null) {
                    DuxTextView duxTextView = new DuxTextView(new ContextThemeWrapper(viewGroup.getContext(), R.style.__res_0x7f120adb), null, 0);
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
                    float f = 32;
                    marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    float f2 = 8;
                    marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, marginLayoutParams);
                    duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060198));
                    duxTextView.setTextSpec(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 13, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    duxTextView.setText(c808870VhS.LIZJ);
                    duxTextView.setTag(c808870VhS.LIZ);
                    viewGroup.addView(duxTextView);
                    LinearLayout linearLayout = new LinearLayout(new ContextThemeWrapper(viewGroup.getContext(), R.style.__res_0x7f120ad6));
                    C808830VhO c808830VhO = LIZ;
                    String str = c808870VhS.LIZ;
                    if (str == null) {
                        str = "";
                    }
                    c808830VhO.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("_container");
                    linearLayout.setTag(StringBuilderCache.release(sb));
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-1, -2);
                    float f3 = 16;
                    marginLayoutParams2.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams2.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    marginLayoutParams2.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, marginLayoutParams2);
                    viewGroup.addView(linearLayout);
                    List<String> list2 = c808870VhS.LIZIZ;
                    if (list2 != null) {
                        for (Object obj2 : list2) {
                            Iterator<T> it3 = children.iterator();
                            while (true) {
                                if (it3.hasNext()) {
                                    next = it3.next();
                                    if (Intrinsics.areEqual(((View) next).getTag(), obj2)) {
                                        break;
                                    }
                                } else {
                                    next = null;
                                    break;
                                }
                            }
                            ObjectExtKt.doIfNotNull(next, new ALambdaS474S0200000_1(viewGroup, linearLayout, 29));
                        }
                    }
                    List<String> list3 = c808870VhS.LIZIZ;
                    if (list3 != null) {
                        if ((list3 instanceof Collection) && list3.isEmpty()) {
                            duxTextView.setVisibility(8);
                            linearLayout.setVisibility(8);
                        } else {
                            Iterator<T> it4 = list3.iterator();
                            while (it4.hasNext()) {
                                View viewFindViewWithTag = viewGroup.findViewWithTag(it4.next());
                                if (viewFindViewWithTag == null || viewFindViewWithTag.getVisibility() != 8) {
                                    break;
                                }
                            }
                            duxTextView.setVisibility(8);
                            linearLayout.setVisibility(8);
                        }
                    }
                    String str2 = c808870VhS.LIZLLL;
                    if (str2 != null) {
                        IMExtKt.setBottomMargin(linearLayout, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                        Context context = viewGroup.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        DuxTextView duxTextView2 = new DuxTextView(context, null, 0);
                        ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
                        marginLayoutParams3.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams3.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        marginLayoutParams3.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, marginLayoutParams3);
                        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(viewGroup.getContext(), R.color.__res_0x7f060187));
                        duxTextView2.setTextSpec(DuxTextView.TextSpec.P2S);
                        duxTextView2.setText(str2);
                        viewGroup.addView(duxTextView2);
                    }
                }
            }
        }
    }
}
