package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload;

import X.C11U6;
import X.C19545211Sd;
import X.C19619511ig;
import X.C19621411iz;
import X.C19624511jU;
import X.C19626811jr;
import X.C19627611jz;
import X.C19627811k1;
import X.C19634211l3;
import X.C646030PFm;
import X.C826900WPd;
import X.InterfaceC19544011Rr;
import X.InterfaceC19603011g1;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NewBottomDetailDownloadView;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class NewBetaDownloadWidget extends BaseGameDetailWidget<C19624511jU> {
    public static final /* synthetic */ int x = 0;
    public final C19626811jr n;
    public NewBottomDetailDownloadView o;
    public String p;
    public boolean q;
    public boolean r;
    public C19545211Sd s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5430t;
    public long u;
    public Disposable v;
    public boolean w;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1394;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19673611rP
    public final void nf() {
        Disposable disposable;
        super.nf();
        Disposable disposable2 = this.v;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.v) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.o = (NewBottomDetailDownloadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ce7);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.don);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0858d2);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19624511jU props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624511jU) obj).LJII;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 111));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19624511jU) obj).LIZIZ);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 41));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadWidget$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C19624511jU) obj).LJIILL);
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 112));
    }

    public NewBetaDownloadWidget(C19626811jr c19626811jr, Function1<? super PureWidget<C19624511jU>, Unit> function1) {
        super(null, function1, null, 4);
        this.n = c19626811jr;
        this.p = "";
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps detailPageViewItemProps) {
        C19545211Sd c19545211Sd;
        final C19624511jU props = (C19624511jU) detailPageViewItemProps;
        Intrinsics.checkNotNullParameter(props, "props");
        if (z && C11U6.LJII(Long.valueOf(props.LJ))) {
            int i = props.LJIIIZ;
            if (i != 3 && i != 2 && i != 1) {
                if (props.LJI && !this.r) {
                    Kh(props, true);
                    this.r = true;
                    return;
                }
                return;
            }
            if (!props.LJFF || this.f5430t || (c19545211Sd = this.s) == null) {
                return;
            }
            this.f5430t = true;
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            if (iGameCPService == null) {
                return;
            }
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            String str = c19545211Sd.LJIIJ;
            if (str == null) {
                str = "";
            }
            iGameCPService.r(context, new InterfaceC19544011Rr() { // from class: X.11jP
                @Override // X.InterfaceC19544011Rr
                public final void onResult(String status) {
                    Intrinsics.checkNotNullParameter(status, "status");
                    int iHashCode = status.hashCode();
                    if (iHashCode != -1109843021) {
                        if (iHashCode != 1393830065) {
                            if (iHashCode == 1957569947 && status.equals("install")) {
                                return;
                            }
                        } else if (status.equals("pause_download")) {
                            return;
                        }
                    } else if (status.equals("launch")) {
                        return;
                    }
                    this.LIZ.Kh(props, false);
                }
            }, str);
        }
    }

    public final void Kh(final C19624511jU c19624511jU, boolean z) {
        Integer downloadStatus;
        int iIntValue;
        Integer downloadStatus2;
        int iIntValue2;
        Integer downloadStatus3;
        int iIntValue3;
        boolean z2 = false;
        if (!C11U6.LJII(Long.valueOf(c19624511jU.LJ))) {
            ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11355b), 0);
            return;
        }
        final String string = c19624511jU.LIZJ;
        if (!TextUtils.isEmpty(string)) {
            C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
            String string2 = Uri.parse(Uri.parse(string).getQueryParameter("url")).buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            Uri uri = Uri.parse(string);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            string = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon().appendQueryParameter("enter_from", c19619511ig.LIZIZ).appendQueryParameter("report_params", c19619511ig.LJJIIZI).appendQueryParameter("is_from_get_qualified_button", "true").appendQueryParameter("support_platform", String.valueOf(this.u)).appendQueryParameter("url", string2).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        }
        int i = c19624511jU.LJIIIZ;
        if (i == 3) {
            NewBottomDetailDownloadView newBottomDetailDownloadView = this.o;
            if (newBottomDetailDownloadView != null && (downloadStatus3 = newBottomDetailDownloadView.getDownloadStatus()) != null && (iIntValue3 = downloadStatus3.intValue()) >= 1 && iIntValue3 <= 7) {
                NewBottomDetailDownloadView newBottomDetailDownloadView2 = this.o;
                if (newBottomDetailDownloadView2 != null) {
                    newBottomDetailDownloadView2.Z1();
                    return;
                }
                return;
            }
            if (c19624511jU.LIZIZ) {
                NewBottomDetailDownloadView newBottomDetailDownloadView3 = this.o;
                if (newBottomDetailDownloadView3 != null) {
                    newBottomDetailDownloadView3.Z1();
                    return;
                }
                return;
            }
            Context context = this.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            k4(new C19627811k1(context, c19624511jU.LIZLLL, c19624511jU.LJIIIZ, c19624511jU.LJ, string, c19624511jU.LJIIJ, c19624511jU.LIZIZ, c19624511jU.LJIIJJI, c19624511jU.LJIIL, c19624511jU.LJIILLIIL));
            return;
        }
        if (i == 2) {
            NewBottomDetailDownloadView newBottomDetailDownloadView4 = this.o;
            if (newBottomDetailDownloadView4 != null && (downloadStatus2 = newBottomDetailDownloadView4.getDownloadStatus()) != null && (iIntValue2 = downloadStatus2.intValue()) >= 1 && iIntValue2 <= 7) {
                NewBottomDetailDownloadView newBottomDetailDownloadView5 = this.o;
                if (newBottomDetailDownloadView5 != null) {
                    newBottomDetailDownloadView5.Z1();
                    return;
                }
                return;
            }
            NewBottomDetailDownloadView newBottomDetailDownloadView6 = this.o;
            if (newBottomDetailDownloadView6 != null) {
                newBottomDetailDownloadView6.setDownloadStartListener(new InterfaceC19603011g1() { // from class: X.11jN
                    @Override // X.InterfaceC19603011g1
                    public final void onDownloadStart() {
                        NewBetaDownloadWidget newBetaDownloadWidget = this.LIZ;
                        Context context2 = newBetaDownloadWidget.context;
                        Intrinsics.checkNotNullExpressionValue(context2, "context");
                        C19624511jU c19624511jU2 = c19624511jU;
                        newBetaDownloadWidget.k4(new C19627711k0(context2, c19624511jU2.LIZLLL, c19624511jU2.LJIIIZ, c19624511jU2.LJ, string, c19624511jU2.LJIIJ, c19624511jU2.LJIILLIIL));
                    }
                });
            }
            NewBottomDetailDownloadView newBottomDetailDownloadView7 = this.o;
            if (newBottomDetailDownloadView7 != null) {
                newBottomDetailDownloadView7.Z1();
                return;
            }
            return;
        }
        if (i == 1) {
            NewBottomDetailDownloadView newBottomDetailDownloadView8 = this.o;
            if (newBottomDetailDownloadView8 != null) {
                newBottomDetailDownloadView8.Z1();
            }
            NewBottomDetailDownloadView newBottomDetailDownloadView9 = this.o;
            if (newBottomDetailDownloadView9 != null && (downloadStatus = newBottomDetailDownloadView9.getDownloadStatus()) != null && (iIntValue = downloadStatus.intValue()) >= 1 && iIntValue <= 7) {
                return;
            }
            Context context2 = this.context;
            Intrinsics.checkNotNullExpressionValue(context2, "context");
            k4(new C19627611jz(context2, c19624511jU.LIZLLL, c19624511jU.LJIIIZ, c19624511jU.LJ, string, c19624511jU.LJIIJJI, c19624511jU.LJIIL, c19624511jU.LJIIJ, c19624511jU.LJIILLIIL));
            return;
        }
        Context context3 = this.context;
        Intrinsics.checkNotNullExpressionValue(context3, "context");
        String str = c19624511jU.LIZJ;
        if (c19624511jU.LJFF && z) {
            z2 = true;
        }
        k4(new C19621411iz(context3, str, z2, C11U6.LJII(Long.valueOf(c19624511jU.LJ))));
    }
}
