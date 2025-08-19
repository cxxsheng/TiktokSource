package X;

import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C982180bYb {
    public String LIZ = "default";
    public String LIZIZ = "default";
    public PreloadConfig.Switch LIZJ = PreloadConfig.Switch.OFF;
    public long LIZLLL = 60000;

    public final PreloadConfig LIZ() {
        return new PreloadConfig(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL);
    }

    public final void LIZJ(PreloadConfig.Switch preloadSwitch) {
        Intrinsics.checkNotNullParameter(preloadSwitch, "preloadSwitch");
        this.LIZJ = preloadSwitch;
    }

    public final void LIZIZ(String str, String str2) {
        if (str != null) {
            this.LIZ = str;
        }
        if (str2 != null) {
            this.LIZIZ = str2;
        }
    }
}
