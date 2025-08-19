package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS179S0100000_42;
import Y.AObjectS93S0200000_42;
import Y.AObserverS238S0100000_4;
import Y.AObserverS271S0100000_42;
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
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.locallife.ability.model.AbilityEnum;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.locallife.cube.api.model.PublishEvent;
import com.bytedance.locallife.cube.api.model.PublishEventKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.dito.model.BaseDitoModel;
import com.bytedance.locallife.pdp.container.GoodsDetailBizContainerFragment;
import com.bytedance.locallife.pdp.view.IconDisplayType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.Gson;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.16Rb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20816416Rb extends BaseDitoView<C16P8> {
    public SimpleDraweeView A;
    public final AObjectS93S0200000_42 A4;
    public SimpleDraweeView B;
    public SimpleDraweeView C;
    public boolean C1;
    public int C2;
    public int C3;
    public FrameLayout D;
    public SimpleDraweeView E;
    public SimpleDraweeView F;
    public FrameLayout G;
    public String G2;
    public int G3;
    public FrameLayout H;
    public boolean H0;
    public boolean H1;
    public String H2;
    public String H3;
    public FrameLayout I;

    /* renamed from: J, reason: collision with root package name */
    public LinearLayout f4291J;
    public TabLayout K;
    public TabLayout L;
    public String L0;
    public boolean L1;
    public DuxTextView M;
    public RelativeLayout N;

    /* renamed from: O, reason: collision with root package name */
    public SimpleDraweeView f4292O;
    public FrameLayout P;
    public String P0;
    public IconDisplayType P1;
    public String P2;
    public boolean P3;
    public SimpleDraweeView Q;
    public FrameLayout R;
    public final C16RG S;
    public final C16OB T;
    public boolean T1;
    public boolean T2;
    public final Uri U;
    public int V;
    public boolean V0;
    public FrameLayout V1;
    public boolean V2;
    public boolean V3;
    public boolean W;
    public boolean b1;
    public IPoiLynxKitDelegate b2;
    public TabLayout b4;
    public boolean g1;
    public boolean g2;
    public C1189750gxO k4;
    public boolean l4;
    public C20818616Rx m4;
    public boolean n4;
    public boolean o3;
    public boolean o4;
    public int p1;
    public boolean p2;
    public C16SJ p4;
    public boolean q4;
    public final Lazy r4;
    public final boolean s4;
    public final boolean t4;
    public int u1;
    public boolean u2;
    public boolean u4;
    public View v;
    public final Set<String> v1;
    public int v2;
    public final boolean v4;
    public View w;
    public final AObjectS179S0100000_42 w4;
    public View x;
    public boolean x1;
    public C16SB x2;
    public final Lazy x4;
    public View y;
    public boolean y1;
    public Object y2;
    public final AObjectS179S0100000_42 y4;
    public SimpleDraweeView z;
    public boolean z4;

    /* JADX WARN: Removed duplicated region for block: B:103:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01e8  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0219  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x025d  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0274 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0276  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0307  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03c4  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03de  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0404  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0410  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:253:0x043e  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:265:0x046c  */
    /* JADX WARN: Removed duplicated region for block: B:268:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0498  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x04a5  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x04b5  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x04c2  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x04cc  */
    /* JADX WARN: Removed duplicated region for block: B:292:0x04e6  */
    /* JADX WARN: Removed duplicated region for block: B:322:0x055e  */
    /* JADX WARN: Removed duplicated region for block: B:394:0x06b9  */
    /* JADX WARN: Removed duplicated region for block: B:395:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:396:0x06c1  */
    /* JADX WARN: Removed duplicated region for block: B:397:0x06c4  */
    /* JADX WARN: Removed duplicated region for block: B:398:0x06c7  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x06cc  */
    /* JADX WARN: Removed duplicated region for block: B:401:0x06d4  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x070b  */
    /* JADX WARN: Removed duplicated region for block: B:422:0x071a  */
    /* JADX WARN: Removed duplicated region for block: B:445:0x0768  */
    /* JADX WARN: Removed duplicated region for block: B:446:0x076e  */
    /* JADX WARN: Removed duplicated region for block: B:447:0x0771  */
    /* JADX WARN: Removed duplicated region for block: B:448:0x0774  */
    /* JADX WARN: Removed duplicated region for block: B:451:0x077b  */
    /* JADX WARN: Removed duplicated region for block: B:454:0x0787  */
    /* JADX WARN: Removed duplicated region for block: B:457:0x0790  */
    /* JADX WARN: Removed duplicated region for block: B:467:0x07b4  */
    /* JADX WARN: Removed duplicated region for block: B:470:0x07c1  */
    /* JADX WARN: Removed duplicated region for block: B:484:0x07f0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:486:0x07f3  */
    /* JADX WARN: Removed duplicated region for block: B:487:0x07f5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01d5  */
    /* JADX WARN: Type inference failed for: r0v184, types: [X.16SB] */
    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIL() {
        /*
            Method dump skipped, instructions count: 2244
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816416Rb.LJJIL():void");
    }

    private final InterfaceC1492840oqF getAbilityService() {
        return (InterfaceC1492840oqF) this.r4.getValue();
    }

    public final ObjectAnimator getMAnimator() {
        Object value = this.x4.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-mAnimator>(...)");
        return (ObjectAnimator) value;
    }

    private final float getAlphaInNonFloat() {
        int i;
        if (this.P1 != IconDisplayType.NORMAL || this.V2 || !this.T2 || (i = this.C3) == 6 || i == 7) {
            return 1.0f;
        }
        return 0.0f;
    }

    private final String getSearchScreenType() {
        if (!this.V2 && !C16GP.LJFF(this.C3)) {
            return "7_screen";
        }
        return "full_screen";
    }

    private final boolean getSessionChangedWhenBindData() {
        String traceSessionId = this.S.getTraceSessionId();
        boolean z = !Intrinsics.areEqual(traceSessionId, this.H3);
        this.H3 = traceSessionId;
        return z;
    }

    private final int getTranslateYVal() {
        if (this.V2) {
            return 0;
        }
        return (getStatusBarHeight() - this.p1) - C1906080zal.LIZJ(Float.valueOf(10.0f));
    }

    public final void LJJJLL() {
        if (this.x1) {
            return;
        }
        this.x1 = true;
        this.T.LIZIZ("project_detail_nav_bar_show", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bar_name", getTitleTabStr())));
    }

    public final int getStatusBarHeight() {
        int i = this.V;
        if (i > 0) {
            return i;
        }
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(getContext());
        this.V = statusBarHeight;
        if (statusBarHeight <= 0) {
            return C1906080zal.LIZJ(Float.valueOf(24.0f));
        }
        return statusBarHeight;
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void LJJJI() {
        super.LJJJI();
        getDataCenter().LJJJJLL().removeObserver(this.y4);
        if (!C16PK.LIZIZ()) {
            getDataCenter().LJJJJL().removeObserver(this.A4);
        }
        C16SJ c16sj = this.p4;
        if (c16sj != null) {
            c16sj.LJI = null;
            c16sj.LJFF = null;
            ((ArrayList) c16sj.LJ).clear();
        }
    }

    public final void LJJJLIIL() {
        FrameLayout frameLayout = this.G;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
            frameLayout = null;
        }
        if (frameLayout.getVisibility() != 0) {
            FrameLayout frameLayout3 = this.R;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
            } else {
                frameLayout2 = frameLayout3;
            }
            if (frameLayout2.getVisibility() != 0) {
                return;
            }
        }
        if (!this.L1) {
            this.L1 = true;
            C16OB trackResponder = this.T;
            Intrinsics.checkNotNullParameter(trackResponder, "trackResponder");
        }
    }

    public final void LJJLIIIIJ() {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZ;
        String strLIZ;
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZ = c20817416RlLJIILL.LIZ()) != null && (strLIZ = c20817616RnLIZ.LIZ()) != null) {
            this.G3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        setBackground(null);
    }

    public final void LJJLIIIJJIZ() {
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

    public final void LJJLIIIJLJLI() {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZLLL;
        String strLIZ;
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL()) != null && (strLIZ = c20817616RnLIZLLL.LIZ()) != null) {
            this.G3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        setBackground(null);
    }

    public final void LJJLIIJ() {
        SimpleDraweeView simpleDraweeView = this.f4292O;
        FrameLayout frameLayout = null;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_detail_back");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(8);
        FrameLayout frameLayout2 = this.P;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close_x_screen_container");
            frameLayout2 = null;
        }
        frameLayout2.setVisibility(0);
        int translateYVal = getTranslateYVal();
        if (translateYVal > 0) {
            FrameLayout frameLayout3 = this.P;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("close_x_screen_container");
            } else {
                frameLayout = frameLayout3;
            }
            frameLayout.setTranslationY(translateYVal);
            return;
        }
        FrameLayout frameLayout4 = this.P;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close_x_screen_container");
        } else {
            frameLayout = frameLayout4;
        }
        frameLayout.setTranslationY(0.0f);
    }

    public final void LJJLJ() {
        FrameLayout frameLayout = this.D;
        FrameLayout frameLayout2 = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
            frameLayout = null;
        }
        frameLayout.setVisibility(0);
        SimpleDraweeView simpleDraweeView = this.E;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
            simpleDraweeView = null;
        }
        simpleDraweeView.setVisibility(8);
        int translateYVal = getTranslateYVal();
        if (translateYVal > 0) {
            FrameLayout frameLayout3 = this.D;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
            } else {
                frameLayout2 = frameLayout3;
            }
            frameLayout2.setTranslationY(translateYVal);
            return;
        }
        FrameLayout frameLayout4 = this.D;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
        } else {
            frameLayout2 = frameLayout4;
        }
        frameLayout2.setTranslationY(0.0f);
    }

    private final String getTitleTabStr() {
        C16SN c16snLIZJ;
        List<C20818716Ry> listLJIILJJIL;
        String strLIZ;
        StringBuilder sb = new StringBuilder();
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (listLJIILJJIL = c16snLIZJ.LJIILJJIL()) != null) {
            for (C20818716Ry c20818716Ry : listLJIILJJIL) {
                if (sb.length() > 0) {
                    sb.append(',');
                }
                if (c20818716Ry != null) {
                    strLIZ = c20818716Ry.LIZ();
                } else {
                    strLIZ = null;
                }
                if (C028N.LIZ(strLIZ)) {
                    sb.append(strLIZ);
                }
            }
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "stringBuilder.toString()");
        return string;
    }

    public final void LJJL() {
        Map<String, String> mapEmptyMap;
        C16SN c16snLIZJ;
        FrameLayout frameLayout = this.I;
        C16SV c16svLJII = null;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
            frameLayout = null;
        }
        if (frameLayout.getVisibility() != 0) {
            FrameLayout frameLayout2 = this.H;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                frameLayout2 = null;
            }
            if (frameLayout2.getVisibility() != 0) {
                return;
            }
        }
        if (!this.H1) {
            this.H1 = true;
            C16SJ c16sj = this.p4;
            if (c16sj != null) {
                C16P8 model = getModel();
                if (model != null && (c16snLIZJ = model.LIZJ()) != null) {
                    c16svLJII = c16snLIZJ.LJII();
                }
                mapEmptyMap = c16sj.LIZJ(c16svLJII);
            } else {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            C16OB c16ob = this.T;
            c16ob.LIZIZ("groupbuy_detail_show", MapsKt__MapsKt.plus(MapsKt__MapsKt.plus(c16ob.LIZ(), mapEmptyMap), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("action_type", "share"))));
        }
    }

    public final String getLifeHomepageFreshType() {
        boolean z;
        Map<String, String> mapLIZ = this.T.LIZ();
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
        String strR6 = HostServiceUtilsKt.LJJIJL().R6(str);
        if (strR6 != null) {
            if (strR6.length() > 0) {
                z2 = true;
            }
            if (z2) {
                return strR6;
            }
        }
        String str2 = mapLIZ.get("life_extra_info");
        if (str2 != null) {
            try {
                return new JSONObject(str2).optString("life_homepage_fresh_type");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.pd.v.goo13", "glifhomfre2ty", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Result.m1865boximpl(objCreateFailure);
                return null;
            }
        }
        return null;
    }

    public final String getSearchExtraMobParamsStr() throws JSONException {
        Map<String, String> mapLIZ = this.T.LIZ();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", mapLIZ.get("product_id"));
        jSONObject.put("product_type", mapLIZ.get("product_type"));
        jSONObject.put("screen_type", getSearchScreenType());
        Map<String, String> mapLIZLLL = HostServiceUtilsKt.LJJIJL().LIZLLL();
        if (mapLIZLLL != null) {
            for (Map.Entry<String, String> entry : mapLIZLLL.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject().apply {\n   …   }\n        }.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public final Object getSkuTabRawData() throws JSONException {
        C16SN c16snLIZJ;
        Object objLJIIIIZZ;
        Boolean boolLJIIJJI;
        C16SN c16snLIZJ2;
        C16SN c16snLIZJ3;
        Boolean boolLJIIJJI2 = null;
        try {
            Gson gsonLIZIZ = C02A8.LIZIZ();
            C16P8 model = getModel();
            if (model != null && (c16snLIZJ3 = model.LIZJ()) != null) {
                objLJIIIIZZ = c16snLIZJ3.LJIIIIZZ();
            } else {
                objLJIIIIZZ = null;
            }
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(gsonLIZIZ, objLJIIIIZZ);
            C16P8 model2 = getModel();
            if (model2 != null && (c16snLIZJ2 = model2.LIZJ()) != null) {
                boolLJIIJJI = c16snLIZJ2.LJIIJJI();
            } else {
                boolLJIIJJI = null;
            }
            jSONObjectAnyToJSONObject.put("tabMode", boolLJIIJJI);
            jSONObjectAnyToJSONObject.put("is_net_available", NetworkUtils.isNetworkAvailable(getContext()));
            return jSONObjectAnyToJSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.goo13", "gskutabrad", "org/json/JSONException", ProfileManager.VERSION);
            JSONObject jSONObject = new JSONObject();
            C16P8 model3 = getModel();
            if (model3 != null && (c16snLIZJ = model3.LIZJ()) != null) {
                boolLJIIJJI2 = c16snLIZJ.LJIIJJI();
            }
            jSONObject.put("tabMode", boolLJIIJJI2);
            jSONObject.put("is_net_available", NetworkUtils.isNetworkAvailable(getContext()));
            return jSONObject;
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        IPoiLynxKitDelegate iPoiLynxKitDelegate;
        super.onDestroy();
        getDitoViewModel().g.LJJJJZI(1, "goods_detail_fmp_complete").removeObserver(this.w4);
        C207611165u.LIZJ(this);
        if (getContext() instanceof Activity) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ImmersionBar.with((Activity) context).destroy();
        }
        C16SB c16sb = this.x2;
        if (c16sb != null && (iPoiLynxKitDelegate = this.b2) != null) {
            iPoiLynxKitDelegate.removeCubeListener(c16sb);
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.b2;
        if (iPoiLynxKitDelegate2 != null) {
            iPoiLynxKitDelegate2.destroy();
        }
    }

    public final void LJJLIIIJLLLLLLLZ() {
        ArrayList arrayList;
        String strLIZ;
        String strLIZIZ;
        boolean z;
        int i;
        C16SN c16sn;
        List<C20818716Ry> listLJIILJJIL;
        String strLIZIZ2;
        String strLIZ2;
        TabLayout tabLayout = this.b4;
        if (tabLayout == null) {
            return;
        }
        tabLayout.removeAllTabs();
        tabLayout.setTabGravity(!this.T1 ? 1 : 0);
        tabLayout.setTabMode(1);
        BaseDitoModel model = getModel();
        if (model != null && (c16sn = (C16SN) model.LIZJ()) != null && (listLJIILJJIL = c16sn.LJIILJJIL()) != null) {
            arrayList = new ArrayList();
            for (Object obj : listLJIILJJIL) {
                C20818716Ry c20818716Ry = (C20818716Ry) obj;
                if (c20818716Ry != null && (strLIZIZ2 = c20818716Ry.LIZIZ()) != null && C028N.LIZ(strLIZIZ2) && (strLIZ2 = c20818716Ry.LIZ()) != null && C028N.LIZ(strLIZ2) && !this.v1.contains(c20818716Ry.LIZ())) {
                    arrayList.add(obj);
                }
            }
        } else {
            arrayList = null;
        }
        if (this.H0) {
            if (arrayList == null || arrayList.isEmpty()) {
                tabLayout.setVisibility(8);
                return;
            }
        } else if (arrayList == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            C20818716Ry c20818716Ry2 = (C20818716Ry) arrayList.get(i3);
            if (c20818716Ry2 != null && (strLIZ = c20818716Ry2.LIZ()) != null && (strLIZIZ = c20818716Ry2.LIZIZ()) != null) {
                TabLayout.Tab tabNewTab = tabLayout.newTab();
                tabNewTab.setTag(strLIZ);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.S.getFragment().getContext()), R.layout.__res_0x7f0d2d29, this, false);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ViewGroup.LayoutParams(-2, -2));
                TextView getTabView$lambda$34$lambda$33 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._0tf_res_0x7f0aae86);
                Intrinsics.checkNotNullExpressionValue(getTabView$lambda$34$lambda$33, "getTabView$lambda$34$lambda$33");
                C1111104Gc.LIZJ(getTabView$lambda$34$lambda$33, 15.0f);
                getTabView$lambda$34$lambda$33.setText(strLIZIZ);
                if (C1878450ysC.LIZJ(getContext(), C305480BrT.LIZJ() * 1.0f) < 350) {
                    z = true;
                } else {
                    z = false;
                }
                int iLIZJ = C1906080zal.LIZJ(2);
                if (z) {
                    i = 0;
                    iLIZJ = 0;
                } else {
                    i = iLIZJ;
                }
                getTabView$lambda$34$lambda$33.setPadding(i, 0, iLIZJ, 0);
                tabNewTab.setCustomView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                tabLayout.addTab(tabNewTab, false);
                linkedHashMap.put(strLIZ, Integer.valueOf(i2));
                i2++;
            }
        }
        RecyclerView recyclerViewRc = this.S.rc();
        if (recyclerViewRc != null) {
            recyclerViewRc.setOnScrollListener(new ASListenerS14S0200000_42(this, linkedHashMap, 8));
        }
        TabLayout tabLayout2 = this.b4;
        if (tabLayout2 != null) {
            tabLayout2.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() { // from class: X.16Rc
                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabReselected(TabLayout.Tab tab) {
                    onTabSelected(tab);
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabUnselected(TabLayout.Tab tab) {
                    View customView;
                    TextView textView;
                    if (tab != null && (customView = tab.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0tf_res_0x7f0aae86)) != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66161823"));
                        textView.setTypeface(null, 0);
                    }
                }

                @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
                public final void onTabSelected(TabLayout.Tab tab) {
                    View customView;
                    TextView textView;
                    Object tag;
                    Object tag2;
                    C20816416Rb c20816416Rb = this.a;
                    if (c20816416Rb.V3) {
                        C16OB c16ob = c20816416Rb.T;
                        if (tab != null) {
                            tag = tab.getTag();
                        } else {
                            tag = null;
                        }
                        if (!(tag instanceof String) || tag == null) {
                            tag = "";
                        }
                        c16ob.LIZIZ("project_detail_nav_bar_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("click_type", tag)));
                        this.a.P3 = true;
                        Pair[] pairArr = new Pair[3];
                        pairArr[0] = TuplesKt.to("eventName", "top_model");
                        pairArr[1] = TuplesKt.to("offset", 8);
                        Pair[] pairArr2 = new Pair[2];
                        pairArr2[0] = TuplesKt.to("trace_session_id", this.a.S.getTraceSessionId());
                        if (tab != null) {
                            tag2 = tab.getTag();
                        } else {
                            tag2 = null;
                        }
                        pairArr2[1] = TuplesKt.to("component_name", tag2);
                        pairArr[2] = TuplesKt.to("params", MapsKt__MapsKt.hashMapOf(pairArr2));
                        C207611165u.LIZ(new PublishEvent(MapsKt__MapsKt.hashMapOf(pairArr)));
                    }
                    if (tab != null && (customView = tab.getCustomView()) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id._0tf_res_0x7f0aae86)) != null) {
                        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
                        textView.setTypeface(null, 1);
                    }
                    this.a.V3 = true;
                }
            });
        }
        RecyclerView recyclerViewRc2 = this.S.rc();
        if (recyclerViewRc2 != null) {
            LJJLJLI(recyclerViewRc2, linkedHashMap);
        }
    }

    public final void LJJLI() {
        boolean z;
        TabLayout tabLayout;
        C16SN c16snLIZJ;
        C16SN c16snLIZJ2;
        C20817416Rl c20817416RlLJIILL;
        Integer numLIZJ;
        float fLIZJ;
        int i;
        boolean z2;
        boolean z3;
        C16SN c16snLIZJ3;
        C20817416Rl c20817416RlLJIILL2;
        C20817616Rn c20817616RnLIZLLL;
        String strLIZ;
        int iLIZ;
        String strLJIILIIL;
        C16SN c16snLIZJ4;
        C16SN c16snLIZJ5;
        Boolean boolLJIIJJI;
        C16P8 model;
        C16SN c16snLIZJ6;
        C16P8 model2;
        C16SN c16snLIZJ7;
        C16SN c16snLIZJ8;
        C20817416Rl c20817416RlLJIILL3;
        Integer numLIZJ2;
        C16SN c16snLIZJ9;
        C20817416Rl c20817416RlLJIILL4;
        Integer numLIZIZ;
        int iIntValue = 60;
        float fMin = 1.0f;
        String strLJIILIIL2 = null;
        LinearLayout linearLayout = null;
        LinearLayout linearLayout2 = null;
        strLJIILIIL2 = null;
        boolean z4 = false;
        int iIntValue2 = 30;
        if (Intrinsics.areEqual(this.S.X2().e.getValue(), Boolean.TRUE)) {
            if (C20817216Rj.LIZ[this.P1.ordinal()] == 1 && !this.V2) {
                fLIZJ = (C1906080zal.LIZJ(60) - (Math.min(C1906080zal.LIZJ(60), Math.max(this.p1, 0)) * 1.0f)) / C1906080zal.LIZJ(60);
            } else {
                fLIZJ = 1.0f;
            }
            setAlpha(fLIZJ);
            if (getAlpha() <= 0.0f) {
                i = 4;
            } else {
                i = 0;
            }
            setVisibility(i);
            C16P8 model3 = getModel();
            if (model3 != null && (c16snLIZJ9 = model3.LIZJ()) != null && (c20817416RlLJIILL4 = c16snLIZJ9.LJIILL()) != null && (numLIZIZ = c20817416RlLJIILL4.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            }
            int iLIZJ = C1906080zal.LIZJ(Integer.valueOf(iIntValue));
            C16P8 model4 = getModel();
            if (model4 != null && (c16snLIZJ8 = model4.LIZJ()) != null && (c20817416RlLJIILL3 = c16snLIZJ8.LJIILL()) != null && (numLIZJ2 = c20817416RlLJIILL3.LIZJ()) != null) {
                iIntValue2 = numLIZJ2.intValue();
            }
            int iLIZJ2 = C1906080zal.LIZJ(Integer.valueOf(iIntValue2));
            if (this.u1 >= iLIZJ2) {
                z2 = true;
            } else {
                z2 = false;
            }
            C16P8 model5 = getModel();
            if (model5 != null && (c16snLIZJ5 = model5.LIZJ()) != null && (boolLJIIJJI = c16snLIZJ5.LJIIJJI()) != null && boolLJIIJJI.booleanValue() && (model = getModel()) != null && (c16snLIZJ6 = model.LIZJ()) != null && c16snLIZJ6.LJIIIIZZ() != null && (model2 = getModel()) != null && (c16snLIZJ7 = model2.LIZJ()) != null && c16snLIZJ7.LJIIIZ() != null) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.g2 = z3;
            if (z3 && !this.u2) {
                z4 = true;
            }
            if (z2) {
                C16P8 model6 = getModel();
                if (model6 != null && (c16snLIZJ4 = model6.LIZJ()) != null) {
                    strLJIILIIL = c16snLIZJ4.LJIILIIL();
                } else {
                    strLJIILIIL = null;
                }
                if (Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION) && !z4) {
                    LJJJLL();
                }
                LJJLIIIIJ();
            }
            if (z4) {
                setTitleVisibleForMultiTab(this.p2);
            } else {
                setTitleVisible(z2);
            }
            LJJJJJL(z2, true);
            LJJJJLI(z2, true);
            LJJJJLL(z2, true);
            LJJJJL(z2, true);
            float f = iLIZJ2 * 1.0f;
            float f2 = iLIZJ * 1.0f;
            if (z2) {
                LinearLayout linearLayout3 = this.f4291J;
                if (linearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("goods_header_container");
                } else {
                    linearLayout = linearLayout3;
                }
                if (f2 <= f) {
                    iLIZ = this.G3;
                } else {
                    iLIZ = C20818516Rw.LIZ((this.u1 - (f / f2)) - f, this.G3);
                }
                linearLayout.setBackgroundColor(iLIZ);
                return;
            }
            C16P8 model7 = getModel();
            if (model7 != null && (c16snLIZJ3 = model7.LIZJ()) != null && (c20817416RlLJIILL2 = c16snLIZJ3.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL2.LIZLLL()) != null && (strLIZ = c20817616RnLIZLLL.LIZ()) != null) {
                LinearLayout linearLayout4 = this.f4291J;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("goods_header_container");
                    linearLayout4 = null;
                }
                linearLayout4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                if (Unit.INSTANCE != null) {
                    return;
                }
            }
            if (this.P1 == IconDisplayType.NORMAL) {
                setBackground(ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f084cd5));
            }
            LinearLayout linearLayout5 = this.f4291J;
            if (linearLayout5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("goods_header_container");
            } else {
                linearLayout2 = linearLayout5;
            }
            linearLayout2.setBackgroundColor(C20818516Rw.LIZ(Math.min((int) f2, this.u1) / f2, this.G3));
            return;
        }
        C16P8 model8 = getModel();
        if (model8 != null && (c16snLIZJ2 = model8.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ2.LJIILL()) != null && (numLIZJ = c20817416RlLJIILL.LIZJ()) != null) {
            iIntValue2 = numLIZJ.intValue();
        }
        if (this.u1 >= C1906080zal.LIZJ(Integer.valueOf(iIntValue2))) {
            z = true;
            LJJLIIIIJ();
        } else {
            z = false;
            LJJLIIIJLJLI();
        }
        LJJJJJL(z, false);
        LJJJJLI(z, false);
        LJJJJLL(z, false);
        LJJJJL(z, false);
        LinearLayout linearLayout6 = this.f4291J;
        if (linearLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goods_header_container");
            linearLayout6 = null;
        }
        linearLayout6.setBackgroundColor(this.G3);
        C16P8 model9 = getModel();
        if (model9 != null && (c16snLIZJ = model9.LIZJ()) != null) {
            strLJIILIIL2 = c16snLIZJ.LJIILIIL();
        }
        if (Intrinsics.areEqual(strLJIILIIL2, ProfileManager.VERSION)) {
            TabLayout tabLayout2 = this.b4;
            if (tabLayout2 != null) {
                if (!Intrinsics.areEqual(this.L0, ProfileManager.VERSION) && !this.W) {
                    fMin = Math.min(1.0f, Math.max(0.0f, ((this.u1 * 1.0f) - C1906080zal.LIZJ(60)) / C1906080zal.LIZJ(60)));
                }
                tabLayout2.setAlpha(fMin);
            }
            TabLayout tabLayout3 = this.b4;
            if (tabLayout3 != null && tabLayout3.getAlpha() > 0.0f && (tabLayout = this.b4) != null && tabLayout.getVisibility() == 0) {
                LJJJLL();
            }
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() throws Throwable {
        View viewLIZ;
        String str;
        boolean zBooleanValue;
        int statusBarHeight;
        int iLIZJ;
        Boolean bool;
        Boolean bool2;
        List<String> listLJI;
        super.onCreate();
        boolean zBooleanValue2 = false;
        if (this.u4 && ((listLJI = HostServiceUtilsKt.LJJJJJL().LJI()) == null || listLJI.isEmpty())) {
            this.u4 = false;
        }
        C207611165u.LIZIZ(this);
        InterfaceC1914290zo0 interfaceC1914290zo0Ih = this.S.ih();
        View view = null;
        if (interfaceC1914290zo0Ih != null) {
            try {
                viewLIZ = interfaceC1914290zo0Ih.LIZ(R.layout.__res_0x7f0d2d58);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.goo13", "oc", "java/lang/Exception", ProfileManager.VERSION);
                HostServiceUtilsKt.LIZ().LIZIZ(e);
            }
            if (viewLIZ == null) {
                viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d58, this, false);
            }
        } else {
            viewLIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d2d58, this, false);
        }
        addView(viewLIZ);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j60);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(R.id.goods_detail_search_bar)");
        this.v = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.status_bar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(R.id.status_bar)");
        this.w = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.yqk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(R.id.spaceStub)");
        this.x = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._0vg_res_0x7f0aaed7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(R.id.topXScreenSpaceStub)");
        this.y = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._044_res_0x7f0ab05c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(R.id.trade_product_share_in_x_screen)");
        this.z = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04y_res_0x7f0ab056);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(R.id.trade_…duct_collect_in_x_screen)");
        this.A = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04v_res_0x7f0ab053);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(R.id.trade_product_close_in_x_screen)");
        this.B = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04w_res_0x7f0ab054);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(R.id.trade_product_collect)");
        this.C = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xjb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(R.id.search_x_screen_container)");
        this.D = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._040_res_0x7f0ab058);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(R.id.trade_product_search)");
        this.E = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._041_res_0x7f0ab059);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(R.id.trade_…oduct_search_in_x_screen)");
        this.F = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04x_res_0x7f0ab055);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(R.id.trade_product_collect_container)");
        this.G = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.x3u);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(R.id.share_in_screen_container)");
        this.H = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._043_res_0x7f0ab05b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(R.id.trade_product_share_container)");
        this.I = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j64);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(R.id.goods_header_container)");
        this.f4291J = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j62);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(R.id.goods_detail_title_tab_layout)");
        this.K = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j6z);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "findViewById(R.id.goods_…il_full_title_tab_layout)");
        this.L = (TabLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.j61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "findViewById(R.id.goods_detail_title)");
        this.M = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.kyu);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "findViewById(R.id.iconContainer)");
        this.N = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._04z_res_0x7f0ab057);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "findViewById(R.id.trade_product_detail_back)");
        this.f4292O = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.dyp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21, "findViewById(R.id.close_x_screen_container)");
        this.P = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById21;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._042_res_0x7f0ab05a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22, "findViewById(R.id.trade_product_share)");
        this.Q = (SimpleDraweeView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById22;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d6a);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23, "findViewById(R.id.collect_in_screen_container)");
        this.R = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById23;
        View view2 = this.v;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("goods_detail_search_bar");
            view2 = null;
        }
        this.k4 = new C1189750gxO(view2);
        ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 140);
        SimpleDraweeView simpleDraweeView = this.f4292O;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_detail_back");
            simpleDraweeView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(simpleDraweeView, new ACListenerS40S0100000_2(aLambdaS926S0100000_42, (Function1<? super View, Unit>) 1156));
        FrameLayout frameLayout = this.P;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close_x_screen_container");
            frameLayout = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS40S0100000_2(aLambdaS926S0100000_42, (Function1<? super View, Unit>) 1156));
        Object obj = getDitoViewModel().B.get("hide_nav_bar");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        this.T2 = TextUtils.equals(str, ProfileManager.VERSION);
        Object obj2 = getDitoViewModel().A.get("view_screen_include_full_in_popup");
        if ((obj2 instanceof Boolean) && (bool2 = (Boolean) obj2) != null) {
            zBooleanValue2 = bool2.booleanValue();
        }
        this.o3 = zBooleanValue2;
        Object obj3 = getDitoViewModel().A.get("view_screen_is_full");
        if ((obj3 instanceof Boolean) && (bool = (Boolean) obj3) != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        this.V2 = zBooleanValue;
        this.S.X2().e.observe(this, new AObserverS238S0100000_4(this, 6));
        this.S.z4().b.observe(this, new AObserverS271S0100000_42(this, 21));
        getDataCenter().LJJJJZI(1, "dialog_state_event").observe(this, new AObserverS271S0100000_42(this, 22));
        getDataCenter().LJJJJZI(1, "dialog_top_event").observe(this, new AObserverS271S0100000_42(this, 23));
        getDataCenter().LJJJJZI(1, "share_im_dialog_close_event").observe(this, new AObserverS271S0100000_42(this, 25));
        if (!C16PK.LIZIZ()) {
            getDataCenter().LJJJJL().observe(this, this.A4);
        }
        View view3 = this.w;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("status_bar");
            view3 = null;
        }
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (this.P1 == IconDisplayType.NORMAL && this.o3) {
            statusBarHeight = C1906080zal.LIZJ(6);
        } else {
            statusBarHeight = getStatusBarHeight();
        }
        layoutParams.height = statusBarHeight;
        View view4 = this.x;
        if (view4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("spaceStub");
            view4 = null;
        }
        view4.getLayoutParams().height = getStatusBarHeight();
        View view5 = this.y;
        if (view5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("topXScreenSpaceStub");
        } else {
            view = view5;
        }
        ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
        if (this.V2) {
            iLIZJ = getStatusBarHeight();
        } else {
            iLIZJ = C1906080zal.LIZJ(Float.valueOf(10.0f));
        }
        layoutParams2.height = iLIZJ;
    }

    public final void LJJJJIZL(int i) {
        FrameLayout frameLayout = this.V1;
        if (frameLayout == null) {
            return;
        }
        if (!this.g2) {
            frameLayout.setVisibility(8);
        } else {
            frameLayout.setVisibility(i);
        }
    }

    public final void LJJJJZI(int i) {
        if (this.P1 != IconDisplayType.NORMAL) {
            setEnabled(false);
            setClickable(false);
        } else if (i != 6 && i != 7) {
            setEnabled(true);
            setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS42S0100000_4(this, 107));
        } else {
            setEnabled(false);
            setClickable(false);
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.pd.v.goo13", "com_bytedance_locallife_pdp_view_GoodsHeaderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void setTitleVisibleForMultiTab(boolean z) {
        String strLJIILIIL;
        TabLayout tabLayout;
        TabLayout tabLayout2;
        C16SN c16snLIZJ;
        if (this.H0) {
            C16P8 model = getModel();
            if (model != null && (c16snLIZJ = model.LIZJ()) != null) {
                strLJIILIIL = c16snLIZJ.LJIILIIL();
            } else {
                strLJIILIIL = null;
            }
            if (Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION) && (tabLayout = this.b4) != null && tabLayout.getTabCount() == 0 && (tabLayout2 = this.b4) != null) {
                tabLayout2.setVisibility(8);
            }
        }
        if (z) {
            LJJJJIZL(0);
            TabLayout tabLayout3 = this.b4;
            if (tabLayout3 != null) {
                tabLayout3.setVisibility(0);
            }
            LJJJLL();
            return;
        }
        LJJJJIZL(8);
        TabLayout tabLayout4 = this.b4;
        if (tabLayout4 == null) {
            return;
        }
        tabLayout4.setVisibility(8);
    }

    public final void LJJJLZIJ(C1189720gxL c1189720gxL) {
        C16OB c16ob = this.T;
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", c1189720gxL.LIZ), TuplesKt.to("enter_from_second", c1189720gxL.LIZLLL), TuplesKt.to("project_detail_type", this.S.i7()), TuplesKt.to("screen_type", getSearchScreenType()));
        String str = this.H2;
        if (str != null) {
            mapMutableMapOf.put("spu_id", str);
        }
        c16ob.LIZIZ("pull_search", mapMutableMapOf);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPublishEvent(PublishEvent event) {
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
        if (Intrinsics.areEqual(string, this.S.getTraceSessionId()) && Intrinsics.areEqual(event.name(), "goods_detail_card_network_finish")) {
            Map<String, Object> mapParams2 = event.params();
            if (mapParams2 != null) {
                obj = mapParams2.get("result");
            } else {
                obj = null;
            }
            if (Intrinsics.areEqual(obj, "no_data") || Intrinsics.areEqual(obj, "error")) {
                Set<String> set = this.v1;
                Map<String, Object> mapParams3 = event.params();
                if (mapParams3 != null) {
                    obj2 = mapParams3.get("tag");
                }
                if (!(obj2 instanceof String) || obj2 == null) {
                    obj2 = "";
                }
                set.add(obj2);
                LJJLIIIJLLLLLLLZ();
            }
        }
    }

    private final void setCollectButtonSelected(boolean z) {
        int iIntValue;
        boolean z2;
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        Integer numLIZJ;
        SimpleDraweeView simpleDraweeView = this.C;
        SimpleDraweeView simpleDraweeView2 = null;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect");
            simpleDraweeView = null;
        }
        simpleDraweeView.setSelected(z);
        SimpleDraweeView simpleDraweeView3 = this.A;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_in_x_screen");
            simpleDraweeView3 = null;
        }
        simpleDraweeView3.setSelected(z);
        boolean zAreEqual = Intrinsics.areEqual(this.S.X2().e.getValue(), Boolean.TRUE);
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (numLIZJ = c20817416RlLJIILL.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = 30;
        }
        if (this.u1 >= C1906080zal.LIZJ(Integer.valueOf(iIntValue))) {
            z2 = true;
        } else {
            z2 = false;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        SimpleDraweeView simpleDraweeView4 = this.C;
        if (simpleDraweeView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect");
            simpleDraweeView4 = null;
        }
        Drawable drawable = simpleDraweeView4.getDrawable();
        if (drawable != null) {
            if (z) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            } else if (zAreEqual && !z2) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2 = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
            }
            DrawableCompat.setTint(drawable, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor2);
        }
        SimpleDraweeView simpleDraweeView5 = this.A;
        if (simpleDraweeView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_in_x_screen");
        } else {
            simpleDraweeView2 = simpleDraweeView5;
        }
        Drawable drawable2 = simpleDraweeView2.getDrawable();
        if (drawable2 != null) {
            if (!this.n4) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor3;
            }
            DrawableCompat.setTint(drawable2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x0091  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void setTitleVisible(boolean r7) {
        /*
            r6 = this;
            boolean r0 = r6.H0
            r4 = 0
            java.lang.String r5 = "1"
            r3 = 0
            if (r0 == 0) goto L36
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto L34
            java.lang.Object r0 = r0.LIZJ()
            X.16SN r0 = (X.C16SN) r0
            if (r0 == 0) goto L34
            java.lang.String r0 = r0.LJIILIIL()
        L1a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L36
            com.google.android.material.tabs.TabLayout r0 = r6.b4
            if (r0 == 0) goto L36
            int r0 = r0.getTabCount()
            if (r0 != 0) goto L36
            com.google.android.material.tabs.TabLayout r1 = r6.b4
            if (r1 == 0) goto L33
            r0 = 8
            r1.setVisibility(r0)
        L33:
            return
        L34:
            r0 = r3
            goto L1a
        L36:
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto L53
            java.lang.Object r0 = r0.LIZJ()
            X.16SN r0 = (X.C16SN) r0
            if (r0 == 0) goto L53
            java.lang.String r0 = r0.LJIILIIL()
        L48:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 == 0) goto L55
            com.google.android.material.tabs.TabLayout r2 = r6.b4
            if (r2 != 0) goto L5f
            return
        L53:
            r0 = r3
            goto L48
        L55:
            com.bytedance.dux.text.DuxTextView r2 = r6.M
            if (r2 != 0) goto L5f
            java.lang.String r0 = "goods_detail_title"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            return
        L5f:
            if (r7 == 0) goto L91
            X.16RG r0 = r6.S
            X.16MD r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L8d
            com.bytedance.locallife.dito.model.BaseDitoModel r0 = r6.getModel()
            if (r0 == 0) goto L87
            java.lang.Object r0 = r0.LIZJ()
            X.16SN r0 = (X.C16SN) r0
            if (r0 == 0) goto L87
            java.lang.String r3 = r0.LJIILIIL()
        L87:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r5)
            if (r0 == 0) goto L91
        L8d:
            r2.setVisibility(r4)
            return
        L91:
            r4 = 4
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816416Rb.setTitleVisible(boolean):void");
    }

    public final void LJJJZ(boolean z) {
        String str;
        if (z) {
            if (this.y1) {
                return;
            } else {
                this.y1 = true;
            }
        } else if (this.C1) {
            return;
        } else {
            this.C1 = true;
        }
        C1189750gxO c1189750gxO = this.k4;
        if (c1189750gxO != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(this.T.LIZ());
            linkedHashMap.put("screen_type", getSearchScreenType());
            c1189750gxO.LIZJ(linkedHashMap);
        }
        C16OB c16ob = this.T;
        Pair[] pairArr = new Pair[4];
        pairArr[0] = TuplesKt.to("enter_from", "product_page");
        if (z) {
            str = "product_page_search_icon";
        } else {
            str = "product_page_search_bar";
        }
        pairArr[1] = TuplesKt.to("enter_from_second", str);
        pairArr[2] = TuplesKt.to("project_detail_type", this.S.i7());
        pairArr[3] = TuplesKt.to("screen_type", getSearchScreenType());
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        String str2 = this.H2;
        if (str2 != null && C028N.LIZ(str2)) {
            mapMutableMapOf.put("spu_id", str2);
        }
        c16ob.LIZIZ("show_search", mapMutableMapOf);
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJZ(X.C16R9 r15) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816416Rb.LJJJJZ(X.16R9):void");
    }

    public final void LJJLIIIJ(int i, ImageView imageView) {
        Drawable drawable = ContextCompat.getDrawable(getContext(), i);
        if (drawable != null) {
            DrawableCompat.setTint(drawable, -1);
        } else {
            drawable = null;
        }
        imageView.setImageDrawable(drawable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20816416Rb(Context context, InterfaceC1916910zsE bizContext) {
        boolean z;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bizContext, "bizContext");
        GoodsDetailBizContainerFragment goodsDetailBizContainerFragmentR0 = bizContext.r0();
        this.S = goodsDetailBizContainerFragmentR0;
        this.T = new C16OB(bizContext);
        this.U = bizContext.getInfo().f8025Y;
        this.L0 = "0";
        this.p1 = 1000;
        this.v1 = new LinkedHashSet();
        this.P1 = IconDisplayType.NORMAL;
        this.v2 = -1;
        goodsDetailBizContainerFragmentR0.getClass();
        Context context2 = goodsDetailBizContainerFragmentR0.getContext();
        boolean z2 = this.T1;
        if (this.g2 && !this.u2) {
            z = true;
        } else {
            z = false;
        }
        this.C2 = C16GP.LIZJ(context2, z2, z);
        this.T2 = true;
        this.V2 = true;
        this.G3 = -1;
        this.V3 = true;
        this.r4 = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS340S0000000_42.get$arr$(54));
        this.s4 = getAbilityService().LIZ(AbilityEnum.COLLECT_SERVICE);
        this.t4 = getAbilityService().LIZ(AbilityEnum.SHARE_SERVICE);
        this.u4 = getAbilityService().LIZ(AbilityEnum.SEARCH_SERVICE);
        Integer num = (Integer) HostServiceUtilsKt.LJIJJ().LIZJ("goodsdetail_render_header_tab_after_fmp", Integer.TYPE, 0);
        this.v4 = num == null || num.intValue() != 0;
        this.w4 = new AObjectS179S0100000_42(this, 63);
        this.x4 = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 113));
        this.y4 = new AObjectS179S0100000_42(this, 61);
        this.A4 = new AObjectS93S0200000_42(this, bizContext, 2);
    }

    /* JADX WARN: Removed duplicated region for block: B:71:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b4 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJJ(int r10, java.util.List r11) {
        /*
            r9 = this;
            com.bytedance.locallife.pdp.view.IconDisplayType r1 = r9.P1
            com.bytedance.locallife.pdp.view.IconDisplayType r0 = com.bytedance.locallife.pdp.view.IconDisplayType.NORMAL
            if (r1 == r0) goto L7
            return
        L7:
            android.widget.FrameLayout r0 = r9.I
            java.lang.String r8 = "trade_product_share_container"
            r1 = 0
            if (r0 != 0) goto L12
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            r0 = r1
        L12:
            r2 = 8
            r0.setVisibility(r2)
            android.widget.FrameLayout r0 = r9.G
            java.lang.String r7 = "trade_product_collect_container"
            if (r0 != 0) goto L21
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            r0 = r1
        L21:
            r0.setVisibility(r2)
            com.facebook.drawee.view.SimpleDraweeView r0 = r9.E
            java.lang.String r6 = "trade_product_search"
            if (r0 != 0) goto L2e
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            r0 = r1
        L2e:
            r0.setVisibility(r2)
            if (r11 != 0) goto L34
            return
        L34:
            java.util.Iterator r5 = r11.iterator()
        L38:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto Lc8
            java.lang.Object r4 = r5.next()
            X.15qf r4 = (X.C20688215qf) r4
            if (r4 == 0) goto L38
            java.lang.String r3 = r4.LJIILL()
            if (r3 == 0) goto L38
            int r1 = r3.hashCode()
            r0 = -906336856(0xffffffffc9fa65a8, float:-2051253.0)
            if (r1 == r0) goto L83
            r0 = 109400031(0x6854fdf, float:5.01464E-35)
            if (r1 == r0) goto L73
            r0 = 949444906(0x3897612a, float:7.218339E-5)
            if (r1 != r0) goto L38
            java.lang.String r0 = "collect"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L38
            boolean r0 = r9.g1
            if (r0 == 0) goto L38
            android.widget.FrameLayout r3 = r9.G
            if (r3 != 0) goto L9f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r7)
            goto L38
        L73:
            java.lang.String r0 = "share"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L38
            android.widget.FrameLayout r3 = r9.I
            if (r3 != 0) goto L9f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r8)
            goto L38
        L83:
            java.lang.String r0 = "search"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L38
            java.lang.String r1 = r4.LJIIJ()
            java.lang.String r0 = "0"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L38
            com.facebook.drawee.view.SimpleDraweeView r3 = r9.E
            if (r3 != 0) goto L9f
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r6)
            goto L38
        L9f:
            X.16RG r0 = r9.S
            X.16MD r0 = r0.X2()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.e
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r1 = 0
            if (r0 == 0) goto Lb8
            r3.setVisibility(r1)
            goto L38
        Lb8:
            r0 = 6
            if (r10 == r0) goto Lc3
            r0 = 7
            if (r10 == r0) goto Lc3
            r3.setVisibility(r2)
            goto L38
        Lc3:
            r3.setVisibility(r1)
            goto L38
        Lc8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816416Rb.LJJJJJ(int, java.util.List):void");
    }

    public final void LJJJJJL(boolean z, boolean z2) {
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        String strLIZIZ = null;
        FrameLayout frameLayout = null;
        SimpleDraweeView simpleDraweeView = null;
        strLIZIZ = null;
        strLIZIZ = null;
        strLIZIZ = null;
        strLIZIZ = null;
        if (!z) {
            IconDisplayType iconDisplayType = this.P1;
            if (iconDisplayType == IconDisplayType.SHOW_ALL_IN_X_SCREEN) {
                LJJLIIJ();
                return;
            }
            if (iconDisplayType == IconDisplayType.SHOW_SHARE_IN_X_SCREEN || iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                if (this.V2) {
                    LJJLIIJ();
                    return;
                }
                int statusBarHeight = getStatusBarHeight() - C1906080zal.LIZJ(Float.valueOf(10.0f));
                int translateYVal = getTranslateYVal();
                if (translateYVal > 0) {
                    LJJLIIJ();
                    FrameLayout frameLayout2 = this.P;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("close_x_screen_container");
                    } else {
                        frameLayout = frameLayout2;
                    }
                    float fMax = 1.0f;
                    if (statusBarHeight > 0) {
                        fMax = Math.max(Math.min(translateYVal / statusBarHeight, 1.0f), 0.0f);
                    }
                    frameLayout.setAlpha(fMax);
                    return;
                }
                FrameLayout frameLayout3 = this.P;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("close_x_screen_container");
                    frameLayout3 = null;
                }
                frameLayout3.setVisibility(8);
                SimpleDraweeView simpleDraweeView2 = this.f4292O;
                if (simpleDraweeView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trade_product_detail_back");
                } else {
                    simpleDraweeView = simpleDraweeView2;
                }
                simpleDraweeView.setVisibility(8);
                return;
            }
        }
        FrameLayout frameLayout4 = this.P;
        if (frameLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("close_x_screen_container");
            frameLayout4 = null;
        }
        frameLayout4.setVisibility(8);
        SimpleDraweeView simpleDraweeView3 = this.f4292O;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_detail_back");
            simpleDraweeView3 = null;
        }
        simpleDraweeView3.setVisibility(0);
        SimpleDraweeView simpleDraweeView4 = this.f4292O;
        if (simpleDraweeView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_detail_back");
            simpleDraweeView4 = null;
        }
        C16P8 model = getModel();
        if (model != null && (c16snLIZJ = model.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null) {
            if (z) {
                C20817616Rn c20817616RnLIZ = c20817416RlLJIILL.LIZ();
                if (c20817616RnLIZ != null) {
                    strLIZIZ = c20817616RnLIZ.LIZIZ();
                }
            } else {
                C20817616Rn c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL();
                if (c20817616RnLIZLLL != null) {
                    strLIZIZ = c20817616RnLIZLLL.LIZIZ();
                }
            }
        }
        if (!z2 || z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        }
        LJJLIIIJJI(simpleDraweeView4, strLIZIZ, R.drawable.__res_0x7f083021, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public final void LJJJJLI(boolean z, boolean z2) {
        C16SN c16snLIZJ;
        FrameLayout frameLayout = null;
        FrameLayout frameLayout2 = null;
        strLJIILIIL = null;
        String strLJIILIIL = null;
        if (!this.u4) {
            FrameLayout frameLayout3 = this.D;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
            } else {
                frameLayout2 = frameLayout3;
            }
            frameLayout2.setVisibility(8);
            C1189750gxO c1189750gxO = this.k4;
            if (c1189750gxO != null) {
                c1189750gxO.LIZIZ();
                return;
            }
            return;
        }
        String str = this.L0;
        if (Intrinsics.areEqual(str, "2")) {
            C1189750gxO c1189750gxO2 = this.k4;
            if (c1189750gxO2 != null) {
                c1189750gxO2.LIZIZ();
            }
            LJJLIL(z, z2);
            return;
        }
        if (Intrinsics.areEqual(str, ProfileManager.VERSION)) {
            if (z) {
                SimpleDraweeView simpleDraweeView = this.E;
                if (simpleDraweeView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
                    simpleDraweeView = null;
                }
                simpleDraweeView.setVisibility(8);
                FrameLayout frameLayout4 = this.D;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
                    frameLayout4 = null;
                }
                frameLayout4.setVisibility(8);
                C16P8 model = getModel();
                if (model != null && (c16snLIZJ = model.LIZJ()) != null) {
                    strLJIILIIL = c16snLIZJ.LJIILIIL();
                }
                if (!Intrinsics.areEqual(strLJIILIIL, ProfileManager.VERSION)) {
                    return;
                }
                C1189750gxO c1189750gxO3 = this.k4;
                if (c1189750gxO3 != null) {
                    c1189750gxO3.LIZ.setVisibility(0);
                }
                LJJJZ(false);
                return;
            }
            C1189750gxO c1189750gxO4 = this.k4;
            if (c1189750gxO4 != null) {
                c1189750gxO4.LIZIZ();
            }
            LJJLIL(false, z2);
            return;
        }
        C1189750gxO c1189750gxO5 = this.k4;
        if (c1189750gxO5 != null) {
            c1189750gxO5.LIZIZ();
        }
        SimpleDraweeView simpleDraweeView2 = this.E;
        if (simpleDraweeView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
            simpleDraweeView2 = null;
        }
        simpleDraweeView2.setVisibility(8);
        FrameLayout frameLayout5 = this.D;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
        } else {
            frameLayout = frameLayout5;
        }
        frameLayout.setVisibility(8);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJLJLI(androidx.recyclerview.widget.RecyclerView r10, java.util.Map<java.lang.String, java.lang.Integer> r11) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20816416Rb.LJJLJLI(androidx.recyclerview.widget.RecyclerView, java.util.Map):void");
    }

    public final void LJJLIL(boolean z, boolean z2) {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZLLL;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
        C16SN c16snLIZJ2;
        C20817416Rl c20817416RlLJIILL2;
        C20817616Rn c20817616RnLIZ;
        String strLIZLLL = null;
        FrameLayout frameLayout = null;
        SimpleDraweeView simpleDraweeView = null;
        strLIZLLL = null;
        strLIZLLL = null;
        strLIZLLL = null;
        strLIZLLL = null;
        strLIZLLL = null;
        strLIZLLL = null;
        strLIZLLL = null;
        if (!z) {
            IconDisplayType iconDisplayType = this.P1;
            if (iconDisplayType == IconDisplayType.SHOW_ALL_IN_X_SCREEN) {
                LJJLJ();
                LJJJZ(true);
                return;
            }
            if (iconDisplayType == IconDisplayType.SHOW_SHARE_IN_X_SCREEN || iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                if (!this.V2 && !this.V0) {
                    int translateYVal = getTranslateYVal();
                    if (translateYVal > 0) {
                        int statusBarHeight = getStatusBarHeight() - C1906080zal.LIZJ(Float.valueOf(10.0f));
                        LJJLJ();
                        FrameLayout frameLayout2 = this.D;
                        if (frameLayout2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
                            frameLayout2 = null;
                        }
                        float fMax = 1.0f;
                        if (statusBarHeight > 0) {
                            fMax = Math.max(Math.min(translateYVal / statusBarHeight, 1.0f), 0.0f);
                        }
                        frameLayout2.setAlpha(fMax);
                        FrameLayout frameLayout3 = this.D;
                        if (frameLayout3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
                        } else {
                            frameLayout = frameLayout3;
                        }
                        if (frameLayout.getAlpha() > 0.0f) {
                            LJJJZ(true);
                            return;
                        }
                        return;
                    }
                    FrameLayout frameLayout4 = this.D;
                    if (frameLayout4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
                        frameLayout4 = null;
                    }
                    frameLayout4.setTranslationY(0.0f);
                    FrameLayout frameLayout5 = this.D;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
                        frameLayout5 = null;
                    }
                    frameLayout5.setVisibility(8);
                    SimpleDraweeView simpleDraweeView2 = this.E;
                    if (simpleDraweeView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
                    } else {
                        simpleDraweeView = simpleDraweeView2;
                    }
                    simpleDraweeView.setVisibility(8);
                    return;
                }
                LJJLJ();
                LJJJZ(true);
                return;
            }
        }
        if (getAlpha() > 0.0f) {
            LJJJZ(true);
        }
        SimpleDraweeView simpleDraweeView3 = this.E;
        if (simpleDraweeView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
            simpleDraweeView3 = null;
        }
        simpleDraweeView3.setVisibility(0);
        FrameLayout frameLayout6 = this.D;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("search_x_screen_container");
            frameLayout6 = null;
        }
        frameLayout6.setVisibility(8);
        SimpleDraweeView simpleDraweeView4 = this.E;
        if (simpleDraweeView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_search");
            simpleDraweeView4 = null;
        }
        if (z) {
            C16P8 model = getModel();
            if (model != null && (c16snLIZJ2 = model.LIZJ()) != null && (c20817416RlLJIILL2 = c16snLIZJ2.LJIILL()) != null && (c20817616RnLIZ = c20817416RlLJIILL2.LIZ()) != null) {
                strLIZLLL = c20817616RnLIZ.LIZLLL();
            }
        } else {
            C16P8 model2 = getModel();
            if (model2 != null && (c16snLIZJ = model2.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL()) != null) {
                strLIZLLL = c20817616RnLIZLLL.LIZLLL();
            }
        }
        if (!z2 || z) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823");
        } else {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF");
        }
        LJJLIIIJJI(simpleDraweeView4, strLIZLLL, R.drawable.__res_0x7f082d8b, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
    }

    public final void LJJJJL(boolean z, boolean z2) {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZLLL;
        String str;
        C16SN c16snLIZJ2;
        C20817416Rl c20817416RlLJIILL2;
        C20817616Rn c20817616RnLIZ;
        FrameLayout frameLayout = null;
        FrameLayout frameLayout2 = null;
        FrameLayout frameLayout3 = null;
        FrameLayout frameLayout4 = null;
        FrameLayout frameLayout5 = null;
        FrameLayout frameLayout6 = null;
        strLIZJ = null;
        strLIZJ = null;
        strLIZJ = null;
        strLIZJ = null;
        strLIZJ = null;
        strLIZJ = null;
        strLIZJ = null;
        String strLIZJ = null;
        if (this.g1 && this.s4) {
            IconDisplayType iconDisplayType = this.P1;
            if (iconDisplayType != IconDisplayType.NORMAL && !z) {
                if (iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                    if (this.V2) {
                        FrameLayout frameLayout7 = this.G;
                        if (frameLayout7 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                            frameLayout7 = null;
                        }
                        frameLayout7.setVisibility(4);
                        FrameLayout frameLayout8 = this.G;
                        if (frameLayout8 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                            frameLayout8 = null;
                        }
                        ViewGroup.LayoutParams layoutParams = frameLayout8.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.width = 1;
                        }
                        FrameLayout frameLayout9 = this.R;
                        if (frameLayout9 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                            frameLayout9 = null;
                        }
                        frameLayout9.setVisibility(0);
                        FrameLayout frameLayout10 = this.R;
                        if (frameLayout10 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                        } else {
                            frameLayout2 = frameLayout10;
                        }
                        ViewGroup.LayoutParams layoutParams2 = frameLayout2.getLayoutParams();
                        if (layoutParams2 != null) {
                            layoutParams2.width = C1906080zal.LIZJ(Float.valueOf(44.0f));
                        }
                        LJJJLIIL();
                        return;
                    }
                    int translateYVal = getTranslateYVal();
                    if (translateYVal > 0) {
                        FrameLayout frameLayout11 = this.R;
                        if (frameLayout11 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                            frameLayout11 = null;
                        }
                        float f = translateYVal;
                        frameLayout11.setTranslationY(f);
                        int statusBarHeight = getStatusBarHeight() - C1906080zal.LIZJ(Float.valueOf(10.0f));
                        FrameLayout frameLayout12 = this.G;
                        if (frameLayout12 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                            frameLayout12 = null;
                        }
                        frameLayout12.setVisibility(4);
                        FrameLayout frameLayout13 = this.G;
                        if (frameLayout13 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                            frameLayout13 = null;
                        }
                        ViewGroup.LayoutParams layoutParams3 = frameLayout13.getLayoutParams();
                        if (layoutParams3 != null) {
                            layoutParams3.width = 1;
                        }
                        FrameLayout frameLayout14 = this.R;
                        if (frameLayout14 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                            frameLayout14 = null;
                        }
                        frameLayout14.setVisibility(0);
                        FrameLayout frameLayout15 = this.R;
                        if (frameLayout15 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                            frameLayout15 = null;
                        }
                        ViewGroup.LayoutParams layoutParams4 = frameLayout15.getLayoutParams();
                        if (layoutParams4 != null) {
                            layoutParams4.width = C1906080zal.LIZJ(Float.valueOf(44.0f));
                        }
                        FrameLayout frameLayout16 = this.R;
                        if (frameLayout16 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                            frameLayout16 = null;
                        }
                        float fMax = 1.0f;
                        if (statusBarHeight > 0) {
                            fMax = Math.max(Math.min(f / statusBarHeight, 1.0f), 0.0f);
                        }
                        frameLayout16.setAlpha(fMax);
                        FrameLayout frameLayout17 = this.R;
                        if (frameLayout17 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                        } else {
                            frameLayout3 = frameLayout17;
                        }
                        if (frameLayout3.getAlpha() > 0.0f) {
                            LJJJLIIL();
                            return;
                        }
                        return;
                    }
                    FrameLayout frameLayout18 = this.R;
                    if (frameLayout18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                        frameLayout18 = null;
                    }
                    frameLayout18.setTranslationY(0.0f);
                    FrameLayout frameLayout19 = this.G;
                    if (frameLayout19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                        frameLayout19 = null;
                    }
                    frameLayout19.setVisibility(4);
                    FrameLayout frameLayout20 = this.G;
                    if (frameLayout20 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                        frameLayout20 = null;
                    }
                    ViewGroup.LayoutParams layoutParams5 = frameLayout20.getLayoutParams();
                    if (layoutParams5 != null) {
                        layoutParams5.width = 1;
                    }
                    FrameLayout frameLayout21 = this.R;
                    if (frameLayout21 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                        frameLayout21 = null;
                    }
                    frameLayout21.setVisibility(4);
                    FrameLayout frameLayout22 = this.R;
                    if (frameLayout22 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                    } else {
                        frameLayout4 = frameLayout22;
                    }
                    ViewGroup.LayoutParams layoutParams6 = frameLayout4.getLayoutParams();
                    if (layoutParams6 == null) {
                        return;
                    }
                    layoutParams6.width = 1;
                    return;
                }
                FrameLayout frameLayout23 = this.G;
                if (frameLayout23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                    frameLayout23 = null;
                }
                frameLayout23.setVisibility(4);
                FrameLayout frameLayout24 = this.G;
                if (frameLayout24 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                    frameLayout24 = null;
                }
                ViewGroup.LayoutParams layoutParams7 = frameLayout24.getLayoutParams();
                if (layoutParams7 != null) {
                    layoutParams7.width = 1;
                }
                FrameLayout frameLayout25 = this.R;
                if (frameLayout25 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                    frameLayout25 = null;
                }
                frameLayout25.setVisibility(0);
                FrameLayout frameLayout26 = this.R;
                if (frameLayout26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                    frameLayout26 = null;
                }
                ViewGroup.LayoutParams layoutParams8 = frameLayout26.getLayoutParams();
                if (layoutParams8 != null) {
                    layoutParams8.width = C1906080zal.LIZJ(Float.valueOf(44.0f));
                }
                LJJJLIIL();
                int translateYVal2 = getTranslateYVal();
                if (translateYVal2 > 0) {
                    FrameLayout frameLayout27 = this.R;
                    if (frameLayout27 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                    } else {
                        frameLayout5 = frameLayout27;
                    }
                    frameLayout5.setTranslationY(translateYVal2);
                    return;
                }
                FrameLayout frameLayout28 = this.R;
                if (frameLayout28 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                } else {
                    frameLayout6 = frameLayout28;
                }
                frameLayout6.setTranslationY(0.0f);
                return;
            }
            FrameLayout frameLayout29 = this.G;
            if (frameLayout29 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                frameLayout29 = null;
            }
            frameLayout29.setVisibility(0);
            FrameLayout frameLayout30 = this.G;
            if (frameLayout30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
                frameLayout30 = null;
            }
            ViewGroup.LayoutParams layoutParams9 = frameLayout30.getLayoutParams();
            if (layoutParams9 != null) {
                layoutParams9.width = C1906080zal.LIZJ(Float.valueOf(44.0f));
            }
            FrameLayout frameLayout31 = this.R;
            if (frameLayout31 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                frameLayout31 = null;
            }
            frameLayout31.setVisibility(4);
            FrameLayout frameLayout32 = this.R;
            if (frameLayout32 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
                frameLayout32 = null;
            }
            ViewGroup.LayoutParams layoutParams10 = frameLayout32.getLayoutParams();
            if (layoutParams10 != null) {
                layoutParams10.width = 1;
            }
            if (getAlpha() > 0.0f) {
                LJJJLIIL();
            }
            SimpleDraweeView simpleDraweeView = this.C;
            if (simpleDraweeView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect");
                simpleDraweeView = null;
            }
            if (z) {
                C16P8 model = getModel();
                if (model != null && (c16snLIZJ2 = model.LIZJ()) != null && (c20817416RlLJIILL2 = c16snLIZJ2.LJIILL()) != null && (c20817616RnLIZ = c20817416RlLJIILL2.LIZ()) != null) {
                    strLIZJ = c20817616RnLIZ.LIZJ();
                }
            } else {
                C16P8 model2 = getModel();
                if (model2 != null && (c16snLIZJ = model2.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL()) != null) {
                    strLIZJ = c20817616RnLIZLLL.LIZJ();
                }
            }
            if (this.n4) {
                str = "#FE2C55";
            } else {
                str = "#161823";
                if (z2 && !z) {
                    str = "#FFFFFF";
                }
            }
            LJJLIIIJJI(simpleDraweeView, strLIZJ, R.drawable.__res_0x7f084cfe, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            return;
        }
        FrameLayout frameLayout33 = this.G;
        if (frameLayout33 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
            frameLayout33 = null;
        }
        frameLayout33.setVisibility(4);
        FrameLayout frameLayout34 = this.G;
        if (frameLayout34 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_collect_container");
            frameLayout34 = null;
        }
        ViewGroup.LayoutParams layoutParams11 = frameLayout34.getLayoutParams();
        if (layoutParams11 != null) {
            layoutParams11.width = 1;
        }
        FrameLayout frameLayout35 = this.R;
        if (frameLayout35 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
            frameLayout35 = null;
        }
        frameLayout35.setVisibility(4);
        FrameLayout frameLayout36 = this.R;
        if (frameLayout36 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("collect_in_screen_container");
        } else {
            frameLayout = frameLayout36;
        }
        ViewGroup.LayoutParams layoutParams12 = frameLayout.getLayoutParams();
        if (layoutParams12 != null) {
            layoutParams12.width = 1;
        }
    }

    public final void LJJJJLL(boolean z, boolean z2) {
        C16SN c16snLIZJ;
        C20817416Rl c20817416RlLJIILL;
        C20817616Rn c20817616RnLIZLLL;
        C16SN c16snLIZJ2;
        C20817416Rl c20817416RlLJIILL2;
        C20817616Rn c20817616RnLIZ;
        C16SJ c16sj;
        C16SN c16snLIZJ3;
        String strLJ = null;
        FrameLayout frameLayout = null;
        FrameLayout frameLayout2 = null;
        FrameLayout frameLayout3 = null;
        C16SN c16snLIZJ4 = null;
        FrameLayout frameLayout4 = null;
        FrameLayout frameLayout5 = null;
        FrameLayout frameLayout6 = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        strLJ = null;
        if (!this.t4) {
            FrameLayout frameLayout7 = this.I;
            if (frameLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                frameLayout7 = null;
            }
            frameLayout7.setVisibility(4);
            FrameLayout frameLayout8 = this.I;
            if (frameLayout8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                frameLayout8 = null;
            }
            ViewGroup.LayoutParams layoutParams = frameLayout8.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = 1;
            }
            FrameLayout frameLayout9 = this.H;
            if (frameLayout9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                frameLayout9 = null;
            }
            frameLayout9.setVisibility(4);
            FrameLayout frameLayout10 = this.H;
            if (frameLayout10 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
            } else {
                frameLayout = frameLayout10;
            }
            ViewGroup.LayoutParams layoutParams2 = frameLayout.getLayoutParams();
            if (layoutParams2 != null) {
                layoutParams2.width = 1;
                return;
            }
            return;
        }
        if (!this.b1) {
            FrameLayout frameLayout11 = this.I;
            if (frameLayout11 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                frameLayout11 = null;
            }
            frameLayout11.setVisibility(8);
            FrameLayout frameLayout12 = this.H;
            if (frameLayout12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
            } else {
                frameLayout2 = frameLayout12;
            }
            frameLayout2.setVisibility(8);
            return;
        }
        IconDisplayType iconDisplayType = this.P1;
        IconDisplayType iconDisplayType2 = IconDisplayType.NORMAL;
        float fMax = 1.0f;
        if (iconDisplayType != iconDisplayType2 && !z) {
            if (iconDisplayType == IconDisplayType.SHOW_NOTHING_IN_X_SCREEN) {
                if (this.V2) {
                    FrameLayout frameLayout13 = this.I;
                    if (frameLayout13 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                        frameLayout13 = null;
                    }
                    frameLayout13.setVisibility(8);
                    FrameLayout frameLayout14 = this.H;
                    if (frameLayout14 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                    } else {
                        frameLayout3 = frameLayout14;
                    }
                    frameLayout3.setVisibility(0);
                    LJJL();
                    return;
                }
                int translateYVal = getTranslateYVal();
                if (translateYVal > 0) {
                    FrameLayout frameLayout15 = this.H;
                    if (frameLayout15 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                        frameLayout15 = null;
                    }
                    float f = translateYVal;
                    frameLayout15.setTranslationY(f);
                    int statusBarHeight = getStatusBarHeight() - C1906080zal.LIZJ(Float.valueOf(10.0f));
                    FrameLayout frameLayout16 = this.I;
                    if (frameLayout16 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                        frameLayout16 = null;
                    }
                    frameLayout16.setVisibility(8);
                    FrameLayout frameLayout17 = this.H;
                    if (frameLayout17 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                        frameLayout17 = null;
                    }
                    frameLayout17.setVisibility(0);
                    FrameLayout frameLayout18 = this.H;
                    if (frameLayout18 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                        frameLayout18 = null;
                    }
                    if (statusBarHeight > 0) {
                        fMax = Math.max(Math.min(f / statusBarHeight, 1.0f), 0.0f);
                    }
                    frameLayout18.setAlpha(fMax);
                    FrameLayout frameLayout19 = this.H;
                    if (frameLayout19 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                        frameLayout19 = null;
                    }
                    if (frameLayout19.getAlpha() > 0.0f) {
                        C16SJ c16sj2 = this.p4;
                        if (c16sj2 != null) {
                            FrameLayout frameLayout20 = this.H;
                            if (frameLayout20 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                                frameLayout20 = null;
                            }
                            C16P8 model = getModel();
                            if (model != null) {
                                c16snLIZJ4 = model.LIZJ();
                            }
                            c16sj2.LIZ(frameLayout20, c16snLIZJ4, this.H2);
                        }
                        LJJL();
                        return;
                    }
                    return;
                }
                FrameLayout frameLayout21 = this.H;
                if (frameLayout21 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                    frameLayout21 = null;
                }
                frameLayout21.setTranslationY(0.0f);
                FrameLayout frameLayout22 = this.I;
                if (frameLayout22 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                    frameLayout22 = null;
                }
                frameLayout22.setVisibility(8);
                FrameLayout frameLayout23 = this.H;
                if (frameLayout23 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                } else {
                    frameLayout4 = frameLayout23;
                }
                frameLayout4.setVisibility(8);
                return;
            }
            FrameLayout frameLayout24 = this.I;
            if (frameLayout24 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                frameLayout24 = null;
            }
            frameLayout24.setVisibility(8);
            FrameLayout frameLayout25 = this.H;
            if (frameLayout25 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                frameLayout25 = null;
            }
            frameLayout25.setVisibility(0);
            LJJL();
            int translateYVal2 = getTranslateYVal();
            if (translateYVal2 > 0) {
                FrameLayout frameLayout26 = this.H;
                if (frameLayout26 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
                } else {
                    frameLayout5 = frameLayout26;
                }
                frameLayout5.setTranslationY(translateYVal2);
                return;
            }
            FrameLayout frameLayout27 = this.H;
            if (frameLayout27 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
            } else {
                frameLayout6 = frameLayout27;
            }
            frameLayout6.setTranslationY(0.0f);
            return;
        }
        FrameLayout frameLayout28 = this.H;
        if (frameLayout28 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("share_in_screen_container");
            frameLayout28 = null;
        }
        frameLayout28.setVisibility(8);
        FrameLayout frameLayout29 = this.I;
        if (frameLayout29 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
            frameLayout29 = null;
        }
        frameLayout29.setVisibility(0);
        if (getAlpha() > 0.0f) {
            LJJL();
        }
        if (getAlpha() == 1.0f && this.P1 == iconDisplayType2 && (c16sj = this.p4) != null) {
            FrameLayout frameLayout30 = this.I;
            if (frameLayout30 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("trade_product_share_container");
                frameLayout30 = null;
            }
            C16P8 model2 = getModel();
            if (model2 != null) {
                c16snLIZJ3 = model2.LIZJ();
            } else {
                c16snLIZJ3 = null;
            }
            c16sj.LIZ(frameLayout30, c16snLIZJ3, this.H2);
        }
        SimpleDraweeView simpleDraweeView = this.Q;
        if (simpleDraweeView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trade_product_share");
            simpleDraweeView = null;
        }
        if (z) {
            C16P8 model3 = getModel();
            if (model3 != null && (c16snLIZJ2 = model3.LIZJ()) != null && (c20817416RlLJIILL2 = c16snLIZJ2.LJIILL()) != null && (c20817616RnLIZ = c20817416RlLJIILL2.LIZ()) != null) {
                strLJ = c20817616RnLIZ.LJ();
            }
        } else {
            C16P8 model4 = getModel();
            if (model4 != null && (c16snLIZJ = model4.LIZJ()) != null && (c20817416RlLJIILL = c16snLIZJ.LJIILL()) != null && (c20817616RnLIZLLL = c20817416RlLJIILL.LIZLLL()) != null) {
                strLJ = c20817616RnLIZLLL.LJ();
            }
        }
        String str = "#161823";
        if (z2 && !z) {
            str = "#FFFFFF";
        }
        LJJLIIIJJI(simpleDraweeView, strLJ, R.drawable.__res_0x7f082b0a, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
    }

    public final void LJJLIIIJILLIZJL(ImageView imageView, String str, int i) {
        if (str != null) {
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(str);
            lightenImageRequestBuilderLoad.intoImageView(imageView);
            lightenImageRequestBuilderLoad.LJIJI = i;
            lightenImageRequestBuilderLoad.display();
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        imageView.setImageDrawable(ContextCompat.getDrawable(getContext(), i));
    }

    public final void LJJLIIIJJI(ImageView imageView, String str, int i, int i2) {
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
