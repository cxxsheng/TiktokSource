package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.downloadbutton;

import X.C11U6;
import X.C19540711Qk;
import X.C19545211Sd;
import X.C19619511ig;
import X.C19624611jV;
import X.C19629711kK;
import X.C646030PFm;
import X.InterfaceC19544011Rr;
import android.content.Context;
import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.NewBottomDetailDownloadView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_list.RecyclerViewItemWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class NewDownloadWidget extends BaseGameDetailWidget<C19624611jV> {
    public final C19629711kK n;
    public final Function1<? super RecyclerViewItemWidget<C19624611jV>, ? extends Object> o;
    public final Lazy p;
    public NewBottomDetailDownloadView q;
    public C19545211Sd r;
    public boolean s;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13d9;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final C19619511ig Jh() {
        return (C19619511ig) this.p.getValue();
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        C19545211Sd c19545211Sd = this.r;
        if (c19545211Sd != null) {
            C19540711Qk.LIZ.LJIIJ(this.context, c19545211Sd);
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.q = (NewBottomDetailDownloadView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.b_4_res_0x7f0a1317);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.don);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.drawable.__res_0x7f0858d2);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewDownloadWidget(C19629711kK itemLayoutStyle) {
        super(null, null, null, 4);
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
        this.n = itemLayoutStyle;
        this.o = null;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 87));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Kh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19624611jV props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.downloadbutton.NewDownloadWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624611jV) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 130));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.downloadbutton.NewDownloadWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19624611jV) obj).LIZIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(props, this, 50));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Long l;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z) {
            try {
                boolean zOptBoolean = new JSONObject(Jh().LJJJ).optBoolean("auto_download_only", false);
                if (!this.s && zOptBoolean) {
                    C19545211Sd c19545211Sd = this.r;
                    if (c19545211Sd != null) {
                        l = c19545211Sd.LJJJIL;
                    } else {
                        l = null;
                    }
                    if (C11U6.LJII(l)) {
                        this.s = true;
                        IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
                        if (iGameCPService != null) {
                            Context context = this.context;
                            Intrinsics.checkNotNullExpressionValue(context, "context");
                            C19545211Sd c19545211Sd2 = this.r;
                            if (c19545211Sd2 == null || (str = c19545211Sd2.LJIIJ) == null) {
                                str = "";
                            }
                            iGameCPService.r(context, new InterfaceC19544011Rr() { // from class: X.11iZ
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
                                    NewBottomDetailDownloadView newBottomDetailDownloadView = this.LIZ.q;
                                    if (newBottomDetailDownloadView != null) {
                                        newBottomDetailDownloadView.Z1();
                                    }
                                }
                            }, str);
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.con31.dow51.NewDownloadWidget", "ovischa", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
