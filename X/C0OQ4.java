package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OQ4, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OQ4 {
    public final SlcTemplateViewInfo LIZ;

    public final View LIZ() {
        return this.LIZ.getView();
    }

    public C0OQ4(SlcTemplateViewInfo templateViewInfo) {
        Intrinsics.checkNotNullParameter(templateViewInfo, "templateViewInfo");
        this.LIZ = templateViewInfo;
    }
}
