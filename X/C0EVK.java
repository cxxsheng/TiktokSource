package X;

import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.expressions.operations.composition.OpShapeContext;
import io.github.alexzhirkevich.compottie.internal.layers.ShapeLayer;
import io.github.alexzhirkevich.compottie.internal.shapes.GroupShape;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EVK, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0EVK extends OpShapeContext {
    public final C0EWV LIZ;
    public final C0EWV LIZIZ;

    public C0EVK(C0EWV layerOrGroup, C0EWV name) {
        Intrinsics.checkNotNullParameter(layerOrGroup, "layerOrGroup");
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = layerOrGroup;
        this.LIZIZ = name;
    }

    @Override // X.C0EWV
    public final Object LIZ(C0ET8 property, C0EX9 context, C0EV2 state) {
        Object obj;
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(state, "state");
        Object objLIZ = this.LIZ.LIZ(property, context, state);
        String string = this.LIZIZ.LIZ(property, context, state).toString();
        if (objLIZ instanceof ShapeLayer) {
            obj = ((Map) ((ShapeLayer) objLIZ).LJJIJLIJ.getValue()).get(string);
        } else if (objLIZ instanceof GroupShape) {
            obj = ((Map) ((GroupShape) objLIZ).LJFF.getValue()).get(string);
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Can't get '");
            sb.append(string);
            sb.append("' content of ");
            sb.append(objLIZ);
            String strRelease = StringBuilderCache.release(sb);
            strRelease.toString();
            throw new IllegalStateException(strRelease);
        }
        if (obj != null) {
            return obj;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Content '");
        sb2.append(string);
        sb2.append("' wasn't found");
        String strRelease2 = StringBuilderCache.release(sb2);
        strRelease2.toString();
        throw new IllegalStateException(strRelease2);
    }
}
