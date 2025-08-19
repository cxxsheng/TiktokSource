package X;

import com.bytedance.android.live.room.incentiveinfo.model.CarouselType;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rlO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1605150rlO {
    @JvmStatic
    public static C1605120rlL LIZ(C1605160rlP dataInfo) {
        Intrinsics.checkNotNullParameter(dataInfo, "dataInfo");
        return new C1605120rlL(CarouselType.ADD, dataInfo);
    }

    @JvmStatic
    public static C1605120rlL LIZIZ(C1605160rlP dataInfo) {
        Intrinsics.checkNotNullParameter(dataInfo, "dataInfo");
        return new C1605120rlL(CarouselType.REMOVE, dataInfo);
    }

    @JvmStatic
    public static C1605120rlL LIZJ(C1605160rlP dataInfo) {
        Intrinsics.checkNotNullParameter(dataInfo, "dataInfo");
        return new C1605120rlL(CarouselType.UPDATE, dataInfo);
    }
}
