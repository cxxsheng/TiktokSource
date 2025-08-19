package X;

import android.view.View;
import com.bytedance.android.ec.yata.view.render.delegate.SliceYaTaRenderDelegate$actionHandler$1;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler;
import com.bytedance.android.ecom.arch.slice.render.SlcTemplateViewInfo;
import com.bytedance.android.ecom.arch.slice.render.SliceRender;
import java.util.Map;

/* renamed from: X.0zLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1896910zLy implements InterfaceC400850Fgu {
    public final SlcTemplateViewInfo LIZ;
    public final InterfaceC1896940zM1 LIZIZ;

    public final View LIZIZ() {
        return this.LIZ.getView();
    }

    @Override // X.InterfaceC400850Fgu
    public final Map<String, Object> getExtra() {
        return this.LIZ.getExtra();
    }

    @Override // X.InterfaceC400850Fgu
    public final void setExtra(Map<String, ? extends Object> map) {
        this.LIZ.setExtra(map);
    }

    public C1896910zLy(SlcTemplateViewInfo slcTemplateViewInfo, SliceYaTaRenderDelegate$actionHandler$1 sliceYaTaRenderDelegate$actionHandler$1) {
        this.LIZ = slcTemplateViewInfo;
        this.LIZIZ = sliceYaTaRenderDelegate$actionHandler$1;
        slcTemplateViewInfo.setActionHandler(new ISlcActionHandler() { // from class: X.0zLz
            @Override // com.bytedance.android.ecom.arch.slice.render.ISlcActionHandler
            public final void handleAction(IAction iAction, View view) {
                C1896910zLy c1896910zLy = this.a;
                InterfaceC1896940zM1 interfaceC1896940zM1 = c1896910zLy.LIZIZ;
                if (interfaceC1896940zM1 != null) {
                    interfaceC1896940zM1.LIZ(new C1896930zM0(iAction, c1896910zLy, view));
                }
            }
        });
    }

    @Override // X.InterfaceC400850Fgu
    public final void LIZ(Map<String, ? extends Object> map, String str) {
        this.LIZ.bindData(SliceRender.LIZ(map), str);
    }
}
