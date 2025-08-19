package X;

import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408140Fsf {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C405550FoU.LJ("launch_world", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_state", new C405570FoW(type))));
        C405550FoU.LJ("launch_world_first_frame", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("scene_state", new C405570FoW(type))));
    }
}
