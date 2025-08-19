package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C534730KrM implements InterfaceC534870Kra {
    public static final C534730KrM LIZ = new C534730KrM();

    @Override // X.InterfaceC534870Kra
    public final List<String> LIZ(String outPath) {
        Intrinsics.checkNotNullParameter(outPath, "outPath");
        return CollectionsKt__CollectionsJVMKt.listOf(outPath);
    }

    @Override // X.InterfaceC534870Kra
    public final String LIZIZ(String inputImage) {
        Intrinsics.checkNotNullParameter(inputImage, "inputImage");
        File fileLIZ = C1898770zOy.LIZ(inputImage, false);
        String nameWithoutExtension = FilesKt__UtilsKt.getNameWithoutExtension(fileLIZ);
        String parent = fileLIZ.getParent();
        if (parent == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(inputImage);
            sb.append(".live.jpg");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(parent);
        sb2.append(File.separator);
        sb2.append(nameWithoutExtension);
        sb2.append("_live.jpg");
        return StringBuilderCache.release(sb2);
    }
}
