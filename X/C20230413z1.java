package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.d;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.view.AutoLineLayoutManager;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* renamed from: X.13z1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20230413z1 extends Fragment implements SceneInterface {
    public static final /* synthetic */ int l = 0;
    public LinearLayout c;
    public RecyclerView d;
    public d e;
    public AutoLineLayoutManager f;
    public RelativeLayout g;
    public int h = 1;
    public Boolean j = Boolean.FALSE;
    public int k = 1;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/miniapp_impl/landingpage/second_page/fragment/SearchHistoryFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SearchHistoryFragment";
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        C20229713yu.LJI.LJFF = null;
        super.onDestroy();
    }

    public final void uV() {
        C20229713yu c20229713yu = C20229713yu.LJI;
        List listAsList = Arrays.asList(c20229713yu.LIZ.getStringArray(c20229713yu.LIZJ, new String[0]));
        if (listAsList != null && listAsList.size() != 0) {
            this.g.setVisibility(0);
        } else {
            this.g.setVisibility(8);
        }
        d dVar = this.e;
        ((ArrayList) dVar.a).clear();
        ((ArrayList) dVar.a).addAll(listAsList);
        dVar.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        super.onHiddenChanged(z);
        if (!z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.d.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC20230513z2(this));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = new d();
        if (getArguments() != null) {
            this.h = getArguments().getInt("enter_from", 1);
            this.j = Boolean.valueOf(getArguments().getBoolean("is_v2", false));
            this.k = getArguments().getInt("search_range", 1);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        super.onActivityCreated(bundle);
        View view = getView();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.q_q_res_0x7f0a7295);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.c = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.j.booleanValue()) {
            this.c.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f061392));
        }
        View view2 = getView();
        if (view2 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sz5);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        this.d = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view3 = getView();
        if (view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.w_f_res_0x7f0a97df);
        }
        RelativeLayout relativeLayout = (RelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.g = relativeLayout;
        relativeLayout.setVisibility(8);
        AutoLineLayoutManager autoLineLayoutManager = new AutoLineLayoutManager();
        this.f = autoLineLayoutManager;
        autoLineLayoutManager.setAutoMeasureEnabled(true);
        this.d.setLayoutManager(this.f);
        this.d.setAdapter(this.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.d.getViewTreeObserver(), new ViewTreeObserverOnGlobalLayoutListenerC20230513z2(this));
        C20229713yu.LJI.LJFF = new C20230613z3(this);
        uV();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getActivity()), R.layout.__res_0x7f0d12b8, viewGroup, false);
    }
}
