package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.bullet.utils.BulletUriBuilder;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kKe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1319490kKe extends Fragment implements SceneInterface {
    public BulletContainerView c;
    public final C1319500kKf d = new IBulletLifeCycle.Base() { // from class: X.0kKf
    };

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/hotspot/channeldialog/view/HotSpotCreatorChannelFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HotSpotCreatorChannelFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kts);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "null cannot be cast to non-null type com.bytedance.ies.bullet.ui.common.BulletContainerView");
        this.c = (BulletContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        BulletContainerView bulletContainerView = this.c;
        if (bulletContainerView != null) {
            Uri uriOldToNew = BulletUriBuilder.oldToNew("aweme://lynxview/?hide_nav_bar=1&should_full_screen=1&status_font_dark=0&surl=https%3A%2F%2Flf-dy-sourcecdn-tos.bytegecko.com%2Fobj%2Fbyte-gurd-source%2Fies%2Fdouyin%2Fhot_spot%2Ffe_lynx_hot_list%2Ftemplate.js&channel=fe_lynx_hot_list&bundle=template.js&dynamic=1&use_gecko_first=1&ab_params=hot_list_style_display_optimize&enable_font_scale=1&board_type=4&inline_tab_mode=1");
            ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
            contextProviderFactory.registerHolder(Context.class, bulletContainerView.getContext());
            contextProviderFactory.registerHolder(InterfaceC373400Edj.class, new InterfaceC373400Edj() { // from class: X.0T6Q
                @Override // X.InterfaceC373400Edj
                public final Map<String, Object> OD() {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("appTheme", "dark");
                    return linkedHashMap;
                }
            });
            bulletContainerView.loadUri(uriOldToNew, null, contextProviderFactory, this.d);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d15dc, viewGroup, false);
    }
}
