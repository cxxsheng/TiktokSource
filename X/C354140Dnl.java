package X;

import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;

/* renamed from: X.0Dnl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C354140Dnl implements InterfaceC354440DoF {
    public final SlcRenderContext LIZ;

    public C354140Dnl(SlcRenderContext slcRenderContext) {
        this.LIZ = slcRenderContext;
    }

    @Override // X.InterfaceC354440DoF
    public View findViewBySliceKey(View view, String str) {
        SlcRenderContext slcRenderContext;
        if (view == null || str == null || (slcRenderContext = this.LIZ) == null) {
            return null;
        }
        return slcRenderContext.findViewBySliceKey(view, str);
    }
}
