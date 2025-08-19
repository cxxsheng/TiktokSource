package X;

import java.io.File;
import java.io.FileFilter;

/* renamed from: X.0HIl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C442960HIl implements FileFilter {
    @Override // java.io.FileFilter
    public final boolean accept(File file) {
        String name = file.getName();
        if (!name.startsWith("cpu")) {
            return false;
        }
        for (int i = 3; i < name.length(); i++) {
            if (!Character.isDigit(name.charAt(i))) {
                return false;
            }
        }
        return true;
    }
}
