package X;

import Y.ACListenerS40S0100000_2;
import Y.ASListenerS36S0100000_50;
import Y.ATListenerS654S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.EnableEditCreationNewCustomTag;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleEditText;
import defpackage.v2;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1G4a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class ViewOnClickListenerC2330451G4a extends FrameLayout implements View.OnClickListener, InterfaceC1367050lZM, C1G48 {
    public final InterfaceC2330591G4o a;
    public C1396570mKy b;
    public String c;
    public String d;
    public View e;
    public final Lazy f;
    public boolean g;
    public final DmtStatusView h;
    public final RecyclerView i;
    public final StyleEditText j;
    public final View k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4889m;

    @Override // X.C1G48
    public final boolean LJJJZ() {
        return this.g;
    }

    public final void LIZIZ() {
        RecyclerView recyclerView = this.i;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
    }

    public final Runnable getSearchRunnable() {
        return (Runnable) this.f.getValue();
    }

    public final void LJFF() {
        RecyclerView recyclerView = this.i;
        DmtStatusView dmtStatusView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(0);
        DmtStatusView dmtStatusView2 = this.h;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.reset();
    }

    public final void LIZJ() {
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            StyleEditText styleEditText = this.j;
            StyleEditText styleEditText2 = null;
            if (styleEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                styleEditText = null;
            }
            C1220130hkO.LIZJ(activity, styleEditText);
            StyleEditText styleEditText3 = this.j;
            if (styleEditText3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            } else {
                styleEditText2 = styleEditText3;
            }
            styleEditText2.clearFocus();
        }
    }

    public final void LIZLLL() {
        View view = this.l;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
            view = null;
        }
        view.setVisibility(8);
        if (!EnableEditCreationNewCustomTag.getValue()) {
            View view3 = this.k;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchCancelView");
            } else {
                view2 = view3;
            }
            view2.setVisibility(8);
        }
    }

    public final void LJ() {
        if (this.d.length() == 0) {
            LIZLLL();
            this.a.LIZ().LIZ(false, new C2330501G4f(false, this));
        } else {
            LJI();
            String str = this.d;
            this.a.LIZ().LIZJ(str, false, new C2330461G4b(this, false, str, System.currentTimeMillis()));
        }
    }

    public final void LJI() {
        View view = this.f4889m;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchWidget");
            view = null;
        }
        if (view.isShown()) {
            View view3 = this.l;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
                view3 = null;
            }
            view3.setVisibility(0);
            View view4 = this.k;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchCancelView");
            } else {
                view2 = view4;
            }
            view2.setVisibility(0);
        }
    }

    @Override // X.C1G48
    public final void LJIILLIIL() {
        LIZIZ();
        DmtStatusView dmtStatusView = this.h;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showLoading();
        this.a.LIZ().LIZ(false, new C2330501G4f(false, this));
        this.g = false;
    }

    @Override // X.InterfaceC1367050lZM
    public final void loadMore() {
        C1396570mKy c1396570mKy = this.b;
        StyleEditText styleEditText = null;
        if (c1396570mKy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396570mKy = null;
        }
        c1396570mKy.showLoadMoreLoading();
        StyleEditText styleEditText2 = this.j;
        if (styleEditText2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText2 = null;
        }
        Editable text = styleEditText2.getText();
        if (text != null && text.length() == 0) {
            this.a.LIZ().LIZ(true, new C2330501G4f(true, this));
            return;
        }
        StyleEditText styleEditText3 = this.j;
        if (styleEditText3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
        } else {
            styleEditText = styleEditText3;
        }
        String strValueOf = String.valueOf(styleEditText.getText());
        this.a.LIZ().LIZJ(strValueOf, true, new C2330461G4b(this, true, strValueOf, System.currentTimeMillis()));
    }

    public void setLazyMode(boolean z) {
        this.g = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC2330451G4a.class.getName());
            LIZ(this, view);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.pag.InfiniUserTagContainerView", "com_ss_android_ugc_aweme_tools_infini_tag_page_InfiniUserTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setupErrorView(String str) {
        boolean z;
        TextView textView;
        TextView textView2;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            View view = this.e;
            if (view != null && (textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.tv_title)) != null) {
                textView2.setText("加载失败");
                return;
            }
            return;
        }
        View view2 = this.e;
        if (view2 == null || (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.tv_title)) == null) {
            return;
        }
        textView.setText(str);
    }

    public static void LIZ(ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a, View view) {
        Integer numValueOf;
        viewOnClickListenerC2330451G4a.getClass();
        String simpleName = null;
        try {
            if (view != null) {
                numValueOf = Integer.valueOf(view.getId());
                if (numValueOf != null && numValueOf.intValue() == R.id.zzc) {
                    viewOnClickListenerC2330451G4a.LJI();
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(viewOnClickListenerC2330451G4a.toString());
                    sb.append(',');
                    if (view != null) {
                        simpleName = view.getClass().getSimpleName();
                    }
                    sb.append(simpleName);
                    sb.append(',');
                    sb.append(strLIZ);
                    C0XNL.LIZJ.LIZ(sb.toString());
                    return;
                }
                return;
            }
            numValueOf = null;
            if (!ReplayContext.LJFF.LIZIZ) {
                return;
            } else {
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.pag.InfiniUserTagContainerView", "com_ss_android_ugc_aweme_tools_infini_tag_page_InfiniUserTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.swp) {
                View view2 = viewOnClickListenerC2330451G4a.k;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchCancelView");
                    view2 = null;
                }
                view2.setVisibility(8);
                StyleEditText styleEditText = viewOnClickListenerC2330451G4a.j;
                if (styleEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                    styleEditText = null;
                }
                styleEditText.clearFocus();
                StyleEditText styleEditText2 = viewOnClickListenerC2330451G4a.j;
                if (styleEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                    styleEditText2 = null;
                }
                styleEditText2.setText("");
                viewOnClickListenerC2330451G4a.LIZLLL();
                viewOnClickListenerC2330451G4a.LIZJ();
            } else if (numValueOf.intValue() == R.id.btn_clear) {
                StyleEditText styleEditText3 = viewOnClickListenerC2330451G4a.j;
                if (styleEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                    styleEditText3 = null;
                }
                styleEditText3.setText("");
                if (EnableEditCreationNewCustomTag.getValue()) {
                    StyleEditText styleEditText4 = viewOnClickListenerC2330451G4a.j;
                    if (styleEditText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                        styleEditText4 = null;
                    }
                    styleEditText4.requestFocus();
                    StyleEditText styleEditText5 = viewOnClickListenerC2330451G4a.j;
                    if (styleEditText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                        styleEditText5 = null;
                    }
                    WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(styleEditText5);
                    if (windowInsetsController != null) {
                        windowInsetsController.show(WindowInsetsCompat.Type.ime());
                    }
                } else {
                    viewOnClickListenerC2330451G4a.LIZLLL();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC2330451G4a(Context context, C1G4N listener) throws Throwable {
        int i;
        StyleEditText styleEditText;
        StyleEditText styleEditText2;
        StyleEditText styleEditText3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        DmtStatusView dmtStatusView;
        StyleEditText styleEditText4;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        this.c = "";
        this.d = "";
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 351));
        this.g = true;
        if (EnableEditCreationNewCustomTag.getValue()) {
            i = R.layout.__res_0x7f0d35d4;
        } else {
            i = R.layout.__res_0x7f0d35d3;
        }
        LayoutInflater.from(context).inflate(i, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y0f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DmtStatusView dmtStatusView2 = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.h = dmtStatusView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.i = recyclerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zzc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        StyleEditText styleEditText5 = (StyleEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.j = styleEditText5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.swp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.btn_clear);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xi6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.f4889m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.b = new C1396570mKy(new ALambdaS934S0100000_50(this, 256), new ALambdaS934S0100000_50(this, 257), new ALambdaS881S0100000_50(this, 350));
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        C1396570mKy c1396570mKy = this.b;
        if (c1396570mKy == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396570mKy = null;
        }
        recyclerView.setAdapter(c1396570mKy);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.addOnScrollListener(new ASListenerS36S0100000_50(this, 6));
        C1396570mKy c1396570mKy2 = this.b;
        if (c1396570mKy2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396570mKy2 = null;
        }
        c1396570mKy2.k = this;
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText = null;
        } else {
            styleEditText = styleEditText5;
        }
        String string = getContext().getString(R.string.__res_0x7f1187ae);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"用户"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        styleEditText.setHint(str);
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText2 = null;
        } else {
            styleEditText2 = styleEditText5;
        }
        styleEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1G4s
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    View view2 = this.a.k;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchCancelView");
                        view2 = null;
                    }
                    view2.setVisibility(0);
                }
            }
        });
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText3 = null;
        } else {
            styleEditText3 = styleEditText5;
        }
        styleEditText3.addTextChangedListener(new TextWatcher() { // from class: X.1G4l
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string2;
                ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a = this.a;
                if (editable != null) {
                    string2 = editable.toString();
                } else {
                    string2 = null;
                }
                viewOnClickListenerC2330451G4a.c = string2;
                ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a2 = this.a;
                String str2 = viewOnClickListenerC2330451G4a2.c;
                if (str2 == null) {
                    str2 = "";
                }
                viewOnClickListenerC2330451G4a2.d = str2;
                TimonTransmit.android_view_View_removeCallbacks(viewOnClickListenerC2330451G4a2, viewOnClickListenerC2330451G4a2.getSearchRunnable());
                ViewOnClickListenerC2330451G4a viewOnClickListenerC2330451G4a3 = this.a;
                TimonTransmit.android_view_View_postDelayed(viewOnClickListenerC2330451G4a3, viewOnClickListenerC2330451G4a3.getSearchRunnable(), 100L);
            }
        });
        if (EnableEditCreationNewCustomTag.getValue()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0349, null, false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hns)).setText(getResources().getString(R.string.__res_0x7f11879c, "用户"));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d034a, null, false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hns)).setText(getResources().getString(R.string.__res_0x7f11879b, "用户"));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fe6), new ACListenerS40S0100000_2(this, 4312));
        this.e = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0316, null, false);
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        } else {
            dmtStatusView = dmtStatusView2;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        builderCreateDefaultBuilder.setColorMode(1);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f1187ad, new ACListenerS40S0100000_2(this, 4313));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setForceDarkTheme(Boolean.TRUE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, this);
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText4 = null;
        } else {
            styleEditText4 = styleEditText5;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(styleEditText4, new ATListenerS654S0100000_50(this, 9));
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText5 = null;
        }
        styleEditText5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1G4v
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i2, KeyEvent keyEvent) {
                if (3 == i2) {
                    this.a.LIZJ();
                    return false;
                }
                return false;
            }
        });
    }
}
