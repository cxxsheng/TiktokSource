package X;

import com.bytedance.locallife.cube.api.i.IPoiLynxKitDelegate;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pup, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534120pup {
    public static final void LIZ(IPoiLynxKitDelegate iPoiLynxKitDelegate, Function1<? super C2333141GEj, Unit> update) {
        Intrinsics.checkNotNullParameter(iPoiLynxKitDelegate, "<this>");
        Intrinsics.checkNotNullParameter(update, "update");
        C2333141GEj cubeTiming = iPoiLynxKitDelegate.getCubeTiming();
        if (cubeTiming != null) {
            update.invoke(cubeTiming);
        } else {
            C2333271GEw.LIZIZ("cubeTiming is null!!!!!!");
        }
    }
}
