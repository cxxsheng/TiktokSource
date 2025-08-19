package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.elements.ISlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.elements.flexbox.SlcFlexElementViewManager;
import java.util.Map;

/* renamed from: X.0zLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1896740zLh<V extends View> {
    <T> void LIZ(AbstractC951020akL<T, V> abstractC951020akL, Map<String, ? extends Object> map);

    void LIZIZ(SlcFlexElementViewManager slcFlexElementViewManager, ISlcViewManager iSlcViewManager, int i, int i2, int i3, int i4);

    V createView(Context context);

    int getType();
}
