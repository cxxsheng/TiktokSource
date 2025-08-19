package X;

import io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ETO, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0ETO {
    public final List<TrimPathShape> LIZ;

    public C0ETO(List<TrimPathShape> contents) {
        Intrinsics.checkNotNullParameter(contents, "contents");
        this.LIZ = contents;
    }

    public final void LIZ(C0F8Q path, C0EV2 state) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(state, "state");
        List<TrimPathShape> list = this.LIZ;
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            TrimPathShape trimPath = list.get(size);
            Intrinsics.checkNotNullParameter(trimPath, "trimPath");
            trimPath.getClass();
            if (!((Boolean) C370240EWt.LIZ(null, state, Boolean.valueOf(trimPath.LIZJ))).booleanValue()) {
                C0ETQ.LIZIZ(path, C0EU7.LJI(trimPath.LIZLLL, state), C0EU7.LJI(trimPath.LJ, state), trimPath.LJFF.LIZIZ(state).floatValue() / 360.0f);
            }
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }
}
