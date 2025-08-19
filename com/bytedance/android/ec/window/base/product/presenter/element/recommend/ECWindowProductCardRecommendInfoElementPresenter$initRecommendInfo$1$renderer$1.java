package com.bytedance.android.ec.window.base.product.presenter.element.recommend;

import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final /* synthetic */ class ECWindowProductCardRecommendInfoElementPresenter$initRecommendInfo$1$renderer$1 extends FunctionReferenceImpl implements Function2<WindowV2ProductItemVO, ECRitTag, Unit> {
    public ECWindowProductCardRecommendInfoElementPresenter$initRecommendInfo$1$renderer$1(Object obj) {
        super(2, obj, ECWindowProductCardRecommendInfoElementPresenter.class, "initCommonRecommendInfo", "initCommonRecommendInfo(Lcom/bytedance/android/ec/window/base/repository/vo/WindowV2ProductItemVO;Lcom/bytedance/android/ec/model/response/ECRitTag;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(WindowV2ProductItemVO windowV2ProductItemVO, ECRitTag eCRitTag) {
        invoke2(windowV2ProductItemVO, eCRitTag);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(WindowV2ProductItemVO p0, ECRitTag p1) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p1, "p1");
        ((ECWindowProductCardRecommendInfoElementPresenter) this.receiver).LLJLIL(p0);
    }
}
