package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.discover.model.EpisodeData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217550hgE extends C1217580hgH implements InterfaceC1217560hgF {
    public static final /* synthetic */ int u = 0;

    /* renamed from: t, reason: collision with root package name */
    public InterfaceC1217560hgF f3082t;

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/discover/ui/episode/ui/SelectSeriesEpisodesFragment";
    }

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelectSeriesEpisodesFragment";
    }

    @Override // X.InterfaceC1217560hgF
    public final void Sb(int i, EpisodeData episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        InterfaceC1217560hgF interfaceC1217560hgF = this.f3082t;
        if (interfaceC1217560hgF != null) {
            interfaceC1217560hgF.Sb(i, episodeData);
        }
    }

    @Override // X.InterfaceC1217560hgF
    public final void h5(int i, EpisodeData episodeData) {
        Intrinsics.checkNotNullParameter(episodeData, "episodeData");
        InterfaceC1217560hgF interfaceC1217560hgF = this.f3082t;
        if (interfaceC1217560hgF != null) {
            interfaceC1217560hgF.h5(i, episodeData);
        }
    }

    @Override // X.C1217580hgH, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        C1217520hgB c1217520hgB;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initPresenter();
        this.c = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rlm);
        Context context = view.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C1217520hgB c1217520hgB2 = new C1217520hgB(context, this, true);
        this.e = c1217520hgB2;
        c1217520hgB2.o = this;
        c1217520hgB2.b = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.BGInputReverse);
        BaseAdapter<EpisodeData> baseAdapter = this.e;
        ViewGroup.LayoutParams layoutParams = null;
        if ((baseAdapter instanceof C1217520hgB) && (c1217520hgB = (C1217520hgB) baseAdapter) != null) {
            c1217520hgB.B = this.o;
        }
        RecyclerView recyclerView = this.c;
        if (recyclerView != null) {
            recyclerView.setAdapter(baseAdapter);
        }
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            final int iDip2Px = (int) UIUtils.dip2Px(getContext(), 16.0f);
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration(iDip2Px) { // from class: X.05SR
                public final int a = 0;
                public final int b;

                {
                    this.b = iDip2Px;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void onDraw(Canvas canvas, RecyclerView recyclerView4, RecyclerView.State state) {
                    super.onDraw(canvas, recyclerView4, state);
                }

                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect rect, View view2, RecyclerView recyclerView4, RecyclerView.State state) {
                    LinearLayoutManager linearLayoutManager = (LinearLayoutManager) recyclerView4.getLayoutManager();
                    if (linearLayoutManager.getOrientation() == 1) {
                        if (recyclerView4.getChildAdapterPosition(view2) == linearLayoutManager.getItemCount() - 1) {
                            rect.bottom = this.b;
                        }
                        rect.top = this.b;
                        int i = this.a;
                        rect.left = i;
                        rect.right = i;
                        return;
                    }
                    if (recyclerView4.getChildAdapterPosition(view2) == linearLayoutManager.getItemCount() - 1) {
                        rect.right = this.a;
                    }
                    int i2 = this.b;
                    rect.top = i2;
                    rect.left = this.a;
                    rect.bottom = i2;
                }
            });
        }
        RecyclerView recyclerView4 = this.c;
        if (recyclerView4 != null) {
            ViewGroup.LayoutParams layoutParams2 = recyclerView4.getLayoutParams();
            if (layoutParams2 != null) {
                if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = 0;
                }
                layoutParams = layoutParams2;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(recyclerView4, layoutParams);
        }
        onRefresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2ff9, viewGroup, false);
    }
}
