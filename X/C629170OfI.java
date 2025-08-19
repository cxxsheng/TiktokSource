package X;

import android.graphics.Rect;
import android.hardware.camera2.CaptureResult;

/* renamed from: X.0OfI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C629170OfI {
    public static final CaptureResult.Key<int[]> LIZ;

    static {
        new CaptureResult.Key("android.statistics.faceIds", int[].class);
        new CaptureResult.Key("android.statistics.faceLandmarks", int[].class);
        new CaptureResult.Key("android.statistics.faceRectangles", Rect[].class);
        new CaptureResult.Key("android.statistics.faceScores", byte[].class);
        LIZ = new CaptureResult.Key<>("com.mediatek.facefeature.additionalresult", int[].class);
    }
}
