package X;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity;
import com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.album.MvChoosePhotoScene;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R66, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R66 {
    public static final Scene LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Scene sceneLIZ = C680410Qfk.LIZ(view);
        if (sceneLIZ == null) {
            return null;
        }
        return LIZIZ(sceneLIZ);
    }

    public static final Scene LIZIZ(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        while (!(scene instanceof InterfaceC693700R2v)) {
            scene = scene.getParentScene();
            if (scene == null) {
                return null;
            }
        }
        return scene;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Bundle LIZJ(MvChoosePhotoScene mvChoosePhotoScene) {
        Activity activity;
        Scene sceneLIZIZ;
        if (mvChoosePhotoScene != null && (activity = mvChoosePhotoScene.getActivity()) != 0) {
            if ((activity instanceof C0R65) && ((C0R65) activity).LJJJJZI() && (sceneLIZIZ = LIZIZ(mvChoosePhotoScene)) != null) {
                return sceneLIZIZ.getArguments();
            }
            return activity.getIntent().getExtras();
        }
        return null;
    }

    public static final Scene LJIIJJI(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "<this>");
        Scene sceneLIZIZ = LIZIZ(scene);
        if (sceneLIZIZ != null) {
            return sceneLIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scene=");
        sb.append(scene);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static final LifecycleOwner LJI(View view, ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "default");
        return LIZLLL(view, componentActivity);
    }

    public static LifecycleOwner LJIIIIZZ(ObjectContainer objectContainer, ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "default");
        return LJ(objectContainer, componentActivity, false);
    }

    public static LifecycleOwner LJIIIZ(Scene scene, ComponentActivity componentActivity) {
        Intrinsics.checkNotNullParameter(componentActivity, "default");
        return LJFF(scene, componentActivity, false);
    }

    public static final ViewModelStoreOwner LJIIJ(FragmentActivity activity, Scene scene) {
        boolean z;
        Intrinsics.checkNotNullParameter(scene, "<this>");
        Intrinsics.checkNotNullParameter(activity, "activity");
        boolean z2 = true;
        if ((activity instanceof SCreationPreventionActivity) && ((SCreationPreventionActivity) activity).Y3()) {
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
            singleCreativeCallScope.getCallResult().setValue(LJIIJJI(scene));
        }
        if (!singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(activity);
        }
        Object value = singleCreativeCallScope.getCallResult().getValue();
        if (value != null) {
            return (ViewModelStoreOwner) value;
        }
        "single_creation , singleCreationActivityDecoupled call value is null !!!".toString();
        throw new IllegalStateException("single_creation , singleCreationActivityDecoupled call value is null !!!");
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x0078, code lost:
    
        if (r1 != null) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.lifecycle.LifecycleOwner LIZLLL(android.view.View r6, androidx.activity.ComponentActivity r7) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r6 != 0) goto L8
            return r7
        L8:
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            r2 = 1
            if (r0 == 0) goto L5f
            r0 = r7
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Y3()
            if (r0 == 0) goto L5f
            r1 = 1
        L17:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto L5d
            if (r1 == 0) goto L5d
        L21:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r5 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r5.<init>(r2)
            boolean r0 = r5.getEnable()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r4 = r5.getCallResult()
            com.bytedance.scene.Scene r1 = LIZ(r6)
            boolean r0 = com.ss.android.ugc.tools.CukaieManifest.LIZJ()
            java.lang.String r3 = " ,find is null, currentActivity "
            r2 = 32
            if (r0 == 0) goto L61
            if (r1 != 0) goto L7a
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r6)
            r0.append(r3)
            r0.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1.toString()
            r0.<init>(r1)
            throw r0
        L5d:
            r2 = 0
            goto L21
        L5f:
            r1 = 0
            goto L17
        L61:
            if (r1 != 0) goto L7a
            boolean r0 = r7 instanceof X.C0R65
            if (r0 == 0) goto La2
            r1 = r7
            X.0R65 r1 = (X.C0R65) r1
            boolean r0 = r1.LJJJJZI()
            if (r0 == 0) goto La2
            X.1Dsw r0 = r1.LLZLL()
            com.bytedance.scene.Scene r1 = X.C0R67.LIZ(r0)
            if (r1 == 0) goto La2
        L7a:
            r4.setValue(r1)
        L7d:
            boolean r0 = r5.getEnable()
            if (r0 != 0) goto L8a
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r5.getCallResult()
            r0.setValue(r7)
        L8a:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r5.getCallResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L97
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            return r0
        L97:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "single_creation , singleCreationActivityDecoupled call value is null !!!"
            r0.toString()
            r1.<init>(r0)
            throw r1
        La2:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r6)
            r0.append(r3)
            r0.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r1.toString()
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R66.LIZLLL(android.view.View, androidx.activity.ComponentActivity):androidx.lifecycle.LifecycleOwner");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.lifecycle.LifecycleOwner LJ(com.bytedance.objectcontainer.ObjectContainer r7, androidx.activity.ComponentActivity r8, boolean r9) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            if (r7 != 0) goto L8
            return r8
        L8:
            java.lang.String r3 = "single_creation , singleCreationActivityDecoupled call value is null !!!"
            java.lang.String r4 = "get(...)"
            r5 = 0
            r6 = 1
            if (r9 == 0) goto L72
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            if (r0 == 0) goto L67
            r0 = r8
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Y3()
            if (r0 == 0) goto L67
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LJII()
            if (r0 == 0) goto L67
            r1 = 1
        L26:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto L65
            if (r1 == 0) goto L65
        L30:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r2 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r2.<init>(r6)
            boolean r0 = r2.getEnable()
            if (r0 == 0) goto L4b
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r1 = r2.getCallResult()
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r0 = r7.LJII(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.setValue(r0)
        L4b:
            boolean r0 = r2.getEnable()
            if (r0 != 0) goto L58
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            r0.setValue(r8)
        L58:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L69
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            return r0
        L65:
            r6 = 0
            goto L30
        L67:
            r1 = 0
            goto L26
        L69:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r3.toString()
            r0.<init>(r3)
            throw r0
        L72:
            boolean r0 = r8 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            if (r0 == 0) goto Lc1
            r0 = r8
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Y3()
            if (r0 == 0) goto Lc1
            r1 = 1
        L80:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto Lbf
            if (r1 == 0) goto Lbf
        L8a:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r2 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r2.<init>(r6)
            boolean r0 = r2.getEnable()
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r1 = r2.getCallResult()
            java.lang.Class<androidx.lifecycle.LifecycleOwner> r0 = androidx.lifecycle.LifecycleOwner.class
            java.lang.Object r0 = r7.LJII(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            r1.setValue(r0)
        La5:
            boolean r0 = r2.getEnable()
            if (r0 != 0) goto Lb2
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            r0.setValue(r8)
        Lb2:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Lc3
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            return r0
        Lbf:
            r6 = 0
            goto L8a
        Lc1:
            r1 = 0
            goto L80
        Lc3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R66.LJ(com.bytedance.objectcontainer.ObjectContainer, androidx.activity.ComponentActivity, boolean):androidx.lifecycle.LifecycleOwner");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.lifecycle.LifecycleOwner LJFF(com.bytedance.scene.Scene r5, androidx.activity.ComponentActivity r6, boolean r7) {
        /*
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            if (r5 != 0) goto L8
            return r6
        L8:
            java.lang.String r3 = "single_creation , singleCreationActivityDecoupled call value is null !!!"
            r4 = 1
            if (r7 == 0) goto L6a
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            if (r0 == 0) goto L5f
            r0 = r6
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Y3()
            if (r0 == 0) goto L5f
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LJII()
            if (r0 == 0) goto L5f
            r1 = 1
        L23:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto L5d
            if (r1 == 0) goto L5d
        L2d:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r2 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r2.<init>(r4)
            boolean r0 = r2.getEnable()
            if (r0 == 0) goto L43
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r1 = r2.getCallResult()
            com.bytedance.scene.Scene r0 = LJIIJJI(r5)
            r1.setValue(r0)
        L43:
            boolean r0 = r2.getEnable()
            if (r0 != 0) goto L50
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            r0.setValue(r6)
        L50:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L61
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            return r0
        L5d:
            r4 = 0
            goto L2d
        L5f:
            r1 = 0
            goto L23
        L61:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r3.toString()
            r0.<init>(r3)
            throw r0
        L6a:
            boolean r0 = r6 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            if (r0 == 0) goto Lb4
            r0 = r6
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Y3()
            if (r0 == 0) goto Lb4
            r1 = 1
        L78:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto Lb2
            if (r1 == 0) goto Lb2
        L82:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r2 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r2.<init>(r4)
            boolean r0 = r2.getEnable()
            if (r0 == 0) goto L98
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r1 = r2.getCallResult()
            com.bytedance.scene.Scene r0 = LJIIJJI(r5)
            r1.setValue(r0)
        L98:
            boolean r0 = r2.getEnable()
            if (r0 != 0) goto La5
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            r0.setValue(r6)
        La5:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r2.getCallResult()
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto Lb6
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            return r0
        Lb2:
            r4 = 0
            goto L82
        Lb4:
            r1 = 0
            goto L78
        Lb6:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r3.toString()
            r0.<init>(r3)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R66.LJFF(com.bytedance.scene.Scene, androidx.activity.ComponentActivity, boolean):androidx.lifecycle.LifecycleOwner");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x005a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final androidx.lifecycle.LifecycleOwner LJII(androidx.lifecycle.LifecycleOwner r4, androidx.activity.ComponentActivity r5, boolean r6) {
        /*
            java.lang.String r0 = "default"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r4 == 0) goto L57
            java.lang.String r2 = "single_creation , singleCreationActivityDecoupled call value is null !!!"
            r3 = 1
            if (r6 == 0) goto L65
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            if (r0 == 0) goto L5a
            r0 = r5
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Y3()
            if (r0 == 0) goto L5a
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LJII()
            if (r0 == 0) goto L5a
            r1 = 1
        L22:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto L58
            if (r1 == 0) goto L58
        L2c:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r1 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r1.<init>(r3)
            boolean r0 = r1.getEnable()
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r1.getCallResult()
            r0.setValue(r4)
        L3e:
            boolean r0 = r1.getEnable()
            if (r0 != 0) goto L4b
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r1.getCallResult()
            r0.setValue(r5)
        L4b:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r1.getCallResult()
            java.lang.Object r5 = r0.getValue()
            if (r5 == 0) goto L5c
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
        L57:
            return r5
        L58:
            r3 = 0
            goto L2c
        L5a:
            r1 = 0
            goto L22
        L5c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r2.toString()
            r0.<init>(r2)
            throw r0
        L65:
            boolean r0 = r5 instanceof com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity
            if (r0 == 0) goto Lab
            r0 = r5
            com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity r0 = (com.ss.android.ugc.aweme.adaptation.singlecreation.SCreationPreventionActivity) r0
            boolean r0 = r0.Y3()
            if (r0 == 0) goto Lab
            r1 = 1
        L73:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ
            boolean r0 = com.ss.android.ugc.aweme.adaptation.singlecreation.ab.SCreationConfig.LIZ()
            if (r0 == 0) goto La9
            if (r1 == 0) goto La9
        L7d:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope r1 = new com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope
            r1.<init>(r3)
            boolean r0 = r1.getEnable()
            if (r0 == 0) goto L8f
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r1.getCallResult()
            r0.setValue(r4)
        L8f:
            boolean r0 = r1.getEnable()
            if (r0 != 0) goto L9c
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r1.getCallResult()
            r0.setValue(r5)
        L9c:
            com.ss.android.ugc.aweme.adaptation.singlecreation.util.CallResult r0 = r1.getCallResult()
            java.lang.Object r5 = r0.getValue()
            if (r5 == 0) goto Lad
            androidx.lifecycle.LifecycleOwner r5 = (androidx.lifecycle.LifecycleOwner) r5
            return r5
        La9:
            r3 = 0
            goto L7d
        Lab:
            r1 = 0
            goto L73
        Lad:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r2.toString()
            r0.<init>(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0R66.LJII(androidx.lifecycle.LifecycleOwner, androidx.activity.ComponentActivity, boolean):androidx.lifecycle.LifecycleOwner");
    }
}
