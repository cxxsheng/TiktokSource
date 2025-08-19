package X;

import Y.ACListenerS53S0100000_16;
import Y.ASListenerS9S0100000_16;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleEditText;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QWP, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0QWP extends MeasureFrameLayout implements View.OnClickListener {
    public final C0QVV g;
    public C0QWT h;
    public RecyclerView i;
    public final long j;
    public final TransmitHandler k;
    public C0QW2 l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView f2026m;
    public StyleEditText n;
    public View o;
    public View p;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public int f2027t;

    public final void LIZLLL() {
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            C1220130hkO.LIZJ((Activity) context, this.n);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZJ(this, view);
        } else {
            OperateMonitor.onClick(view, C0QWP.class.getName());
            LIZJ(this, view);
        }
    }

    public final void LJ(boolean z) {
        LinearLayout.LayoutParams layoutParams;
        LinearLayout.LayoutParams layoutParams2;
        DmtStatusView dmtStatusView = this.f2026m;
        if (dmtStatusView != null) {
            if (z) {
                ViewGroup.LayoutParams layoutParams3 = dmtStatusView.getLayoutParams();
                if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams2 = (LinearLayout.LayoutParams) layoutParams3) != null) {
                    int i = layoutParams2.bottomMargin;
                    int i2 = this.f2027t;
                    if (i != i2) {
                        layoutParams2.bottomMargin = i2;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, layoutParams2);
                        return;
                    }
                    return;
                }
                return;
            }
            ViewGroup.LayoutParams layoutParams4 = dmtStatusView.getLayoutParams();
            if (!(layoutParams4 instanceof LinearLayout.LayoutParams) || (layoutParams = (LinearLayout.LayoutParams) layoutParams4) == null) {
                return;
            }
            layoutParams.bottomMargin = 0;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtStatusView, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.MeasureFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.hashtagv2.edi.ui.HashtagEditBottomView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_business_sticker_hashtagv2_edit_ui_HashtagEditBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void LIZJ(C0QWP c0qwp, View view) {
        String simpleName;
        c0qwp.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(c0qwp.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.ga.ed.v2.st.int9.bu.st.hashtagv2.edi.ui.HashtagEditBottomView", "com_ss_android_ugc_gamora_editor_v2_sticker_interact2_business_sticker_hashtagv2_edit_ui_HashtagEditBottomView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0QWP(final Context context, C740410SuK c740410SuK) {
        super(context, null, 6);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = c740410SuK;
        this.j = 300L;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "HashtagEditBottomView_<init>_searchHandler");
        this.k = transmitHandler;
        TextWatcher textWatcher = new TextWatcher() { // from class: X.0QWO
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v0, types: [X.0QW2, java.lang.Object, java.lang.Runnable] */
            @Override // android.text.TextWatcher
            public final void afterTextChanged(final Editable editable) {
                final C0QWP c0qwp = this.a;
                final Context context2 = context;
                ?? r3 = new Runnable() { // from class: X.0QW2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String string;
                        Editable editable2 = editable;
                        if (editable2 != null && editable2.length() > 15) {
                            Editable editable3 = editable;
                            editable3.delete(15, editable3.length());
                            Context context3 = context2;
                            C677850Qbc c677850Qbc = new C677850Qbc();
                            c677850Qbc.LIZ.LIZ = context2.getString(R.string.__res_0x7f118c0d);
                            c677850Qbc.LIZ.LIZJ = new C676260QXt(17, 0.0d, 6);
                            CreativeStyleToastFactory.LIZ(context3, c677850Qbc).show();
                        }
                        Editable editable4 = editable;
                        if (editable4 != null && (string = editable4.toString()) != null && string.length() != 0) {
                            C0QVV c0qvv = c0qwp.g;
                            if (c0qvv != null) {
                                c0qvv.LIZIZ(string);
                                return;
                            }
                            return;
                        }
                        C0QVV c0qvv2 = c0qwp.g;
                        if (c0qvv2 == null) {
                            return;
                        }
                        c0qvv2.getRecommendList();
                    }
                };
                c0qwp.l = r3;
                TransmitHandler transmitHandler2 = c0qwp.k;
                Intrinsics.checkNotNull(r3);
                transmitHandler2.postDelayed(r3, this.a.j);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                C0QWP c0qwp = this.a;
                C0QW2 c0qw2 = c0qwp.l;
                if (c0qw2 != null) {
                    QmiHandler.removeCallbacks2(c0qwp.k, c0qw2);
                }
            }
        };
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0fd0, this);
        this.f2026m = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.kix);
        this.i = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.kit);
        this.n = (StyleEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.ki7);
        this.o = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.ki8);
        this.p = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getRootView(), R.id.kiw);
        View view = this.o;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS53S0100000_16(this, 145));
        }
        StyleEditText styleEditText = this.n;
        if (styleEditText != null) {
            styleEditText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.0QWQ
                @Override // android.view.View.OnFocusChangeListener
                public final void onFocusChange(View view2, boolean z) {
                    View view3;
                    if (z && (view3 = this.a.o) != null) {
                        view3.setVisibility(0);
                    }
                }
            });
        }
        StyleEditText styleEditText2 = this.n;
        if (styleEditText2 != null) {
            styleEditText2.addTextChangedListener(textWatcher);
        }
        LIZ(new C0RKH() { // from class: X.0QWR
            @Override // X.C0RKH
            public final void LIZ(int i, boolean z) {
                if (z && i > 0) {
                    C0QWP c0qwp = this.LIZ;
                    c0qwp.f2027t = i;
                    c0qwp.LJ(true);
                    return;
                }
                this.LIZ.LJ(false);
            }
        });
        C0QWT c0qwt = new C0QWT(new ALambdaS900S0100000_16(this, 1213));
        this.h = c0qwt;
        RecyclerView recyclerView = this.i;
        if (recyclerView != null) {
            recyclerView.setAdapter(c0qwt);
            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
            linearLayoutManager.setOrientation(1);
            recyclerView.setLayoutManager(linearLayoutManager);
            recyclerView.addOnScrollListener(new ASListenerS9S0100000_16(this, 9));
        }
        this.s = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1fa6, (ViewGroup) null);
        this.q = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1fa4, (ViewGroup) null);
        View view2 = this.s;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = view2 != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.ki2) : null;
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS53S0100000_16(this, 146));
        }
        DmtStatusView dmtStatusView = this.f2026m;
        if (dmtStatusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            builderCreateDefaultBuilder.setEmptyView(this.q);
            builderCreateDefaultBuilder.setColorMode(1);
            builderCreateDefaultBuilder.setErrorView(this.s);
            dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        }
    }
}
