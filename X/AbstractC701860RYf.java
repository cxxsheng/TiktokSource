package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* renamed from: X.0RYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC701860RYf<T> implements InterfaceC418260GLl {
    public final KFunction<Unit> LIZ;

    public abstract Object LIZIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext);

    public AbstractC701860RYf(FunctionReferenceImpl creationPropertySetter) {
        Intrinsics.checkNotNullParameter(creationPropertySetter, "creationPropertySetter");
        this.LIZ = creationPropertySetter;
    }

    @Override // X.InterfaceC418260GLl
    public final void LIZ(Intent intent, InfiniComposer infiniComposer, ShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        ((Function1) this.LIZ).invoke(LIZIZ(intent, infiniComposer, shortVideoContext));
    }
}
