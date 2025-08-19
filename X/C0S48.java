package X;

import com.ss.android.ugc.aweme.memories.importpipeline.ImportProcessor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S48, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S48 {
    public static ImportProcessor LIZ(String creationId) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        ImportProcessor importProcessor = ImportProcessor.LJIJ;
        if (importProcessor == null) {
            ImportProcessor importProcessor2 = new ImportProcessor(creationId);
            ImportProcessor.LJIJ = importProcessor2;
            Intrinsics.checkNotNull(importProcessor2);
            return importProcessor2;
        }
        Intrinsics.checkNotNull(importProcessor);
        if (Intrinsics.areEqual(importProcessor.LIZ, creationId)) {
            ImportProcessor importProcessor3 = ImportProcessor.LJIJ;
            Intrinsics.checkNotNull(importProcessor3);
            return importProcessor3;
        }
        ImportProcessor importProcessor4 = ImportProcessor.LJIJ;
        Intrinsics.checkNotNull(importProcessor4);
        if (importProcessor4.LIZIZ) {
            importProcessor4.LIZ();
            importProcessor4.LIZJ = null;
            ImportProcessor.LJIJ = null;
        }
        ImportProcessor importProcessor5 = new ImportProcessor(creationId);
        ImportProcessor.LJIJ = importProcessor5;
        Intrinsics.checkNotNull(importProcessor5);
        return importProcessor5;
    }
}
