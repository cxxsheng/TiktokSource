package com.bytedance.als.dsl;

import X.AbstractC1386510m4k;
import X.C1984707jG;
import X.C2269431DlS;
import X.C2274301DtJ;
import X.C717470RyQ;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class AlsVMContainer extends ViewModel {
    public C2274301DtJ a = new C2274301DtJ(0);
    public volatile AbstractC1386510m4k b;
    public volatile C717470RyQ c;
    public WeakReference<FragmentActivity> d;
    public Class<? extends Scene> e;

    public AlsVMContainer() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" AlsVMContainer instance create successfully");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
    }

    public final void Yk1() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" AlsVMContainer _clear");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        this.b = null;
        this.c = null;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" AlsVMContainer onCleared");
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
    }

    public final synchronized void al1(FragmentActivity activity) {
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(activity, "activity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" AlsVMContainer resetIfNeeded ");
        sb.append(activity);
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        WeakReference<FragmentActivity> weakReference = this.d;
        if (weakReference != null) {
            fragmentActivity = weakReference.get();
        } else {
            fragmentActivity = null;
        }
        if (!Intrinsics.areEqual(fragmentActivity, activity)) {
            this.d = new WeakReference<>(activity);
            Yk1();
        }
    }

    public final synchronized void bl1(Scene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.e = scene.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" setSceneClass ");
        sb.append(scene);
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
    }

    public final synchronized void Zk1(Scene scene) {
        String name;
        Intrinsics.checkNotNullParameter(scene, "scene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(" AlsVMContainer checkSceneClass ");
        sb.append(scene);
        C2269431DlS.LIZ(StringBuilderCache.release(sb));
        Class<? extends Scene> cls = this.e;
        if (cls != null && !Intrinsics.areEqual(cls, scene.getClass())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this);
            sb2.append(" AlsVMContainer checkSceneClass mismatch: found ");
            Class<? extends Scene> cls2 = this.e;
            if (cls2 != null) {
                name = cls2.getName();
            } else {
                name = null;
            }
            sb2.append(name);
            sb2.append(" instead of ");
            sb2.append(scene.getClass().getName());
            C2269431DlS.LIZ(StringBuilderCache.release(sb2));
            C1984707jG.LIZ(new ALambdaS574S0200000_49(this, scene, 1));
        }
    }
}
