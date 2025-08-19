package X;

import com.ss.android.ugc.aweme.im.security.detectors.skyeye.model.SkyEyeContentConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15KM, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15KM {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final String LIZLLL;
    public final SkyEyeContentConfig LJ;

    public C15KM(String scene, String toastCode, long j, String extra, SkyEyeContentConfig config) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(toastCode, "toastCode");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = scene;
        this.LIZIZ = toastCode;
        this.LIZJ = j;
        this.LIZLLL = extra;
        this.LJ = config;
    }
}
