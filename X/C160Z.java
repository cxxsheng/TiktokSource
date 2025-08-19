package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.160Z, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C160Z extends AbstractC832020Wdh {
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final String LJFF;

    @Override // X.AbstractC832020Wdh
    public final boolean LIZLLL() {
        return true;
    }

    @Override // X.AbstractC832020Wdh
    public final String LIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC832020Wdh
    public final String LIZJ() {
        return this.LJ;
    }

    @Override // X.AbstractC832020Wdh
    public final Integer LIZIZ() {
        return Integer.valueOf(this.LIZLLL);
    }

    @Override // X.AbstractC832020Wdh
    public final void LJ() {
        if (HostServiceUtilsKt.LJI().isLogin()) {
            LJFF();
            return;
        }
        FragmentActivity fragmentActivityLIZ = this.LIZ.LIZ();
        if (fragmentActivityLIZ == null) {
            return;
        }
        HostServiceUtilsKt.LJI().LIZ(fragmentActivityLIZ, "poi_page", "click_screenshot_tab", new C161Z() { // from class: X.160c
            @Override // X.C161Z
            public final void LIZ() {
            }

            @Override // X.C161Z
            public final void onResultOK() {
                this.LIZ.LJFF();
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [X.15zk] */
    public final void LJFF() {
        String str;
        FragmentActivity fragmentActivityLIZ;
        View view;
        C207461160a c207461160a = this.LIZ;
        final PoiBundle poiBundle = c207461160a.LIZIZ;
        if (poiBundle == null || (str = c207461160a.LIZLLL) == null || (fragmentActivityLIZ = c207461160a.LIZ()) == null) {
            return;
        }
        WeakReference<View> weakReference = this.LIZ.LJI;
        if (weakReference != null) {
            view = weakReference.get();
        } else {
            view = null;
        }
        HostServiceUtilsKt.LJJJJJ().LIZJ(fragmentActivityLIZ, view, this.LIZJ, str, poiBundle, new InterfaceC20688015qd() { // from class: X.15zk
            @Override // X.InterfaceC20688015qd
            public final void onSuccess() {
                String str2;
                C1909230zfq c1909230zfq = new C1909230zfq();
                c1909230zfq.LJ("enter_from", "poi_page");
                c1909230zfq.LJ("enter_method", "click_screenshot_tab");
                c1909230zfq.LJ("poi_id", poiBundle.poiId);
                c1909230zfq.LJ("poi_backend_type", poiBundle.backendType);
                if (HostServiceUtilsKt.LJIILL().LIZ(poiBundle.cityCode)) {
                    str2 = ProfileManager.VERSION;
                } else {
                    str2 = "0";
                }
                c1909230zfq.LJ("poi_device_samecity", str2);
                c1909230zfq.LJ("poi_enter_id", poiBundle.enterId);
                c1909230zfq.LJ("poi_enter_page", poiBundle.from);
                c1909230zfq.LJ("previous_page", poiBundle.from);
                c1909230zfq.LJ("platform", "chat");
                c1909230zfq.LJ("click_area", "click_icon");
                Map<String, String> map = c1909230zfq.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
                C1015280cPz.LIZJ("share_poi", map);
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C160Z(C207461160a env, String originImagePath) {
        super(env);
        Intrinsics.checkNotNullParameter(env, "env");
        Intrinsics.checkNotNullParameter(originImagePath, "originImagePath");
        this.LIZJ = originImagePath;
        this.LIZLLL = R.drawable.__res_0x7f0852fe;
        this.LJ = "私信";
        this.LJFF = "share_icon";
    }
}
