package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload;

import X.C0QSR;
import X.C11U6;
import X.C1753206n1;
import X.C19622411j9;
import X.C19624511jU;
import X.C19626811jr;
import X.C19628111k4;
import X.C19628211k5;
import X.C826900WPd;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadPCWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailCommonButton;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class NewBetaDownloadPCWidget extends BaseGameDetailWidget<C19624511jU> {
    public final C19626811jr n;
    public GameDetailCommonButton o;
    public String p;
    public String q;
    public Disposable r;
    public String s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f5429t;
    public boolean u;
    public boolean v;
    public boolean w;
    public boolean x;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1393;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.o = (GameDetailCommonButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ce7);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19673611rP
    public final void nf() {
        Disposable disposable;
        super.nf();
        Disposable disposable2 = this.r;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.r) != null) {
            disposable.dispose();
        }
        Disposable disposable3 = this.f5429t;
        Disposable disposable4 = null;
        if (disposable3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("qualificationSuccessDispose");
            disposable3 = null;
        }
        if (!disposable3.isDisposed()) {
            Disposable disposable5 = this.f5429t;
            if (disposable5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("qualificationSuccessDispose");
            } else {
                disposable4 = disposable5;
            }
            disposable4.dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19624511jU props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadPCWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19624511jU) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 38));
    }

    public final void Kh(C19624511jU c19624511jU) {
        String strLIZ;
        if (!C11U6.LJII(Long.valueOf(c19624511jU.LJ))) {
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11355b), 0);
            return;
        }
        final String string = this.s;
        if (!TextUtils.isEmpty(string)) {
            String string2 = Uri.parse(Uri.parse(this.s).getQueryParameter("url")).buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Uri uri = Uri.parse(this.s);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon();
            C19622411j9.LIZ.getClass();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("detailPageInitialData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19622411j9.LIZ(this)));
            C19626811jr c19626811jr = this.n;
            if (c19626811jr != null) {
                strLIZ = C1753206n1.LIZ(c19626811jr);
            } else {
                strLIZ = null;
            }
            string = builderAppendQueryParameter.appendQueryParameter("gameDetailCommonParams", strLIZ).appendQueryParameter("url", string2).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        int i = c19624511jU.LJIIIZ;
        if (i == 1) {
            GameDetailCommonButton gameDetailCommonButton = this.o;
            if (gameDetailCommonButton != null) {
                C0QSR.LIZ(new View.OnClickListener() { // from class: X.0QPZ
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        ViewEventTracker.onViewClick(view);
                        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                            LIZ(this, view);
                        } else {
                            OperateMonitor.onClick(view, C0QPZ.class.getName());
                            LIZ(this, view);
                        }
                    }

                    public static void LIZ(C0QPZ c0qpz, View view) {
                        String simpleName;
                        c0qpz.getClass();
                        if (C0WPQ.LIZJ("NewBetaDownloadButtonPCWidget")) {
                            GameCPLogger.LIZJ("NewBetaDownloadButtonPCWidget", "NewBetaDownloadButtonPCWidget double click");
                        } else {
                            NewBetaDownloadPCWidget newBetaDownloadPCWidget = c0qpz.a;
                            Context context = newBetaDownloadPCWidget.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            newBetaDownloadPCWidget.k4(new C674000QPb(context, string));
                        }
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                String strLIZ2 = v2.LIZ();
                                StringBuilder sb = new StringBuilder();
                                sb.append(System.currentTimeMillis());
                                sb.append(",2,");
                                sb.append(c0qpz.toString());
                                sb.append(',');
                                if (view == null) {
                                    simpleName = null;
                                } else {
                                    simpleName = view.getClass().getSimpleName();
                                }
                                sb.append(simpleName);
                                sb.append(',');
                                sb.append(strLIZ2);
                                C0XNL.LIZJ.LIZ(sb.toString());
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.com3.con31.betadownload.NewBetaDownloadPCWidget$sendIntentToEffect$1", "com_bytedance_android_gamecp_business_gamedetail_component_convertbtn_betadownload_NewBetaDownloadPCWidget$sendIntentToEffect$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }, gameDetailCommonButton, this);
                return;
            }
            return;
        }
        if (i == 2) {
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            k4(new C19628211k5(context, string));
        } else {
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            String str = c19624511jU.LIZLLL;
            k4(new C19628111k4(c19624511jU.LJIIJ, c19624511jU.LJ, context2, str, string, c19624511jU.LIZIZ));
        }
    }

    public NewBetaDownloadPCWidget(C19626811jr c19626811jr, Function1<? super PureWidget<C19624511jU>, Unit> function1) {
        super(null, function1, null, 4);
        this.n = c19626811jr;
        this.p = "";
        this.q = "";
        this.s = "";
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps detailPageViewItemProps) {
        C19624511jU props = (C19624511jU) detailPageViewItemProps;
        Intrinsics.checkNotNullParameter(props, "props");
        if (z && C11U6.LJII(Long.valueOf(props.LJ)) && props.LJI && !this.x) {
            Kh(props);
            this.x = true;
        }
    }
}
