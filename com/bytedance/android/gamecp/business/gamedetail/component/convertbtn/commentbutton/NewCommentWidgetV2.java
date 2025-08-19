package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton;

import X.AnonymousClass1208;
import X.C1753206n1;
import X.C19548911To;
import X.C19619511ig;
import X.C19622411j9;
import X.C19626811jr;
import X.C19629711kK;
import X.C19634211l3;
import X.C19650011nb;
import Y.ACListenerS57S0100000_20;
import android.net.Uri;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.sve_core.PureWidget;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;

/* loaded from: classes35.dex */
public final class NewCommentWidgetV2 extends BaseGameDetailWidget<C19650011nb> {
    public String A;
    public String B;
    public String C;
    public String D;
    public C19626811jr E;
    public boolean F;
    public TextView n;
    public TextView o;
    public LinearLayout p;
    public HSImageView q;
    public View r;
    public Disposable s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f5434t;
    public UniversalBtnConfig u;
    public UniversalBtnConfig v;
    public UniversalBtnConfig w;
    public boolean x;
    public boolean y;
    public String z;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1397;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        Disposable disposable = this.f5434t;
        Disposable disposable2 = null;
        if (disposable == null) {
            Intrinsics.throwUninitializedPropertyAccessException("publishCommentDispose");
            disposable = null;
        }
        if (!disposable.isDisposed()) {
            Disposable disposable3 = this.f5434t;
            if (disposable3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("publishCommentDispose");
                disposable3 = null;
            }
            disposable3.dispose();
        }
        Disposable disposable4 = this.s;
        if (disposable4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deleteCommentDispose");
            disposable4 = null;
        }
        if (!disposable4.isDisposed()) {
            Disposable disposable5 = this.s;
            if (disposable5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("deleteCommentDispose");
            } else {
                disposable2 = disposable5;
            }
            disposable2.dispose();
        }
    }

    public final String Jh() {
        String strLIZ;
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        Uri.Builder builderAppendQueryParameter = Uri.parse(this.z).buildUpon().appendQueryParameter("node_selector", this.D);
        C19622411j9.LIZ.getClass();
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("detailPageInitialData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19622411j9.LIZ(this)));
        C19626811jr c19626811jr = this.E;
        if (c19626811jr != null) {
            strLIZ = C1753206n1.LIZ(c19626811jr);
        } else {
            strLIZ = null;
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("gameDetailCommonParams", strLIZ);
        String str = c19619511ig.LJJIIZI;
        if (str == null) {
            str = "{}";
        }
        String string = builderAppendQueryParameter3.appendQueryParameter("report_params", C19548911To.LJFF(str)).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final String Kh() {
        Object objCreateFailure;
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        try {
            objCreateFailure = Uri.parse(Uri.parse(this.B).getQueryParameter("url")).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ)).appendQueryParameter("enter_from", c19619511ig.LIZIZ).appendQueryParameter("evaluation_id", this.C).build().toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.con31.commentbutton.NewCommentWidgetV2", "createOpenCommentDetailSchema", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        String strLIZ = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        String str = (String) objCreateFailure;
        Uri uri = Uri.parse(this.B);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        Uri.Builder builderAppendQueryParameter = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon().appendQueryParameter("node_selector", this.D);
        C19622411j9.LIZ.getClass();
        Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("detailPageInitialData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19622411j9.LIZ(this)));
        C19626811jr c19626811jr = this.E;
        if (c19626811jr != null) {
            strLIZ = C1753206n1.LIZ(c19626811jr);
        }
        Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("gameDetailCommonParams", strLIZ).appendQueryParameter("report_params", c19619511ig.LJJIIZI);
        if (str == null) {
            str = "";
        }
        String string = builderAppendQueryParameter3.appendQueryParameter("url", str).build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.n = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ydn);
        this.o = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.gbv);
        this.p = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.gbu);
        this.q = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.d_i_res_0x7f0a2054);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.root_view);
        this.r = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS57S0100000_20(this, 18));
        }
        Observable<GamecpSubscriberJsEvent> observableObserveOn = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("EVALUATION_PUBLISH_COMMENT_NOTIFICATION").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn, "observeOn(...)");
        Disposable disposableLIZJ = AnonymousClass1208.LIZJ(observableObserveOn, new ALambdaS923S0100000_39(this, 119));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ, "subscribeOnErrorNoOp(...)");
        this.f5434t = disposableLIZJ;
        Observable<GamecpSubscriberJsEvent> observableObserveOn2 = HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("EVALUATION_DELETE_COMMENT_NOTIFICATION").observeOn(AndroidSchedulers.mainThread());
        Intrinsics.checkNotNullExpressionValue(observableObserveOn2, "observeOn(...)");
        Disposable disposableLIZJ2 = AnonymousClass1208.LIZJ(observableObserveOn2, new ALambdaS923S0100000_39(this, 120));
        Intrinsics.checkNotNullExpressionValue(disposableLIZJ2, "subscribeOnErrorNoOp(...)");
        this.s = disposableLIZJ2;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Lh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19650011nb props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJIIJJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 126));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJIILIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, NitaOptAB.OPEN_ALL));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$5
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 128));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$7
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJIIIIZZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS904S0100000_20(this, 17));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$9
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJIIIZ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS904S0100000_20(this, 16));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$11
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJIIJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, BuildConfig.VERSION_CODE));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJI;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 122));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LIZJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 123));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJFF;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 124));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LIZLLL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39(this, 125));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentWidgetV2$onUpdate$21
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19650011nb) obj).LJ;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 49));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewCommentWidgetV2(C19629711kK itemLayoutStyle, Function1<? super PureWidget<C19650011nb>, Unit> function1) {
        super(null, function1, null, 4);
        Intrinsics.checkNotNullParameter(itemLayoutStyle, "itemLayoutStyle");
    }
}
