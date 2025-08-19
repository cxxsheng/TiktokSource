package X;

import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FpL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406080FpL {
    public static final EffectCategoryModel LIZ(Function1<? super EffectCategoryModel, Unit> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        EffectCategoryModel effectCategoryModel = new EffectCategoryModel("", "", "", null, null, new ArrayList(), new ArrayList(), null, false, null, 0, new ArrayList());
        init.invoke(effectCategoryModel);
        return effectCategoryModel;
    }

    public static final void LIZIZ(EffectCategoryModel effectCategoryModel, Function1 init) {
        Intrinsics.checkNotNullParameter(effectCategoryModel, "<this>");
        Intrinsics.checkNotNullParameter(init, "init");
        UrlModel urlModel = new UrlModel(new ArrayList(), null, null, null);
        init.invoke(urlModel);
        effectCategoryModel.setIcon(urlModel);
    }
}
