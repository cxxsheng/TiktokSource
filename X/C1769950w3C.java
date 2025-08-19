package X;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.tools.CukaieManifest;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0w3C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1769950w3C {
    @JvmStatic
    public static final void LIZ(String scene, List fetchFrameTimeList) {
        Intrinsics.checkNotNullParameter(fetchFrameTimeList, "fetchFrameTimeList");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ArrayList arrayList = (ArrayList) fetchFrameTimeList;
        if (arrayList.isEmpty()) {
            return;
        }
        InterfaceC1377350lpy interfaceC1377350lpyLJI = CukaieManifest.LJI();
        C942780aX3 c942780aX3 = new C942780aX3();
        c942780aX3.LIZIZ(CollectionsKt___CollectionsKt.sumOfLong(arrayList), "duration");
        c942780aX3.LIZ(arrayList.size(), "count");
        c942780aX3.LJ(Scene.SCENE_SERVICE, scene, InterfaceC940690aTg.LIZ);
        interfaceC1377350lpyLJI.onEvent("tool_performance_fetch_frames", c942780aX3.LIZ);
    }
}
