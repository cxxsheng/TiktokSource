package X;

import android.app.Application;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SCViewModelProviders;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R63, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R63 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final ViewModelProvider LIZJ(ObjectContainer objectContainer, FragmentActivity activity) {
        boolean z;
        ViewModelProvider viewModelProvider;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (objectContainer != null) {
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
                CallResult callResult = singleCreativeCallScope.getCallResult();
                if (SCViewModelProviders.LIZLLL(activity)) {
                    viewModelProvider = ViewModelProviders.of(activity, (ViewModelProvider.Factory) null);
                    Intrinsics.checkNotNullExpressionValue(viewModelProvider, "of(...)");
                } else {
                    Object objLJII = objectContainer.LJII(null, LifecycleOwner.class);
                    Intrinsics.checkNotNullExpressionValue(objLJII, "get(...)");
                    if (SCViewModelProviders.LIZ((LifecycleOwner) objLJII)) {
                        viewModelProvider = ViewModelProviders.of(activity, (ViewModelProvider.Factory) null);
                        Intrinsics.checkNotNullExpressionValue(viewModelProvider, "of(...)");
                    } else {
                        Application application = activity.getApplication();
                        if (application != null) {
                            ViewModelProvider.AndroidViewModelFactory androidViewModelFactoryLIZ = C0XDA.LIZ(application);
                            Object objLJII2 = objectContainer.LJII(null, ViewModelStoreOwner.class);
                            Intrinsics.checkNotNullExpressionValue(objLJII2, "get(...)");
                            viewModelProvider = new ViewModelProvider((ViewModelStoreOwner) objLJII2, androidViewModelFactoryLIZ);
                        } else {
                            "Required value was null.".toString();
                            throw new IllegalArgumentException("Required value was null.");
                        }
                    }
                }
                callResult.setValue(viewModelProvider);
            }
            if (!singleCreativeCallScope.getEnable()) {
                CallResult callResult2 = singleCreativeCallScope.getCallResult();
                ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity);
                Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
                callResult2.setValue(viewModelProviderOf);
            }
            Object value = singleCreativeCallScope.getCallResult().getValue();
            if (value != null) {
                return (ViewModelProvider) value;
            }
            "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
            throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
        }
        "Required value was null.".toString();
        throw new IllegalStateException("Required value was null.");
    }

    @JvmStatic
    public static final ViewModelProvider LIZIZ(Fragment fragment, FragmentActivity whenDefaultValue, ViewModelProvider.Factory factory) {
        boolean z;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(whenDefaultValue, "whenDefaultValue");
        FragmentActivity activity = fragment.getActivity();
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
            singleCreativeCallScope.getCallResult().setValue(SCViewModelProviders.LJ(fragment, factory));
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(whenDefaultValue);
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
            callResult.setValue(viewModelProviderOf);
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            return (ViewModelProvider) value;
        }
        "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
    }

    @JvmStatic
    public static final ViewModelProvider LIZLLL(Scene scene, FragmentActivity activity, ViewModelProvider.Factory factory) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "scene");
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
            singleCreativeCallScope.getCallResult().setValue(SCViewModelProviders.LJFF(scene, activity, factory));
        }
        if (!singleCreativeCallScope.getEnable()) {
            CallResult callResult = singleCreativeCallScope.getCallResult();
            ViewModelProvider viewModelProviderOf = ViewModelProviders.of(activity, factory);
            Intrinsics.checkNotNullExpressionValue(viewModelProviderOf, "of(...)");
            callResult.setValue(viewModelProviderOf);
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            return (ViewModelProvider) value;
        }
        "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x009a, code lost:
    
        if (r0 != null) goto L33;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.lifecycle.ViewModelProvider LIZ(android.view.View r7, androidx.fragment.app.FragmentActivity r8, androidx.lifecycle.ViewModelProvider.Factory r9) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            r2 = 1
            if (r0 == 0) goto La4
            r0 = r8
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Z3()
            if (r0 == 0) goto La4
            r1 = 1
        L14:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto La1
            if (r1 == 0) goto La1
        L1e:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r6 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r6.<init>(r2)
            boolean r0 = r6.getEnable()
            java.lang.String r5 = "of(...)"
            if (r0 == 0) goto L3f
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r4 = r6.getCallResult()
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.util.SCViewModelProviders.LIZLLL(r8)
            if (r0 == 0) goto L60
            androidx.lifecycle.ViewModelProvider r0 = androidx.lifecycle.ViewModelProviders.of(r8, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
        L3c:
            r4.setValue(r0)
        L3f:
            boolean r0 = r6.getEnable()
            if (r0 != 0) goto L53
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r1 = r6.getCallResult()
            androidx.lifecycle.ViewModelProvider r0 = androidx.lifecycle.ViewModelProviders.of(r8, r9)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r5)
            r1.setValue(r0)
        L53:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r6.getCallResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto La7
            androidx.lifecycle.ViewModelProvider r0 = (androidx.lifecycle.ViewModelProvider) r0
            return r0
        L60:
            com.bytedance.scene.Scene r0 = X.C680410Qfk.LIZ(r7)
            java.lang.String r3 = "Scene not found, view="
            if (r0 != 0) goto L9c
            boolean r0 = com.ss.android.ugc.tools.CukaieManifest.LIZJ()
            if (r0 != 0) goto Lc9
            X.0RQu r2 = com.ss.android.ugc.tools.CukaieManifest.LJFF()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "single_creation, Scene not found, view="
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.e(r0)
            boolean r0 = r8 instanceof X.C0R65
            if (r0 == 0) goto Lb2
            r1 = r8
            X.0R65 r1 = (X.C0R65) r1
            boolean r0 = r1.LJJJJZI()
            if (r0 == 0) goto Lb2
            X.1Dsw r0 = r1.LLZLL()
            com.bytedance.scene.Scene r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.util.SCViewModelProviders.LIZIZ(r0)
            if (r0 == 0) goto Lb2
        L9c:
            androidx.lifecycle.ViewModelProvider r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.util.SCViewModelProviders.LJFF(r0, r8, r9)
            goto L3c
        La1:
            r2 = 0
            goto L1e
        La4:
            r1 = 0
            goto L14
        La7:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "single_creation , singleCreationActivityDecoupled call value is null !!!"
            r0.toString()
            r1.<init>(r0)
            throw r1
        Lb2:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1.toString()
            r0.<init>(r1)
            throw r0
        Lc9:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r3)
            r0.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R63.LIZ(android.view.View, androidx.fragment.app.FragmentActivity, androidx.lifecycle.ViewModelProvider$Factory):androidx.lifecycle.ViewModelProvider");
    }
}
