package X;

import android.graphics.RectF;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniNativeTextData;
import com.ss.android.ugc.aweme.text.NativeTextTemplateModel;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ss1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738980Ss1 {
    public static final RectF LIZ(InterfaceC741680SwN pack, int i, int i2) {
        NativeTextTemplateModel templateItem;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniNativeTextData nativeTextData = pack.getData().getNativeTextData();
        if (nativeTextData != null && (templateItem = nativeTextData.getTemplateItem()) != null) {
            PreviewRenderInfo previewInfo = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo();
            int originWidthOnSurface = previewInfo.getOriginWidthOnSurface();
            float f = originWidthOnSurface;
            float f2 = (i - originWidthOnSurface) / 2.0f;
            float originalHeightOnSurface = previewInfo.getOriginalHeightOnSurface();
            float f3 = (i2 - r0) / 2.0f;
            return new RectF((templateItem.getPaddingLeft() * f) + f2, (templateItem.getPaddingTop() * originalHeightOnSurface) + f3, (templateItem.getPaddingRight() * f) + f2, (templateItem.getPaddingBottom() * originalHeightOnSurface) + f3);
        }
        return new RectF(0.0f, 0.0f, 0.0f, 0.0f);
    }
}
