package X;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate;
import com.bytedance.ies.bullet.service.base.lynx.LynxError;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Avm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2199391Avm extends RecyclerView.ViewHolder {
    public final BulletContainerView a;
    public final ContextProviderFactory b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2199391Avm(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.csa);
        BulletContainerView bulletContainerView = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        bulletContainerView.setImportantForAccessibility(2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
        this.a = bulletContainerView;
        ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
        contextProviderFactory.registerHolder(ILynxClientDelegate.class, new ILynxClientDelegate.Base() { // from class: X.0qIW
            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onFirstScreen(IKitViewService iKitViewService) {
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onLoadFailed(IKitViewService iKitViewService, String str) {
            }

            @Override // com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate.Base, com.bytedance.ies.bullet.service.base.lynx.ILynxClientDelegate
            public final void onReceivedError(IKitViewService iKitViewService, LynxError lynxError) {
                String msg;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceivedError: error.msg=");
                if (lynxError != null) {
                    msg = lynxError.getMsg();
                } else {
                    msg = null;
                }
                sb.append(msg);
                Logger.d("LynxProfileMusician", StringBuilderCache.release(sb));
            }
        });
        this.b = contextProviderFactory;
    }

    public final void h2(String uri) {
        int iDip2Px;
        Intrinsics.checkNotNullParameter(uri, "uri");
        String queryParameter = Uri.parse(uri).getQueryParameter("height");
        ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
        if (queryParameter != null) {
            iDip2Px = (int) UIUtils.dip2Px(this.a.getContext(), Float.parseFloat(queryParameter));
        } else {
            iDip2Px = -2;
        }
        layoutParams.height = iDip2Px;
        if (queryParameter != null) {
            float f = Float.parseFloat(queryParameter) - 20.0f;
            ProfileLargeFontModeUtil.LIZ.getClass();
            float fLJIILJJIL = f * ProfileLargeFontModeUtil.LJIILJJIL();
            this.a.getLayoutParams().height = (int) UIUtils.dip2Px(this.a.getContext(), fLJIILJJIL + 20.0f);
        }
    }
}
