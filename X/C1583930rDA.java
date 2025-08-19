package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.view.MaxWidthLinearLayout;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1017S0100000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rDA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583930rDA extends FrameLayout {
    public final C1583980rDF a;
    public Map<Integer, View> b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final GridLayoutManager f;
    public final C1584050rDM g;
    public final C1584110rDS h;
    public final RecyclerView i;
    public final C297770Bf2 j;
    public int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f3460m;

    public final boolean getEnableActivityEmoji() {
        return this.d;
    }

    public final boolean getEnableFusionEmoji() {
        return this.e;
    }

    public final boolean getEnableSubscribeEmoji() {
        return this.c;
    }

    public final C1583980rDF getExpressionPanelConfig() {
        return this.a;
    }

    public final boolean getSelfIsVisibility() {
        if (getVisibility() == 0 && getHeight() > 0 && getWidth() > 0 && getAlpha() > 0.0f) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        PluginProperty<Integer> pluginProperty = InterfaceC1584170rDY.LJIJJ;
        Integer numValueOf = Integer.valueOf(this.k);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        PluginProperty<Boolean> pluginProperty2 = InterfaceC1584170rDY.LJIJI;
        Boolean bool = Boolean.FALSE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool);
        this.g.LJJIFFI();
        this.f3460m.dispose();
        Iterator<T> it = this.h.b.iterator();
        while (it.hasNext()) {
            ((ExpressionSection) it.next()).LIZLLL();
        }
        super.onDetachedFromWindow();
    }

    public final View LIZ(int i) {
        if (this.b == null) {
            this.b = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.b.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.b.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.newboard.ExpressionBoardV3", "com_bytedance_android_livesdk_widget_newboard_ExpressionBoardV3_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setOnCommentSendDelegate(InterfaceC1581650r9U onCommentSendDelegate) {
        Intrinsics.checkNotNullParameter(onCommentSendDelegate, "onCommentSendDelegate");
        this.j.Zk1().setValue(onCommentSendDelegate);
        int iMax = Math.max(Math.min(this.k, ((ArrayList) this.g.j).size() - 1), 0);
        InterfaceC1581650r9U value = this.j.Zk1().getValue();
        if (value != null) {
            value.LJI(((InterfaceC1584040rDL) ((ArrayList) this.g.j).get(iMax)).getPageName());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1583930rDA(Context context, C1583980rDF expressionPanelConfig) throws Throwable {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIb1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIN0;
        Integer numLIZ;
        int i;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIN02;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        C1584160rDX value;
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ02;
        C1584160rDX value2;
        MaxWidthLinearLayout maxWidthLinearLayout;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(expressionPanelConfig, "expressionPanelConfig");
        this.a = expressionPanelConfig;
        this.b = new LinkedHashMap();
        boolean z = expressionPanelConfig.LIZ;
        boolean z2 = expressionPanelConfig.LIZIZ;
        this.c = z2;
        boolean z3 = expressionPanelConfig.LIZJ;
        this.d = z3;
        boolean z4 = expressionPanelConfig.LIZLLL;
        this.e = z4;
        this.f = new GridLayoutManager(context, 2);
        C297770Bf2 c297770Bf2 = new C297770Bf2();
        this.j = c297770Bf2;
        this.l = -1;
        this.f3460m = new CompositeDisposable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3b45, this, true);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0623a8));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hl8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        SSViewPager sSViewPager = (SSViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (!z && (maxWidthLinearLayout = (MaxWidthLinearLayout) LIZ(R.id.qmf)) != null) {
            maxWidthLinearLayout.setMaxWidth(UtilityKotlinExtentionsKt.LJIIJ(480));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hmh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.g = new C1584050rDM(context, sSViewPager, c297770Bf2);
        C1583960rDD c1583960rDD = new C1583960rDD();
        c1583960rDD.LJI = z3;
        c1583960rDD.LJII = z4;
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C1583740rCr(z, c1583960rDD));
        if (z2 && ((interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI()) == null || (interfaceC1162204ZtSQ02 = interfaceC1576830r1iLJIIJJI.sQ0()) == null || (value2 = interfaceC1162204ZtSQ02.getValue()) == null || value2.LIZIZ != 0)) {
            arrayListArrayListOf.add(new C1578330r48(z, expressionPanelConfig.LJFF));
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListArrayListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1584040rDL) it.next()).LIZIZ());
        }
        C1584110rDS c1584110rDS = new C1584110rDS(this.i, arrayList, true);
        this.h = c1584110rDS;
        if (!arrayListArrayListOf.isEmpty()) {
            this.i.setLayoutManager(this.f);
            this.i.setAdapter(c1584110rDS);
            C1584050rDM c1584050rDM = this.g;
            ALambdaS1017S0100000_32 aLambdaS1017S0100000_32 = new ALambdaS1017S0100000_32(this, 7);
            c1584050rDM.getClass();
            c1584050rDM.d.add(aLambdaS1017S0100000_32);
            this.g.setData(arrayListArrayListOf);
            c1584110rDS.d = new ALambdaS969S0100000_32(this, 99);
            if (this.k < arrayListArrayListOf.size()) {
                InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI2 = C1635900sYz.LJIIJJI();
                if (interfaceC1576830r1iLJIIJJI2 != null && (interfaceC1162204ZtIN0 = interfaceC1576830r1iLJIIJJI2.iN0()) != null && interfaceC1162204ZtIN0.getValue().booleanValue() && ((numLIZ = InterfaceC1584170rDY.LJIJJ.LIZ()) == null || numLIZ.intValue() != 1)) {
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI3 = C1635900sYz.LJIIJJI();
                    if (interfaceC1576830r1iLJIIJJI3 != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI3.sQ0()) != null && (value = interfaceC1162204ZtSQ0.getValue()) != null && value.LIZIZ == 1) {
                        i = this.l;
                    } else {
                        i = 0;
                    }
                    this.k = i;
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI4 = C1635900sYz.LJIIJJI();
                    if (interfaceC1576830r1iLJIIJJI4 != null && (interfaceC1162204ZtIN02 = interfaceC1576830r1iLJIIJJI4.iN0()) != null) {
                        interfaceC1162204ZtIN02.setValue(Boolean.FALSE);
                    }
                } else {
                    Integer numLIZ2 = InterfaceC1584170rDY.LJIJJ.LIZ();
                    Intrinsics.checkNotNullExpressionValue(numLIZ2, "getValue(...)");
                    this.k = numLIZ2.intValue();
                }
                c1584110rDS.f.add(Integer.valueOf(this.k));
                this.g.b.setCurrentItem(this.k, false);
            } else {
                c1584110rDS.f.add(0);
                this.g.b.setCurrentItem(0, false);
            }
        }
        if (arrayListArrayListOf.size() <= 1) {
            UtilityKotlinExtentionsKt.LJIJI(this.i);
            UIUtils.updateLayoutMargin(LIZ(R.id.hlp), -3, -3, -3, UtilityKotlinExtentionsKt.LJIIJ(2));
            C297770Bf2 c297770Bf22 = this.j;
            ((InterfaceC1162304Zu) c297770Bf22.c.LIZ(c297770Bf22, C297770Bf2.d[1])).setValue(Boolean.FALSE);
        } else {
            C297770Bf2 c297770Bf23 = this.j;
            ((InterfaceC1162304Zu) c297770Bf23.c.LIZ(c297770Bf23, C297770Bf2.d[1])).setValue(Boolean.TRUE);
        }
        View viewLIZ = LIZ(R.id.hln);
        if (viewLIZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewLIZ, new ACListenerS43S0100000_6(this, 309));
        }
        LiveAccessibilityHelper.LIZ(LIZ(R.id.hln), C1621630sBy.LJJIII(R.string.__res_0x7f118db0));
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI5 = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI5 != null && (interfaceC1162204ZtIb1 = interfaceC1576830r1iLJIIJJI5.Ib1()) != null && (observableOnValueChanged = interfaceC1162204ZtIb1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(arrayList, (ArrayList<ExpressionSection>) this, (C1583930rDA) 262), 429))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f3460m);
        }
    }
}
