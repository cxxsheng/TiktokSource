package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.interaction.mention.list.adapter.MentionListAdapter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ked, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331880ked extends DetailAwemeListFragment {

    /* renamed from: O, reason: collision with root package name */
    public C1331910keg f3215O;

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/interaction/mention/list/MentionDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, X.AbstractC1330810kcu, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "MentionDetailAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final View createEmptyView() {
        DmtTextView dmtTextViewXV = xV(R.string.__res_0x7f11bc03);
        Intrinsics.checkNotNullExpressionValue(dmtTextViewXV, "createStatusTextView(...)");
        return dmtTextViewXV;
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment
    public final C1331690keK FV() {
        String string;
        FragmentActivity activity = getActivity();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("enter_from", "")) != null) {
            str = string;
        }
        DetailAwemeListFragment.DetailAwemeListProvider detailAwemeListProvider = this.M;
        Intrinsics.checkNotNullExpressionValue(detailAwemeListProvider, "getProvider(...)");
        return new MentionListAdapter(activity, str, detailAwemeListProvider, this.f3215O, this.o);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intent intent;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        FragmentActivity fragAct = getActivity();
        Intrinsics.checkNotNull(fragAct, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        Intrinsics.checkNotNullParameter(fragAct, "fragAct");
        C1331910keg c1331910keg = (C1331910keg) ViewModelProviders.of(fragAct).get(C1331910keg.class);
        this.f3215O = c1331910keg;
        if (c1331910keg != null) {
            FragmentActivity activity = getActivity();
            boolean z = false;
            if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("from_mention", false)) {
                z = true;
            }
            c1331910keg.b = z;
        }
    }

    @Override // com.ss.android.ugc.aweme.challenge.ui.DetailAwemeListFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        BaseListPresenter baseListPresenter = this.g;
        if (baseListPresenter instanceof C1331890kee) {
            Intrinsics.checkNotNull(baseListPresenter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.interaction.mention.list.presenter.MentionListPresenter");
            C1331890kee c1331890kee = (C1331890kee) baseListPresenter;
            InterfaceC1331920keh interfaceC1331920keh = new InterfaceC1331920keh() { // from class: X.0kef
                @Override // X.InterfaceC1331920keh
                public final void updateData(List<C407620Frp> list) {
                    C1331910keg c1331910keg;
                    if (this.LIZ.isViewValid() && list != null && (c1331910keg = this.LIZ.f3215O) != null) {
                        c1331910keg.a = list;
                    }
                }
            };
            c1331890kee.getClass();
            c1331890kee.a = interfaceC1331920keh;
        }
    }
}
