package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.intro.datamodel.TeenGuidePageConfItem;
import com.ss.android.ugc.aweme.teen.profile.intro.widget.TeenCycleRecyclerView;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0k2O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308170k2O extends AmeBaseFragment {
    public C1307750k1i c;
    public C1308050k2C d;
    public C08TO e;
    public ViewGroup f;
    public TeenCycleRecyclerView g;
    public View h;
    public ViewGroup j;
    public C0FVV k;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/intro/TeenNewUserIntroAgeFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TeenNewUserIntroAgeFragment";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        TeenCycleRecyclerView teenCycleRecyclerView = this.g;
        if (teenCycleRecyclerView != null && teenCycleRecyclerView.d) {
            TimonTransmit.android_view_View_removeCallbacks(teenCycleRecyclerView, teenCycleRecyclerView.c);
            teenCycleRecyclerView.d = false;
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        TeenCycleRecyclerView teenCycleRecyclerView;
        AbstractC1308270k2Y abstractC1308270k2Y;
        TeenCycleRecyclerView teenCycleRecyclerView2;
        MutableLiveData<TeenGuidePageConfItem> mutableLiveData;
        super.onResume();
        C1308050k2C c1308050k2C = this.d;
        if ((c1308050k2C == null || (mutableLiveData = c1308050k2C.b) == null || mutableLiveData.getValue() == null) && (teenCycleRecyclerView = this.g) != null) {
            RecyclerView.Adapter adapter = teenCycleRecyclerView.getAdapter();
            if ((adapter instanceof AbstractC1308270k2Y) && (abstractC1308270k2Y = (AbstractC1308270k2Y) adapter) != null && abstractC1308270k2Y.a && !teenCycleRecyclerView.d && !teenCycleRecyclerView.e && (teenCycleRecyclerView2 = this.g) != null) {
                teenCycleRecyclerView2.LJIJJLI();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x01b3  */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onViewCreated(android.view.View r10, android.os.Bundle r11) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1308170k2O.onViewCreated(android.view.View, android.os.Bundle):void");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d36c9, viewGroup, false);
    }
}
