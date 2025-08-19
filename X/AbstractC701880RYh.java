package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;

/* renamed from: X.0RYh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC701880RYh<T> implements InterfaceC545290LKa {
    public final KMutableProperty0<T> LIZ;

    public abstract Object LIZIZ(Intent intent, InfiniComposer infiniComposer);

    public AbstractC701880RYh(KMutableProperty0<T> creationProperty) {
        Intrinsics.checkNotNullParameter(creationProperty, "creationProperty");
        this.LIZ = creationProperty;
    }

    @Override // X.InterfaceC545290LKa
    public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        this.LIZ.set(LIZIZ(intent, infiniComposer));
    }
}
