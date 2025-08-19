package X;

import Y.AObserverS259S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.textimageview.EffectResourceStickerView;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lZC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public class C1366950lZC extends Fragment implements SceneInterface {
    public C1366940lZB c;
    public RecyclerView d;
    public GridLayoutManager e;
    public LinearLayout f;
    public TextView g;
    public boolean h;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/infoSticker/SearchInfoStickerFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchInfoStickerFragment";
    }

    public final void uV(boolean z) {
        int iFindLastVisibleItemPosition = this.e.findLastVisibleItemPosition();
        for (int iFindFirstVisibleItemPosition = this.e.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = this.d.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (viewHolderFindViewHolderForAdapterPosition instanceof C1366930lZA) {
                EffectResourceStickerView effectResourceStickerView = ((C1366930lZA) viewHolderFindViewHolderForAdapterPosition).a;
                Intrinsics.checkNotNullParameter(effectResourceStickerView, "<this>");
                effectResourceStickerView.getImageView().LJI(z);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.0lZB, androidx.recyclerview.widget.RecyclerView$Adapter] */
    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.f.setVisibility(0);
        this.d.setFadingEdgeLength((int) UIUtils.dip2Px(getActivity(), 8.0f));
        this.d.setVerticalFadingEdgeEnabled(true);
        int iDip2Px = (int) UIUtils.dip2Px(getActivity(), 0.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(getActivity(), 3.0f);
        this.d.setPadding(iDip2Px2, iDip2Px, iDip2Px2, iDip2Px);
        if (getActivity() != null) {
            ((C709810Rm4) ViewModelProviders.of(getActivity()).get(C709810Rm4.class)).b.observe(this, new AObserverS259S0100000_29(this, 88));
        }
        this.e = new GridLayoutManager(getContext(), 4, 1, false);
        this.d.setItemViewCacheSize(4);
        this.d.setLayoutManager(this.e);
        if (this.d.getAdapter() == null) {
            final FragmentActivity activity = getActivity();
            ?? r1 = new AbstractC1366960lZD<C709790Rm2>(activity) { // from class: X.0lZB
                public final FragmentActivity p;

                @Override // X.AbstractC1366960lZD
                public final int LLLLLJLJLL(int i) {
                    return 1;
                }

                {
                    this.p = activity;
                    this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f061baf);
                }

                @Override // X.AbstractC1366960lZD
                public final RecyclerView.ViewHolder LLLLLJIL(ViewGroup viewGroup) {
                    C1366930lZA c1366930lZA = new C1366930lZA(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d02a7, viewGroup, false));
                    c1366930lZA.b = this.o;
                    return c1366930lZA;
                }

                @Override // X.AbstractC1366960lZD
                public final void LLLLLL(int i, RecyclerView.ViewHolder viewHolder) {
                    C1366930lZA c1366930lZA = (C1366930lZA) viewHolder;
                    FragmentActivity fragmentActivity = this.p;
                    Object obj = null;
                    if (i < getBasicItemCount()) {
                        int iMin = Math.min(i - 1, this.f3277m.size() - 1);
                        if (this.f3277m.size() != 0) {
                            List<T> list = this.f3277m;
                            if (iMin < 0) {
                                iMin = 0;
                            }
                            obj = list.get(iMin);
                        }
                    }
                    c1366930lZA.c = fragmentActivity;
                    if (obj != null) {
                        obj.getClass();
                    }
                }
            };
            this.c = r1;
            this.d.setAdapter(r1);
        } else {
            this.c = (C1366940lZB) this.d.getAdapter();
        }
        setShowFooter(true);
        this.c.o = false;
        if (!Lists.isEmpty(null)) {
            setData(null);
        }
        this.c.k = null;
        this.d.addOnScrollListener(new ASListenerS19S0100000_29(this, 5));
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflater, R.layout.__res_0x7f0d1e1c, viewGroup, false);
        this.d = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.y4r);
        this.f = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.lu0);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.luz);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
