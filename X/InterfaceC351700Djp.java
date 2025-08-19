package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.async.IDisposableScope;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.sku.common.controller.SkuHandleEventOpportunity;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0Djp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC351700Djp {
    C358760DvD LIZ(C0E68 c0e68);

    C353200DmF LIZIZ(C356890DsC c356890DsC);

    void LIZLLL();

    long LJ();

    void LJFF(C0E62 c0e62, Function1<? super C350250DhU, Unit> function1);

    void LJI(C0E62 c0e62, Function1<? super String, Unit> function1);

    void LJII(FragmentActivity fragmentActivity, PageFinder pageFinder, C0E62 c0e62);

    void LJIIIIZZ();

    void LJIIIZ(SlcRenderContext slcRenderContext, Window window, RecyclerView recyclerView, ViewGroup viewGroup);

    void LJIIJ(C0E62 c0e62, RecyclerView recyclerView, SlcRenderContext slcRenderContext);

    void LJIIJJI(Context context, C0E62 c0e62);

    void LJIIL(Context context, SkuPageState skuPageState);

    void LJIILIIL(C0E62 c0e62);

    void LJIILJJIL(IDisposableScope iDisposableScope, InterfaceC350000Dh5 interfaceC350000Dh5);

    void LJIILL(Function0<YaTaInstance> function0, Function0<? extends InterfaceC351540DjZ> function02);

    void LJIILLIIL(C0E62 c0e62, Function1<? super C350250DhU, Unit> function1);

    boolean LJIIZILJ(C358600Dux c358600Dux);

    void LJIJ(FragmentActivity fragmentActivity, PageFinder pageFinder, C0E62 c0e62, Map map);

    void LJIJI(FragmentActivity fragmentActivity, C0E62 c0e62, PageFinder pageFinder, int i);

    void LJIJJ(C351390DjK c351390DjK);

    void LJIJJLI(C0E62 c0e62);

    void LJIL(C0E62 c0e62);

    void LJJ(SkuHandleEventOpportunity skuHandleEventOpportunity, Object obj);

    void LJJI(FragmentActivity fragmentActivity, InterfaceC291580BOf interfaceC291580BOf, IDisposableScope iDisposableScope, C0E62 c0e62, View view, Function1 function1);

    void LJJIFFI();

    void onResume();

    void onStart();

    void onStop();
}
