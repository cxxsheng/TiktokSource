package X;

import android.view.View;
import com.bytedance.android.blender.base.core.render.BlenderBlockType;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O6c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public abstract class AbstractC618110O6c<T extends View> extends BaseSlcContentViewManager<T> {
    public final SlcTemplateContext H4;

    public abstract void LJIILLIIL(Map<String, ? extends Object> map);

    public void LJIJ() {
    }

    public void LJIJI() {
    }

    public void LJIJJ() {
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public void onUpdateProp(Map<String, ? extends Object> props) {
        Intrinsics.checkNotNullParameter(props, "props");
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onUpdateStyle(Map<String, ? extends Object> styles) {
        Intrinsics.checkNotNullParameter(styles, "styles");
    }

    public final C1EGP LJIIZILJ() {
        Object service = this.H4.getRenderContext().getService("blenderContext");
        Intrinsics.checkNotNull(service, "null cannot be cast to non-null type com.bytedance.android.blender.base.core.context.IECBlenderContext");
        return (C1EGP) service;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC618110O6c(SlcTemplateContext slcContext, BlenderBlockType viewType) {
        super(slcContext);
        Intrinsics.checkNotNullParameter(slcContext, "slcContext");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.H4 = slcContext;
    }
}
