package X;

import android.content.Intent;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* renamed from: X.0RaP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public abstract class AbstractC702580RaP<T> implements InterfaceC545290LKa {
    public final KFunction<Unit> LIZ;

    public abstract Object LIZIZ(Intent intent, InfiniComposer infiniComposer);

    public AbstractC702580RaP(FunctionReferenceImpl creationPropertySetter) {
        Intrinsics.checkNotNullParameter(creationPropertySetter, "creationPropertySetter");
        this.LIZ = creationPropertySetter;
    }

    @Override // X.InterfaceC545290LKa
    public final void LIZ(Intent intent, InfiniComposer infiniComposer) {
        Intrinsics.checkNotNullParameter(infiniComposer, "infiniComposer");
        ((Function1) this.LIZ).invoke(LIZIZ(intent, infiniComposer));
    }
}
