package X;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.discover.model.MovieSource;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08jU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2240908jU extends AmeBaseFragment implements C08QQ {
    public static final /* synthetic */ int g = 0;
    public RecyclerView c;
    public C2176708Xy d;
    public List<MovieSource> e;
    public C08QQ f;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/episode/ui/SelectMovieSourceFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelectMovieSourceFragment";
    }

    @Override // X.C08QQ
    public final void bF(int i, MovieSource movieSource) {
        Intrinsics.checkNotNullParameter(movieSource, "movieSource");
        C08QQ c08qq = this.f;
        if (c08qq != null) {
            c08qq.bF(i, movieSource);
        }
    }

    @Override // X.C08QQ
    public final void oq(int i, MovieSource movieSource) {
        Intrinsics.checkNotNullParameter(movieSource, "movieSource");
        C08QQ c08qq = this.f;
        if (c08qq != null) {
            c08qq.oq(i, movieSource);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C2176708Xy c2176708Xy;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rlu);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C2176708Xy c2176708Xy2 = new C2176708Xy(context, this);
        this.d = c2176708Xy2;
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setAdapter(c2176708Xy2);
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext(), 1, false));
        }
        List<MovieSource> list = this.e;
        if (list != null && (c2176708Xy = this.d) != null) {
            c2176708Xy.c = list;
            c2176708Xy.notifyDataSetChanged();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ffa, viewGroup, false);
    }
}
