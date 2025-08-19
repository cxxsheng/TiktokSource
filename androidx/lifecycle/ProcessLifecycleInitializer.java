package androidx.lifecycle;

import X.C813710VpG;
import X.C821370W3w;
import X.InterfaceC813740VpJ;
import android.content.Context;
import androidx.lifecycle.ProcessLifecycleOwner;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class ProcessLifecycleInitializer implements InterfaceC813740VpJ<LifecycleOwner> {
    @Override // X.InterfaceC813740VpJ
    public final List<Class<? extends InterfaceC813740VpJ<?>>> dependencies() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC813740VpJ
    public final LifecycleOwner create(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C821370W3w c821370W3wLIZJ = C821370W3w.LIZJ(context);
        Intrinsics.checkNotNullExpressionValue(c821370W3wLIZJ, "getInstance(context)");
        if (((HashSet) c821370W3wLIZJ.LIZIZ).contains(ProcessLifecycleInitializer.class)) {
            C813710VpG.LIZ(context);
            ProcessLifecycleOwner.Companion companion = ProcessLifecycleOwner.Companion;
            companion.getClass();
            ProcessLifecycleOwner.newInstance.attach$lifecycle_process_release(context);
            return companion.get();
        }
        "ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml".toString();
        throw new IllegalStateException("ProcessLifecycleInitializer cannot be initialized lazily.\n               Please ensure that you have:\n               <meta-data\n                   android:name='androidx.lifecycle.ProcessLifecycleInitializer'\n                   android:value='androidx.startup' />\n               under InitializationProvider in your AndroidManifest.xml");
    }
}
