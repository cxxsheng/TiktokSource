package X;

import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.shopping.mall.homepage.card.flexible.ECMallFlexibleNativeCard;
import com.bytedance.android.shopping.mall.homepage.card.flexible.model.LayoutItem;
import java.util.List;

/* renamed from: X.0N1O, reason: invalid class name */
/* loaded from: classes7.dex */
public interface C0N1O {
    boolean LIZIZ();

    View LIZJ(ViewGroup viewGroup, LayoutItem layoutItem);

    boolean LIZLLL(C590980Mzt c590980Mzt);

    void LJ();

    void LJFF();

    String LJI();

    void LJII(ECMallFlexibleNativeCard eCMallFlexibleNativeCard, List<C590980Mzt> list, List<C590990Mzu> list2);

    String getComponentName();

    View getView();

    void onComponentClick();

    void onRelease();

    void updateData(Object obj);
}
