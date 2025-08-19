package X;

import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* renamed from: X.0EcN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C372560EcN {
    public static CoroutineScope LIZ(LifecycleOwner lifecycleOwner, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CoroutineScope CoroutineScope = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain()).plus(new C372550EcM(CoroutineExceptionHandler.Key, scene)));
        if (lifecycleOwner != null) {
            C375130EgW.LIZ(CoroutineScope, lifecycleOwner);
        }
        return CoroutineScope;
    }
}
