package X;

import android.view.Window;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.store.core.StructType;
import com.bytedance.android.ec.yata.view.render.delegate.YataSliceRenderInfo;
import com.bytedance.android.ec.yata.view.render.screenmanager.ViewManagerDispatcher;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.event.PopPopupEventSubscribe;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.event.PushPopupEventSubscribe;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.0E6e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C363330E6e {
    public final YaTaInstance LIZ;
    public RecyclerView LIZIZ;
    public Window LIZJ;

    public final YaTaInstance LIZ() {
        InterfaceC363500E6v interfaceC363500E6v = this.LIZ.LJII;
        if (interfaceC363500E6v != null) {
            interfaceC363500E6v.LJIILJJIL(this.LIZJ, this.LIZIZ);
        }
        return this.LIZ;
    }

    public final void LJI(FrameLayout frameLayout) {
        YaTaInstance yaTaInstance = this.LIZ;
        yaTaInstance.getClass();
        yaTaInstance.LJIJJ = new PopupScreenManager(yaTaInstance, yaTaInstance.LJJIIJZLJL(), new C0E7K(frameLayout), yaTaInstance.LJIJJLI);
        ViewManagerDispatcher viewManagerDispatcherLJJIIZ = yaTaInstance.LJJIIZ();
        PopupScreenManager popupScreenManager = yaTaInstance.LJIJJ;
        if (popupScreenManager == null) {
            Intrinsics.throwNpe();
        }
        viewManagerDispatcherLJJIIZ.LIZ = popupScreenManager;
        yaTaInstance.LJJ("pushPopup", new PushPopupEventSubscribe(yaTaInstance));
        yaTaInstance.LJJ("popPopup", new PopPopupEventSubscribe(yaTaInstance));
        this.LIZ.LJIJJLI.LIZJ = frameLayout;
    }

    public static void LIZJ(C363330E6e c363330E6e, LinearLayout linearLayout) {
        c363330E6e.LJ("footer", linearLayout, new C1829800xbj("footer"), new C1830000xc3(0));
    }

    public static void LIZLLL(C363330E6e c363330E6e, LinearLayout linearLayout) {
        c363330E6e.LJ("header", linearLayout, new C1829800xbj("header"), new C1830000xc3(0));
    }

    public static void LIZIZ(C363330E6e c363330E6e, RecyclerView recyclerView) {
        C1830000xc3 c1830000xc3 = new C1830000xc3(0);
        c363330E6e.LIZ.LJJIIZ().LIZIZ.LIZ().LIZ(StructType.MAIN, "body", recyclerView, new C1829840xbn(), c1830000xc3);
        Lazy lazy = c363330E6e.LIZ.LJIJJLI.LIZ;
        KProperty[] kPropertyArr = C363360E6h.LJ;
        ((Map) lazy.getValue()).put("body", recyclerView);
        c363330E6e.LIZIZ = recyclerView;
    }

    public final void LJ(String str, LinearLayout linearLayout, AbstractC1829870xbq abstractC1829870xbq, C1830000xc3 c1830000xc3) {
        this.LIZ.LJJIIZ().LIZIZ.LIZ().LIZ(StructType.MAIN, str, linearLayout, abstractC1829870xbq, c1830000xc3);
        Lazy lazy = this.LIZ.LJIJJLI.LIZIZ;
        KProperty[] kPropertyArr = C363360E6h.LJ;
        ((Map) lazy.getValue()).put(str, linearLayout);
    }

    public C363330E6e(String str, AbstractC352270Dkk abstractC352270Dkk, YataSliceRenderInfo yataSliceRenderInfo, C363220E5t c363220E5t, Function1<? super C363700E7p, Unit> function1) {
        C363220E5t c363220E5t2 = c363220E5t;
        C363700E7p c363700E7p = new C363700E7p();
        function1.invoke(c363700E7p);
        c363220E5t2 = c363220E5t2 == null ? new C363220E5t(false, 3) : c363220E5t2;
        YaTaInstance yaTaInstance = new YaTaInstance(str, c363700E7p, c363220E5t2, yataSliceRenderInfo, abstractC352270Dkk);
        this.LIZ = yaTaInstance;
        c363220E5t2.LIZ = yaTaInstance;
    }
}
