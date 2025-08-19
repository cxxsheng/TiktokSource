package com.bytedance.android.live.recharge.widget;

import X.AbstractC21156117jw;
import X.AbstractC21160417kd;
import X.C0PBC;
import X.C0XNL;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1758290vkO;
import X.C17OC;
import X.C17QG;
import X.C20470314wc;
import X.C21075617St;
import X.C21146617iP;
import X.C21155217jn;
import X.C21155417jp;
import X.C21155817jt;
import X.C21156417jz;
import X.C21157217k7;
import X.C21158317kI;
import X.C21166017lX;
import X.C21181417o1;
import X.C21185317oe;
import X.C633220Olp;
import X.C791650Uum;
import X.C945080aal;
import X.InterfaceC15980067j;
import X.InterfaceC1642330sjM;
import X.InterfaceC21156717k2;
import X.InterfaceC21191117pa;
import Y.ACListenerS265S0000000_43;
import Y.ACListenerS80S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import Y.AObjectS46S0000000_43;
import Y.AObjectS521S0100000_43;
import android.app.Activity;
import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.ToggleButton;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.recharge.model.ExchangeInfo;
import com.bytedance.android.live.recharge.view.BalanceExchangeView;
import com.bytedance.android.live.recharge.view.FastPayView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.IOneKeyPay;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class RechargeBottomWidget extends AbstractC21160417kd implements View.OnClickListener {
    public FastPayView i;
    public BalanceExchangeView j;
    public TextView k;
    public TextView l;

    /* renamed from: m, reason: collision with root package name */
    public Button f6061m;
    public TextView n;
    public C21075617St o;
    public ConstraintLayout p;
    public TextView q;
    public ToggleButton r;

    @Override // X.AbstractC21160417kd
    public final void Kg(long j) {
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d409f;
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
    }

    public final void vh() {
        ToggleButton toggleButton = this.r;
        if (toggleButton != null && toggleButton.isChecked()) {
            Lg();
            return;
        }
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(C21166017lX.LIZLLL(context, new AObjectS521S0100000_43(this, 149), new AObjectS46S0000000_43(281)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void uh() {
        ExchangeInfo exchangeInfo;
        Boolean bool;
        C21156417jz c21156417jz = this.f;
        PropertyOwner propertyOwner = c21156417jz.LJIIL;
        String str = null;
        if (propertyOwner != null) {
            exchangeInfo = (ExchangeInfo) propertyOwner.c;
        } else {
            exchangeInfo = null;
        }
        PropertyOwner propertyOwner2 = c21156417jz.LJ;
        if (propertyOwner2 != null) {
            bool = (Boolean) propertyOwner2.c;
        } else {
            bool = null;
        }
        final AbstractC21156117jw abstractC21156117jw = this.a.f4438m;
        if (abstractC21156117jw != null && exchangeInfo != null && bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            final long jLJI = abstractC21156117jw.LJI();
            final int exchangeBalance = exchangeInfo.getExchangeBalance();
            if (zBooleanValue) {
                if (exchangeInfo.getRebateLimit() > 0 && exchangeInfo.getGiftAmount() > 0) {
                    TextView textView = this.k;
                    if (textView != null) {
                        textView.setVisibility(0);
                    }
                    TextView textView2 = this.k;
                    if (textView2 != null) {
                        textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f1190eb, C791650Uum.LIZ(((Long) Integer.valueOf(exchangeInfo.getRebateLimit())).longValue() * 10), String.valueOf(exchangeInfo.getGiftAmount())));
                    }
                } else {
                    TextView textView3 = this.k;
                    if (textView3 != null) {
                        textView3.setVisibility(8);
                    }
                }
                BalanceExchangeView balanceExchangeView = this.j;
                if (balanceExchangeView != null) {
                    balanceExchangeView.setVisibility(0);
                }
                BalanceExchangeView balanceExchangeView2 = this.j;
                if (balanceExchangeView2 != null) {
                    C21155217jn c21155217jn = this.h;
                    if (c21155217jn != null) {
                        str = c21155217jn.LIZJ;
                    }
                    String str2 = this.b;
                    balanceExchangeView2.g = str;
                    balanceExchangeView2.h = str2;
                    balanceExchangeView2.LIZ(exchangeBalance, "recharge");
                }
                BalanceExchangeView balanceExchangeView3 = this.j;
                if (balanceExchangeView3 != null) {
                    balanceExchangeView3.setOnSelectListener(new InterfaceC21191117pa() { // from class: X.17oy
                        @Override // X.InterfaceC21191117pa
                        public final void LIZ(boolean z) {
                            this.LIZ.wh(abstractC21156117jw, (int) jLJI, exchangeBalance, z);
                        }
                    });
                }
                wh(abstractC21156117jw, (int) jLJI, exchangeBalance, C21158317kI.LIZ());
                return;
            }
            BalanceExchangeView balanceExchangeView4 = this.j;
            if (balanceExchangeView4 != null) {
                balanceExchangeView4.setVisibility(8);
            }
            TextView textView4 = this.k;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            xh(abstractC21156117jw);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r8v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Lg() {
        /*
            Method dump skipped, instructions count: 1689
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.recharge.widget.RechargeBottomWidget.Lg():void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargeBottomWidget(C21157217k7 context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.o = C21075617St.g;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            th(this, view);
        } else {
            OperateMonitor.onClick(view, RechargeBottomWidget.class.getName());
            th(this, view);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC21160417kd
    public final void Jg(InterfaceC21156717k2 dealSet) {
        Button button;
        long roomId;
        String str;
        TextView textView;
        IRoom room;
        Intrinsics.checkNotNullParameter(dealSet, "dealSet");
        IOneKeyPay iOneKeyPayLJIIJ = dealSet.LJIIJ();
        if (((Boolean) this.a.f.LJIILLIIL.c).booleanValue()) {
            FastPayView fastPayView = this.i;
            if (fastPayView != null) {
                C21157217k7 context = this.a;
                Intrinsics.checkNotNullParameter(context, "context");
                fastPayView.h = context;
            }
            FastPayView fastPayView2 = this.i;
            if (fastPayView2 != null) {
                fastPayView2.setVisibility(0);
            }
            Context context2 = this.context;
            if (context2 != null) {
                HashMap<String, String> map = new HashMap<>();
                C21155417jp.LIZIZ(map, this.a.n, C17QG.class, C21155817jt.class, C1758290vkO.class);
                map.putAll(this.a.fl1("livesdk_recharge_page_pay_click"));
                FastPayView fastPayView3 = this.i;
                if (fastPayView3 != null) {
                    Activity activity = (Activity) context2;
                    InterfaceC15980067j.LJJLIL.getClass();
                    InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
                    if (interfaceC1642330sjM != null && (room = interfaceC1642330sjM.k6()) != null) {
                        roomId = room.getRoomId();
                    } else {
                        roomId = 0;
                    }
                    C21155217jn c21155217jn = this.h;
                    String oneKeyPayMsg = null;
                    if (c21155217jn != null) {
                        str = c21155217jn.LIZJ;
                    } else {
                        str = null;
                    }
                    String str2 = this.c;
                    String str3 = this.b;
                    if (iOneKeyPayLJIIJ != null) {
                        oneKeyPayMsg = iOneKeyPayLJIIJ.getOneKeyPayMsg();
                    }
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    fastPayView3.d = activity;
                    fastPayView3.e = roomId;
                    fastPayView3.f = str;
                    fastPayView3.g = str2;
                    fastPayView3.j = str3;
                    fastPayView3.k = map;
                    if (!TextUtils.isEmpty(oneKeyPayMsg) && (textView = fastPayView3.a) != null) {
                        textView.setText(oneKeyPayMsg);
                    }
                    TextView textView2 = fastPayView3.b;
                    if (textView2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS80S0100000_43(fastPayView3, 101));
                    }
                    ImageView imageView = fastPayView3.c;
                    if (imageView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS80S0100000_43(fastPayView3, 102));
                    }
                }
            }
            AbstractC21156117jw abstractC21156117jw = this.a.f4438m;
            if (abstractC21156117jw != null && (button = this.f6061m) != null) {
                button.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119696, C791650Uum.LIZIZ(abstractC21156117jw.LJI())));
            }
        }
        uh();
        this.a.f.LJJJJ.onNext(6);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void xh(AbstractC21156117jw abstractC21156117jw) {
        int i;
        if (((Boolean) this.a.f.LJIJJ.c).booleanValue()) {
            return;
        }
        if (this.g != 1) {
            Button button = this.f6061m;
            if (button != null) {
                button.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aceb, C633220Olp.LIZ(), C791650Uum.LIZIZ(abstractC21156117jw.LJI())));
                return;
            }
            return;
        }
        C21157217k7 c21157217k7 = this.a;
        C21181417o1 c21181417o1 = c21157217k7.n.LJIIJ;
        if (c21181417o1 != null) {
            i = c21181417o1.LIZ;
        } else {
            i = -1;
        }
        if (abstractC21156117jw.LJI() + (((Number) c21157217k7.f.LJIILJJIL.c).longValue() * 10) >= i * 10) {
            Button button2 = this.f6061m;
            if (button2 != null) {
                button2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acea, C633220Olp.LIZ(), C791650Uum.LIZIZ(abstractC21156117jw.LJI())));
                return;
            }
            return;
        }
        Button button3 = this.f6061m;
        if (button3 == null) {
            return;
        }
        button3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aceb, C633220Olp.LIZ(), C791650Uum.LIZIZ(abstractC21156117jw.LJI())));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        ConstraintLayout constraintLayout;
        this.i = (FastPayView) findViewById(R.id.ibj);
        this.j = (BalanceExchangeView) findViewById(R.id.bme);
        Button button = (Button) findViewById(R.id.s5y);
        this.f6061m = button;
        int i = 0;
        if (button != null) {
            button.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acdd, C633220Olp.LIZ()));
        }
        this.k = (TextView) findViewById(R.id.bmi);
        this.l = (TextView) findViewById(R.id.v62);
        this.n = (TextView) findViewById(R.id.t4__res_0x7f0a8400);
        Button button2 = this.f6061m;
        if (button2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS80S0100000_43(this, 11));
        }
        this.p = (ConstraintLayout) findViewById(R.id.u2m);
        if (C21146617iP.LIZJ().enableCacheWithStrategy() && (constraintLayout = this.p) != null) {
            constraintLayout.setVisibility(0);
        }
        TextView textView = this.n;
        if (textView != null) {
            textView.setAlpha(0.0f);
        }
        TextView textView2 = this.n;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, null);
        }
        View viewFindViewById = findViewById(R.id.vkg);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(0);
        }
        TextView textView3 = (TextView) findViewById(R.id.vkh);
        this.q = textView3;
        if (textView3 != null) {
            textView3.setVisibility(0);
        }
        TextView textView4 = this.q;
        if (textView4 != null) {
            textView4.setMovementMethod(LinkMovementMethod.getInstance());
        }
        this.r = (ToggleButton) findViewById(R.id.vki);
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1192fe);
        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f1192ff);
        String strLJJIIJ = C1621630sBy.LJJIIJ(R.string.__res_0x7f119300, LiveCoinConfigUtils.INSTANCE.getCurrencyDesc(), C633220Olp.LIZ());
        String strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f119301);
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        Intrinsics.checkNotNull(strLJJIII);
        Intrinsics.checkNotNull(strLJJIII2);
        Intrinsics.checkNotNull(strLJJIIJ);
        Intrinsics.checkNotNull(strLJJIII3);
        SpannableStringBuilder spannableStringBuilderLIZIZ = C21166017lX.LIZIZ(context, strLJJIII, strLJJIII2, strLJJIIJ, strLJJIII3);
        TextView textView5 = this.q;
        if (textView5 != null) {
            textView5.setText(spannableStringBuilderLIZIZ);
        }
        ToggleButton toggleButton = this.r;
        if (toggleButton != null) {
            if (!((Boolean) this.a.f.LJJIJLIJ.c).booleanValue()) {
                i = 8;
            }
            toggleButton.setVisibility(i);
        }
        ToggleButton toggleButton2 = this.r;
        if (toggleButton2 != null) {
            toggleButton2.setChecked(!((Boolean) this.a.f.LJJIJLIJ.c).booleanValue());
        }
        this.a.A.LIZJ(Boolean.valueOf(!((Boolean) r0.f.LJJIJLIJ.c).booleanValue()));
        ToggleButton toggleButton3 = this.r;
        if (toggleButton3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(toggleButton3, new ACListenerS80S0100000_43(this, 126));
        }
        RxUtilKt.LIZIZ(this.a.f.LJJIJLIJ.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 311), 575)), this.a.b);
        RxUtilKt.LIZIZ(this.a.A.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 312), 579)), this.a.b);
    }

    @Override // X.AbstractC21160417kd, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        super.onLoad(objArr);
        RxUtilKt.LIZIZ(this.a.i.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 314), 557)), this.a.b);
        RxUtilKt.LIZIZ(this.a.h.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 294), 561)), this.a.b);
        RxUtilKt.LIZIZ(RxUtilKt.LJ(C0PBC.LIZJ(this.a.d)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 300), 565)), this.a.b);
        ConstraintLayout constraintLayout = this.p;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout, new ACListenerS265S0000000_43(2));
        }
        RxUtilKt.LIZIZ(RxBus.LIZJ().LIZIZ(C17OC.class).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 305), 571)), this.a.b);
        Observable<T> observableObserveOn = this.a.f.LJJIJ.observeOn(AndroidSchedulers.mainThread());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableObserveOn.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 310), 547)), this.e);
        RxUtilKt.LIZIZ(this.a.q.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 286), 552)), this.e);
        RxUtilKt.LIZIZ(this.a.f4439t.compose(new C945080aal()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 290), 555)), this.e);
    }

    public static void th(RechargeBottomWidget rechargeBottomWidget, View view) {
        String simpleName;
        rechargeBottomWidget.getClass();
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(rechargeBottomWidget.toString());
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
            CatcherTrace.reportThrowable(e, "c.b.a.l.rec5.w.RechargeBottomWidget", "com_bytedance_android_live_recharge_widget_RechargeBottomWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void wh(AbstractC21156117jw abstractC21156117jw, int i, int i2, boolean z) {
        int i3;
        if (z) {
            C21181417o1 c21181417o1 = this.a.n.LJIIJ;
            if (c21181417o1 != null) {
                i3 = c21181417o1.LIZ;
            } else {
                i3 = -1;
            }
            if (i2 >= i) {
                C21185317oe c21185317oe = (C21185317oe) C21146617iP.LJIILL.getValue(null, C21146617iP.LIZ[13]);
                if (c21185317oe.LIZIZ() != 0 && !C20470314wc.LIZ()) {
                    if (c21185317oe.LIZIZ() == 1) {
                        Button button = this.f6061m;
                        if (button != null) {
                            button.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acef, C791650Uum.LIZIZ(1L), C791650Uum.LIZIZ(i - 1)));
                            return;
                        }
                        return;
                    }
                    if (c21185317oe.LIZIZ() != 2) {
                        return;
                    }
                    if (abstractC21156117jw.LJ() > c21185317oe.LIZ()) {
                        Button button2 = this.f6061m;
                        if (button2 == null) {
                            return;
                        }
                        button2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acef, C791650Uum.LIZIZ(1L), C791650Uum.LIZIZ(i - 1)));
                        return;
                    }
                    Button button3 = this.f6061m;
                    if (button3 == null) {
                        return;
                    }
                    button3.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aced, C633220Olp.LIZ(), C791650Uum.LIZIZ(i)));
                    return;
                }
                if (this.g == 1 && i2 >= i3 * 10) {
                    Button button4 = this.f6061m;
                    if (button4 == null) {
                        return;
                    }
                    button4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f1194dd));
                    return;
                }
                Button button5 = this.f6061m;
                if (button5 == null) {
                    return;
                }
                button5.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aced, C633220Olp.LIZ(), C791650Uum.LIZIZ(i)));
                return;
            }
            if (1 <= i2 && i2 < i) {
                if (this.g == 1) {
                    long j = i2;
                    if (abstractC21156117jw.LJI() + j >= i3 * 10) {
                        Button button6 = this.f6061m;
                        if (button6 == null) {
                            return;
                        }
                        button6.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11accf, C791650Uum.LIZIZ(i - j)));
                        return;
                    }
                }
                Button button7 = this.f6061m;
                if (button7 == null) {
                    return;
                }
                button7.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11acec, C633220Olp.LIZ(), C791650Uum.LIZIZ(i), C791650Uum.LIZIZ(i2)));
                return;
            }
            Button button8 = this.f6061m;
            if (button8 == null) {
                return;
            }
            button8.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11aceb, C633220Olp.LIZ(), C791650Uum.LIZIZ(i)));
            return;
        }
        xh(abstractC21156117jw);
    }
}
