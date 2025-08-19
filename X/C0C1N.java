package X;

import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0C1N, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0C1N extends AbstractC311080C1f {
    public final View a;
    public final FrameLayout b;
    public HybridCard c;

    @Override // X.AbstractC311080C1f
    public final void h2(final C0C1L panelItem) {
        Intrinsics.checkNotNullParameter(panelItem, "panelItem");
        TimonTransmit.android_view_View_post(this.a, new Runnable() { // from class: X.0C1O
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final C0C1N c0c1n = this.a;
                String strLJ = panelItem.LJ();
                c0c1n.getClass();
                if (strLJ.length() != 0 && c0c1n.c == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strLJ);
                    sb.append("&width=");
                    sb.append(c0c1n.a.getMeasuredWidth());
                    sb.append("&height=");
                    sb.append(c0c1n.a.getMeasuredHeight());
                    Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(StringBuilderCache.release(sb));
                    IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
                    Context context = c0c1n.a.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    HybridCard hybridCard = iBaseBrowserService.getHybridCard(context, uriCreateLynxSchemeByUrl, new CommonLifecycle() { // from class: X.0C1S
                        @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                        public final void onLoadSuccess(View view) {
                            ViewGroup viewGroup;
                            super.onLoadSuccess(view);
                            FrameLayout frameLayout = c0c1n.b;
                            if (frameLayout != null && frameLayout.getChildCount() > 0) {
                                FrameLayout frameLayout2 = c0c1n.b;
                                View childAt = null;
                                if (frameLayout2 != null) {
                                    childAt = frameLayout2.getChildAt(0);
                                }
                                if ((childAt instanceof ViewGroup) && (viewGroup = (ViewGroup) childAt) != null) {
                                    viewGroup.setClipChildren(false);
                                }
                            }
                        }
                    });
                    c0c1n.c = hybridCard;
                    if (hybridCard != null) {
                        hybridCard.load(null, null);
                        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C1621630sBy.LIZJ(48.0f), C1621630sBy.LIZJ(72.0f));
                        layoutParams.gravity = 17;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridCard, layoutParams);
                        FrameLayout frameLayout = c0c1n.b;
                        if (frameLayout != null) {
                            frameLayout.addView(hybridCard);
                        }
                    }
                    FrameLayout frameLayout2 = c0c1n.b;
                    if (frameLayout2 != null) {
                        UtilityKotlinExtentionsKt.LJIL(frameLayout2);
                    }
                }
            }
        });
    }

    @Override // X.AbstractC311080C1f
    public final void i2(AbstractC311080C1f holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        HybridCard hybridCard = this.c;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.c = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0C1N(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = view;
        this.b = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r4d);
    }
}
