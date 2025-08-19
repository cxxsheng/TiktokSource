package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.dsp.TabInfo;
import com.ss.android.ugc.aweme.dsp.collect.MDCollectFragment;
import com.ss.android.ugc.aweme.dsp.common.api.bean.dsp.DspScene;
import com.ss.android.ugc.aweme.player.player.PageContext;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Aft, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2189541Aft {
    public static MDCollectFragment LIZ(TabInfo tabInfo, DspScene scene, PageContext pageContext, boolean z, Bundle bundle) {
        Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
        Intrinsics.checkNotNullParameter(scene, "scene");
        MDCollectFragment mDCollectFragment = new MDCollectFragment();
        Bundle bundle2 = new Bundle();
        bundle2.putSerializable("tab_info", tabInfo);
        bundle2.putInt("EXTRA_KEY_SCENE", scene.getServerValue());
        bundle2.putParcelable("EXTRA_KEY_PAGE_CONTEXT", pageContext);
        bundle2.putBoolean("need_privilege_guide", z);
        bundle2.putBundle("KEY_ENTER_SCENE_EXTRA_INFO", bundle);
        mDCollectFragment.setArguments(bundle2);
        return mDCollectFragment;
    }
}
