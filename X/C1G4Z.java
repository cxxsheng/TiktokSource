package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ASListenerS36S0100000_50;
import Y.ATListenerS654S0100000_50;
import android.app.Activity;
import android.content.Context;
import android.text.Editable;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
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
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.StyleRecommendTextManager;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.EnableEditCreationNewCustomTag;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.android.ugc.tools.view.style.StyleEditText;
import defpackage.v2;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1G4Z, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G4Z extends FrameLayout implements View.OnClickListener, C1G48 {
    public final InterfaceC2330531G4i a;
    public String b;
    public C1396590mL0 c;
    public String d;
    public final Lazy e;
    public boolean f;
    public final DmtStatusView g;
    public final RecyclerView h;
    public final StyleEditText i;
    public final View j;
    public final TextView k;
    public final View l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4888m;

    public final Runnable getSearchRunnable() {
        return (Runnable) this.e.getValue();
    }

    public final void LIZIZ() {
        RecyclerView recyclerView = this.h;
        TextView textView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(8);
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendTitleTextView");
        } else {
            textView = textView2;
        }
        textView.setVisibility(8);
    }

    @Override // X.C1G48
    public final void LJIILLIIL() {
        LIZIZ();
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showLoading();
        LJFF();
        this.f = false;
    }

    public final void LIZJ() {
        Context context = getContext();
        if (context != null && (context instanceof Activity)) {
            Activity activity = (Activity) context;
            StyleEditText styleEditText = this.i;
            StyleEditText styleEditText2 = null;
            if (styleEditText == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                styleEditText = null;
            }
            C1220130hkO.LIZJ(activity, styleEditText);
            StyleEditText styleEditText3 = this.i;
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
        TextView textView = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("clearBtn");
            view = null;
        }
        view.setVisibility(8);
        if (!EnableEditCreationNewCustomTag.getValue()) {
            View view2 = this.j;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchCancelView");
                view2 = null;
            }
            view2.setVisibility(8);
        }
        TextView textView2 = this.k;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendTitleTextView");
        } else {
            textView = textView2;
        }
        textView.setVisibility(0);
    }

    public final void LJ() {
        if (this.b.length() == 0) {
            LIZLLL();
            LJFF();
            return;
        }
        LJIIJ();
        TextView textView = this.k;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendTitleTextView");
            textView = null;
        }
        textView.setVisibility(8);
        final String str = this.b;
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.a.LIZ().LIZIZ(str, "search", this.a.LIZIZ(), new C0T0N<C2318551FiU>() { // from class: X.1G4d
            @Override // X.C0T0N
            public final void onSuccess(C2318551FiU c2318551FiU) {
                boolean z;
                C2318551FiU resp = c2318551FiU;
                Intrinsics.checkNotNullParameter(resp, "resp");
                C1396590mL0 c1396590mL0 = this.LIZ.c;
                C1396590mL0 c1396590mL02 = null;
                if (c1396590mL0 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1396590mL0 = null;
                }
                c1396590mL0.setData(resp.LIZ());
                C1396590mL0 c1396590mL03 = this.LIZ.c;
                if (c1396590mL03 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                    c1396590mL03 = null;
                }
                c1396590mL03.setShowFooter(true);
                C1396590mL0 c1396590mL04 = this.LIZ.c;
                if (c1396590mL04 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c1396590mL02 = c1396590mL04;
                }
                c1396590mL02.LLLLJI();
                this.LIZ.LJIIIZ(resp);
                CreationData creationData = this.LIZ.a.getCreationData();
                String str2 = str;
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                List<C1396610mL2> listLIZ = resp.LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                C1G4K.LJIIJJI("goods", str2, jCurrentTimeMillis2, !z, creationData, Integer.valueOf(this.LIZ.a.getCurrentLocation()), this.LIZ.a.LIZIZ());
            }

            @Override // X.C0T0N
            public final void onFailed(int i, String statusMsg) {
                Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
                this.LIZ.LIZIZ();
                this.LIZ.LJII(i);
                DmtStatusView dmtStatusView = this.LIZ.g;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView = null;
                }
                dmtStatusView.showError();
            }
        });
    }

    public final void LJFF() {
        final HashMap<String, C2318551FiU> mapLIZJ = this.a.LIZJ();
        final String strLIZIZ = this.a.LIZIZ();
        C2318551FiU c2318551FiU = mapLIZJ.get(strLIZIZ);
        if (c2318551FiU != null) {
            LJI(this, c2318551FiU);
        } else {
            this.a.LIZ().LIZIZ("", "recommend", this.a.LIZIZ(), new C0T0N<C2318551FiU>() { // from class: X.1G4g
                @Override // X.C0T0N
                public final void onSuccess(C2318551FiU c2318551FiU2) {
                    C2318551FiU resp = c2318551FiU2;
                    Intrinsics.checkNotNullParameter(resp, "resp");
                    C1G4Z.LJI(this, resp);
                    if (!TextUtils.isEmpty(strLIZIZ) && !resp.LIZ().isEmpty() && !mapLIZJ.containsKey(strLIZIZ)) {
                        mapLIZJ.put(strLIZIZ, resp);
                    }
                }

                @Override // X.C0T0N
                public final void onFailed(int i, String statusMsg) {
                    Intrinsics.checkNotNullParameter(statusMsg, "statusMsg");
                    this.LIZIZ();
                    this.LJII(i);
                    DmtStatusView dmtStatusView = this.g;
                    if (dmtStatusView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("statusView");
                        dmtStatusView = null;
                    }
                    dmtStatusView.showError();
                }
            });
        }
    }

    public final void LJIIJ() {
        View view = this.f4888m;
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
            View view4 = this.j;
            if (view4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchCancelView");
            } else {
                view2 = view4;
            }
            view2.setVisibility(0);
        }
    }

    @Override // X.C1G48
    public final boolean LJJJZ() {
        if (this.b.length() == 0) {
            C1396590mL0 c1396590mL0 = this.c;
            List<C1396610mL2> listLIZ = null;
            if (c1396590mL0 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396590mL0 = null;
            }
            Collection collection = c1396590mL0.f3277m;
            C2318551FiU c2318551FiU = this.a.LIZJ().get(this.a.LIZIZ());
            if (c2318551FiU != null) {
                listLIZ = c2318551FiU.LIZ();
            }
            if (!Intrinsics.areEqual(collection, listLIZ)) {
                return true;
            }
        }
        return this.f;
    }

    public final void LJIIIIZZ() {
        boolean z;
        RecyclerView recyclerView = this.h;
        DmtStatusView dmtStatusView = null;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.setVisibility(0);
        if (this.b.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            TextView textView = this.k;
            if (textView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendTitleTextView");
                textView = null;
            }
            textView.setVisibility(0);
        } else {
            TextView textView2 = this.k;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("recommendTitleTextView");
                textView2 = null;
            }
            textView2.setVisibility(8);
        }
        DmtStatusView dmtStatusView2 = this.g;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.reset();
    }

    public void setLazyMode(boolean z) {
        this.f = z;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, C1G4Z.class.getName());
            LIZ(this, view);
        }
    }

    public final void LJIIIZ(C2318551FiU c2318551FiU) {
        List<C1396610mL2> listLIZ = c2318551FiU.LIZ();
        if (listLIZ != null && !listLIZ.isEmpty()) {
            LJIIIIZZ();
            return;
        }
        LIZIZ();
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.showEmpty();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.pag.InfiniProductTagContainerView", "com_ss_android_ugc_aweme_tools_infini_tag_page_InfiniProductTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJII(int i) {
        DmtStatusView.Builder builderNewBuilder;
        DmtStatusView dmtStatusView = null;
        if (i == -11) {
            DmtStatusView dmtStatusView2 = this.g;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView2 = null;
            }
            builderNewBuilder = dmtStatusView2.newBuilder();
            builderNewBuilder.LIZLLL(R.string.__res_0x7f1187ad, new ACListenerS40S0100000_2(this, 4310));
        } else {
            DmtStatusView dmtStatusView3 = this.g;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
                dmtStatusView3 = null;
            }
            builderNewBuilder = dmtStatusView3.newBuilder();
            ACListenerS40S0100000_2 aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 4311);
            builderNewBuilder.getClass();
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(builderNewBuilder.LIZ);
            builder.LJFF("加载失败");
            builder.LIZJ("点击重试");
            builder.LIZ(ButtonStyle.BORDER, "点击重试", aCListenerS40S0100000_2);
            builderNewBuilder.setErrorViewStatus(builder.build());
        }
        DmtStatusView dmtStatusView4 = this.g;
        if (dmtStatusView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView4 = null;
        }
        dmtStatusView4.setBuilder(builderNewBuilder);
        DmtStatusView dmtStatusView5 = this.g;
        if (dmtStatusView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView5;
        }
        dmtStatusView.setForceDarkTheme(Boolean.TRUE);
    }

    public final void setupLoadMoreEmptyView(boolean z) {
        C1396590mL0 c1396590mL0 = null;
        if (z) {
            C1396590mL0 c1396590mL02 = this.c;
            if (c1396590mL02 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c1396590mL02 = null;
            }
            Spanned spannedFromHtml = Html.fromHtml("<font color='#FFFFFF'>没有想要的结果？你可</font><font color='#FE2C55'>创建此自定义标记</font>");
            TextView textView = c1396590mL02.f;
            if (textView != null) {
                textView.setText(spannedFromHtml);
            }
            c1396590mL02.e = spannedFromHtml;
            C1396590mL0 c1396590mL03 = this.c;
            if (c1396590mL03 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            } else {
                c1396590mL0 = c1396590mL03;
            }
            c1396590mL0.LLLLIL(new ACListenerS43S0100000_6(this, 605));
            return;
        }
        C1396590mL0 c1396590mL04 = this.c;
        if (c1396590mL04 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL04 = null;
        }
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF");
        TextView textView2 = c1396590mL04.f;
        if (textView2 != null) {
            textView2.setTextColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
        }
        C1396590mL0 c1396590mL05 = this.c;
        if (c1396590mL05 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL05 = null;
        }
        TextView textView3 = c1396590mL05.f;
        if (textView3 != null) {
            textView3.setText(R.string.__res_0x7f11226e);
        }
        c1396590mL05.d = R.string.__res_0x7f11226e;
        C1396590mL0 c1396590mL06 = this.c;
        if (c1396590mL06 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL06 = null;
        }
        c1396590mL06.LLLLIL(null);
    }

    public static final void LJI(C1G4Z c1g4z, C2318551FiU c2318551FiU) {
        c1g4z.LJIIIIZZ();
        C1396590mL0 c1396590mL0 = c1g4z.c;
        C1396590mL0 c1396590mL02 = null;
        if (c1396590mL0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL0 = null;
        }
        c1396590mL0.setData(c2318551FiU.LIZ());
        C1396590mL0 c1396590mL03 = c1g4z.c;
        if (c1396590mL03 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL03 = null;
        }
        c1396590mL03.setShowFooter(true);
        C1396590mL0 c1396590mL04 = c1g4z.c;
        if (c1396590mL04 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
        } else {
            c1396590mL02 = c1396590mL04;
        }
        c1396590mL02.LLLLJI();
        c1g4z.LJIIIZ(c2318551FiU);
    }

    public static void LIZ(C1G4Z c1g4z, View view) {
        Integer numValueOf;
        c1g4z.getClass();
        String simpleName = null;
        try {
            if (view != null) {
                numValueOf = Integer.valueOf(view.getId());
                if (numValueOf != null && numValueOf.intValue() == R.id.zzc) {
                    c1g4z.LJIIJ();
                }
                if (!ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    String strLIZ = v2.LIZ();
                    StringBuilder sb = new StringBuilder();
                    sb.append(System.currentTimeMillis());
                    sb.append(",2,");
                    sb.append(c1g4z.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.tag.pag.InfiniProductTagContainerView", "com_ss_android_ugc_aweme_tools_infini_tag_page_InfiniProductTagContainerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
            return;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == R.id.swp) {
                View view2 = c1g4z.j;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchCancelView");
                    view2 = null;
                }
                view2.setVisibility(8);
                StyleEditText styleEditText = c1g4z.i;
                if (styleEditText == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                    styleEditText = null;
                }
                styleEditText.clearFocus();
                StyleEditText styleEditText2 = c1g4z.i;
                if (styleEditText2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                    styleEditText2 = null;
                }
                styleEditText2.setText("");
                c1g4z.LIZLLL();
                c1g4z.LIZJ();
            } else if (numValueOf.intValue() == R.id.btn_clear) {
                StyleEditText styleEditText3 = c1g4z.i;
                if (styleEditText3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                    styleEditText3 = null;
                }
                styleEditText3.setText("");
                if (EnableEditCreationNewCustomTag.getValue()) {
                    StyleEditText styleEditText4 = c1g4z.i;
                    if (styleEditText4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                        styleEditText4 = null;
                    }
                    styleEditText4.requestFocus();
                    StyleEditText styleEditText5 = c1g4z.i;
                    if (styleEditText5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
                        styleEditText5 = null;
                    }
                    WindowInsetsControllerCompat windowInsetsController = ViewCompat.getWindowInsetsController(styleEditText5);
                    if (windowInsetsController != null) {
                        windowInsetsController.show(WindowInsetsCompat.Type.ime());
                    }
                } else {
                    c1g4z.LIZLLL();
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G4Z(Context context, C1G4L listener) throws Throwable {
        int i;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        TextView textView;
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
        this.b = "";
        this.d = "";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 349));
        this.f = true;
        if (EnableEditCreationNewCustomTag.getValue()) {
            i = R.layout.__res_0x7f0d35ce;
        } else {
            i = R.layout.__res_0x7f0d35cd;
        }
        LayoutInflater.from(context).inflate(i, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zzc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        StyleEditText styleEditText5 = (StyleEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.i = styleEditText5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.vmz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.k = textView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.swp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.btn_clear);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.l = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.xi6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f4888m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.rou);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        RecyclerView recyclerView3 = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.h = recyclerView3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.y0f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DmtStatusView dmtStatusView2 = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.g = dmtStatusView2;
        this.c = new C1396590mL0(new ALambdaS934S0100000_50(this, 254), new ALambdaS934S0100000_50(this, 255), new ALambdaS881S0100000_50(this, 348));
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        } else {
            recyclerView = recyclerView3;
        }
        C1396590mL0 c1396590mL0 = this.c;
        if (c1396590mL0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c1396590mL0 = null;
        }
        recyclerView.setAdapter(c1396590mL0);
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        } else {
            recyclerView2 = recyclerView3;
        }
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView2.setLayoutManager(linearLayoutManager);
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        recyclerView3.addOnScrollListener(new ASListenerS36S0100000_50(this, 5));
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendTitleTextView");
            textView = null;
        } else {
            textView = textView2;
        }
        textView.setText(StyleRecommendTextManager.LIZ(8));
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText = null;
        } else {
            styleEditText = styleEditText5;
        }
        String string = getContext().getString(R.string.__res_0x7f1187ae);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{"商品"}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        styleEditText.setHint(str);
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText2 = null;
        } else {
            styleEditText2 = styleEditText5;
        }
        styleEditText2.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.1G4r
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    View view2 = this.a.j;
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
        styleEditText3.addTextChangedListener(new TextWatcher() { // from class: X.1G4k
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i2, int i3, int i4) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string2;
                C1G4Z c1g4z = this.a;
                if (editable != null) {
                    string2 = editable.toString();
                } else {
                    string2 = null;
                }
                c1g4z.d = string2;
                C1G4Z c1g4z2 = this.a;
                String str2 = c1g4z2.d;
                if (str2 == null) {
                    str2 = "";
                }
                c1g4z2.b = str2;
                TimonTransmit.android_view_View_removeCallbacks(c1g4z2, c1g4z2.getSearchRunnable());
                C1G4Z c1g4z3 = this.a;
                TimonTransmit.android_view_View_postDelayed(c1g4z3, c1g4z3.getSearchRunnable(), 100L);
            }
        });
        if (EnableEditCreationNewCustomTag.getValue()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d0349, null, false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hns)).setText(getResources().getString(R.string.__res_0x7f11879c, "商品"));
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d034a, null, false);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.hns)).setText(getResources().getString(R.string.__res_0x7f11879b, "商品"));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.fe6), new ACListenerS43S0100000_6(this, 606));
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
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f1187ad, new ACListenerS40S0100000_2(this, 4309));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.setForceDarkTheme(Boolean.TRUE);
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recommendTitleTextView");
            textView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, this);
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText4 = null;
        } else {
            styleEditText4 = styleEditText5;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(styleEditText4, new ATListenerS654S0100000_50(this, 8));
        if (styleEditText5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("searchEditText");
            styleEditText5 = null;
        }
        styleEditText5.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1G4u
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView3, int i2, KeyEvent keyEvent) {
                if (3 == i2) {
                    this.a.LIZJ();
                    return false;
                }
                return false;
            }
        });
    }
}
