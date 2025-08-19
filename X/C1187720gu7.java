package X;

import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.model.commodity.select.RenderItem;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gu7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1187720gu7 extends AbstractC1186690gsS {
    public static final /* synthetic */ int h = 0;
    public InterfaceC1188390gvC f;
    public int g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1187720gu7(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // X.AbstractViewOnClickListenerC1187620gtx
    public final void LJIJI(FilterViewModel viewModel, RenderItem renderItem) {
        InterfaceC1188390gvC interfaceC1188390gvC;
        AbstractViewOnClickListenerC1187620gtx abstractViewOnClickListenerC1187620gtxLIZ;
        List<RenderItem> childrenComponent;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(renderItem, "renderItem");
        super.LJIJI(viewModel, renderItem);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.jqf);
        if (viewGroup == null) {
            return;
        }
        Integer uiMode = renderItem.getUiMode();
        List<RenderItem> childrenComponent2 = renderItem.getChildrenComponent();
        if (childrenComponent2 != null) {
            int i = 0;
            int i2 = 0;
            for (Object obj : childrenComponent2) {
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                RenderItem renderItem2 = (RenderItem) obj;
                String componentId = renderItem2.getComponentId();
                if (componentId != null && (interfaceC1188390gvC = this.f) != null && (abstractViewOnClickListenerC1187620gtxLIZ = interfaceC1188390gvC.LIZ(viewGroup, componentId)) != null) {
                    abstractViewOnClickListenerC1187620gtxLIZ.LJIILJJIL(i2);
                    View view = abstractViewOnClickListenerC1187620gtxLIZ.a;
                    viewGroup.addView(view);
                    i2++;
                    Float width = renderItem2.getWidth();
                    Float height = renderItem2.getHeight();
                    if (view.getLayoutParams() != null) {
                        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                        if (layoutParams != null) {
                            if (width != null) {
                                layoutParams.width = (int) C901003Xh.LIZ(width.floatValue());
                            }
                            if (height != null) {
                                layoutParams.height = (int) C901003Xh.LIZ(height.floatValue());
                            }
                        } else {
                            layoutParams = null;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                    }
                    if (i >= 0 && ((childrenComponent = renderItem.getChildrenComponent()) == null || i != childrenComponent.size())) {
                        C1214150hak.LJII(view, (int) C938603ev.LIZ(this.g));
                    }
                    renderItem2.setUiMode(uiMode);
                    abstractViewOnClickListenerC1187620gtxLIZ.LJIJI(viewModel, renderItem2);
                }
                i = i3;
            }
        }
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0guP
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int width2;
                int width3;
                View view2 = this.a.a;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.l_0_res_0x7f0a52a2);
                boolean z = false;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    width2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
                } else {
                    width2 = 0;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.jqf);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                    width3 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getWidth();
                } else {
                    width3 = 0;
                }
                if (width2 < width3) {
                    z = true;
                }
                if (z) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yjx);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                        ViewExtensionsKt.LJIIIIZZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                        return;
                    }
                    return;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.yjx);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 == null) {
                    return;
                }
                ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
            }
        });
    }
}
