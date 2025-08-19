package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.impl.pk.ui.PkItemExposeRecyclerView;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210171176g extends C04YA {
    public final InterfaceC293720BWl c;
    public PkItemExposeRecyclerView d;
    public C849740XEz e;
    public C404900FnR f;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/multianchor/dialog/viewholder/TabFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "TabFragment";
    }

    public C210171176g(InterfaceC293720BWl typePool) {
        Intrinsics.checkNotNullParameter(typePool, "typePool");
        this.c = typePool;
    }

    public final void uV(C404900FnR data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.f = data;
        C849740XEz c849740XEz = this.e;
        if (c849740XEz != null) {
            List<?> listEmptyList = data.LIZIZ;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            c849740XEz.setItems(listEmptyList);
        }
        C849740XEz c849740XEz2 = this.e;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        List<?> listEmptyList;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        PkItemExposeRecyclerView pkItemExposeRecyclerView = (PkItemExposeRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.d = pkItemExposeRecyclerView;
        if (pkItemExposeRecyclerView != null) {
            pkItemExposeRecyclerView.setInviteIconPanelType("anchor");
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView2 = this.d;
        if (pkItemExposeRecyclerView2 != null) {
            pkItemExposeRecyclerView2.setLayoutManager(new LinearLayoutManager(getContext()));
        }
        PkItemExposeRecyclerView pkItemExposeRecyclerView3 = this.d;
        if (pkItemExposeRecyclerView3 != null) {
            pkItemExposeRecyclerView3.setDisableScrollTouch(true);
        }
        C849740XEz c849740XEz = new C849740XEz();
        this.e = c849740XEz;
        c849740XEz.b = this.c;
        C404900FnR c404900FnR = this.f;
        if (c404900FnR == null || (listEmptyList = c404900FnR.LIZIZ) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        c849740XEz.setItems(listEmptyList);
        PkItemExposeRecyclerView pkItemExposeRecyclerView4 = this.d;
        if (pkItemExposeRecyclerView4 != null) {
            pkItemExposeRecyclerView4.setAdapter(this.e);
        }
        C849740XEz c849740XEz2 = this.e;
        if (c849740XEz2 != null) {
            c849740XEz2.notifyDataSetChanged();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3baa, viewGroup, false);
    }
}
