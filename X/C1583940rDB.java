package X;

import Y.ACListenerS43S0100000_6;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.uikit.viewpager.SSViewPager;
import com.bytedance.android.livesdk.model.ExpressionSection;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1017S0100000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0rDB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1583940rDB extends FrameLayout implements InterfaceC1584560rEB {
    public final int a;
    public final C1583960rDD b;
    public final LinearLayoutManager c;
    public final C1584050rDM d;
    public final C1584110rDS e;
    public final RecyclerView f;
    public final TextView g;
    public final View h;
    public final View i;
    public int j;
    public final C297770Bf2 k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f3461m;
    public final int n;

    public final C1583960rDD getParam() {
        return this.b;
    }

    public final int getParentViewHeight() {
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
        Integer numValueOf = Integer.valueOf(this.l);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, numValueOf);
        PluginProperty<Boolean> pluginProperty2 = InterfaceC1584170rDY.LJIJI;
        Boolean bool = Boolean.FALSE;
        pluginProperty2.getClass();
        C289910BHu.LJ(pluginProperty2, bool);
        this.d.LJJIFFI();
        this.f3461m.dispose();
        super.onDetachedFromWindow();
    }

    public final void setOnCommentSendDelegate(InterfaceC1581650r9U onCommentSendDelegate) {
        Intrinsics.checkNotNullParameter(onCommentSendDelegate, "onCommentSendDelegate");
        this.k.Zk1().setValue(onCommentSendDelegate);
    }

    @Override // X.InterfaceC1584560rEB
    public final void LIZ(String str) {
        int i;
        if (!this.b.LIZIZ) {
            TextView textView = this.g;
            if (TextUtils.isEmpty(str)) {
                i = 4;
            } else {
                i = 0;
            }
            UIUtils.setViewVisibility(textView, i);
        }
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.w.boa.ExpressionBoard", "com_bytedance_android_livesdk_widget_board_ExpressionBoard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZIZ(View view, String str) {
        view.setTag(str);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                for (View view2 : UtilityKotlinExtentionsKt.LJII(viewGroup)) {
                    view2.setTag(str);
                    LIZIZ(view2, str);
                }
            }
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (Intrinsics.areEqual(changedView, this)) {
            String str = "";
            if (i == 0) {
                Object tag = changedView.getTag();
                if (tag == null || (string = tag.toString()) == null) {
                    string = "";
                }
                LIZIZ(this, string);
                InterfaceC1581650r9U value = this.k.Zk1().getValue();
                if (value != null) {
                    String pageName = ((InterfaceC1584040rDL) ((ArrayList) this.d.j).get(this.j)).getPageName();
                    Object tag2 = getTag();
                    if (tag2 != null && (string2 = tag2.toString()) != null) {
                        str = string2;
                    }
                    value.LIZJ(pageName, str);
                }
                LIZIZ(this, "change_emoji_sub_type");
                return;
            }
            LIZIZ(this, "");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1583940rDB(Context context, int i, boolean z, C1583960rDD param) throws Throwable {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIb1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtQH0;
        Observable<Boolean> observableOnValueChanged2;
        Disposable disposableSubscribe2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIN0;
        int i2;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIN02;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ0;
        C1584160rDX value;
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI;
        InterfaceC1162204Zt<? extends C1584160rDX> interfaceC1162204ZtSQ02;
        C1584160rDX value2;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = i;
        this.b = param;
        this.c = new LinearLayoutManager(context, 0, false);
        C297770Bf2 c297770Bf2 = new C297770Bf2();
        this.k = c297770Bf2;
        this.f3461m = new CompositeDisposable();
        this.n = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d3b44, this, true);
        setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0623a8));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hmj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.g = textView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hln);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.h = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hl8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wnc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.f = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.d = new C1584050rDM(context, (SSViewPager) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, c297770Bf2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hmi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new View.OnClickListener() { // from class: X.04f4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1194304f4.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1194304f4 viewOnClickListenerC1194304f4, View view) {
                String simpleName;
                viewOnClickListenerC1194304f4.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1194304f4.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.w.boa.ExpressionBoard$1", "com_bytedance_android_livesdk_widget_board_ExpressionBoard$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 296));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS43S0100000_6(this, 297));
        ArrayList arrayListArrayListOf = CollectionsKt__CollectionsKt.arrayListOf(new C1583740rCr(z, param));
        if (param.LIZ && ((interfaceC1576830r1iLJIIJJI = C1635900sYz.LJIIJJI()) == null || (interfaceC1162204ZtSQ02 = interfaceC1576830r1iLJIIJJI.sQ0()) == null || (value2 = interfaceC1162204ZtSQ02.getValue()) == null || value2.LIZIZ != 0)) {
            arrayListArrayListOf.add(new C1578330r48(z, null));
            this.n = arrayListArrayListOf.size() - 1;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = arrayListArrayListOf.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1584040rDL) it.next()).LIZIZ());
        }
        C1584110rDS c1584110rDS = new C1584110rDS(this.f, arrayList, false);
        this.e = c1584110rDS;
        if (!arrayListArrayListOf.isEmpty()) {
            this.f.setLayoutManager(this.c);
            this.f.setAdapter(c1584110rDS);
            C1584050rDM c1584050rDM = this.d;
            ALambdaS1017S0100000_32 aLambdaS1017S0100000_32 = new ALambdaS1017S0100000_32(this, 6);
            c1584050rDM.getClass();
            c1584050rDM.d.add(aLambdaS1017S0100000_32);
            this.d.setData(arrayListArrayListOf);
            c1584110rDS.d = new ALambdaS969S0100000_32(this, 98);
            if (this.l < arrayListArrayListOf.size()) {
                InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI2 = C1635900sYz.LJIIJJI();
                if (interfaceC1576830r1iLJIIJJI2 != null && (interfaceC1162204ZtIN0 = interfaceC1576830r1iLJIIJJI2.iN0()) != null && interfaceC1162204ZtIN0.getValue().booleanValue()) {
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI3 = C1635900sYz.LJIIJJI();
                    if (interfaceC1576830r1iLJIIJJI3 != null && (interfaceC1162204ZtSQ0 = interfaceC1576830r1iLJIIJJI3.sQ0()) != null && (value = interfaceC1162204ZtSQ0.getValue()) != null && value.LIZIZ == 1) {
                        i2 = this.n;
                    } else {
                        i2 = 0;
                    }
                    this.l = i2;
                    InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI4 = C1635900sYz.LJIIJJI();
                    if (interfaceC1576830r1iLJIIJJI4 != null && (interfaceC1162204ZtIN02 = interfaceC1576830r1iLJIIJJI4.iN0()) != null) {
                        interfaceC1162204ZtIN02.setValue(Boolean.FALSE);
                    }
                } else {
                    Integer numLIZ = InterfaceC1584170rDY.LJIJJ.LIZ();
                    Intrinsics.checkNotNullExpressionValue(numLIZ, "getValue(...)");
                    this.l = numLIZ.intValue();
                }
                c1584110rDS.f.add(Integer.valueOf(this.l));
                this.d.b.setCurrentItem(this.l, false);
            } else {
                c1584110rDS.f.add(0);
                this.d.b.setCurrentItem(0, false);
            }
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0rDC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC918970Zue interfaceC918970Zue;
                final C1583940rDB c1583940rDB = this.a;
                if (c1583940rDB.a > 0) {
                    TimonTransmit.android_view_View_post(c1583940rDB, new Runnable() { // from class: X.0r4A
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ViewGroup.LayoutParams layoutParams = c1583940rDB.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = c1583940rDB.getParentViewHeight();
                            }
                        }
                    });
                }
                C1583940rDB c1583940rDB2 = this.a;
                if (c1583940rDB2.b.LIZJ) {
                    UtilityKotlinExtentionsKt.LJIJI(c1583940rDB2.h);
                }
                if (c1583940rDB2.b.LIZIZ) {
                    UtilityKotlinExtentionsKt.LJIJI(c1583940rDB2.g);
                    UtilityKotlinExtentionsKt.LJIJI(c1583940rDB2.i);
                }
                C1583940rDB c1583940rDB3 = this.a;
                BehaviorSubject<String> behaviorSubject = c1583940rDB3.b.LJFF;
                if (behaviorSubject != null && (interfaceC918970Zue = (InterfaceC918970Zue) behaviorSubject.as(C1634230sWI.LIZJ(c1583940rDB3))) != null) {
                    interfaceC918970Zue.LIZJ(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(c1583940rDB3, 978), 428), new AConsumerS119S0100000_32(new Function1<Throwable, Unit>() { // from class: com.bytedance.android.livesdk.widget.board.ExpressionBoard$initSubjects$1$2
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("switch panel fail : ");
                            sb.append(th.getMessage());
                            ALogger.e("ExpressionBoard", StringBuilderCache.release(sb));
                            return Unit.INSTANCE;
                        }
                    }, 428));
                }
            }
        });
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI5 = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI5 != null && (interfaceC1162204ZtQH0 = interfaceC1576830r1iLJIIJJI5.QH0()) != null && (observableOnValueChanged2 = interfaceC1162204ZtQH0.onValueChanged()) != null && (disposableSubscribe2 = observableOnValueChanged2.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, (C1583940rDB) arrayList, (ArrayList<ExpressionSection>) 260), 428))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, this.f3461m);
        }
        InterfaceC1576830r1i interfaceC1576830r1iLJIIJJI6 = C1635900sYz.LJIIJJI();
        if (interfaceC1576830r1iLJIIJJI6 != null && (interfaceC1162204ZtIb1 = interfaceC1576830r1iLJIIJJI6.Ib1()) != null && (observableOnValueChanged = interfaceC1162204ZtIb1.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(arrayList, (ArrayList<ExpressionSection>) this, (C1583940rDB) 261), 428))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f3461m);
        }
    }
}
