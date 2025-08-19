package X;

import android.animation.Animator;
import com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager;
import com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcHeightAnimatorHandler;
import com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcScaleAnimatorHandler;
import com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcTranslateAnimatorHandler;
import com.bytedance.android.ecom.arch.slice.render.widget.animation.SlcWidthAnimatorHandler;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0zJv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1895640zJv {
    public final int LIZ;
    public final HashMap<String, Animator> LIZIZ = new HashMap<>();
    public final BaseSlcViewManager<?> LIZJ;
    public static final C1895690zK0 LJ = new C1895690zK0();
    public static final HashMap<String, InterfaceC1895710zK2> LIZLLL = MapsKt__MapsKt.hashMapOf(TuplesKt.to("opacity", new C1895660zJx()), TuplesKt.to("translate", new SlcTranslateAnimatorHandler()), TuplesKt.to("scale", new SlcScaleAnimatorHandler()), TuplesKt.to("rotate", new C1895680zJz()), TuplesKt.to("width", new SlcWidthAnimatorHandler()), TuplesKt.to("height", new SlcHeightAnimatorHandler()));

    public C1895640zJv(BaseSlcViewManager<?> baseSlcViewManager) {
        this.LIZJ = baseSlcViewManager;
        this.LIZ = baseSlcViewManager.getView().getLayerType();
    }
}
