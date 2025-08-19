package com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betasignupbutton;

import X.C1753206n1;
import X.C19615011hx;
import X.C19619511ig;
import X.C19621811j3;
import X.C19622111j6;
import X.C19622411j9;
import X.C19625511je;
import X.C19626811jr;
import X.C19634211l3;
import X.C19638411lj;
import X.C19681511sg;
import X.InterfaceC19618411iV;
import X.InterfaceC19626311jm;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GamePlatformV2Type;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailCommonButton;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.sve_core.PureWidget;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class NewBetaSignUpWidget extends BaseGameDetailWidget<C19638411lj> {
    public final C19626811jr n;
    public GameDetailCommonButton o;
    public String p;
    public String q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public Disposable f5431t;
    public final boolean u;
    public String v;
    public String w;
    public boolean x;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1395;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.sve_core.PureWidget, X.InterfaceC19673611rP
    public final void nf() {
        Disposable disposable;
        super.nf();
        Disposable disposable2 = this.f5431t;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f5431t) != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        super.onMount();
        this.o = (GameDetailCommonButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ce6);
    }

    public final Map<String, Object> Mh() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("status", "gray"), TuplesKt.to("test_id", this.p), TuplesKt.to("is_fullscreen", ((C19619511ig) useConstant(C19634211l3.LIZIZ)).LJJ), TuplesKt.to("button_type", "bottom"));
    }

    public final String Jh() {
        String str = this.w;
        if (!TextUtils.isEmpty(str)) {
            String string = Uri.parse(Uri.parse(this.w).getQueryParameter("url")).buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri uri = Uri.parse(this.w);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon().appendQueryParameter("click_from", "native_bottom_signup_btn").appendQueryParameter("url", string).build().toString();
        }
        return str;
    }

    public final String Kh() {
        String strLIZ;
        String str = this.v;
        if (!TextUtils.isEmpty(str)) {
            String string = Uri.parse(Uri.parse(this.v).getQueryParameter("url")).buildUpon().build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            Uri uri = Uri.parse(this.v);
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
            return builderAppendQueryParameter.appendQueryParameter("gameDetailCommonParams", strLIZ).appendQueryParameter("url", string).build().toString();
        }
        return str;
    }

    public final Map<String, Object> Lh() {
        String str;
        C19619511ig c19619511ig = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        Pair[] pairArr = new Pair[4];
        Pair<InterfaceC19618411iV<S>, Function1<InterfaceC19626311jm, Unit>> pairUseState = useState(C19625511je.LIZ(), null);
        InterfaceC19618411iV interfaceC19618411iV = (InterfaceC19618411iV) pairUseState.getFirst();
        pairUseState.getSecond();
        C19622111j6 c19622111j6 = (C19622111j6) interfaceC19618411iV.LIZIZ();
        if (c19622111j6 != null && c19622111j6.LIZ) {
            str = "signed_up";
        } else {
            str = "sign_up";
        }
        pairArr[0] = TuplesKt.to("status", str);
        pairArr[1] = TuplesKt.to("test_id", this.p);
        pairArr[2] = TuplesKt.to("is_fullscreen", c19619511ig.LJJ);
        pairArr[3] = TuplesKt.to("button_type", "bottom");
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Nh, reason: merged with bridge method [inline-methods] */
    public final void J4(C19638411lj props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, NewBetaSignUpWidget$onUpdate$1.INSTANCE, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS512S0200000_39(this, props, 44));
    }

    public final void Oh(C19638411lj c19638411lj) {
        String strKh;
        Context context = this.context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        String strJh = Jh();
        long j = c19638411lj.LJ;
        boolean z = c19638411lj.LJFF;
        boolean z2 = c19638411lj.LIZIZ;
        String str = c19638411lj.LIZLLL;
        String str2 = c19638411lj.LJIIJ;
        String str3 = c19638411lj.LJIIJJI;
        int i = c19638411lj.LJIIL;
        if (this.u) {
            strKh = Kh();
        } else {
            strKh = c19638411lj.LJIILIIL;
        }
        k4(new C19621811j3(context, strJh, j, z, z2, str, str2, str3, i, strKh, c19638411lj.LJIILL, this.u));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewBetaSignUpWidget(C19626811jr c19626811jr, Function1<? super PureWidget<C19638411lj>, Unit> function1) {
        C19681511sg c19681511sgLJ;
        Long lLJII;
        super(null, function1, null, 4);
        Integer numValueOf = null;
        this.n = c19626811jr;
        this.p = "";
        this.q = "";
        C19615011hx c19615011hx = GamePlatformV2Type.Companion;
        if (c19626811jr != null && (c19681511sgLJ = c19626811jr.LJ()) != null && (lLJII = c19681511sgLJ.LJII()) != null) {
            numValueOf = Integer.valueOf((int) lLJII.longValue());
        }
        c19615011hx.getClass();
        this.u = C19615011hx.LIZ(numValueOf);
        this.v = "";
        this.w = "";
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps detailPageViewItemProps) {
        C19638411lj data = (C19638411lj) detailPageViewItemProps;
        Intrinsics.checkNotNullParameter(data, "data");
        if (z && Intrinsics.areEqual("auto_apply", data.LJIILJJIL) && !this.s) {
            GameCPLogger.LIZ("NewBetaSignUpWidget", "auto apply");
            Oh(data);
            this.s = true;
        }
    }
}
