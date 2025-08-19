package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import Y.ASListenerS14S0200000_42;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEvent;
import com.bytedance.ies.ugc.aweme.cube.api.model.PublishEventKt;
import com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView;
import com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.trade.goods.container.GoodsDetailBizContainerFragment;
import com.ss.android.ugc.aweme.trade.goods.view.IconDisplayType;
import com.ss.android.ugc.aweme.util.ColorUtil;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Ra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20816316Ra extends BaseDitoView<C16QA> {
    public boolean A;
    public boolean B;
    public String C;
    public String C1;
    public boolean C2;
    public String D;
    public boolean E;
    public boolean F;
    public boolean G;
    public final AObjectS93S0200000_42 G2;
    public int H;
    public C20817116Ri H0;
    public boolean H1;
    public int I;

    /* renamed from: J, reason: collision with root package name */
    public final Set<String> f4289J;
    public boolean K;
    public boolean L;
    public Object L0;
    public boolean L1;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f4290O;
    public IconDisplayType P;
    public int P0;
    public TabLayout P1;
    public boolean Q;
    public boolean R;
    public FrameLayout S;
    public IPoiLynxKitDelegate T;
    public C1189690gxI T1;
    public boolean U;
    public boolean V;
    public String V0;
    public boolean V1;
    public int W;
    public String b1;
    public C16S0 b2;
    public String g1;
    public boolean g2;
    public boolean p1;
    public boolean p2;
    public boolean u1;
    public C16SK u2;
    public Map<Integer, View> v;
    public boolean v1;
    public boolean v2;
    public final C16RH w;
    public final C16OA x;
    public int x1;
    public final Lazy x2;
    public final Uri y;
    public int y1;
    public final AObjectS179S0100000_42 y2;
    public int z;

    /* JADX WARN: Removed duplicated region for block: B:103:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01ef  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0222  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x027d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0288  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0371  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0392  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03b2  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03ce  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03e3  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x043d  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x048c  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x04a6  */
    /* JADX WARN: Removed duplicated region for block: B:270:0x0516  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0652  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0657  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x065a  */
    /* JADX WARN: Removed duplicated region for block: B:309:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:310:0x0660  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0665  */
    /* JADX WARN: Removed duplicated region for block: B:312:0x0668  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x0699  */
    /* JADX WARN: Removed duplicated region for block: B:328:0x06b7  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x06c9  */
    /* JADX WARN: Removed duplicated region for block: B:334:0x06fe  */
    /* JADX WARN: Removed duplicated region for block: B:337:0x0706  */
    /* JADX WARN: Removed duplicated region for block: B:338:0x0709  */
    /* JADX WARN: Removed duplicated region for block: B:339:0x070c  */
    /* JADX WARN: Removed duplicated region for block: B:342:0x071c  */
    /* JADX WARN: Removed duplicated region for block: B:345:0x0725  */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0752  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0781 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:371:0x0784  */
    /* JADX WARN: Removed duplicated region for block: B:372:0x0786  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01dc  */
    /* JADX WARN: Type inference failed for: r0v182, types: [X.16Ri] */
    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJI() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 2136
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816316Ra.LJJJJI():void");
    }

    public final ObjectAnimator getMAnimator() {
        Object value = this.x2.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ObjectAnimator) value;
    }

    private final float getAlphaInNonFloat() {
        int i;
        if (this.P != IconDisplayType.NORMAL || this.u1 || !this.p1 || (i = this.x1) == 6 || i == 7) {
            return 1.0f;
        }
        return 0.0f;
    }

    private final String getSearchScreenType() {
        if (!this.u1 && !C16GN.LJFF(this.x1)) {
            return "7_screen";
        }
        return "full_screen";
    }

    private final boolean getSessionChangedWhenBindData() {
        String traceSessionId = this.w.getTraceSessionId();
        boolean z = !Intrinsics.areEqual(traceSessionId, this.C1);
        this.C1 = traceSessionId;
        return z;
    }

    private final int getTranslateYVal() {
        if (this.u1) {
            return 0;
        }
        return (getStatusBarHeight() - this.H) - DimensUtilKt.LIZIZ(Float.valueOf(10.0f));
    }

    public final void LJJLIIIJJIZ() {
        if (this.K) {
            return;
        }
        this.K = true;
        this.x.LIZIZ("project_detail_nav_bar_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bar_name", getTitleTabStr())));
    }

    public final int getStatusBarHeight() {
        int i = this.z;
        if (i > 0) {
            return i;
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(getContext());
        this.z = statusBarHeight;
        if (statusBarHeight <= 0) {
            return (int) UIUtils.dip2Px(getContext(), 24.0f);
        }
        return statusBarHeight;
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        getDataCenter().LJJJJLI().removeObserver(this.y2);
        if (!C16PJ.LIZIZ()) {
            getDataCenter().LJJJJJL().removeObserver(this.G2);
        }
        C16SK c16sk = this.u2;
        if (c16sk != null) {
            c16sk.LJII = null;
            c16sk.LJI = null;
            ((ArrayList) c16sk.LJFF).clear();
        }
    }

    public final void LJJLIIIJJI() {
        if ((LJJJJZI(R.id._04x_res_0x7f0ab055).getVisibility() == 0 || LJJJJZI(R.id.d6a).getVisibility() == 0) && !this.f4290O) {
            this.f4290O = true;
            C16OA trackResponder = this.x;
            Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        }
    }

    public final void LJJLJ() {
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZ;
        String strLIZ;
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZ = c20817516RmLJIILL.LIZ()) != null && (strLIZ = c20817716RoLIZ.LIZ()) != null) {
            this.y1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
        } else {
            setBackground(null);
        }
    }

    public final void LJJZZI() {
        Activity activity;
        Context context = getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            ImmersionBar immersionBarWith = ImmersionBar.with(activity);
            immersionBarWith.autoDarkModeEnable(false);
            immersionBarWith.statusBarColor(R.color.Transparent);
            immersionBarWith.statusBarDarkFont(true);
            immersionBarWith.fitsSystemWindows(false);
            immersionBarWith.init();
        }
    }

    public final void LJJZZIII() {
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZLLL;
        String strLIZ;
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZLLL = c20817516RmLJIILL.LIZLLL()) != null && (strLIZ = c20817716RoLIZLLL.LIZ()) != null) {
            this.y1 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
        } else {
            setBackground(null);
        }
    }

    public final void LJLIIL() {
        ((ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057)).setVisibility(8);
        LJJJJZI(R.id.dyp).setVisibility(0);
        int translateYVal = getTranslateYVal();
        if (translateYVal > 0) {
            LJJJJZI(R.id.dyp).setTranslationY(translateYVal);
        } else {
            LJJJJZI(R.id.dyp).setTranslationY(0.0f);
        }
    }

    public final void LJLILLLLZI() {
        LJJJJZI(R.id.xjb).setVisibility(0);
        ((ImageView) LJJJJZI(R.id._040_res_0x7f0ab058)).setVisibility(8);
        int translateYVal = getTranslateYVal();
        if (translateYVal > 0) {
            LJJJJZI(R.id.xjb).setTranslationY(translateYVal);
        } else {
            LJJJJZI(R.id.xjb).setTranslationY(0.0f);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate;
        super.onDestroy();
        EventBusWrapper.unregister(this);
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ImmersionBar.with((Activity) context).destroy();
        }
        C20817116Ri c20817116Ri = this.H0;
        if (c20817116Ri != null && (iPoiLynxKitDelegate = this.T) != null) {
            iPoiLynxKitDelegate.removeCubeListener(c20817116Ri);
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.T;
        if (iPoiLynxKitDelegate2 != null) {
            iPoiLynxKitDelegate2.destroy();
        }
    }

    private final String getTitleTabStr() {
        C16SM c16smLIZJ;
        List<C20818816Rz> listLJIILJJIL;
        String strLIZ;
        StringBuilder sb = new StringBuilder();
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (listLJIILJJIL = c16smLIZJ.LJIILJJIL()) != null) {
            for (C20818816Rz c20818816Rz : listLJIILJJIL) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                if (c20818816Rz != null) {
                    strLIZ = c20818816Rz.LIZ();
                } else {
                    strLIZ = null;
                }
                if (C041T.LIZ(strLIZ)) {
                    sb.append(strLIZ);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LJJLIIJ() {
        Map<String, String> mapEmptyMap;
        C16SW c16swLJII;
        C16SM c16smLIZJ;
        if ((LJJJJZI(R.id._043_res_0x7f0ab05b).getVisibility() == 0 || LJJJJZI(R.id.x3u).getVisibility() == 0) && !this.N) {
            this.N = true;
            C16SK c16sk = this.u2;
            if (c16sk != null) {
                C16QA model = getModel();
                if (model != null && (c16smLIZJ = model.LIZJ()) != null) {
                    c16swLJII = c16smLIZJ.LJII();
                } else {
                    c16swLJII = null;
                }
                mapEmptyMap = c16sk.LIZJ(c16swLJII);
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C16OA c16oa = this.x;
            c16oa.LIZIZ("groupbuy_detail_show", MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(c16oa.LIZ(), mapEmptyMap), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "share"))));
        }
    }

    public final String getLifeHomepageFreshType() {
        boolean z;
        Map<String, String> mapLIZ = this.x.LIZ();
        String str = mapLIZ.get("poi_enter_page");
        boolean z2 = false;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            str = mapLIZ.get("enter_from");
        }
        String strLIZ = C2401111IsM.LIZIZ.getNearbyDataProvider().LIZ(null, str);
        if (strLIZ != null) {
            if (strLIZ.length() > 0) {
                z2 = true;
            }
            if (z2) {
                return strLIZ;
            }
        }
        String str2 = mapLIZ.get("life_extra_info");
        if (str2 != null) {
            try {
                return new JSONObject(str2).optString("life_homepage_fresh_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.tra16.goo.v.goo13", "glifhomfre2ty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
            }
        }
        return null;
    }

    public final String getSearchExtraMobParamsStr() throws JSONException {
        Map<String, String> mapLIZ = this.x.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", mapLIZ.get("product_id"));
        jSONObject.put("product_type", mapLIZ.get("product_type"));
        jSONObject.put("screen_type", getSearchScreenType());
        for (Map.Entry<String, String> entry : C2401111IsM.LIZIZ.LIZLLL().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final Object getSkuTabRawData() throws JSONException {
        C16SM c16smLIZJ;
        Object objLJIIIIZZ;
        Boolean boolLJIIJJI;
        C16SM c16smLIZJ2;
        C16SM c16smLIZJ3;
        Boolean boolLJIIJJI2 = null;
        try {
            Gson gson = GsonUtil.getGson();
            C16QA model = getModel();
            if (model != null && (c16smLIZJ3 = model.LIZJ()) != null) {
                objLJIIIIZZ = c16smLIZJ3.LJIIIIZZ();
            } else {
                objLJIIIIZZ = null;
            }
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gson, objLJIIIIZZ);
            C16QA model2 = getModel();
            if (model2 != null && (c16smLIZJ2 = model2.LIZJ()) != null) {
                boolLJIIJJI = c16smLIZJ2.LJIIJJI();
            } else {
                boolLJIIJJI = null;
            }
            jSONObjectAnyToJSONObject.put("tabMode", boolLJIIJJI);
            jSONObjectAnyToJSONObject.put("is_net_available", NetworkUtils.isNetworkAvailable(getContext()));
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            return jSONObjectAnyToJSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.goo13", "gskutabrad", "org/json/JSONException", ProfileManager.VERSION);
            JSONObject jSONObject = new JSONObject();
            C16QA model3 = getModel();
            if (model3 != null && (c16smLIZJ = model3.LIZJ()) != null) {
                boolLJIIJJI2 = c16smLIZJ.LJIIJJI();
            }
            jSONObject.put("tabMode", boolLJIIJJI2);
            jSONObject.put("is_net_available", NetworkUtils.isNetworkAvailable(getContext()));
            return jSONObject;
        }
    }

    public final void LJL() throws Throwable {
        ArrayList arrayList;
        String strLIZ;
        String strLIZIZ;
        boolean z;
        int iLIZIZ;
        int iLIZIZ2;
        C16SM c16sm;
        List<C20818816Rz> listLJIILJJIL;
        String strLIZIZ2;
        String strLIZ2;
        TabLayout tabLayout = this.P1;
        if (tabLayout == null) {
            return;
        }
        tabLayout.removeAllTabs();
        tabLayout.setTabGravity(!this.Q ? 1 : 0);
        tabLayout.setTabMode(1);
        BaseDitoModel model = getModel();
        if (model != null && (c16sm = (C16SM) model.LIZJ()) != null && (listLJIILJJIL = c16sm.LJIILJJIL()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listLJIILJJIL) {
                C20818816Rz c20818816Rz = (C20818816Rz) obj;
                if (c20818816Rz != null && (strLIZIZ2 = c20818816Rz.LIZIZ()) != null && C041T.LIZ(strLIZIZ2) && (strLIZ2 = c20818816Rz.LIZ()) != null && C041T.LIZ(strLIZ2) && !this.f4289J.contains(c20818816Rz.LIZ())) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (this.B) {
            if (arrayList == null || arrayList.isEmpty()) {
                tabLayout.setVisibility(8);
                return;
            }
        } else if (arrayList == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            C20818816Rz c20818816Rz2 = (C20818816Rz) arrayList.get(i2);
            if (c20818816Rz2 != null && (strLIZ = c20818816Rz2.LIZ()) != null && (strLIZIZ = c20818816Rz2.LIZIZ()) != null) {
                TabLayout.Tab tabNewTab = tabLayout.newTab();
                tabNewTab.setTag(strLIZ);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.w.getFragment().getContext()), R.layout.__res_0x7f0d290b, this, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-2, -2));
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0tf_res_0x7f0aae86);
                Intrinsics.checkNotNull(textView);
                C1111104Gc.LIZJ(textView, 15.0f);
                textView.setText(strLIZIZ);
                if (UIUtils.px2dip(getContext(), ScreenUtil.INSTANCE.getScreenWidth() * 1.0f) < C931360aEd.LIZIZ(350)) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    iLIZIZ = 0;
                    iLIZIZ2 = 0;
                } else {
                    iLIZIZ = (int) C931360aEd.LIZIZ(2);
                    iLIZIZ2 = (int) C931360aEd.LIZIZ(2);
                }
                textView.setPadding(iLIZIZ, 0, iLIZIZ2, 0);
                tabNewTab.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                tabLayout.addTab(tabNewTab, false);
                linkedHashMap.put(strLIZ, Integer.valueOf(i));
                i++;
            }
        }
        RecyclerView recyclerViewRc = this.w.rc();
        if (recyclerViewRc != null) {
            recyclerViewRc.setOnScrollListener(new ASListenerS14S0200000_42(this, linkedHashMap, 16));
        }
        TabLayout tabLayout2 = this.P1;
        if (tabLayout2 != null) {
            tabLayout2.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.16Rh
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(TabLayout.Tab tab) {
                    onTabSelected(tab);
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(TabLayout.Tab tab) {
                    View customView;
                    TextView textView2;
                    if (tab != null && (customView = tab.getCustomView()) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0tf_res_0x7f0aae86)) != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66161823"));
                        ViewExtensionFunctionsKt.setBold(textView2, false, false);
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(TabLayout.Tab tab) {
                    View customView;
                    TextView textView2;
                    Object tag;
                    C20816316Ra c20816316Ra = this.a;
                    Object tag2 = null;
                    if (c20816316Ra.L1) {
                        C16OA c16oa = c20816316Ra.x;
                        if (tab != null) {
                            tag = tab.getTag();
                        } else {
                            tag = null;
                        }
                        if (!(tag instanceof String) || tag == null) {
                            tag = "";
                        }
                        c16oa.LIZIZ("project_detail_nav_bar_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", tag)));
                        this.a.H1 = true;
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("eventName", "top_model");
                        pairArr[1] = TuplesKt.to("offset", 8);
                        Pair[] pairArr2 = new Pair[2];
                        pairArr2[0] = TuplesKt.to("trace_session_id", this.a.w.getTraceSessionId());
                        if (tab != null) {
                            tag2 = tab.getTag();
                        }
                        pairArr2[1] = TuplesKt.to("component_name", tag2);
                        pairArr[2] = TuplesKt.to("params", MapsKt__MapsKt.hashMapOf(pairArr2));
                        EventBusWrapper.post(new PublishEvent(MapsKt__MapsKt.hashMapOf(pairArr)));
                    }
                    if (tab != null && (customView = tab.getCustomView()) != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0tf_res_0x7f0aae86)) != null) {
                        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        ViewExtensionFunctionsKt.setBold(textView2, true, false);
                    }
                    this.a.L1 = true;
                }
            });
        }
        RecyclerView recyclerViewRc2 = this.w.rc();
        if (recyclerViewRc2 != null) {
            LJLJI(recyclerViewRc2, linkedHashMap);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        String str;
        boolean zBooleanValue;
        int statusBarHeight;
        int iLIZIZ;
        Boolean bool;
        super.onCreate();
        EventBusWrapper.register(this);
        C1180380giH c1180380giHIh = this.w.ih();
        Boolean bool2 = null;
        if (c1180380giHIh != null) {
            try {
                viewLIZ = c1180380giHIh.LIZ(R.layout.__res_0x7f0d29ae);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.goo13", "oc", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
            }
        } else {
            viewLIZ = null;
        }
        boolean zBooleanValue2 = false;
        if (viewLIZ == null) {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d29ae, this, false);
        }
        addView(viewLIZ);
        this.T1 = new C1189690gxI(LJJJJZI(R.id.j60));
        ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 531);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id._04z_res_0x7f0ab057), new ACListenerS40S0100000_2(aLambdaS926S0100000_42, (Function1<? super View, Unit>) 4349));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LJJJJZI(R.id.dyp), new ACListenerS40S0100000_2(aLambdaS926S0100000_42, (Function1<? super View, Unit>) 4349));
        Object obj = getDitoViewModel().A.get("hide_nav_bar");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.p1 = TextUtils.equals(str, ProfileManager.VERSION);
        Object obj2 = getDitoViewModel().z.get("view_screen_include_full_in_popup");
        if ((obj2 instanceof Boolean) && (bool = (Boolean) obj2) != null) {
            zBooleanValue2 = bool.booleanValue();
        }
        this.v1 = zBooleanValue2;
        Object obj3 = getDitoViewModel().z.get("view_screen_is_full");
        if (obj3 instanceof Boolean) {
            bool2 = (Boolean) obj3;
        }
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.u1 = zBooleanValue;
        this.w.X2().e.observe(this, new C1317704yy(new ALambdaS926S0100000_42(this, 532)));
        this.w.z4().b.observe(this, new C1317704yy(new ALambdaS926S0100000_42(this, 533)));
        getDataCenter().LJJJJZ(1, "dialog_state_event").observe(this, new C1317704yy(new ALambdaS926S0100000_42(this, 534)));
        getDataCenter().LJJJJZ(1, "dialog_top_event").observe(this, new C1317704yy(new ALambdaS926S0100000_42(this, 535)));
        getDataCenter().LJJJJZ(1, "share_im_dialog_close_event").observe(this, new C1317704yy(new ALambdaS926S0100000_42(this, 536)));
        if (!C16PJ.LIZIZ()) {
            getDataCenter().LJJJJJL().observe(this, this.G2);
        }
        ViewGroup.LayoutParams layoutParams = LJJJJZI(R.id.status_bar).getLayoutParams();
        if (this.P == IconDisplayType.NORMAL && this.v1) {
            statusBarHeight = (int) C931360aEd.LIZIZ(6);
        } else {
            statusBarHeight = getStatusBarHeight();
        }
        layoutParams.height = statusBarHeight;
        LJJJJZI(R.id.yqk).getLayoutParams().height = getStatusBarHeight();
        ViewGroup.LayoutParams layoutParams2 = LJJJJZI(R.id._0vg_res_0x7f0aaed7).getLayoutParams();
        if (this.u1) {
            iLIZIZ = getStatusBarHeight();
        } else {
            iLIZIZ = DimensUtilKt.LIZIZ(Float.valueOf(10.0f));
        }
        layoutParams2.height = iLIZIZ;
    }

    public final void LJJLIL() {
        float fLIZIZ;
        boolean z;
        TabLayout tabLayout;
        C16SM c16smLIZJ;
        C16SM c16smLIZJ2;
        C20817516Rm c20817516RmLJIILL;
        Integer numLIZJ;
        int i;
        float fLIZIZ2;
        float fLIZIZ3;
        boolean z2;
        boolean z3;
        C16SM c16smLIZJ3;
        C20817516Rm c20817516RmLJIILL2;
        C20817716Ro c20817716RoLIZLLL;
        String strLIZ;
        int colorWithAlpha;
        C16SM c16smLIZJ4;
        C16SM c16smLIZJ5;
        Boolean boolLJIIJJI;
        C16QA model;
        C16SM c16smLIZJ6;
        C16QA model2;
        C16SM c16smLIZJ7;
        C16SM c16smLIZJ8;
        C20817516Rm c20817516RmLJIILL3;
        Integer numLIZJ2;
        C16SM c16smLIZJ9;
        C20817516Rm c20817516RmLJIILL4;
        Integer numLIZIZ;
        float fMin = 1.0f;
        String strLJIILIIL = null;
        boolean z4 = false;
        if (Intrinsics.areEqual(this.w.X2().e.getValue(), Boolean.TRUE)) {
            if (C20817316Rk.LIZ[this.P.ordinal()] == 1 && !this.u1) {
                fMin = (C931360aEd.LIZIZ(60) - (Math.min((int) C931360aEd.LIZIZ(60), Math.max(this.H, 0)) * 1.0f)) / C931360aEd.LIZIZ(60);
            }
            setAlpha(fMin);
            if (getAlpha() <= 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            C16QA model3 = getModel();
            if (model3 != null && (c16smLIZJ9 = model3.LIZJ()) != null && (c20817516RmLJIILL4 = c16smLIZJ9.LJIILL()) != null && (numLIZIZ = c20817516RmLJIILL4.LIZIZ()) != null) {
                fLIZIZ2 = C931360aEd.LIZIZ(numLIZIZ.intValue());
            } else {
                fLIZIZ2 = C931360aEd.LIZIZ(60);
            }
            C16QA model4 = getModel();
            if (model4 != null && (c16smLIZJ8 = model4.LIZJ()) != null && (c20817516RmLJIILL3 = c16smLIZJ8.LJIILL()) != null && (numLIZJ2 = c20817516RmLJIILL3.LIZJ()) != null) {
                fLIZIZ3 = C931360aEd.LIZIZ(numLIZJ2.intValue());
            } else {
                fLIZIZ3 = C931360aEd.LIZIZ(30);
            }
            if (this.I >= fLIZIZ3) {
                z2 = true;
            } else {
                z2 = false;
            }
            C16QA model5 = getModel();
            if (model5 != null && (c16smLIZJ5 = model5.LIZJ()) != null && (boolLJIIJJI = c16smLIZJ5.LJIIJJI()) != null && boolLJIIJJI.booleanValue() && (model = getModel()) != null && (c16smLIZJ6 = model.LIZJ()) != null && c16smLIZJ6.LJIIIIZZ() != null && (model2 = getModel()) != null && (c16smLIZJ7 = model2.LIZJ()) != null && c16smLIZJ7.LJIIIZ() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.R = z3;
            if (z3 && !this.V) {
                z4 = true;
            }
            if (z2) {
                C16QA model6 = getModel();
                if (model6 != null && (c16smLIZJ4 = model6.LIZJ()) != null) {
                    strLJIILIIL = c16smLIZJ4.LJIILIIL();
                }
                if (Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION) && !z4) {
                    LJJLIIIJJIZ();
                }
                LJJLJ();
            }
            if (z4) {
                setTitleVisibleForMultiTab(this.U);
            } else {
                setTitleVisible(z2);
            }
            LJJJLZIJ(z2, true);
            LJJL(z2, true);
            LJJLI(z2, true);
            LJJJZ(z2, true);
            if (z2) {
                View viewLJJJJZI = LJJJJZI(R.id.j64);
                if (fLIZIZ2 <= fLIZIZ3) {
                    colorWithAlpha = this.y1;
                } else {
                    colorWithAlpha = ColorUtil.getColorWithAlpha((this.I - (fLIZIZ3 / fLIZIZ2)) - fLIZIZ3, this.y1);
                }
                viewLJJJJZI.setBackgroundColor(colorWithAlpha);
                return;
            }
            C16QA model7 = getModel();
            if (model7 != null && (c16smLIZJ3 = model7.LIZJ()) != null && (c20817516RmLJIILL2 = c16smLIZJ3.LJIILL()) != null && (c20817716RoLIZLLL = c20817516RmLJIILL2.LIZLLL()) != null && (strLIZ = c20817716RoLIZLLL.LIZ()) != null) {
                LJJJJZI(R.id.j64).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                return;
            }
            if (this.P == IconDisplayType.NORMAL) {
                setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084cd5));
            }
            LJJJJZI(R.id.j64).setBackgroundColor(ColorUtil.getColorWithAlpha(Math.min((int) fLIZIZ2, this.I) / fLIZIZ2, this.y1));
            return;
        }
        C16QA model8 = getModel();
        if (model8 != null && (c16smLIZJ2 = model8.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ2.LJIILL()) != null && (numLIZJ = c20817516RmLJIILL.LIZJ()) != null) {
            fLIZIZ = C931360aEd.LIZIZ(numLIZJ.intValue());
        } else {
            fLIZIZ = C931360aEd.LIZIZ(30);
        }
        if (this.I >= fLIZIZ) {
            z = true;
            LJJLJ();
        } else {
            z = false;
            LJJZZIII();
        }
        LJJJLZIJ(z, false);
        LJJL(z, false);
        LJJLI(z, false);
        LJJJZ(z, false);
        LJJJJZI(R.id.j64).setBackgroundColor(this.y1);
        C16QA model9 = getModel();
        if (model9 != null && (c16smLIZJ = model9.LIZJ()) != null) {
            strLJIILIIL = c16smLIZJ.LJIILIIL();
        }
        if (Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION)) {
            TabLayout tabLayout2 = this.P1;
            if (tabLayout2 != null) {
                if (!Intrinsics.areEqual(this.C, ProfileManager.VERSION) && !this.A) {
                    fMin = Math.min(1.0f, Math.max(0.0f, this.I - C931360aEd.LIZIZ(60)) / C931360aEd.LIZIZ(60));
                }
                tabLayout2.setAlpha(fMin);
            }
            TabLayout tabLayout3 = this.P1;
            if (tabLayout3 != null && tabLayout3.getAlpha() > 0.0f && (tabLayout = this.P1) != null && tabLayout.getVisibility() == 0) {
                LJJLIIIJJIZ();
            }
        }
    }

    public final void LJJJLIIL(int i) {
        FrameLayout frameLayout = this.S;
        if (frameLayout == null) {
            return;
        }
        if (!this.R) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(i);
        }
    }

    public final View LJJJJZI(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final int LJJLIIIIJ(RecyclerView recyclerView) {
        int[] iArrFindFirstVisibleItemPositions;
        Integer numFirstOrNull;
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if (layoutManager == null) {
            return -1;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            return ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
        }
        if (!(layoutManager instanceof StaggeredGridLayoutManager) || (iArrFindFirstVisibleItemPositions = ((StaggeredGridLayoutManager) layoutManager).findFirstVisibleItemPositions(null)) == null || (numFirstOrNull = ArraysKt___ArraysKt.firstOrNull(iArrFindFirstVisibleItemPositions)) == null) {
            return -1;
        }
        return numFirstOrNull.intValue();
    }

    public final void LJJLIIIJILLIZJL(int i) {
        if (this.P != IconDisplayType.NORMAL) {
            setEnabled(false);
            setClickable(false);
        } else if (i != 6 && i != 7) {
            setEnabled(true);
            setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 584));
        } else {
            setEnabled(false);
            setClickable(false);
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.v.goo13", "com_ss_android_ugc_aweme_trade_goods_view_GoodsHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTitleVisibleForMultiTab(boolean z) {
        String strLJIILIIL;
        TabLayout tabLayout;
        TabLayout tabLayout2;
        C16SM c16smLIZJ;
        if (this.B) {
            C16QA model = getModel();
            if (model != null && (c16smLIZJ = model.LIZJ()) != null) {
                strLJIILIIL = c16smLIZJ.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            if (Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION) && (tabLayout = this.P1) != null && tabLayout.getTabCount() == 0 && (tabLayout2 = this.P1) != null) {
                tabLayout2.setVisibility(8);
            }
        }
        if (z) {
            LJJJLIIL(0);
            TabLayout tabLayout3 = this.P1;
            if (tabLayout3 != null) {
                tabLayout3.setVisibility(0);
            }
            LJJLIIIJJIZ();
            return;
        }
        LJJJLIIL(8);
        TabLayout tabLayout4 = this.P1;
        if (tabLayout4 == null) {
            return;
        }
        tabLayout4.setVisibility(8);
    }

    public final void LJJLIIIJLJLI(C1189730gxM c1189730gxM) {
        C16OA c16oa = this.x;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", c1189730gxM.LIZ), TuplesKt.to("enter_from_second", c1189730gxM.LIZLLL), TuplesKt.to("project_detail_type", this.w.i7()), TuplesKt.to("screen_type", getSearchScreenType()));
        String str = this.b1;
        if (str != null) {
            mapMutableMapOf.put("spu_id", str);
        }
        c16oa.LIZIZ("pull_search", mapMutableMapOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) throws Throwable {
        String string;
        Object obj;
        Intrinsics.checkNotNullParameter(event, "event");
        Map<String, Object> mapParams = event.params();
        Object obj2 = null;
        if (mapParams != null) {
            string = PublishEventKt.getString(mapParams, "trace_session_id");
        } else {
            string = null;
        }
        if (Intrinsics.areEqual(string, this.w.getTraceSessionId()) && Intrinsics.areEqual(event.name(), "goods_detail_card_network_finish")) {
            Map<String, Object> mapParams2 = event.params();
            if (mapParams2 != null) {
                obj = mapParams2.get("result");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "no_data") || Intrinsics.areEqual(obj, "error")) {
                Set<String> set = this.f4289J;
                Map<String, Object> mapParams3 = event.params();
                if (mapParams3 != null) {
                    obj2 = mapParams3.get("tag");
                }
                if (!(obj2 instanceof String) || obj2 == null) {
                    obj2 = "";
                }
                set.add(obj2);
                LJL();
            }
        }
    }

    private final void setCollectButtonSelected(boolean z) {
        float fLIZIZ;
        boolean z2;
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        Integer numLIZJ;
        ((ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054)).setSelected(z);
        ((ImageView) LJJJJZI(R.id._04y_res_0x7f0ab056)).setSelected(z);
        boolean zAreEqual = Intrinsics.areEqual(this.w.X2().e.getValue(), Boolean.TRUE);
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (numLIZJ = c20817516RmLJIILL.LIZJ()) != null) {
            fLIZIZ = C931360aEd.LIZIZ(numLIZJ.intValue());
        } else {
            fLIZIZ = C931360aEd.LIZIZ(30);
        }
        if (this.I >= fLIZIZ) {
            z2 = true;
        } else {
            z2 = false;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        Drawable drawable = ((ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054)).getDrawable();
        if (drawable != null) {
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            } else if (zAreEqual && !z2) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
            }
            DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        }
        Drawable drawable2 = ((ImageView) LJJJJZI(R.id._04y_res_0x7f0ab056)).getDrawable();
        if (drawable2 != null) {
            if (!this.g2) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
            }
            DrawableCompat.setTint(drawable2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTitleVisible(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.B
            r4 = 0
            java.lang.String r5 = "1"
            r3 = 0
            if (r0 == 0) goto L36
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.LIZJ()
            X.16SM r0 = (X.C16SM) r0
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.LJIILIIL()
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L36
            com.google.android.material.tabs.TabLayout r0 = r6.P1
            if (r0 == 0) goto L36
            int r0 = r0.getTabCount()
            if (r0 != 0) goto L36
            com.google.android.material.tabs.TabLayout r1 = r6.P1
            if (r1 == 0) goto L33
            r0 = 8
            r1.setVisibility(r0)
        L33:
            return
        L34:
            r0 = r3
            goto L1a
        L36:
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto L8e
            java.lang.Object r0 = r0.LIZJ()
            X.16SM r0 = (X.C16SM) r0
            if (r0 == 0) goto L8e
            java.lang.String r0 = r0.LJIILIIL()
        L48:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L86
            com.google.android.material.tabs.TabLayout r2 = r6.P1
        L50:
            if (r2 == 0) goto L83
            if (r7 == 0) goto L84
            X.16RH r0 = r6.w
            X.16Lv r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L80
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto L7a
            java.lang.Object r0 = r0.LIZJ()
            X.16SM r0 = (X.C16SM) r0
            if (r0 == 0) goto L7a
            java.lang.String r3 = r0.LJIILIIL()
        L7a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r0 == 0) goto L84
        L80:
            r2.setVisibility(r4)
        L83:
            return
        L84:
            r4 = 4
            goto L80
        L86:
            r0 = 2131379453(0x7f0a44fd, float:1.8379167E38)
            android.view.View r2 = r6.LJJJJZI(r0)
            goto L50
        L8e:
            r0 = r3
            goto L48
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816316Ra.setTitleVisible(boolean):void");
    }

    public final void LJJLIIIJLLLLLLLZ(boolean z) {
        String str;
        if (z) {
            if (this.L) {
                return;
            } else {
                this.L = true;
            }
        } else if (this.M) {
            return;
        } else {
            this.M = true;
        }
        C1189690gxI c1189690gxI = this.T1;
        if (c1189690gxI != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.x.LIZ());
            linkedHashMap.put("screen_type", getSearchScreenType());
            c1189690gxI.LIZJ(linkedHashMap);
        }
        C16OA c16oa = this.x;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", "product_page");
        if (z) {
            str = "product_page_search_icon";
        } else {
            str = "product_page_search_bar";
        }
        pairArr[1] = TuplesKt.to("enter_from_second", str);
        pairArr[2] = TuplesKt.to("project_detail_type", this.w.i7());
        pairArr[3] = TuplesKt.to("screen_type", getSearchScreenType());
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str2 = this.b1;
        if (str2 != null && C041T.LIZ(str2)) {
            mapMutableMapOf.put("spu_id", str2);
        }
        c16oa.LIZIZ("show_search", mapMutableMapOf);
    }

    public final void LJJLIIIJ(C16RA c16ra) {
        C16SM c16smLIZJ;
        List<C20688115qe> listLIZJ;
        Object next;
        String strLIZJ;
        C20817916Rq c20817916RqLIZIZ;
        Integer numLIZ;
        String str;
        C20817916Rq c20817916RqLIZIZ2;
        String strLIZIZ;
        C20819116Sc c20819116Sc = null;
        if (!c16ra.LIZIZ) {
            if (c16ra.LIZ) {
                C16S0 c16s0 = this.b2;
                if (c16s0 != null) {
                    DuxPopover duxPopover = c16s0.LIZ;
                    if (duxPopover != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                    }
                    c16s0.LIZ = null;
                }
                boolean z = !this.g2;
                this.g2 = z;
                C16SD.LIZ(z, this.x);
                C16SD.LIZIZ(this.b1, this.g2);
                setCollectButtonSelected(this.g2);
                DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                Context applicationContext = getContext().getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                DuxToastV2.makeShowSystemToast$default(duxToastV2, applicationContext, getResources().getString(R.string.__res_0x7f118d22), null, null, 0, false, null, false, 252, null);
                return;
            }
            DuxToastV2 duxToastV22 = DuxToastV2.INSTANCE;
            Context applicationContext2 = getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV22, applicationContext2, getResources().getString(R.string.__res_0x7f118d23), null, null, 0, false, null, false, 252, null);
            return;
        }
        if (!c16ra.LIZ) {
            DuxToastV2 duxToastV23 = DuxToastV2.INSTANCE;
            Context applicationContext3 = getContext().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
            DuxToastV2.makeShowSystemToast$default(duxToastV23, applicationContext3, getResources().getString(R.string.__res_0x7f118d23), null, null, 0, false, null, false, 252, null);
            return;
        }
        boolean z2 = !this.g2;
        this.g2 = z2;
        C16SD.LIZ(z2, this.x);
        C16SD.LIZIZ(this.b1, this.g2);
        setCollectButtonSelected(this.g2);
        Context activity = getContext();
        C16RC c16rc = c16ra.LIZLLL;
        if (c16rc == null) {
            return;
        }
        boolean zAreEqual = Intrinsics.areEqual(c16rc.LIZJ(), Boolean.TRUE);
        if (zAreEqual && C20520615Bh.LIZ(Boolean.valueOf(zAreEqual)) && (numLIZ = c16rc.LIZ()) != null && numLIZ.intValue() == 3) {
            if (!(activity instanceof Activity)) {
                return;
            }
            C16OA trackResponder = this.x;
            String str2 = this.b1;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
            try {
                String stringValue = SettingsManager.getInstance().getStringValue("poi_collect_return_visit_dialog_schema", "aweme://lynxview_popup/?bundle=collect_guide_modal_view_new%2Ftemplate.js&channel=aweme_poi_lynx_poi_detail_extra&popup_enter_type=bottom&close_by_gesture=1&mask_color=00000080&close_by_mask=1&radius=20&radius_use_dp=1&use_bdx=1&dynamic=1&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2F1325%2Fgecko%2Fresource%2Faweme_poi_lynx_poi_detail_extra%2Fcollect_guide_modal_view_new%2Ftemplate.js");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                Uri.Builder builderBuildUpon = Uri.parse(stringValue).buildUpon();
                builderBuildUpon.appendQueryParameter("enter_from", "project_detail_page");
                builderBuildUpon.appendQueryParameter("enter_method", "click_button");
                builderBuildUpon.appendQueryParameter("product_id", str2);
                String str3 = trackResponder.LIZ().get("product_type");
                if (str3 != null && str3.length() > 0) {
                    builderBuildUpon.appendQueryParameter("product_type", str3);
                }
                builderBuildUpon.appendQueryParameter("height", String.valueOf(UnitUtils.px2dp(C553640Lgl.LIZIZ(activity))));
                C16RC c16rc2 = c16ra.LIZLLL;
                if (c16rc2 != null && (c20817916RqLIZIZ2 = c16rc2.LIZIZ()) != null && (strLIZIZ = c20817916RqLIZIZ2.LIZIZ()) != null && strLIZIZ.length() > 0) {
                    builderBuildUpon.appendQueryParameter("enter_nearby_url", strLIZIZ);
                }
                builderBuildUpon.appendQueryParameter("is_groupon", ProfileManager.VERSION);
                C16RC c16rc3 = c16ra.LIZLLL;
                if (c16rc3 != null && Intrinsics.areEqual(c16rc3.LIZLLL(), Boolean.TRUE)) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                builderBuildUpon.appendQueryParameter("has_groupon_entry", str);
                String string = builderBuildUpon.build().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                SmartRouter.buildRoute(activity, string).open();
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.tra16.goo.col24.col25", "opcol1gumod6", "java/lang/Exception", ProfileManager.VERSION);
                ALog.w("CollectActionHelper", "openCollectGuideModal schema error", e);
                return;
            }
        }
        C16QA model = getModel();
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (listLIZJ = c16smLIZJ.LIZJ()) != null) {
            Iterator<T> it = listLIZJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C20688115qe) next).LJIILL(), "collect")) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C20688115qe c20688115qe = (C20688115qe) next;
            if (c20688115qe != null) {
                C16RC c16rc4 = c16ra.LIZLLL;
                if (c16rc4 == null || (c20817916RqLIZIZ = c16rc4.LIZIZ()) == null || (strLIZJ = c20817916RqLIZIZ.LIZ()) == null || strLIZJ.length() == 0) {
                    strLIZJ = c20688115qe.LIZJ();
                }
                c20819116Sc = new C20819116Sc(c20688115qe.LIZLLL(), c20688115qe.LIZJ(), strLIZJ);
            }
        }
        C16S0 c16s02 = this.b2;
        if (!(activity instanceof Activity) || c20819116Sc == null || c16s02 == null) {
            return;
        }
        View viewLJJJJZI = LJJJJZI(R.id._04x_res_0x7f0ab055);
        if (viewLJJJJZI != null && viewLJJJJZI.getVisibility() == 0) {
            C16SD.LIZJ((Activity) activity, LJJJJZI(R.id._04w_res_0x7f0ab054), (int) C931360aEd.LIZIZ(6), c16s02, c20819116Sc, this.x);
            return;
        }
        View viewLJJJJZI2 = LJJJJZI(R.id.d6a);
        if (viewLJJJJZI2 == null || viewLJJJJZI2.getVisibility() != 0) {
            return;
        }
        C16SD.LIZJ((Activity) activity, LJJJJZI(R.id._04y_res_0x7f0ab056), (int) C931360aEd.LIZIZ(10), c16s02, c20819116Sc, this.x);
    }

    public final void LJJLJLI(int i, ImageView imageView) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i);
        if (drawable != null) {
            DrawableCompat.setTint(drawable, -1);
        } else {
            drawable = null;
        }
        imageView.setImageDrawable(drawable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20816316Ra(Context context, InterfaceC1918100zu9 bizContext) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        boolean z = false;
        this.v = new LinkedHashMap();
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = bizContext.r0();
        this.w = goodsDetailBizContainerFragmentR0;
        this.x = new C16OA(bizContext);
        this.y = bizContext.getInfo().f13640X;
        this.C = "0";
        this.H = 1000;
        this.f4289J = new LinkedHashSet();
        this.P = IconDisplayType.NORMAL;
        this.W = -1;
        goodsDetailBizContainerFragmentR0.getClass();
        Context context2 = goodsDetailBizContainerFragmentR0.getContext();
        boolean z2 = this.Q;
        if (this.R && !this.V) {
            z = true;
        }
        this.P0 = C16GN.LIZJ(context2, z2, z);
        this.p1 = true;
        this.u1 = true;
        this.y1 = -1;
        this.L1 = true;
        this.x2 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 608));
        this.y2 = new AObjectS179S0100000_42(this, 150);
        this.G2 = new AObjectS93S0200000_42(this, bizContext, 21);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x0069 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0030 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJLL(int r10, java.util.List r11) {
        /*
            r9 = this;
            com.ss.android.ugc.aweme.trade.goods.view.IconDisplayType r1 = r9.P
            com.ss.android.ugc.aweme.trade.goods.view.IconDisplayType r0 = com.ss.android.ugc.aweme.trade.goods.view.IconDisplayType.NORMAL
            if (r1 == r0) goto L7
            return
        L7:
            r5 = 2131406939(0x7f0ab05b, float:1.8434915E38)
            android.view.View r0 = r9.LJJJJZI(r5)
            r4 = 8
            r0.setVisibility(r4)
            r3 = 2131406933(0x7f0ab055, float:1.8434903E38)
            android.view.View r0 = r9.LJJJJZI(r3)
            r0.setVisibility(r4)
            r2 = 2131406936(0x7f0ab058, float:1.843491E38)
            android.view.View r0 = r9.LJJJJZI(r2)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r0.setVisibility(r4)
            if (r11 != 0) goto L2c
            return
        L2c:
            java.util.Iterator r8 = r11.iterator()
        L30:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Lb6
            java.lang.Object r7 = r8.next()
            X.15qe r7 = (X.C20688115qe) r7
            if (r7 == 0) goto L30
            java.lang.String r6 = r7.LJIILL()
            if (r6 == 0) goto L30
            int r1 = r6.hashCode()
            r0 = -906336856(0xffffffffc9fa65a8, float:-2051253.0)
            if (r1 == r0) goto L9d
            r0 = 109400031(0x6854fdf, float:5.01464E-35)
            if (r1 == r0) goto L90
            r0 = 949444906(0x3897612a, float:7.218339E-5)
            if (r1 != r0) goto L30
            java.lang.String r0 = "collect"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L30
            boolean r0 = r9.G
            if (r0 == 0) goto L30
            android.view.View r6 = r9.LJJJJZI(r3)
        L67:
            if (r6 == 0) goto L30
            X.16RH r0 = r9.w
            X.16Lv r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 == 0) goto L82
            r6.setVisibility(r1)
            goto L30
        L82:
            r0 = 6
            if (r10 == r0) goto L8c
            r0 = 7
            if (r10 == r0) goto L8c
            r6.setVisibility(r4)
            goto L30
        L8c:
            r6.setVisibility(r1)
            goto L30
        L90:
            java.lang.String r0 = "share"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L30
            android.view.View r6 = r9.LJJJJZI(r5)
            goto L67
        L9d:
            java.lang.String r0 = "search"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L30
            java.lang.String r1 = r7.LJIIJ()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L30
            android.view.View r6 = r9.LJJJJZI(r2)
            goto L67
        Lb6:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816316Ra.LJJJLL(int, java.util.List):void");
    }

    public final void LJJJLZIJ(boolean z, boolean z2) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        if (!z) {
            IconDisplayType iconDisplayType = this.P;
            if (iconDisplayType == IconDisplayType.SHOW_ALL_IN_X_SCREEN) {
                LJLIIL();
                return;
            }
            if (iconDisplayType == IconDisplayType.SHOW_SHARE_IN_X_SCREEN || iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                if (this.u1) {
                    LJLIIL();
                    return;
                }
                int statusBarHeight = getStatusBarHeight() - DimensUtilKt.LIZIZ(Float.valueOf(10.0f));
                int translateYVal = getTranslateYVal();
                if (translateYVal > 0) {
                    LJLIIL();
                    View viewLJJJJZI = LJJJJZI(R.id.dyp);
                    float fMax = 1.0f;
                    if (statusBarHeight > 0) {
                        fMax = Math.max(Math.min(translateYVal / statusBarHeight, 1.0f), 0.0f);
                    }
                    viewLJJJJZI.setAlpha(fMax);
                    return;
                }
                LJJJJZI(R.id.dyp).setVisibility(8);
                ((ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057)).setVisibility(8);
                return;
            }
        }
        LJJJJZI(R.id.dyp).setVisibility(8);
        ((ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057)).setVisibility(0);
        ImageView imageView = (ImageView) LJJJJZI(R.id._04z_res_0x7f0ab057);
        C16QA model = getModel();
        String strLIZIZ = null;
        if (model != null && (c16smLIZJ = model.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null) {
            if (z) {
                C20817716Ro c20817716RoLIZ = c20817516RmLJIILL.LIZ();
                if (c20817716RoLIZ != null) {
                    strLIZIZ = c20817716RoLIZ.LIZIZ();
                }
            } else {
                C20817716Ro c20817716RoLIZLLL = c20817516RmLJIILL.LIZLLL();
                if (c20817716RoLIZLLL != null) {
                    strLIZIZ = c20817716RoLIZLLL.LIZIZ();
                }
            }
        }
        if (!z2 || z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        }
        LJJZ(imageView, strLIZIZ, R.drawable.__res_0x7f083021, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public final void LJJL(boolean z, boolean z2) {
        String strLJIILIIL;
        C16SM c16smLIZJ;
        String str = this.C;
        if (Intrinsics.areEqual(str, "2")) {
            C1189690gxI c1189690gxI = this.T1;
            if (c1189690gxI != null) {
                c1189690gxI.LIZIZ();
            }
            LJLIL(z, z2);
            return;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            if (z) {
                ((ImageView) LJJJJZI(R.id._040_res_0x7f0ab058)).setVisibility(8);
                LJJJJZI(R.id.xjb).setVisibility(8);
                C16QA model = getModel();
                if (model != null && (c16smLIZJ = model.LIZJ()) != null) {
                    strLJIILIIL = c16smLIZJ.LJIILIIL();
                } else {
                    strLJIILIIL = null;
                }
                if (!Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION)) {
                    return;
                }
                C1189690gxI c1189690gxI2 = this.T1;
                if (c1189690gxI2 != null) {
                    c1189690gxI2.LIZ.setVisibility(0);
                }
                LJJLIIIJLLLLLLLZ(false);
                return;
            }
            C1189690gxI c1189690gxI3 = this.T1;
            if (c1189690gxI3 != null) {
                c1189690gxI3.LIZIZ();
            }
            LJLIL(false, z2);
            return;
        }
        C1189690gxI c1189690gxI4 = this.T1;
        if (c1189690gxI4 != null) {
            c1189690gxI4.LIZIZ();
        }
        ((ImageView) LJJJJZI(R.id._040_res_0x7f0ab058)).setVisibility(8);
        LJJJJZI(R.id.xjb).setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLJI(androidx.recyclerview.widget.RecyclerView r10, java.util.Map<java.lang.String, java.lang.Integer> r11) {
        /*
            r9 = this;
            boolean r0 = r9.H1
            if (r0 == 0) goto L5
            return
        L5:
            androidx.recyclerview.widget.RecyclerView$LayoutManager r7 = r10.getLayoutManager()
            if (r7 != 0) goto Lc
            return
        Lc:
            int r8 = r9.LJJLIIIIJ(r10)
            r0 = -1
            if (r8 != r0) goto L14
            return
        L14:
            X.16RH r0 = r9.w
            X.16Lv r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r6 = 0
            if (r0 == 0) goto L69
            r5 = 1
            r4 = 1
            r3 = r6
        L2c:
            int r0 = r8 + r4
            android.view.View r2 = r7.findViewByPosition(r0)
            if (r2 == 0) goto L61
            int r1 = r2.getTop()
            int r0 = r9.P0
            if (r1 > r0) goto L92
            int r0 = r2.getHeight()
            if (r0 <= r5) goto L92
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r2)
            java.util.Iterator r2 = r0.iterator()
        L4a:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r1 = r2.next()
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto L4a
        L58:
            android.view.View r1 = (android.view.View) r1
            boolean r0 = r1 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto L61
            r3 = r1
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView r3 = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) r3
        L61:
            int r4 = r4 + 1
            r0 = 6
            if (r4 >= r0) goto L92
            goto L2c
        L67:
            r1 = r6
            goto L58
        L69:
            android.view.View r0 = r7.findViewByPosition(r8)
            if (r0 == 0) goto Lbf
            java.util.List r0 = com.bytedance.commerce.base.view.ViewKt.getChildren(r0)
            if (r0 == 0) goto Lbf
            java.util.Iterator r1 = r0.iterator()
        L79:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lbd
            java.lang.Object r3 = r1.next()
            boolean r0 = r3 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto L79
        L87:
            android.view.View r3 = (android.view.View) r3
        L89:
            boolean r0 = r3 instanceof com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
            if (r0 == 0) goto L91
            com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView r3 = (com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView) r3
            if (r3 != 0) goto L94
        L91:
            return
        L92:
            if (r3 == 0) goto L69
        L94:
            com.bytedance.ies.ugc.aweme.dito.model.BaseDitoModel r0 = r3.getModel()
            if (r0 == 0) goto La0
            X.0zhb r0 = r0.LIZIZ
            if (r0 == 0) goto La0
            java.lang.String r6 = r0.LIZIZ
        La0:
            java.lang.Object r0 = r11.get(r6)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto Lbc
            int r1 = r0.intValue()
            r0 = 0
            r9.L1 = r0
            com.google.android.material.tabs.TabLayout r0 = r9.P1
            if (r0 == 0) goto Lbc
            com.google.android.material.tabs.TabLayout$Tab r0 = r0.getTabAt(r1)
            if (r0 == 0) goto Lbc
            r0.select()
        Lbc:
            return
        Lbd:
            r3 = r6
            goto L87
        Lbf:
            r3 = r6
            goto L89
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816316Ra.LJLJI(androidx.recyclerview.widget.RecyclerView, java.util.Map):void");
    }

    public final void LJJJZ(boolean z, boolean z2) {
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZLLL;
        String str;
        C16SM c16smLIZJ2;
        C20817516Rm c20817516RmLJIILL2;
        C20817716Ro c20817716RoLIZ;
        if (!this.G) {
            LJJJJZI(R.id._04x_res_0x7f0ab055).setVisibility(4);
            ViewGroup.LayoutParams layoutParams = LJJJJZI(R.id._04x_res_0x7f0ab055).getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = 1;
            }
            LJJJJZI(R.id.d6a).setVisibility(4);
            ViewGroup.LayoutParams layoutParams2 = LJJJJZI(R.id.d6a).getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = 1;
                return;
            }
            return;
        }
        IconDisplayType iconDisplayType = this.P;
        if (iconDisplayType != IconDisplayType.NORMAL && !z) {
            if (iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                if (this.u1) {
                    LJJJJZI(R.id._04x_res_0x7f0ab055).setVisibility(4);
                    ViewGroup.LayoutParams layoutParams3 = LJJJJZI(R.id._04x_res_0x7f0ab055).getLayoutParams();
                    if (layoutParams3 != null) {
                        layoutParams3.width = 1;
                    }
                    LJJJJZI(R.id.d6a).setVisibility(0);
                    ViewGroup.LayoutParams layoutParams4 = LJJJJZI(R.id.d6a).getLayoutParams();
                    if (layoutParams4 != null) {
                        layoutParams4.width = (int) C931360aEd.LIZ(44.0f);
                    }
                    LJJLIIIJJI();
                    return;
                }
                int translateYVal = getTranslateYVal();
                if (translateYVal > 0) {
                    float f = translateYVal;
                    LJJJJZI(R.id.d6a).setTranslationY(f);
                    int statusBarHeight = getStatusBarHeight() - DimensUtilKt.LIZIZ(Float.valueOf(10.0f));
                    LJJJJZI(R.id._04x_res_0x7f0ab055).setVisibility(4);
                    ViewGroup.LayoutParams layoutParams5 = LJJJJZI(R.id._04x_res_0x7f0ab055).getLayoutParams();
                    if (layoutParams5 != null) {
                        layoutParams5.width = 1;
                    }
                    LJJJJZI(R.id.d6a).setVisibility(0);
                    ViewGroup.LayoutParams layoutParams6 = LJJJJZI(R.id.d6a).getLayoutParams();
                    if (layoutParams6 != null) {
                        layoutParams6.width = (int) C931360aEd.LIZ(44.0f);
                    }
                    View viewLJJJJZI = LJJJJZI(R.id.d6a);
                    float fMax = 1.0f;
                    if (statusBarHeight > 0) {
                        fMax = Math.max(Math.min(f / statusBarHeight, 1.0f), 0.0f);
                    }
                    viewLJJJJZI.setAlpha(fMax);
                    if (LJJJJZI(R.id.d6a).getAlpha() > 0.0f) {
                        LJJLIIIJJI();
                        return;
                    }
                    return;
                }
                LJJJJZI(R.id.d6a).setTranslationY(0.0f);
                LJJJJZI(R.id._04x_res_0x7f0ab055).setVisibility(4);
                ViewGroup.LayoutParams layoutParams7 = LJJJJZI(R.id._04x_res_0x7f0ab055).getLayoutParams();
                if (layoutParams7 != null) {
                    layoutParams7.width = 1;
                }
                LJJJJZI(R.id.d6a).setVisibility(4);
                ViewGroup.LayoutParams layoutParams8 = LJJJJZI(R.id.d6a).getLayoutParams();
                if (layoutParams8 == null) {
                    return;
                }
                layoutParams8.width = 1;
                return;
            }
            LJJJJZI(R.id._04x_res_0x7f0ab055).setVisibility(4);
            ViewGroup.LayoutParams layoutParams9 = LJJJJZI(R.id._04x_res_0x7f0ab055).getLayoutParams();
            if (layoutParams9 != null) {
                layoutParams9.width = 1;
            }
            LJJJJZI(R.id.d6a).setVisibility(0);
            ViewGroup.LayoutParams layoutParams10 = LJJJJZI(R.id.d6a).getLayoutParams();
            if (layoutParams10 != null) {
                layoutParams10.width = (int) C931360aEd.LIZ(44.0f);
            }
            LJJLIIIJJI();
            int translateYVal2 = getTranslateYVal();
            if (translateYVal2 > 0) {
                LJJJJZI(R.id.d6a).setTranslationY(translateYVal2);
                return;
            } else {
                LJJJJZI(R.id.d6a).setTranslationY(0.0f);
                return;
            }
        }
        LJJJJZI(R.id._04x_res_0x7f0ab055).setVisibility(0);
        ViewGroup.LayoutParams layoutParams11 = LJJJJZI(R.id._04x_res_0x7f0ab055).getLayoutParams();
        if (layoutParams11 != null) {
            layoutParams11.width = (int) C931360aEd.LIZ(44.0f);
        }
        LJJJJZI(R.id.d6a).setVisibility(4);
        ViewGroup.LayoutParams layoutParams12 = LJJJJZI(R.id.d6a).getLayoutParams();
        if (layoutParams12 != null) {
            layoutParams12.width = 1;
        }
        if (getAlpha() > 0.0f) {
            LJJLIIIJJI();
        }
        ImageView imageView = (ImageView) LJJJJZI(R.id._04w_res_0x7f0ab054);
        String strLIZJ = null;
        if (z) {
            C16QA model = getModel();
            if (model != null && (c16smLIZJ2 = model.LIZJ()) != null && (c20817516RmLJIILL2 = c16smLIZJ2.LJIILL()) != null && (c20817716RoLIZ = c20817516RmLJIILL2.LIZ()) != null) {
                strLIZJ = c20817716RoLIZ.LIZJ();
            }
        } else {
            C16QA model2 = getModel();
            if (model2 != null && (c16smLIZJ = model2.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZLLL = c20817516RmLJIILL.LIZLLL()) != null) {
                strLIZJ = c20817716RoLIZLLL.LIZJ();
            }
        }
        if (this.g2) {
            str = "#FE2C55";
        } else {
            str = "#161823";
            if (z2 && !z) {
                str = "#FFFFFF";
            }
        }
        LJJZ(imageView, strLIZJ, R.drawable.__res_0x7f084cfe, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    public final void LJJLI(boolean z, boolean z2) {
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZLLL;
        C16SM c16smLIZJ2;
        C20817516Rm c20817516RmLJIILL2;
        C20817716Ro c20817716RoLIZ;
        C16SK c16sk;
        C16SM c16smLIZJ3;
        if (!this.F) {
            LJJJJZI(R.id._043_res_0x7f0ab05b).setVisibility(8);
            LJJJJZI(R.id.x3u).setVisibility(8);
            return;
        }
        IconDisplayType iconDisplayType = this.P;
        IconDisplayType iconDisplayType2 = IconDisplayType.NORMAL;
        float fMax = 1.0f;
        String strLJ = null;
        C16SM c16smLIZJ4 = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        if (iconDisplayType != iconDisplayType2 && !z) {
            if (iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                if (this.u1) {
                    LJJJJZI(R.id._043_res_0x7f0ab05b).setVisibility(8);
                    LJJJJZI(R.id.x3u).setVisibility(0);
                    LJJLIIJ();
                    return;
                }
                int translateYVal = getTranslateYVal();
                if (translateYVal > 0) {
                    float f = translateYVal;
                    LJJJJZI(R.id.x3u).setTranslationY(f);
                    int statusBarHeight = getStatusBarHeight() - DimensUtilKt.LIZIZ(Float.valueOf(10.0f));
                    LJJJJZI(R.id._043_res_0x7f0ab05b).setVisibility(8);
                    LJJJJZI(R.id.x3u).setVisibility(0);
                    View viewLJJJJZI = LJJJJZI(R.id.x3u);
                    if (statusBarHeight > 0) {
                        fMax = Math.max(Math.min(f / statusBarHeight, 1.0f), 0.0f);
                    }
                    viewLJJJJZI.setAlpha(fMax);
                    if (LJJJJZI(R.id.x3u).getAlpha() > 0.0f) {
                        C16SK c16sk2 = this.u2;
                        if (c16sk2 != null) {
                            ViewGroup viewGroup = (ViewGroup) LJJJJZI(R.id.x3u);
                            C16QA model = getModel();
                            if (model != null) {
                                c16smLIZJ4 = model.LIZJ();
                            }
                            c16sk2.LIZ(viewGroup, c16smLIZJ4, this.b1);
                        }
                        LJJLIIJ();
                        return;
                    }
                    return;
                }
                LJJJJZI(R.id.x3u).setTranslationY(0.0f);
                LJJJJZI(R.id._043_res_0x7f0ab05b).setVisibility(8);
                LJJJJZI(R.id.x3u).setVisibility(8);
                return;
            }
            LJJJJZI(R.id._043_res_0x7f0ab05b).setVisibility(8);
            LJJJJZI(R.id.x3u).setVisibility(0);
            LJJLIIJ();
            int translateYVal2 = getTranslateYVal();
            if (translateYVal2 > 0) {
                LJJJJZI(R.id.x3u).setTranslationY(translateYVal2);
                return;
            } else {
                LJJJJZI(R.id.x3u).setTranslationY(0.0f);
                return;
            }
        }
        LJJJJZI(R.id.x3u).setVisibility(8);
        LJJJJZI(R.id._043_res_0x7f0ab05b).setVisibility(0);
        if (getAlpha() > 0.0f) {
            LJJLIIJ();
        }
        if (getAlpha() == 1.0f && this.P == iconDisplayType2 && (c16sk = this.u2) != null) {
            ViewGroup viewGroup2 = (ViewGroup) LJJJJZI(R.id._043_res_0x7f0ab05b);
            C16QA model2 = getModel();
            if (model2 != null) {
                c16smLIZJ3 = model2.LIZJ();
            } else {
                c16smLIZJ3 = null;
            }
            c16sk.LIZ(viewGroup2, c16smLIZJ3, this.b1);
        }
        ImageView imageView = (ImageView) LJJJJZI(R.id._042_res_0x7f0ab05a);
        if (z) {
            C16QA model3 = getModel();
            if (model3 != null && (c16smLIZJ2 = model3.LIZJ()) != null && (c20817516RmLJIILL2 = c16smLIZJ2.LJIILL()) != null && (c20817716RoLIZ = c20817516RmLJIILL2.LIZ()) != null) {
                strLJ = c20817716RoLIZ.LJ();
            }
        } else {
            C16QA model4 = getModel();
            if (model4 != null && (c16smLIZJ = model4.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZLLL = c20817516RmLJIILL.LIZLLL()) != null) {
                strLJ = c20817716RoLIZLLL.LJ();
            }
        }
        String str = "#161823";
        if (z2 && !z) {
            str = "#FFFFFF";
        }
        LJJZ(imageView, strLJ, R.drawable.__res_0x7f082b0a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    public final void LJLIL(boolean z, boolean z2) {
        C16SM c16smLIZJ;
        C20817516Rm c20817516RmLJIILL;
        C20817716Ro c20817716RoLIZLLL;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C16SM c16smLIZJ2;
        C20817516Rm c20817516RmLJIILL2;
        C20817716Ro c20817716RoLIZ;
        if (!z) {
            IconDisplayType iconDisplayType = this.P;
            if (iconDisplayType == IconDisplayType.SHOW_ALL_IN_X_SCREEN) {
                LJLILLLLZI();
                LJJLIIIJLLLLLLLZ(true);
                return;
            }
            if (iconDisplayType == IconDisplayType.SHOW_SHARE_IN_X_SCREEN || iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                if (!this.u1 && !this.E) {
                    int translateYVal = getTranslateYVal();
                    if (translateYVal > 0) {
                        int statusBarHeight = getStatusBarHeight() - DimensUtilKt.LIZIZ(Float.valueOf(10.0f));
                        LJLILLLLZI();
                        View viewLJJJJZI = LJJJJZI(R.id.xjb);
                        float fMax = 1.0f;
                        if (statusBarHeight > 0) {
                            fMax = Math.max(Math.min(translateYVal / statusBarHeight, 1.0f), 0.0f);
                        }
                        viewLJJJJZI.setAlpha(fMax);
                        if (LJJJJZI(R.id.xjb).getAlpha() > 0.0f) {
                            LJJLIIIJLLLLLLLZ(true);
                            return;
                        }
                        return;
                    }
                    LJJJJZI(R.id.xjb).setTranslationY(0.0f);
                    LJJJJZI(R.id.xjb).setVisibility(8);
                    ((ImageView) LJJJJZI(R.id._040_res_0x7f0ab058)).setVisibility(8);
                    return;
                }
                LJLILLLLZI();
                LJJLIIIJLLLLLLLZ(true);
                return;
            }
        }
        if (getAlpha() > 0.0f) {
            LJJLIIIJLLLLLLLZ(true);
        }
        ((ImageView) LJJJJZI(R.id._040_res_0x7f0ab058)).setVisibility(0);
        LJJJJZI(R.id.xjb).setVisibility(8);
        ImageView imageView = (ImageView) LJJJJZI(R.id._040_res_0x7f0ab058);
        String strLIZLLL = null;
        if (z) {
            C16QA model = getModel();
            if (model != null && (c16smLIZJ2 = model.LIZJ()) != null && (c20817516RmLJIILL2 = c16smLIZJ2.LJIILL()) != null && (c20817716RoLIZ = c20817516RmLJIILL2.LIZ()) != null) {
                strLIZLLL = c20817716RoLIZ.LIZLLL();
            }
        } else {
            C16QA model2 = getModel();
            if (model2 != null && (c16smLIZJ = model2.LIZJ()) != null && (c20817516RmLJIILL = c16smLIZJ.LJIILL()) != null && (c20817716RoLIZLLL = c20817516RmLJIILL.LIZLLL()) != null) {
                strLIZLLL = c20817716RoLIZLLL.LIZLLL();
            }
        }
        if (!z2 || z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        }
        LJJZ(imageView, strLIZLLL, R.drawable.__res_0x7f082d8b, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public final void LJJLL(ImageView imageView, String str, int i) {
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.display();
            return;
        }
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public final void LJJZ(ImageView imageView, String str, int i, int i2) {
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.display();
            return;
        }
        Drawable drawable = imageView.getDrawable();
        if (drawable == null) {
            return;
        }
        DrawableCompat.setTint(drawable, i2);
    }
}
