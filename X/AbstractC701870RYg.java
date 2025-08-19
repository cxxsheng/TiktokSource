package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KMutableProperty0;

/* renamed from: X.0RYg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC701870RYg<T> implements InterfaceC418260GLl {
    public final KMutableProperty0<T> LIZ;

    public abstract Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext);

    public AbstractC701870RYg(KMutableProperty0<T> creationProperty) {
        Intrinsics.checkNotNullParameter(creationProperty, "creationProperty");
        this.LIZ = creationProperty;
    }

    @Override // X.InterfaceC418260GLl
    public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        this.LIZ.set(LIZIZ(intent, infiniComposer, shortVideoContext));
    }
}
