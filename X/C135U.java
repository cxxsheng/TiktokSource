package X;

import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.ml.impl.user_activity.IncentiveServiceConfig;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.135U, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C135U extends C19968312xq {
    public static final /* synthetic */ int u = 0;
    public IncentiveServiceConfig l;

    /* renamed from: m, reason: collision with root package name */
    public List<String> f4073m;
    public Disposable n;
    public boolean o;
    public boolean p;
    public String q;
    public boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public float f4074t;

    public C135U() {
        super("smart_user_activity_incentive_service");
        this.q = "";
        this.s = 0.7f;
        this.f4074t = 48.0f;
    }

    @Override // X.C19968312xq
    public final SmartSceneConfig LJIJI() {
        boolean useTaskPageCnt;
        boolean enablePitayaListener;
        String pitayaFeatureBusiness;
        float memoryRateControlThreshold;
        float pythiaControlThreshold;
        if (!C135V.LIZIZ) {
            C135V.LIZ = (IncentiveServiceConfig) ABManager.getInstance().getValueSafely(true, "smart_user_activity_incentive_service", 31744, IncentiveServiceConfig.class, null);
            C135V.LIZIZ = true;
        }
        IncentiveServiceConfig incentiveServiceConfig = C135V.LIZ;
        if (incentiveServiceConfig == null) {
            return null;
        }
        this.l = incentiveServiceConfig;
        List<String> feedSceneList = incentiveServiceConfig.getFeedSceneList();
        if (feedSceneList == null) {
            feedSceneList = CollectionsKt__CollectionsKt.emptyList();
        }
        this.f4073m = feedSceneList;
        IncentiveServiceConfig incentiveServiceConfig2 = this.l;
        boolean memoryRateControl = false;
        if (incentiveServiceConfig2 != null) {
            useTaskPageCnt = incentiveServiceConfig2.getUseTaskPageCnt();
        } else {
            useTaskPageCnt = false;
        }
        this.o = useTaskPageCnt;
        IncentiveServiceConfig incentiveServiceConfig3 = this.l;
        if (incentiveServiceConfig3 != null) {
            enablePitayaListener = incentiveServiceConfig3.getEnablePitayaListener();
        } else {
            enablePitayaListener = false;
        }
        this.p = enablePitayaListener;
        IncentiveServiceConfig incentiveServiceConfig4 = this.l;
        if (incentiveServiceConfig4 == null || (pitayaFeatureBusiness = incentiveServiceConfig4.getPitayaFeatureBusiness()) == null) {
            pitayaFeatureBusiness = "scene_change_feature_dylite";
        }
        this.q = pitayaFeatureBusiness;
        IncentiveServiceConfig incentiveServiceConfig5 = this.l;
        if (incentiveServiceConfig5 != null) {
            memoryRateControl = incentiveServiceConfig5.getMemoryRateControl();
        }
        this.r = memoryRateControl;
        IncentiveServiceConfig incentiveServiceConfig6 = this.l;
        if (incentiveServiceConfig6 != null) {
            memoryRateControlThreshold = incentiveServiceConfig6.getMemoryRateControlThreshold();
        } else {
            memoryRateControlThreshold = 0.7f;
        }
        this.s = memoryRateControlThreshold;
        IncentiveServiceConfig incentiveServiceConfig7 = this.l;
        if (incentiveServiceConfig7 != null) {
            incentiveServiceConfig7.getPythiaControl();
        }
        IncentiveServiceConfig incentiveServiceConfig8 = this.l;
        if (incentiveServiceConfig8 != null) {
            pythiaControlThreshold = incentiveServiceConfig8.getPythiaControlThreshold();
        } else {
            pythiaControlThreshold = 48.0f;
        }
        this.f4074t = pythiaControlThreshold;
        return this.l;
    }

    @Override // X.C19968312xq
    public final boolean LJIJ(SmartInputData extInputs) {
        Intrinsics.checkNotNullParameter(extInputs, "extInputs");
        boolean zLJIJ = super.LJIJ(extInputs);
        if (!zLJIJ && this.r) {
            C134V.LIZJ();
            float f = (float) C134V.LIZIZ;
            if (((C987680bhT) AnonymousClass1373.LIZ()).LIZ.LIZJ() >= this.f4074t && f <= this.s) {
                return true;
            }
            return zLJIJ;
        }
        return zLJIJ;
    }

    @Override // X.C19968312xq
    public final void LJIIZILJ(SmartSceneConfig sceneConfig, String serviceName) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(sceneConfig, "sceneConfig");
        this.n = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange().subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 183), 62));
        C131T c131tLIZ = C19951012v3.LIZ(serviceName);
        if (c131tLIZ != null) {
            this.h = c131tLIZ;
            c131tLIZ.LJIIIIZZ(sceneConfig, this);
        }
    }
}
