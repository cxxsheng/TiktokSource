package X;

import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.store.repository.vo.StoreV2ProductItemVO;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NhH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class ViewOnClickListenerC604920NhH extends AbstractC605140Nhd<StoreV2ProductItemVO> implements View.OnClickListener {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC604920NhH(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.AbstractC605140Nhd
    public final void LLJL(StoreV2ProductItemVO storeV2ProductItemVO) {
        Integer numLIZJ;
        if (storeV2ProductItemVO != null) {
            View view = getQuery().find(R.id.y7i).view();
            C604960NhL c604960NhL = storeV2ProductItemVO.f5328t;
            if (c604960NhL != null && (((numLIZJ = c604960NhL.LIZJ()) == null || numLIZJ.intValue() != 0) && C337620D5h.LIZJ(c604960NhL.LIZIZ()) && 1 != 0)) {
                view.setVisibility(0);
                getQuery().find(R.id.y72).view().setVisibility(8);
                AbstractC605140Nhd.LLJJL(this, (GenericDraweeView) getQuery().find(R.id.y7k).view(), c604960NhL.LIZ());
                if (c604960NhL.LIZLLL()) {
                    C363000E4x.LJ(getQuery().find(R.id.y7j).view(), PluginResourcesKt.pluginContext(getQContext().context(), true).getDrawable(R.drawable.__res_0x7f085aab));
                }
                ((TextView) getQuery().find(R.id.y7l).view()).setText(c604960NhL.LIZIZ());
                return;
            }
            view.setVisibility(8);
        }
    }
}
