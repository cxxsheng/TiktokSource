package X;

import com.bytedance.android.anniex.scene.handler.idle.TaskType;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789480UrH<T> {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public long LJ;
    public boolean LJFF;
    public T LJI;
    public Function1<? super T, Unit> LJII;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0UrI] */
    public final C789490UrI LIZ(final TaskType taskType) {
        Intrinsics.checkNotNullParameter(taskType, "taskType");
        final String string = UUID.randomUUID().toString();
        final String str = this.LIZ;
        final String str2 = this.LIZIZ;
        final int i = this.LIZJ;
        final long j = this.LIZLLL;
        final long j2 = this.LJ;
        final boolean z = this.LJFF;
        final T t2 = this.LJI;
        return new AbstractC789500UrJ<Object>(taskType, this, string, str, str2, i, j, j2, z, t2) { // from class: X.0UrI
            public final /* synthetic */ C789480UrH<Object> j;

            @Override // X.AbstractC789500UrJ
            public final void LIZIZ(Object obj) {
                Function1<? super Object, Unit> function1 = this.j.LJII;
                if (function1 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("runner");
                    function1 = null;
                }
                function1.invoke(obj);
            }

            {
                Intrinsics.checkNotNullExpressionValue(string, "toString()");
            }
        };
    }
}
