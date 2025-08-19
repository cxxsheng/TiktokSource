package X;

import Y.AConsumerS108S0100000_21;
import Y.AFunctionS454S0100000_21;
import android.content.Context;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.mob.ItemMobParam;
import com.ss.android.ugc.aweme.search.performance.SearchPerformanceHelper;
import com.ss.android.ugc.aweme.xsearch.cityhorizontal.SearchHorizontalViewV2;
import defpackage.v2;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Y8L, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y8L extends FrameLayout implements C0B3T, InterfaceC889180Ynh {
    public final SearchHorizontalViewV2 a;
    public Disposable b;
    public Integer c;
    public ReadableMap d;
    public Map<String, ? extends Object> e;
    public boolean f;
    public boolean g;
    public boolean h;
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> i;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this.a.s2();
    }

    public final JSONObject getCustomInfo() {
        return C2291071EfG.LIZIZ("search-horizontal-v2", null);
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return this.a.s2().n2();
    }

    public final void LIZIZ() {
        if (this.g && this.f) {
            this.b = Flowable.LJIL(this.d).map(new AFunctionS454S0100000_21(new ALambdaS905S0100000_21(this, 223), 3)).subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS108S0100000_21(new ALambdaS905S0100000_21(this, 224), 15), new AConsumerS108S0100000_21(AFLambdaS356S0000000_4.get$arr$(619), 15));
        }
    }

    public final void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.i = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0Y8L(Context context) {
        InterfaceC872300Y3t interfaceC872300Y3t;
        a0 a0Var;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        C0Y11 c0y11 = null;
        C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
        int i = SearchHorizontalViewV2.p;
        if (c0yssLIZ != null) {
            interfaceC872300Y3t = c0yssLIZ.LIZIZ;
            a0Var = c0yssLIZ.LIZ;
            c0y11 = c0yssLIZ.LIZJ;
        } else {
            interfaceC872300Y3t = null;
            a0Var = null;
        }
        SearchHorizontalViewV2 searchHorizontalViewV2 = new SearchHorizontalViewV2(SearchPerformanceHelper.LIZJ(R.layout.__res_0x7f0d3256, this), interfaceC872300Y3t, a0Var, c0y11, this);
        this.a = searchHorizontalViewV2;
        ItemMobParam.LJLIL.getClass();
        searchHorizontalViewV2.LJJII(new ItemMobParam());
        addView(searchHorizontalViewV2.itemView);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.cityhorizontal.SearchHorizontalV2ForLynx", "com_ss_android_ugc_aweme_xsearch_cityhorizontal_SearchHorizontalV2ForLynx_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C0B3T
    public final void LIZ(String event, Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(data, "data");
        Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.i;
        if (function2 != null) {
            function2.invoke(event, data);
        }
    }
}
