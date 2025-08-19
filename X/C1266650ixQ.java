package X;

import java.io.File;
import java.io.FilenameFilter;

/* renamed from: X.0ixQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1266650ixQ implements FilenameFilter {
    @Override // java.io.FilenameFilter
    public final boolean accept(File file, String str) {
        return str.startsWith("ai_");
    }
}
