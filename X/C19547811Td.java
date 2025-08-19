package X;

import android.os.Build;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Td, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19547811Td {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;

    public C19547811Td() {
        String romName = RomUtils.getName();
        String romVersion = RomUtils.getVersion();
        int i = Build.VERSION.SDK_INT;
        String hmVersion = C11U7.LIZIZ();
        Intrinsics.checkNotNullParameter(romName, "romName");
        Intrinsics.checkNotNullParameter(romVersion, "romVersion");
        Intrinsics.checkNotNullParameter(hmVersion, "hmVersion");
        this.LIZ = romName;
        this.LIZIZ = romVersion;
        this.LIZJ = i;
        this.LIZLLL = hmVersion;
    }
}
