package X;

import android.app.Activity;
import android.content.Intent;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.activity.ActivityResultListener;
import com.ss.android.ugc.aweme.base.activity.IActivityResult;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.15Ml, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20549615Ml implements InterfaceC207658167p, ActivityResultListener {
    public static final C20549615Ml a = new C20549615Ml();
    public static final SparseArray<InterfaceC20549815Mn> b = new SparseArray<>();

    @Override // X.InterfaceC207658167p
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC207658167p
    public final void LIZJ() {
    }

    @Override // X.InterfaceC207658167p
    public final String LIZLLL() {
        String strLJI = C16EO.LJI();
        Intrinsics.checkNotNullExpressionValue(strLJI, "getCityInfo(...)");
        return strLJI;
    }

    @Override // X.InterfaceC207658167p
    public final String getCurrentCityCode() {
        String strLIZJ = C1006140cBF.LIZJ();
        Intrinsics.checkNotNullExpressionValue(strLIZJ, "getCurrentCityCode(...)");
        return strLIZJ;
    }

    @Override // X.InterfaceC207658167p
    public final String getCurrentCityName() {
        String strLJFF = C1006140cBF.LJFF();
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getCurrentCityName(...)");
        return strLJFF;
    }

    @Override // X.InterfaceC207658167p
    public final boolean LIZ(String str) {
        return C160M.LIZJ(str);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.ActivityResultListener
    public final boolean onActivityResult(int i, int i2, Intent intent) {
        String stringExtra;
        String stringExtra2;
        String stringExtra3;
        String stringExtra4;
        SparseArray<InterfaceC20549815Mn> sparseArray = b;
        InterfaceC20549815Mn interfaceC20549815Mn = sparseArray.get(i);
        sparseArray.remove(i);
        if (interfaceC20549815Mn != null) {
            String stringExtra5 = null;
            if (intent != null) {
                stringExtra5 = intent.getStringExtra("city_code");
            }
            String str = "";
            if (stringExtra5 == null) {
                stringExtra5 = "";
            }
            if (intent == null || (stringExtra = intent.getStringExtra("city_name")) == null) {
                stringExtra = "";
            }
            if (intent == null || (stringExtra2 = intent.getStringExtra("l3_city_code")) == null) {
                stringExtra2 = "";
            }
            if (intent == null || (stringExtra3 = intent.getStringExtra("l3_city_name")) == null) {
                stringExtra3 = "";
            }
            if (intent != null && (stringExtra4 = intent.getStringExtra("l3_city_type")) != null) {
                str = stringExtra4;
            }
            interfaceC20549815Mn.LIZ(StringsKt__StringNumberConversionsKt.toIntOrNull(str), stringExtra5, stringExtra, stringExtra2, stringExtra3);
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC207658167p
    public final void LJ(Activity activity, C20549715Mm params, C16C9 c16c9) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (activity instanceof IActivityResult) {
            Intrinsics.checkNotNull(activity, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.activity.IActivityResult");
            ((IActivityResult) activity).setActivityResultListener(this);
        } else if (activity instanceof C14RO) {
            Object baseContext = activity.getBaseContext();
            if (baseContext instanceof IActivityResult) {
                ((IActivityResult) baseContext).setActivityResultListener(this);
            }
        }
        int iHashCode = activity.hashCode() + 1024;
        b.put(iHashCode, c16c9);
        C0UTW c0utw = params.LIZ;
        if (c0utw != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//nearby/select/nearby");
            smartRouteBuildRoute.withParam("enter_from", "open_city_panel_bridge");
            smartRouteBuildRoute.withParam("custom_style", true);
            smartRouteBuildRoute.withParam("hide_history", c0utw.LIZ);
            smartRouteBuildRoute.withParam("hide_hot_city", c0utw.LIZIZ);
            String str = c0utw.LIZJ;
            if (str != null) {
                smartRouteBuildRoute.withParam("custom_hint", str);
            }
            smartRouteBuildRoute.withParam("only_show_l2", c0utw.LIZLLL);
            Serializable serializable = c0utw.LJFF;
            if (serializable == null) {
                serializable = 0;
            }
            smartRouteBuildRoute.withParam("channel_type", serializable);
            if (c0utw.LJ != null && (!r0.isEmpty())) {
                ArrayList<String> arrayList = new ArrayList<>();
                List<C386401Vj> list = c0utw.LJ;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(GsonProtectorUtils.toJson(GsonHelper.get(), it.next()));
                    }
                }
                smartRouteBuildRoute.withParamStringList("quick_access_list", arrayList);
            }
            Intent intentBuildIntent = smartRouteBuildRoute.buildIntent();
            Intrinsics.checkNotNullExpressionValue(intentBuildIntent, "buildIntent(...)");
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent, iHashCode);
            return;
        }
        SmartRoute smartRouteBuildRoute2 = SmartRouter.buildRoute(activity, "//nearby/select/nearby");
        smartRouteBuildRoute2.withParam("enter_from", "leaderboard");
        Intent intentBuildIntent2 = smartRouteBuildRoute2.buildIntent();
        Intrinsics.checkNotNullExpressionValue(intentBuildIntent2, "buildIntent(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(activity, intentBuildIntent2, iHashCode);
    }
}
