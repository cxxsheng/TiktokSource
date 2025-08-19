package X;

import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0puo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534110puo {
    public static final void LIZ(IPoiLynxKitDelegate iPoiLynxKitDelegate, Function1<? super C2333131GEi, Unit> update) {
        Intrinsics.checkNotNullParameter(iPoiLynxKitDelegate, "<this>");
        Intrinsics.checkNotNullParameter(update, "update");
        C2333131GEi cubeTiming = iPoiLynxKitDelegate.getCubeTiming();
        if (cubeTiming != null) {
            update.invoke(cubeTiming);
        } else {
            ALog.e("Cube", "cubeTiming is null!!!!!!");
        }
    }
}
