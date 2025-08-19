package X;

import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.ECColorUtils;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC604880NhD extends AbstractC605140Nhd<StoreV2ProductItemVO> implements View.OnClickListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC604880NhD(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        View viewLIZ;
        String strLIZ;
        if (storeV2ProductItemVO != null) {
            View viewLIZ2 = C0NMO.LIZ(getQuery().find(R.id.g_r_res_0x7f0a32c0));
            C409540Fuv c409540Fuv = storeV2ProductItemVO.L;
            if (c409540Fuv != null && (strLIZ = c409540Fuv.LIZ()) != null) {
                if (viewLIZ2 != null) {
                    viewLIZ2.setVisibility(0);
                    ECColorUtils.INSTANCE.getClass();
                    viewLIZ2.setBackground(new ColorDrawable(ECColorUtils.LIZ(strLIZ, ViewCompat.MEASURED_STATE_MASK)));
                }
            } else if (viewLIZ2 != null) {
                ExtensionsKt.gone(viewLIZ2);
            }
            List<String> list = storeV2ProductItemVO.M;
            if (list != null && !list.isEmpty() && (viewLIZ = C0NMO.LIZ(getQuery().find(R.id.y7h))) != null) {
                GradientDrawable.Orientation orientation = GradientDrawable.Orientation.TOP_BOTTOM;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (String str : list) {
                    ECColorUtils.INSTANCE.getClass();
                    arrayList.add(Integer.valueOf(ECColorUtils.LIZ(str, 0)));
                }
                viewLIZ.setBackground(new GradientDrawable(orientation, CollectionsKt___CollectionsKt.toIntArray(arrayList)));
            }
        }
    }
}
