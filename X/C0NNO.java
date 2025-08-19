package X;

import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.shopping.store.home.api.ECStoreParam;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0NNO, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NNO extends ECShopBasePresenter {
    public ECLynxCard r;
    public ViewGroup s;

    public C0NNO(Fragment fragment) {
        super(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.g5r);
        this.s = viewGroup;
        if (viewGroup != null) {
            viewGroup.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0NNP
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    Integer numValueOf;
                    C602430NdG<Integer> c602430NdG = this.a.d0().I4;
                    ViewGroup viewGroup2 = this.a.s;
                    if (viewGroup2 != null) {
                        numValueOf = Integer.valueOf(viewGroup2.getHeight());
                    } else {
                        numValueOf = null;
                    }
                    c602430NdG.setValue(numValueOf);
                }
            });
        }
        d0().n4.LIZIZ(i0(), new AObjectS152S0100000_14(this, 76), false);
    }

    public final void M0(String str, String str2) {
        JSONObject jSONObjectOrNull;
        this.r = new ECLynxCard();
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            ExtensionsKt.visible(viewGroup);
        }
        ECStoreParam eCStoreParam = d0().f;
        Pair[] pairArr = new Pair[6];
        pairArr[0] = TuplesKt.to("EVENT_ORIGIN_FEATURE", "TEMAI");
        pairArr[1] = TuplesKt.to("author_id", eCStoreParam.getStoreAccountParam().getUserId());
        pairArr[2] = TuplesKt.to("shop_id", eCStoreParam.getShopId());
        pairArr[3] = TuplesKt.to("store_type", "shop");
        pairArr[4] = TuplesKt.to("follow_status", String.valueOf(d0().f.getFollowStatus()));
        String str3 = d0().E4;
        if (str3 != null) {
            jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(str3);
        } else {
            jSONObjectOrNull = null;
        }
        pairArr[5] = TuplesKt.to("entrance_info", jSONObjectOrNull);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ViewGroup viewGroup2 = this.s;
        Intrinsics.checkNotNull(viewGroup2);
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, str, viewGroup2);
        builder.timeoutThreshold(2000L);
        builder.initData(str2);
        builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0MzW
            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRealSuccess() {
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onDestroy() {
                IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadStart() {
                IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRuntimeReady() {
                IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadSuccess() {
                ECLynxCard eCLynxCard = this.a.r;
                if (eCLynxCard != null) {
                    ECLynxCard.LJII(eCLynxCard, true, "", "", true, false, false, 0, false, ReportExperiment.MASK_REPORT);
                }
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void createViewDuration(long j) {
                IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onCreateKitViewEnd(long j) {
                IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onPreCreateView(boolean z) {
                IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onReceivedError(LynxServiceError lynxServiceError) {
                IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetup(Map<String, ? extends Object> map) {
                IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void useCache(String str4) {
                IECLynxCardLifeCycle.DefaultImpls.useCache(this, str4);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTransDataTime(long j, long j2) {
                IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType eCLynxCardErrorType, Integer num, String str4) {
                IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, eCLynxCardErrorType, num, str4);
            }
        });
        builder.sceneID(d0().D4);
        builder.ecGlobalProps(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("meta_info", mapMutableMapOf)));
        ECLynxLoadParam eCLynxLoadParamBuild = builder.build();
        ECLynxCard eCLynxCard = this.r;
        if (eCLynxCard != null) {
            eCLynxCard.load(eCLynxLoadParamBuild);
        }
    }
}
