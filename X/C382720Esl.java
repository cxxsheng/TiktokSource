package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Esl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382720Esl {
    public final /* synthetic */ boolean LIZ;
    public final /* synthetic */ InterfaceC382750Eso<Object, Object> LIZIZ;

    public C382720Esl(InterfaceC382750Eso interfaceC382750Eso, boolean z) {
        this.LIZ = z;
        this.LIZIZ = interfaceC382750Eso;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Esq] */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0Esm] */
    public final C382770Esq LIZ(final C382760Esp config, final Function1 observer) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ.getDataTag());
            sb.append(", ");
            sb.append(config.LIZ);
            C382740Esn.LIZ(StringBuilderCache.release(sb));
        }
        final InterfaceC382750Eso<Object, Object> interfaceC382750Eso = this.LIZIZ;
        final boolean z = this.LIZ;
        final Disposable disposableLIZ = interfaceC382750Eso.LIZ(config, new Function1<Object, Unit>() { // from class: X.0Esm
            /* JADX WARN: Type inference failed for: r0v6, types: [X.0Esp, java.lang.Object] */
            @Override // kotlin.jvm.functions.Function1
            public final Unit invoke(Object obj) {
                if (z) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(interfaceC382750Eso.getDataTag());
                    sb2.append(", ");
                    sb2.append(config.LIZ);
                    sb2.append(", onChange -> ");
                    sb2.append(obj);
                    C382740Esn.LIZ(StringBuilderCache.release(sb2));
                }
                observer.invoke(obj);
                return Unit.INSTANCE;
            }
        });
        LifecycleOwner lifecycleOwner = config.LIZIZ;
        if (lifecycleOwner != null) {
            C03WC.LIZIZ(disposableLIZ, lifecycleOwner);
        }
        Intrinsics.checkNotNullParameter(disposableLIZ, "<this>");
        return new InterfaceC19305910Yc() { // from class: X.0Esq
            @Override // X.InterfaceC19305910Yc
            public final void cancel() {
                disposableLIZ.dispose();
            }
        };
    }
}
