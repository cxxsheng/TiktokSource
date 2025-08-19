package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2AdConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2Config;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2FamiliarConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2LiveConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2PlayerEventConfig;
import com.ss.android.ugc.aweme.ab.ViewPagerOnPageChange2SceneConfig;
import com.ss.android.ugc.aweme.service.IABParcelWrapperService;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("view_pager_on_change2_opt")
/* renamed from: X.1Cmq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2244811Cmq {
    public static final C2244811Cmq LIZ = new C2244811Cmq();

    @Group(isDefault = true, value = "关闭")
    public static final ViewPagerOnPageChange2Config LIZIZ = new ViewPagerOnPageChange2Config(0, new ViewPagerOnPageChange2SceneConfig(1, new ArrayList()), new ViewPagerOnPageChange2AdConfig(1), new ViewPagerOnPageChange2LiveConfig(1), new ViewPagerOnPageChange2FamiliarConfig(1), new ViewPagerOnPageChange2PlayerEventConfig(1, -1.0f, 0.2f, 0, 17, 1, 1300, 1));
    public static ViewPagerOnPageChange2Config LIZJ;

    public static ViewPagerOnPageChange2Config LIZ() {
        ViewPagerOnPageChange2Config viewPagerOnPageChange2Config = LIZJ;
        if (viewPagerOnPageChange2Config != null) {
            Intrinsics.checkNotNull(viewPagerOnPageChange2Config);
            return viewPagerOnPageChange2Config;
        }
        IABParcelWrapperService.LIZ.getClass();
        IABParcelWrapperService iABParcelWrapperServiceLIZ = C887703Se.LIZ();
        ViewPagerOnPageChange2Config viewPagerOnPageChange2Config2 = LIZIZ;
        ViewPagerOnPageChange2Config viewPagerOnPageChange2Config3 = (ViewPagerOnPageChange2Config) iABParcelWrapperServiceLIZ.LIZIZ(false, C2244811Cmq.class, ViewPagerOnPageChange2Config.class, viewPagerOnPageChange2Config2);
        if (viewPagerOnPageChange2Config3 == null) {
            viewPagerOnPageChange2Config3 = (ViewPagerOnPageChange2Config) ABManager.getInstance().getValueSafely(true, "view_pager_on_change2_opt", 31744, ViewPagerOnPageChange2Config.class, viewPagerOnPageChange2Config2);
        }
        LIZJ = viewPagerOnPageChange2Config3;
        if (viewPagerOnPageChange2Config3 != null) {
            return viewPagerOnPageChange2Config3;
        }
        return viewPagerOnPageChange2Config2;
    }

    static {
        new ViewPagerOnPageChange2Config(1, new ViewPagerOnPageChange2SceneConfig(1, CollectionsKt__CollectionsKt.arrayListOf("homepage_hot")), new ViewPagerOnPageChange2AdConfig(0), new ViewPagerOnPageChange2LiveConfig(0), new ViewPagerOnPageChange2FamiliarConfig(0), new ViewPagerOnPageChange2PlayerEventConfig(1, -1.0f, 0.2f, 0, 17L, 1, 1300, 1));
        new ViewPagerOnPageChange2Config(1, new ViewPagerOnPageChange2SceneConfig(1, CollectionsKt__CollectionsKt.arrayListOf("homepage_hot")), new ViewPagerOnPageChange2AdConfig(1), new ViewPagerOnPageChange2LiveConfig(1), new ViewPagerOnPageChange2FamiliarConfig(1), new ViewPagerOnPageChange2PlayerEventConfig(1, -1.0f, 0.2f, 0, 17L, 1, 1300, 1));
    }
}
