package X;

import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.model.sku.SkuPageState;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.shopping.sku.common.ability.SkuAbilityType;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import java.util.Map;

/* renamed from: X.0DjZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public interface InterfaceC351540DjZ {
    SkuParams LIZ();

    void LIZIZ(FragmentActivity fragmentActivity, PageFinder pageFinder, Map map);

    void LIZJ(Context context, SkuPageState skuPageState);

    void LIZLLL(Context context, PageFinder pageFinder, Map<String, ? extends Object> map);

    void LJ(Context context, PageFinder pageFinder, Map<String, ? extends Object> map, String str);

    void LJFF(Context context, Map<String, ? extends Object> map);

    void LJI(SkuParams skuParams);

    void LJII(FragmentActivity fragmentActivity, PageFinder pageFinder, String str, String str2, Map map);

    void LJIIIIZZ(Context context, Map<String, ? extends Object> map, SkuPageState skuPageState, SkuAbilityType skuAbilityType);

    void LJIIIZ(Context context, View view, PageFinder pageFinder, SkuYataFragment skuYataFragment, Map map, C351310DjC c351310DjC);
}
