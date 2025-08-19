package com.bytedance.android.ec.window.base.product.presenter.element.title;

import android.widget.TextView;
import com.bytedance.android.ec.core.utils.SpanUtil;
import com.bytedance.android.ec.model.response.ECRitTag;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public /* synthetic */ class ECWindowProductCardTitleElementDefaultPresenter$imageBinder$1 extends FunctionReferenceImpl implements Function6<String, Map<String, ? extends List<? extends ECRitTag>>, String, Float, Float, TextView, Disposable> {
    public ECWindowProductCardTitleElementDefaultPresenter$imageBinder$1(Object obj) {
        super(6, obj, SpanUtil.class, "buildPicturesTextSpanNewPartialCached", "buildPicturesTextSpanNewPartialCached(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;FFLandroid/widget/TextView;)Lio/reactivex/disposables/Disposable;", 0);
    }

    public final Disposable invoke(String p0, Map<String, ? extends List<ECRitTag>> map, String str, float f, float f2, TextView p5) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p5, "p5");
        return ((SpanUtil) this.receiver).buildPicturesTextSpanNewPartialCached(p0, map, str, f, f2, p5);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Disposable invoke(String str, Map<String, ? extends List<? extends ECRitTag>> map, String str2, Float f, Float f2, TextView textView) {
        return invoke(str, (Map<String, ? extends List<ECRitTag>>) map, str2, f.floatValue(), f2.floatValue(), textView);
    }
}
