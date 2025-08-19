package X;

import X.AbstractC1385160m2Z;
import X.InterfaceC1385090m2S;
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.interaction.api.mention.MentionService;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m2W, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1385130m2W<T extends AbstractC1385160m2Z<?>, K extends InterfaceC1385090m2S> implements InterfaceC1385180m2b {
    public T LIZ;
    public K LIZIZ;

    public void LIZIZ() {
    }

    @Override // X.InterfaceC1385180m2b
    public void onFailed(Exception exc) {
    }

    @Override // X.InterfaceC1385180m2b
    public void onSuccess() {
    }

    public final void LIZ(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        T t2 = this.LIZ;
        if (t2 != null && !t2.b) {
            Intrinsics.checkNotNull(t2);
            Object[] params2 = Arrays.copyOf(params, params.length);
            final C1385150m2Y c1385150m2Y = (C1385150m2Y) t2;
            Intrinsics.checkNotNullParameter(params2, "params");
            Object[] objArrCopyOf = Arrays.copyOf(params2, params2.length);
            if (objArrCopyOf != null && objArrCopyOf.length >= 2) {
                c1385150m2Y.b = true;
                final boolean zBooleanValue = ((Boolean) params2[0]).booleanValue();
                final String str = (String) params2[1];
                final List list = (List) params2[2];
                c1385150m2Y.e = zBooleanValue;
                c1385150m2Y.f = str;
                AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getSchedulerService().schedule(c1385150m2Y.a, new Callable() { // from class: X.0m2X
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        if (zBooleanValue) {
                            c1385150m2Y.b = false;
                            return MentionService.INSTANCE.LIZ(str, null);
                        }
                        return MentionService.INSTANCE.LIZ(str, list);
                    }
                }, 0);
                LIZIZ();
            }
        }
    }
}
