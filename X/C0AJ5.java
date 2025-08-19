package X;

import com.bytedance.android.live.base.model.FlexImageModel;
import com.bytedance.android.live.base.model.IFlexImageModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AJ5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AJ5 {
    public static final FlexImageModel LIZ(IFlexImageModel iFlexImageModel) {
        Intrinsics.checkNotNullParameter(iFlexImageModel, "<this>");
        FlexImageModel flexImageModel = new FlexImageModel();
        flexImageModel.setUrls(iFlexImageModel.getUrlList());
        flexImageModel.setUri(iFlexImageModel.getUri());
        flexImageModel.setTopBorderHeight(iFlexImageModel.getTopBorderHeight());
        return flexImageModel;
    }
}
