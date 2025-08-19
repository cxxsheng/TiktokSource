package X;

/* renamed from: X.1ATL, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1ATL {
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0056, code lost:
    
        return (VM) androidx.lifecycle.ViewModelProviders.of(com.bytedance.scene.ktx.SceneExtensionsKt.LJ(r6), com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()).get(r8, kotlin.jvm.JvmClassMappingKt.getJavaClass((kotlin.reflect.KClass) r7));
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <S extends com.bytedance.jedi.arch.State, T extends com.bytedance.scene.Scene & com.bytedance.jedi.arch.JediView, VM extends com.bytedance.jedi.arch.JediViewModel<S>> VM LIZ(T r6, kotlin.reflect.KClass<VM> r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "viewModelClass"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "key"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.scene.Scene r5 = r6.getParentScene()
        L13:
            if (r5 == 0) goto L40
            androidx.lifecycle.ViewModelProvider$Factory r2 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2d
            androidx.lifecycle.ViewModelProvider r1 = new androidx.lifecycle.ViewModelProvider     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2d
            androidx.lifecycle.ViewModelStore r0 = r5.getViewModelStore()     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2d
            r1.<init>(r0, r2)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2d
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r7)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2d
            androidx.lifecycle.ViewModel r0 = r1.get(r8, r0)     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2d
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0     // Catch: com.bytedance.jedi.arch.ViewModelNotCreatedException -> L2d
            goto L3e
        L2d:
            r4 = move-exception
            java.lang.String r3 = "c.b.jed.sce.ExtensionsKt"
            java.lang.String r2 = "actualFindViewModel"
            java.lang.String r1 = "com/bytedance/jedi/arch/ViewModelNotCreatedException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.bytedance.scene.Scene r5 = r5.getParentScene()
            goto L13
        L3e:
            if (r0 != 0) goto L56
        L40:
            androidx.fragment.app.FragmentActivity r1 = com.bytedance.scene.ktx.SceneExtensionsKt.LJ(r6)
            androidx.lifecycle.ViewModelProvider$Factory r0 = com.bytedance.jedi.arch.ExtensionsKt.getAssertionFactory()
            androidx.lifecycle.ViewModelProvider r1 = androidx.lifecycle.ViewModelProviders.of(r1, r0)
            java.lang.Class r0 = kotlin.jvm.JvmClassMappingKt.getJavaClass(r7)
            androidx.lifecycle.ViewModel r0 = r1.get(r8, r0)
            com.bytedance.jedi.arch.JediViewModel r0 = (com.bytedance.jedi.arch.JediViewModel) r0
        L56:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1ATL.LIZ(com.bytedance.scene.Scene, kotlin.reflect.KClass, java.lang.String):com.bytedance.jedi.arch.JediViewModel");
    }
}
