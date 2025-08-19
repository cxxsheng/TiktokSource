package X;

import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.performance.mgr.AVPerformanceMonitor;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS522S0200000_50;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FRr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2311121FRr {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJ(CreationData creationData) {
        if (creationData == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIILLIIL("tool_advance_clip", new ALambdaS934S0100000_50(creationData, 207));
    }

    public static void LIZIZ(CreationData creationData, String str) {
        if (creationData == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIL("tool_advance_clip", str, new ALambdaS934S0100000_50(creationData, 205));
    }

    public static void LIZLLL(VideoPublishEditModel videoPublishEditModel, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (videoPublishEditModel == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIILLIIL(scene, new ALambdaS934S0100000_50(videoPublishEditModel, 206));
    }

    public static void LIZ(VideoPublishEditModel videoPublishEditModel, String scene, String str) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (videoPublishEditModel == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LJIIL(scene, str, new ALambdaS934S0100000_50(videoPublishEditModel, 204));
    }

    public static void LIZJ(String scene, VideoPublishEditModel videoPublishEditModel, Pair... extras) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extras, "extras");
        if (videoPublishEditModel == null) {
            return;
        }
        AVPerformanceMonitor aVPerformanceMonitor = AVPerformanceMonitor.a;
        AVPerformanceMonitor.LIZLLL(scene, "edit_click", new ALambdaS522S0200000_50(videoPublishEditModel, (VideoPublishEditModel) extras, (Pair<String, String>[]) 50));
        AVPerformanceMonitor.LIZJ(scene, "edit_click", new ALambdaS522S0200000_50(videoPublishEditModel, (VideoPublishEditModel) extras, (Pair<String, String>[]) 51));
    }
}
