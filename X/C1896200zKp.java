package X;

import android.content.Context;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateInfo;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.util.SlcOsUtils;
import com.bytedance.android.ecom.arch.slice.render.widget.SlcRootView;
import com.facebook.drawee.backends.pipeline.Fresco;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.0zKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896200zKp {
    public final SlcTemplateViewInfo LIZ(SlcRenderContext slcRenderContext, SlcElement slcElement, SlcTemplateInfo slcTemplateInfo) {
        Context context = slcRenderContext.getContext();
        if (!Fresco.hasBeenInitialized()) {
            Fresco.initialize(context);
        }
        boolean zLIZ = SlcOsUtils.LIZ();
        SlcTemplateContext slcTemplateContext = new SlcTemplateContext(slcRenderContext, slcTemplateInfo);
        boolean z = !zLIZ;
        slcTemplateContext.isPreloading = z;
        slcTemplateContext.inMainThread = zLIZ;
        slcTemplateContext.isCreateByPreload = z;
        SlcRootView slcRootView = new SlcRootView(slcRenderContext.getContext());
        BaseSlcViewManager<?> baseSlcViewManagerCreateByType = slcTemplateContext.createByType(slcElement.getType(), true);
        slcTemplateContext.setRoot$slice_render_release(baseSlcViewManagerCreateByType);
        slcRootView.setRootViewManager$slice_render_release(baseSlcViewManagerCreateByType);
        baseSlcViewManagerCreateByType.initView$slice_render_release(slcElement);
        slcRootView.setCreateLayoutListener$slice_render_release(slcTemplateContext._perfManager.LJ);
        slcTemplateContext.isPreloading = false;
        SlcTemplateViewInfo slcTemplateViewInfo = new SlcTemplateViewInfo(slcTemplateContext, slcRootView);
        ArrayList<InterfaceC1896370zL6> arrayList = SlcTemplateViewInfo.createListeners;
        if (arrayList != null && !arrayList.isEmpty()) {
            synchronized (this) {
                ArrayList<InterfaceC1896370zL6> arrayList2 = SlcTemplateViewInfo.createListeners;
                if (arrayList2 != null) {
                    Iterator<InterfaceC1896370zL6> it = arrayList2.iterator();
                    while (it.hasNext()) {
                        it.next().LIZ();
                    }
                }
            }
            return slcTemplateViewInfo;
        }
        return slcTemplateViewInfo;
    }
}
