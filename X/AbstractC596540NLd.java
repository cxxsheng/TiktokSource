package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NLd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC596540NLd extends ECShopBasePresenter {
    public ECLynxCard r;
    public ViewGroup s;

    public Map<String, Object> M0() {
        return MapsKt__MapsKt.emptyMap();
    }

    public final ViewGroup Q0() {
        ViewGroup viewGroup = this.s;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lynxContainer");
        return null;
    }

    public AbstractC596540NLd(Fragment fragment) {
        super(fragment);
    }

    public final void R0(String schema, String str) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        this.r = new ECLynxCard();
        Q0().setVisibility(0);
        d0().g1 = Boolean.TRUE;
        Map map = null;
        Map<String, Object> tabMetaInfo = d0().f.getTabMetaInfo(null, null);
        Context context = getView().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, schema, Q0());
        builder.timeoutThreshold(2000L);
        builder.initData(str);
        builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0Mzd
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
            public final void onTimingSetup(Map<String, ? extends Object> map2) {
                IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map2);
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
            public final void useCache(String str2) {
                IECLynxCardLifeCycle.DefaultImpls.useCache(this, str2);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTransDataTime(long j, long j2) {
                IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType eCLynxCardErrorType, Integer num, String str2) {
                IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, eCLynxCardErrorType, num, str2);
            }
        });
        builder.sceneID(d0().D4);
        Pair[] pairArr = new Pair[1];
        Map mutableMap = MapsKt__MapsKt.toMutableMap(tabMetaInfo);
        if (mutableMap != null) {
            mutableMap.putAll(M0());
            MapsKt__MapsKt.toMap(mutableMap);
            map = mutableMap;
        }
        pairArr[0] = TuplesKt.to("meta_info", map);
        builder.ecGlobalProps(MapsKt__MapsKt.mutableMapOf(pairArr));
        ECLynxLoadParam eCLynxLoadParamBuild = builder.build();
        ECLynxCard eCLynxCard = this.r;
        if (eCLynxCard != null) {
            eCLynxCard.load(eCLynxLoadParamBuild);
        }
    }
}
