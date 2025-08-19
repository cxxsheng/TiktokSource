package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072N, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C072N extends C04YA {
    public final C1I3J c;
    public View d;
    public HSImageView e;
    public RecyclerView f;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/replay/cache/ui/ReplayCacheHostFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "ReplayCacheHostFragment";
    }

    public C072N() {
        C1I3J c1i3j = new C1I3J(true);
        this.c = c1i3j;
        c1i3j.LJIIL = new C1I3U() { // from class: X.072S
            @Override // X.C1I3U
            public final void onError() {
            }

            @Override // X.C1I3U
            public final void onSuccess() {
            }

            @Override // X.C1I3U
            public final void onEmpty() {
                C072N c072n = this.LIZ;
                View view = c072n.d;
                if (view != null) {
                    view.setVisibility(0);
                }
                RecyclerView recyclerView = c072n.f;
                if (recyclerView != null) {
                    recyclerView.setVisibility(8);
                }
            }
        };
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String str;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        HashMap map = new HashMap();
        map.put("is_vs", ProfileManager.VERSION);
        C1758806nv.LIZJ("vs_my_download_item_click", map);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bdf, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        this.d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._43__res_0x7f0ac96b);
        this.e = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.v0i);
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._438_res_0x7f0ac967);
        this.f = recyclerView;
        if (recyclerView != null) {
            recyclerView.setItemAnimator(null);
        }
        RecyclerView recyclerView2 = this.f;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        this.c.LJ = getContext();
        RecyclerView recyclerView3 = this.f;
        if (recyclerView3 != null) {
            recyclerView3.setAdapter(new C1I3K(this.c));
        }
        HashMap map2 = new HashMap();
        map2.put("is_vs", ProfileManager.VERSION);
        C1758806nv.LIZJ("vs_my_download_list_page_show", map2);
        C074A c074aLIZ = C1360105Dw.LIZ();
        HSImageView hSImageView = this.e;
        if (C0DT6.LIZ()) {
            str = "/replay/ttlive_bg_vs_cache_host_empty.png";
        } else {
            str = "/replay/ttlive_bg_vs_cache_host_empty_dark.png";
        }
        c074aLIZ.LIZLLL(hSImageView, str);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
