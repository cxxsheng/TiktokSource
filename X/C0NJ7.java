package X;

import Y.AObjectS152S0100000_14;
import Y.ASListenerS3S0200000_14;
import android.content.Context;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxLoadParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NJ7, reason: invalid class name */
/* loaded from: classes7.dex */
public class C0NJ7<T extends BaseFollowStoreViewModel> extends QFragmentPresenter {
    public final Class<T> a;
    public ViewGroup b;
    public ViewGroup c;
    public ECHybridListContainer d;
    public float e;
    public final Lazy f;

    public final T LLJL() {
        return (T) this.f.getValue();
    }

    public final Map<String, Object> LLJJL() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("skin", ((LinkedHashMap) LLJL().k).get("skin_info"));
        linkedHashMap.put("theme", ((LinkedHashMap) LLJL().k).get("app_theme"));
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLIL(com.bytedance.android.ec.hybrid.list.ECHybridListEngine r11) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0NJ7.LLJLIL(com.bytedance.android.ec.hybrid.list.ECHybridListEngine):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v54, types: [android.view.ViewGroup] */
    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        String strLIZIZ;
        boolean z;
        String strLIZLLL;
        this.b = (ViewGroup) getQuery().find(R.id.kl2).view();
        this.c = (ViewGroup) getQuery().find(R.id.irj).view();
        this.d = (ECHybridListContainer) getQuery().find(R.id.gzl).view();
        ECHybridListContainer eCHybridListContainer = null;
        if (!LLJL().dl1()) {
            ViewGroup viewGroup = this.b;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerLiveBg");
                viewGroup = null;
            }
            viewGroup.setVisibility(8);
            ?? r0 = this.c;
            if (r0 == 0) {
                Intrinsics.throwUninitializedPropertyAccessException("firstContentCardBg");
            } else {
                eCHybridListContainer = r0;
            }
            eCHybridListContainer.setVisibility(8);
            return;
        }
        C0NJ8 c0nj8Bl1 = LLJL().bl1();
        if (c0nj8Bl1 != null) {
            strLIZIZ = c0nj8Bl1.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        if (strLIZIZ != null && !StringsKt__StringsKt.isBlank(strLIZIZ)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            final ViewGroup viewGroup2 = this.b;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerLiveBg");
                viewGroup2 = null;
            }
            final ECLynxCard eCLynxCard = new ECLynxCard();
            Context context = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ECLynxLoadParam.Builder builder = new ECLynxLoadParam.Builder(context, strLIZIZ, viewGroup2);
            builder.timeoutThreshold(2000L);
            builder.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0MzO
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
                    ECLynxCard.LJII(eCLynxCard, true, "", "", true, false, false, 0, false, ReportExperiment.MASK_REPORT);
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
                public final void onPreCreateView(boolean z2) {
                    IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z2);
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
                public final void useCache(String str) {
                    IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTransDataTime(long j, long j2) {
                    IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
                    viewGroup2.setVisibility(8);
                }
            });
            builder.sceneID(LLJL().j);
            builder.ecGlobalProps(LLJJL());
            eCLynxCard.load(builder.build());
        } else {
            ViewGroup viewGroup3 = this.b;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("headerLiveBg");
                viewGroup3 = null;
            }
            viewGroup3.setVisibility(8);
        }
        C0NJ8 c0nj8Bl12 = LLJL().bl1();
        if (c0nj8Bl12 != null && (strLIZLLL = c0nj8Bl12.LIZLLL()) != null && !StringsKt__StringsKt.isBlank(strLIZLLL)) {
            ViewGroup viewGroup4 = this.c;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstContentCardBg");
                viewGroup4 = null;
            }
            viewGroup4.setVisibility(0);
            final ViewGroup viewGroup5 = this.c;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstContentCardBg");
                viewGroup5 = null;
            }
            final ECLynxCard eCLynxCard2 = new ECLynxCard();
            Context context2 = getView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            ECLynxLoadParam.Builder builder2 = new ECLynxLoadParam.Builder(context2, strLIZLLL, viewGroup5);
            builder2.timeoutThreshold(2000L);
            builder2.lifecycle(new IECLynxCardLifeCycle() { // from class: X.0MzP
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
                    ECLynxCard.LJII(eCLynxCard2, true, "", "", true, false, false, 0, false, ReportExperiment.MASK_REPORT);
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
                public final void onPreCreateView(boolean z2) {
                    IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z2);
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
                public final void useCache(String str) {
                    IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onTransDataTime(long j, long j2) {
                    IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
                }

                @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
                public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                    Intrinsics.checkNotNullParameter(type, "type");
                    IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
                    viewGroup5.setVisibility(8);
                }
            });
            builder2.sceneID(LLJL().j);
            builder2.ecGlobalProps(LLJJL());
            eCLynxCard2.load(builder2.build());
        } else {
            ViewGroup viewGroup6 = this.c;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("firstContentCardBg");
                viewGroup6 = null;
            }
            viewGroup6.setVisibility(8);
        }
        ECHybridListContainer eCHybridListContainer2 = this.d;
        if (eCHybridListContainer2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("listContainer");
        } else {
            eCHybridListContainer = eCHybridListContainer2;
        }
        eCHybridListContainer.getRecyclerView().addOnScrollListener(new ASListenerS3S0200000_14(eCHybridListContainer, this, 2));
        LLJL().c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS152S0100000_14(this, ReportExperiment.MASK_REPORT));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0NJ7(Class vmClazz, Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(vmClazz, "vmClazz");
        this.a = vmClazz;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, (C0NJ7<BaseFollowStoreViewModel>) 475));
    }
}
