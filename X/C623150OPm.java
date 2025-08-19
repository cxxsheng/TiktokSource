package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OPm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623150OPm {
    public final SlcTemplateViewInfo LIZ;
    public final SlcRenderContext LIZIZ;
    public InterfaceC1896590zLS LIZJ;

    public final View LIZ() {
        return this.LIZ.getView();
    }

    public C623150OPm(SlcRenderContext slcRenderContext, SlcTemplateViewInfo templateViewInfo) {
        Intrinsics.checkNotNullParameter(templateViewInfo, "templateViewInfo");
        this.LIZ = templateViewInfo;
        this.LIZIZ = slcRenderContext;
    }
}
