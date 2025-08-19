package X;

import android.os.Handler;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mix.api.CompilationFlow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uDp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1699660uDp extends C1699720uDv {
    public final C1699670uDq LIZ;

    public final CompilationFlow LIZ() {
        CompilationFlow value = getValue();
        Intrinsics.checkNotNull(value);
        return value;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0uDq] */
    public C1699660uDp(final C1699650uDo c1699650uDo, final CompilationFlow f) {
        Intrinsics.checkNotNullParameter(f, "f");
        this.LIZ = new MutableLiveData<CompilationFlow>(f) { // from class: X.0uDq
            @Override // androidx.lifecycle.MutableLiveData, androidx.lifecycle.LiveData
            public final void setValue(Object obj) {
                final CompilationFlow compilationFlow = (CompilationFlow) obj;
                final CompilationFlow value = getValue();
                Handler handler = (Handler) c1699650uDo.LIZLLL.getValue();
                final C1699650uDo c1699650uDo2 = c1699650uDo;
                final C1699660uDp c1699660uDp = this;
                handler.post(new Runnable() { // from class: X.0uDs
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        List<C1699660uDp> list;
                        CompilationFlow compilationFlow2 = value;
                        if (compilationFlow2 != null && !Intrinsics.areEqual(compilationFlow2, compilationFlow) && (list = c1699650uDo2.LJFF.get(value)) != null) {
                            list.remove(c1699660uDp);
                        }
                    }
                });
                super.setValue(compilationFlow);
                Handler handler2 = (Handler) c1699650uDo.LIZLLL.getValue();
                final C1699650uDo c1699650uDo3 = c1699650uDo;
                final C1699660uDp c1699660uDp2 = this;
                handler2.post(new Runnable() { // from class: X.0uDr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        CompilationFlow compilationFlow2 = compilationFlow;
                        if (compilationFlow2 != null) {
                            if (!c1699650uDo3.LJFF.containsKey(compilationFlow2)) {
                                c1699650uDo3.LJFF.put(c1699660uDp2.LIZ(), CollectionsKt__CollectionsKt.mutableListOf(c1699660uDp2));
                                return;
                            }
                            List<C1699660uDp> list = c1699650uDo3.LJFF.get(c1699660uDp2.LIZ());
                            if (list == null) {
                                return;
                            }
                            list.add(c1699660uDp2);
                        }
                    }
                });
            }
        };
        if (!c1699650uDo.LJFF.containsKey(LIZ())) {
            c1699650uDo.LJFF.put(LIZ(), CollectionsKt__CollectionsKt.mutableListOf(this));
            return;
        }
        List<C1699660uDp> list = c1699650uDo.LJFF.get(LIZ());
        if (list == null) {
            return;
        }
        list.add(this);
    }
}
