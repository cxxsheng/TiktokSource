package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SCJediViewModelProviders;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680400Qfj {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final C1ATG LIZ(ObjectContainer diContainer, FragmentActivity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z2 = true;
        if ((activity instanceof SCreationPreventionActivity) && ((SCreationPreventionActivity) activity).Z3()) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZ() || !z) {
            z2 = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
        if (singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(SCJediViewModelProviders.of(diContainer, activity));
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            C1ATG c1atgLIZ = C1AO0.LIZ(activity);
            Intrinsics.checkNotNullExpressionValue(c1atgLIZ, "of(...)");
            callResult.setValue(c1atgLIZ);
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            return (C1ATG) value;
        }
        "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
    }

    @JvmStatic
    public static final <T extends ViewModelStoreOwner> C1ATG LIZIZ(Scene scene, T whenDefaultValue, FragmentActivity activity) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(whenDefaultValue, "whenDefaultValue");
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z2 = true;
        if ((activity instanceof SCreationPreventionActivity) && ((SCreationPreventionActivity) activity).Z3()) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = SCreationConfig.LIZ;
        if (!SCreationConfig.LIZ() || !z) {
            z2 = false;
        }
        SingleCreativeCallScope singleCreativeCallScope = new SingleCreativeCallScope(z2);
        if (singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(SCJediViewModelProviders.of(activity, scene));
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            C1ATG c1atgLIZIZ = C1AO0.LIZIZ(whenDefaultValue);
            Intrinsics.checkNotNullExpressionValue(c1atgLIZIZ, "of(...)");
            callResult.setValue(c1atgLIZIZ);
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            return (C1ATG) value;
        }
        "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
    }
}
