package X;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C752950TYs {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String concatAudioPath) {
        String name;
        Intrinsics.checkNotNullParameter(concatAudioPath, "concatAudioPath");
        File file = new File(concatAudioPath);
        if (Intrinsics.areEqual("1_frag_a", file.getName())) {
            name = new File(C1FEY.LIZJ("-concat-a")).getName();
        } else {
            name = file.getName();
        }
        String path = new File(C1FEY.LJIIJ, name).getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return path;
    }
}
