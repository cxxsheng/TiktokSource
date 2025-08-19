package com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel;

import X.AbstractC21084817Wh;
import X.AbstractC21113517d4;
import X.C07VH;
import X.C1486800ogV;
import X.C1641000shD;
import X.C1651970syu;
import X.C1687206cN;
import X.C17N9;
import X.C17SV;
import X.C17ZC;
import X.C17ZI;
import X.C21068617Qb;
import X.C21108617cH;
import X.C21108717cI;
import X.InterfaceC1605870rmY;
import X.InterfaceC1642330sjM;
import X.InterfaceC20878216gD;
import android.content.Context;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class FollowMVIViewModel extends AbstractC21113517d4<C17ZI, C17ZC, AbstractC21084817Wh> implements C07VH {
    public final InterfaceC1642330sjM u;
    public final InterfaceC1605870rmY v;
    public boolean w;
    public final CompositeDisposable x;
    public final int y;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.x.clear();
    }

    public final int LJJIJL() {
        if (C1641000shD.LIZJ()) {
            int i = this.y;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        return R.drawable.__res_0x7f086309;
                    }
                    return R.drawable.__res_0x7f086307;
                }
                return R.drawable.__res_0x7f086306;
            }
            return R.drawable.__res_0x7f086309;
        }
        int i2 = this.y;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    return R.drawable.__res_0x7f086308;
                }
                return R.drawable.__res_0x7f086307;
            }
            return R.drawable.__res_0x7f086306;
        }
        return R.drawable.__res_0x7f086308;
    }

    public final String LJJIJLIJ() {
        Map<String, String> mapEmptyMap;
        C17N9 c17n9LJLJJLL = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.PAGE_SOURCE_LOG);
        if (c17n9LJLJJLL == null || (mapEmptyMap = c17n9LJLJJLL.getMap()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (C1641000shD.LIZ() && mapEmptyMap.containsKey("enter_from_ad_type") && !TextUtils.isEmpty(mapEmptyMap.get("enter_from_ad_type"))) {
            String str = mapEmptyMap.get("enter_from_ad_type");
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (mapEmptyMap.containsKey("enter_from_merge") && !TextUtils.isEmpty(mapEmptyMap.get("enter_from_merge"))) {
            String str2 = mapEmptyMap.get("enter_from_merge");
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        return "";
    }

    @Override // com.bytedance.android.anya.BaseMVIViewModel
    public final MVIState LJII(C1651970syu c1651970syu) {
        Intrinsics.checkNotNullParameter(c1651970syu, "<this>");
        return new C17ZC();
    }

    @Override // X.InterfaceC21107017c1
    public final void LIZ(C21108617cH<C17ZI, AbstractC21084817Wh> c21108617cH) {
        Intrinsics.checkNotNullParameter(c21108617cH, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(14);
        ((ArrayList) c21108617cH.LIZ).add(new C21108717cI(this, aFLambdaS458S0000000_43, AbstractC21084817Wh.class));
    }

    public static void LJJIZ(String str) {
        Context context;
        EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
        if (entranceDataSourceLIZ == null || (context = entranceDataSourceLIZ.getContext()) == null || !LiveAccessibilityHelper.LJIIIZ(context)) {
            return;
        }
        if (((Boolean) C17SV.LJII.getValue(null, C17SV.LIZ[6])).booleanValue()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 0));
            return;
        }
        AccessibilityEvent accessibilityEvent = new AccessibilityEvent();
        accessibilityEvent.setEventType(16384);
        List<CharSequence> text = accessibilityEvent.getText();
        if (text != null) {
            text.add(str);
        }
        AccessibilityManager accessibilityManager = LiveAccessibilityHelper.getAccessibilityManager(context);
        if (accessibilityManager != null) {
            accessibilityManager.sendAccessibilityEvent(accessibilityEvent);
        }
    }

    public final void LJJIL(JSONObject jSONObject) {
        Map<String, String> mapEmptyMap;
        try {
            C17N9 c17n9LJLJJLL = ((InterfaceC20878216gD) C1486800ogV.LIZ(InterfaceC20878216gD.class)).LJLJJLL(LogCommon.PAGE_SOURCE_LOG);
            if (c17n9LJLJJLL == null || (mapEmptyMap = c17n9LJLJJLL.getMap()) == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            String str = mapEmptyMap.get("action_type");
            String str2 = "";
            if (str == null) {
                str = "";
            }
            jSONObject.put("action_type", str);
            String str3 = mapEmptyMap.get("enter_method");
            if (str3 != null) {
                str2 = str3;
            }
            jSONObject.put("enter_method", str2);
            jSONObject.put("enter_from_merge", LJJIJLIJ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pro9.fan1.w.ent.mvi1.fol6", "hlivadexd", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static Map LJJIJIL(Map map, JSONObject jSONObject) {
        HashMap map2 = new HashMap();
        map2.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        map2.putAll(map);
        return map2;
    }

    public FollowMVIViewModel(InterfaceC1605870rmY inst, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(inst, "inst");
        this.u = roomDataService;
        this.v = inst;
        this.x = new CompositeDisposable();
        this.y = C1687206cN.LIZ.getValue().LIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:133:0x04b1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x04bf  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x053f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x03ba  */
    @Override // com.bytedance.android.anya.BaseMVIViewModel
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJII(X.C1651970syu r18, com.bytedance.android.anya.MVIState r19, X.InterfaceC289520BGh r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.profit.fansclub.widget.entrance.mviviewmodel.FollowMVIViewModel.LJJII(X.0syu, com.bytedance.android.anya.MVIState, X.0BGh):void");
    }
}
