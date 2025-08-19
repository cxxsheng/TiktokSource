package X;

import android.net.Uri;
import com.bytedance.android.anniex.base.container.IContainer;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q3Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1539450q3Q extends AbstractC1535220pwb {
    @Override // X.AbstractC1535220pwb
    public final void LJIIIZ(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRelease: ");
        sb.append(schema);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1535220pwb
    public final void LIZ(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LIZ(schema, container);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachView: ");
        sb.append(schema);
        sb.append(", ");
        sb.append(container);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1535220pwb
    public final void LIZIZ(int i, String errorMessage) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onContainerError: ");
        sb.append((Object) null);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(errorMessage);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1535220pwb
    public void LJ(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJ(schema, container);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKitViewCreate: ");
        sb.append(schema);
        sb.append(", ");
        sb.append(container);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1535220pwb
    public void LJFF(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJFF(schema, container);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onKitViewDestroy: ");
        sb.append(schema);
        sb.append(", ");
        sb.append(container);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
        C1536140py5 c1536140py5 = C1536140py5.LIZ;
        Uri uriLIZJ = C1561980qdl.LIZJ(schema);
        c1536140py5.getClass();
        if (uriLIZJ != null) {
            C1536140py5.LIZIZ.remove(C1561980qdl.LIZ(uriLIZJ));
            C1536140py5.LIZ();
        }
    }

    @Override // X.AbstractC1535220pwb
    public void LJII(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJII(schema, container);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadStart: ");
        sb.append(schema);
        sb.append(", ");
        sb.append(container);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1535220pwb
    public void LJIIIIZZ(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJIIIIZZ(schema, container);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadSuccess: ");
        sb.append(schema);
        sb.append(", ");
        sb.append(container);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1535220pwb
    public void LJIIJ(String schema, IContainer container) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        super.LJIIJ(schema, container);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRuntimeReady: ");
        sb.append(schema);
        sb.append(", ");
        sb.append(container);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }

    @Override // X.AbstractC1535220pwb
    public void LJI(String schema, IContainer container, Throwable throwable) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        super.LJI(schema, container, throwable);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFail: ");
        sb.append(schema);
        sb.append(", ");
        sb.append(container);
        sb.append(", ");
        sb.append(throwable);
        C1536150py6.LIZ(StringBuilderCache.release(sb));
    }
}
