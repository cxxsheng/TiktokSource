package X;

import Y.AObjectS152S0100000_14;
import android.net.Uri;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.host.api.split.IECPadSplitService;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.ec.hybrid.card.util.UriUtilKt;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHolderBasePresenter;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ObservableProperty;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.0NJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C596020NJd extends ECWindowHolderBasePresenter implements ByteXGenericLifecycleObserver {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f1827m;
    public final Function2<C0NJY, ECLynxCardEvent, Unit> c;
    public final Fragment d;
    public final Lazy e;
    public boolean f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final C0NJR j;
    public final C596340NKj k;
    public final Lazy l;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        }
    }

    public final ECLynxCard V() {
        return getValue(this, f1827m[0]);
    }

    public final BaseWindowTabViewModel W() {
        return (BaseWindowTabViewModel) this.g.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        this.d.getLifecycle().removeObserver(this);
        super.onUnBind();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(C596020NJd.class, "lynxCard", "getLynxCard()Lcom/bytedance/android/ec/hybrid/card/impl/ECLynxCard;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        f1827m = new KProperty[]{mutablePropertyReference1Impl};
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    private final void onPause() {
        ECLynxCard eCLynxCardV = V();
        if (eCLynxCardV != null) {
            ECLynxCard.LJII(eCLynxCardV, true, "", "", false, false, false, 0, false, ReportExperiment.MASK_REPORT);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    private final void onResume() {
        ((ECWindowViewModel) this.h.getValue()).H.setValue(Boolean.FALSE);
        ECLynxCard eCLynxCardV = V();
        if (eCLynxCardV != null) {
            ECLynxCard.LJII(eCLynxCardV, true, "", "", false, false, false, 0, false, ReportExperiment.MASK_REPORT);
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        this.i.getValue();
        this.d.getLifecycle().addObserver(this);
        T().g.LIZLLL.LIZIZ(U(), new AObjectS152S0100000_14(this, 332), true);
        T().g.LIZJ.LIZIZ(U(), new AObjectS152S0100000_14(this, 333), true);
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0NJR] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0NKj] */
    public C596020NJd(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.c = null;
        this.d = fragment;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 685));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 688));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 689));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 686));
        this.j = new IECLynxCardLifeCycle.Base() { // from class: X.0NJR
            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onFirstScreen() {
                super.onFirstScreen();
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onRuntimeReady() throws JSONException {
                ECLynxCard eCLynxCardV = this.a.V();
                if (eCLynxCardV != null) {
                    eCLynxCardV.onShow();
                }
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadStart() {
                IECPadSplitService padSplitService = ECBaseHostService.INSTANCE.getPadSplitService();
                if (padSplitService == null || !padSplitService.LIZJ(ECUIExtensionsKt.findFragmentActivity(this.a.getQContext().context()))) {
                    return;
                }
                ECLynxCard eCLynxCardV = this.a.V();
                if (eCLynxCardV != null) {
                    eCLynxCardV.LIZIZ(padSplitService.LIZ(), padSplitService.getScreenHeight());
                }
                super.onLoadStart();
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                this.a.getClass();
                ECWindowViewModel eCWindowViewModelT = this.a.T();
                this.a.getClass();
                C595220NGb.LIZ(eCWindowViewModelT, eCLynxCardPerfSession, String.valueOf(0), this.a.f);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onPreCreateView(boolean z) {
                String str;
                C596020NJd c596020NJd = this.a;
                c596020NJd.f = z;
                c596020NJd.getClass();
                String strValueOf = String.valueOf((Object) null);
                if (z) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                c596020NJd.T().doEventAction("ec_window_hit_preload", TuplesKt.to("item_type", strValueOf), TuplesKt.to("use_preload", str));
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
                this.a.getClass();
                ECWindowViewModel eCWindowViewModelT = this.a.T();
                this.a.getClass();
                Uri uri = Uri.parse("");
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                String strSafeGetQuery = UriUtilKt.safeGetQuery(uri, "first_screen_flag");
                this.a.getClass();
                C595220NGb.LIZIZ(eCWindowViewModelT, eCLynxCardPerfSession, strSafeGetQuery, String.valueOf(0), this.a.f);
            }

            @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle.Base, com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
            public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
                Intrinsics.checkNotNullParameter(type, "type");
                C596020NJd c596020NJd = this.a;
                c596020NJd.k.setValue(c596020NJd, C596020NJd.f1827m[0], null);
            }
        };
        this.k = new ObservableProperty<ECLynxCard>() { // from class: X.0NKj
            {
                super(null);
            }

            @Override // kotlin.properties.ObservableProperty
            public final void afterChange(KProperty<?> property, ECLynxCard eCLynxCard, ECLynxCard eCLynxCard2) {
                Intrinsics.checkNotNullParameter(property, "property");
                if (eCLynxCard != null) {
                    C596380NKn c596380NKn = (C596380NKn) this.a.e.getValue();
                    c596380NKn.LIZIZ.remove(eCLynxCard);
                    c596380NKn.LIZ.invoke(eCLynxCard);
                }
                if (eCLynxCard2 != null) {
                    ((C596380NKn) this.a.e.getValue()).LIZIZ.add(eCLynxCard2);
                }
            }
        };
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 687));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x017a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void X(X.C610750Nqg r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C596020NJd.X(X.0Nqg, java.lang.String):void");
    }
}
