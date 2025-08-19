package X;

import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.objectcontainer.StringName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RyQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C717470RyQ extends ViewModel {
    public final C2274301DtJ a;
    public final StackTraceElement[] b;
    public final C716760RxH c;
    public ObjectContainer d;

    public final synchronized ObjectContainer Zk1() {
        return this.d;
    }

    public final synchronized ObjectContainer Yk1() {
        ObjectContainer objectContainerLIZ;
        if (this.d == null) {
            C716760RxH c716760RxH = this.c;
            c716760RxH.LJII = this.a.LJ;
            objectContainerLIZ = c716760RxH.LIZ();
            Intrinsics.checkNotNullExpressionValue(objectContainerLIZ, "objectContainerBuilder\n …ata)\n            .build()");
            objectContainerLIZ.LIZ.LIZIZ(this.b);
            this.d = objectContainerLIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this);
            sb.append(" ObjectContainer build successfully");
            C2269431DlS.LIZ(StringBuilderCache.release(sb));
        } else {
            throw new IllegalStateException("data{} or build can only be invoked once");
        }
        return objectContainerLIZ;
    }

    public C717470RyQ(String name, ObjectContainer objectContainer, C2274301DtJ config, StackTraceElement[] stackTraceElementArr) {
        C716760RxH c716760RxH;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = stackTraceElementArr;
        if (objectContainer == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append(" data{}");
            c716760RxH = new C716760RxH(new StringName(StringBuilderCache.release(sb)), null);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(name);
            sb2.append(" data{}");
            c716760RxH = new C716760RxH(new StringName(StringBuilderCache.release(sb2)), objectContainer);
        }
        this.c = c716760RxH;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(this);
        sb3.append(" OCAdapterViewModel ");
        sb3.append(name);
        sb3.append(" data{} instance init, parentObjectContainer name ");
        sb3.append(objectContainer != null ? objectContainer.LIZ : null);
        C2269431DlS.LIZ(StringBuilderCache.release(sb3));
    }
}
