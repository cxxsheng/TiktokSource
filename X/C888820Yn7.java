package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.discover.lynx.delegate.BulletWrapperView;
import com.ss.android.ugc.aweme.search.dynamic.core.DynamicCardContext;
import com.ss.ugc.android.cachalot.core.renderpipeline.CachalotCard;
import com.ss.ugc.android.cachalot.core.renderpipeline.ItemEffectiveExposureListener;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yn7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888820Yn7 extends C888840Yn9 {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C888840Yn9
    public final void LJIIIIZZ(RecyclerView.ViewHolder viewHolder) {
        CachalotCard<?> cachalotCard;
        BulletWrapperView bulletWrapperView;
        ItemEffectiveExposureListener itemEffectiveExposureListener;
        InterfaceC889970Yoy interfaceC889970Yoy;
        DynamicCardContext dynamicCardContextLJIIJJI;
        Object next;
        C896500YzV c896500YzV;
        C896500YzV c896500YzV2;
        Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
        if (!C885150YhC.LIZ) {
            return;
        }
        if (viewHolder instanceof InterfaceC888830Yn8) {
            ((InterfaceC888830Yn8) viewHolder).P1();
            return;
        }
        Object obj = null;
        if ((viewHolder instanceof C896500YzV) && (c896500YzV2 = (C896500YzV) viewHolder) != null) {
            cachalotCard = c896500YzV2.b;
        } else {
            cachalotCard = null;
        }
        if ((cachalotCard instanceof InterfaceC889970Yoy) && cachalotCard != null) {
            if ((viewHolder instanceof C896500YzV) && (c896500YzV = (C896500YzV) viewHolder) != null) {
                itemEffectiveExposureListener = c896500YzV.b;
            } else {
                itemEffectiveExposureListener = null;
            }
            if (!(itemEffectiveExposureListener instanceof InterfaceC889970Yoy) || (interfaceC889970Yoy = (InterfaceC889970Yoy) itemEffectiveExposureListener) == null || (dynamicCardContextLJIIJJI = interfaceC889970Yoy.LJIIJJI()) == null) {
                return;
            }
            Iterator<T> it = dynamicCardContextLJIIJJI.f12103m.LJI().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof C889960Yox) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            if (next instanceof C889960Yox) {
                obj = next;
            }
            C889960Yox c889960Yox = (C889960Yox) obj;
            if (c889960Yox == null) {
                return;
            }
            c889960Yox.P1();
            return;
        }
        View itemView = viewHolder.itemView;
        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
        View viewLIZIZ = C0YN4.LIZIZ(itemView);
        if (!(viewLIZIZ instanceof BulletWrapperView) || (bulletWrapperView = (BulletWrapperView) viewLIZIZ) == null) {
            return;
        }
        bulletWrapperView.LIZLLL();
    }
}
