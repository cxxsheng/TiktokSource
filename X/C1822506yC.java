package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06yC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1822506yC extends AbstractViewOnClickListenerC1825706yi {
    public final void LIZJ() {
        InterfaceC1788906sm interfaceC1788906sm;
        WeakReference<InterfaceC1788906sm> weakReferenceLIZLLL = this.a.LIZLLL();
        if (weakReferenceLIZLLL != null && (interfaceC1788906sm = weakReferenceLIZLLL.get()) != null) {
            interfaceC1788906sm.closeDialog();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1822506yC(InterfaceC1822806yF session) {
        super(session);
        Intrinsics.checkNotNullParameter(session, "session");
    }

    @Override // X.InterfaceC1824506yW
    public final View createItemView(ViewGroup parentView, float f, InterfaceC1822606yD interfaceC1822606yD) throws Throwable {
        boolean zBooleanValue;
        float fDip2Px;
        int iLJIIJ;
        Boolean bool;
        InterfaceC1824506yW<Object> customView;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (interfaceC1822606yD != null && (customView = interfaceC1822606yD.getCustomView()) != null) {
            return customView.createItemView(parentView, f, null);
        }
        Context context = parentView.getContext();
        Intrinsics.checkNotNull(context);
        boolean zIsPortrait = true;
        boolean zIsAnchor = DataCenterExtensionsKt.isAnchor(this.a.getDataCenter(), false);
        DataCenter dataCenter = this.a.getDataCenter();
        if (dataCenter != null) {
            zIsPortrait = DataCenterExtensionsKt.isPortrait(dataCenter, true);
        }
        if (C04TP.LIZ(zIsAnchor, zIsPortrait)) {
            iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(76);
        } else {
            DataCenter dataCenter2 = this.a.getDataCenter();
            if (dataCenter2 != null && (bool = (Boolean) dataCenter2.get("data_is_morepanel_average_width", (String) Boolean.FALSE)) != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            if (PadConfigUtils.LIZJ() || (FoldScreenUtils.LJ() && C917970Zt2.LIZIZ.getValue().getEnableExperience())) {
                fDip2Px = UIUtils.dip2Px(context, 369.0f);
            } else {
                if (zBooleanValue) {
                    f = 5.0f;
                }
                fDip2Px = C1621630sBy.LJJI() - UtilityKotlinExtentionsKt.LJIIJ(6);
            }
            iLJIIJ = (int) (fDip2Px / f);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4219, parentView, false);
        ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.getLayoutParams();
        layoutParams.width = iLJIIJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, layoutParams);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
