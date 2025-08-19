package X;

import android.graphics.Bitmap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19XI, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19XI {
    public final String LIZ;
    public final Bitmap LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final C19XM LJ;
    public final C1727150uwA LJFF;
    public final C19XN LJI;

    public C19XI(Bitmap imageBitmap, String effectID, C19XM videoConfig, C1727150uwA monitorParams, C0LLJ callback) {
        Intrinsics.checkNotNullParameter(imageBitmap, "imageBitmap");
        Intrinsics.checkNotNullParameter(effectID, "effectID");
        Intrinsics.checkNotNullParameter(videoConfig, "videoConfig");
        Intrinsics.checkNotNullParameter(monitorParams, "monitorParams");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = "IMMessage";
        this.LIZIZ = imageBitmap;
        this.LIZJ = effectID;
        this.LIZLLL = false;
        this.LJ = videoConfig;
        this.LJFF = monitorParams;
        this.LJI = callback;
    }
}
