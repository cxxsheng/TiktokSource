package com.bytedance.alligator.tools.now.camera.shoot.filter;

import X.C1773540w8z;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.services.camera.IMomentFilterController;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public /* synthetic */ class NowCameraFilterComponent$attach$1$1 extends FunctionReferenceImpl implements Function3<C1773540w8z, C1773540w8z, Float, Unit> {
    public NowCameraFilterComponent$attach$1$1(Object obj) {
        super(3, obj, NowCameraFilterComponent.class, "setLeftRightFiler", "setLeftRightFiler(Lcom/ss/android/ugc/aweme/closefriends/runtime/widget/FilterItemModel;Lcom/ss/android/ugc/aweme/closefriends/runtime/widget/FilterItemModel;F)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C1773540w8z c1773540w8z, C1773540w8z c1773540w8z2, Float f) {
        invoke(c1773540w8z, c1773540w8z2, f.floatValue());
        return Unit.INSTANCE;
    }

    public final void invoke(C1773540w8z p0, C1773540w8z p1, float f) {
        FilterBean filterBean;
        IMomentFilterController iMomentFilterControllerLIZIZ;
        IMomentFilterController iMomentFilterControllerLIZIZ2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        NowCameraFilterComponent nowCameraFilterComponent = (NowCameraFilterComponent) this.receiver;
        nowCameraFilterComponent.getClass();
        FilterBean filterBean2 = p0.LIZ;
        FilterBean filterBean3 = p1.LIZ;
        if (filterBean2 != null) {
            if (filterBean3 != null) {
                IMomentFilterController iMomentFilterControllerLIZIZ3 = nowCameraFilterComponent.LIZIZ();
                if (iMomentFilterControllerLIZIZ3 != null) {
                    iMomentFilterControllerLIZIZ3.setLeftRightFilters(filterBean2, 1.0f, filterBean3, 1.0f, f);
                    return;
                }
                return;
            }
            FilterBean filterBean4 = nowCameraFilterComponent.k;
            if (filterBean4 == null || (iMomentFilterControllerLIZIZ2 = nowCameraFilterComponent.LIZIZ()) == null) {
                return;
            }
            iMomentFilterControllerLIZIZ2.setLeftRightFilters(filterBean2, 1.0f, filterBean4, 0.0f, f);
            return;
        }
        if (filterBean3 == null || (filterBean = nowCameraFilterComponent.k) == null || (iMomentFilterControllerLIZIZ = nowCameraFilterComponent.LIZIZ()) == null) {
            return;
        }
        iMomentFilterControllerLIZIZ.setLeftRightFilters(filterBean, 0.0f, filterBean3, 1.0f, f);
    }
}
