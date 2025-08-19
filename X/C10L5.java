package X;

import Y.ACListenerS40S0100000_2;
import Y.ATListenerS456S0200000_38;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.screen.fragment.FlsFragmentTab;
import com.ss.android.ugc.aweme.im.sdk.IMFlavorServiceImpl;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.ArrayList;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10L5, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10L5 extends AmeBaseFragment {
    public final AwemeListPanelParams c;
    public final InterfaceC1250104o4 d;
    public LinearLayout e;
    public RecyclerView f;
    public C10LN g;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/feedliveshare/screen/fragment/FlsNewVideoFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FlsNewVideoFragment";
    }

    public C10L5() {
        this(C10L4.G, C10L4.f3900J);
    }

    public C10L5(AwemeListPanelParams params, InterfaceC1250104o4 flsFuncClickListener) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(flsFuncClickListener, "flsFuncClickListener");
        this.c = params;
        this.d = flsFuncClickListener;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.10LN] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wpz);
        this.f = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wrc);
        LinearLayout linearLayout = this.e;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS40S0100000_2(this, 2196));
        }
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wp0);
        if (textView != null) {
            textView.setText(C10LK.LIZLLL());
        }
        final AwemeListPanelParams awemeListPanelParams = this.c;
        final InterfaceC1250104o4 interfaceC1250104o4 = this.d;
        this.g = new BaseAdapter<C10LB>(awemeListPanelParams, interfaceC1250104o4) { // from class: X.10LN
            public final AwemeListPanelParams x;
            public final InterfaceC1250104o4 y;

            {
                Intrinsics.checkNotNullParameter(awemeListPanelParams, "params");
                Intrinsics.checkNotNullParameter(interfaceC1250104o4, "flsFuncClickListener");
                this.x = awemeListPanelParams;
                this.y = interfaceC1250104o4;
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws Throwable {
                Intrinsics.checkNotNullParameter(parent, "parent");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(parent.getContext()), R.layout.__res_0x7f0d11be, parent, false);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                return new C10LO(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.x, this.y);
            }

            @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
            public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
                if (viewHolder instanceof C10LO) {
                    C10LO c10lo = (C10LO) viewHolder;
                    Object obj = this.mItems.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    C10LB funcTab = (C10LB) obj;
                    c10lo.getClass();
                    Intrinsics.checkNotNullParameter(funcTab, "funcTab");
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c10lo.a, new ATListenerS456S0200000_38(c10lo, funcTab, 0));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c10lo.a, new ViewOnClickListenerC1274104rw(new ALambdaS511S0200000_38(c10lo, funcTab, 44)));
                    FlsFragmentTab flsFragmentTabLIZ = C10LK.LIZ(c10lo.b.LIZLLL);
                    c10lo.a.setEnabled(true);
                    if (funcTab.LIZ.getId() == flsFragmentTabLIZ.getId()) {
                        c10lo.d.setBackground(ContextCompat.getDrawable(c10lo.a.getContext(), R.drawable.__res_0x7f081fae));
                        c10lo.e.setVisibility(8);
                        c10lo.g.setVisibility(0);
                        LottieAnimationView lottieAnimationView = c10lo.h;
                        if (lottieAnimationView != null) {
                            lottieAnimationView.setVisibility(0);
                        }
                        LottieAnimationView lottieAnimationView2 = c10lo.h;
                        if (lottieAnimationView2 != null) {
                            lottieAnimationView2.playAnimation();
                        }
                        if (funcTab.LIZ.getId() == FlsFragmentTab.Recommend.getId()) {
                            c10lo.a.setEnabled(false);
                        }
                    } else {
                        c10lo.d.setBackground(ContextCompat.getDrawable(c10lo.a.getContext(), R.drawable.__res_0x7f081fac));
                        c10lo.e.setVisibility(0);
                        c10lo.g.setVisibility(8);
                        LottieAnimationView lottieAnimationView3 = c10lo.h;
                        if (lottieAnimationView3 != null) {
                            lottieAnimationView3.setVisibility(8);
                        }
                    }
                    c10lo.e.setImageResource(funcTab.LIZJ);
                    c10lo.f.setText(funcTab.LIZIZ);
                }
            }
        };
        RecyclerView recyclerView = this.f;
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new WrapGridLayoutManager(getActivity(), 2, 0));
            recyclerView.setAdapter(this.g);
        }
        ArrayList arrayList = new ArrayList();
        C10LB c10lb = new C10LB();
        FlsFragmentTab flsFragmentTab = FlsFragmentTab.Recommend;
        Intrinsics.checkNotNullParameter(flsFragmentTab, "<set-?>");
        c10lb.LIZ = flsFragmentTab;
        c10lb.LIZJ = C10LK.LIZIZ(flsFragmentTab);
        String strLJ = C10LK.LJ(flsFragmentTab);
        Intrinsics.checkNotNullParameter(strLJ, "<set-?>");
        c10lb.LIZIZ = strLJ;
        arrayList.add(c10lb);
        if (IMFlavorServiceImpl.LIZLLL().isLiveEnable()) {
            C10LB c10lb2 = new C10LB();
            FlsFragmentTab flsFragmentTab2 = FlsFragmentTab.Live;
            Intrinsics.checkNotNullParameter(flsFragmentTab2, "<set-?>");
            c10lb2.LIZ = flsFragmentTab2;
            c10lb2.LIZJ = C10LK.LIZIZ(flsFragmentTab2);
            String strLJ2 = C10LK.LJ(flsFragmentTab2);
            Intrinsics.checkNotNullParameter(strLJ2, "<set-?>");
            c10lb2.LIZIZ = strLJ2;
            arrayList.add(c10lb2);
        }
        C10LB c10lb3 = new C10LB();
        FlsFragmentTab flsFragmentTab3 = FlsFragmentTab.Publish;
        Intrinsics.checkNotNullParameter(flsFragmentTab3, "<set-?>");
        c10lb3.LIZ = flsFragmentTab3;
        c10lb3.LIZJ = C10LK.LIZIZ(flsFragmentTab3);
        String strLJ3 = C10LK.LJ(flsFragmentTab3);
        Intrinsics.checkNotNullParameter(strLJ3, "<set-?>");
        c10lb3.LIZIZ = strLJ3;
        arrayList.add(c10lb3);
        C10LB c10lb4 = new C10LB();
        FlsFragmentTab flsFragmentTab4 = FlsFragmentTab.Favorite;
        Intrinsics.checkNotNullParameter(flsFragmentTab4, "<set-?>");
        c10lb4.LIZ = flsFragmentTab4;
        c10lb4.LIZJ = C10LK.LIZIZ(flsFragmentTab4);
        String strLJ4 = C10LK.LJ(flsFragmentTab4);
        Intrinsics.checkNotNullParameter(strLJ4, "<set-?>");
        c10lb4.LIZIZ = strLJ4;
        arrayList.add(c10lb4);
        C10LN c10ln = this.g;
        if (c10ln != null) {
            c10ln.setData(arrayList);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return inflater.inflate(R.layout.__res_0x7f0d11bd, (ViewGroup) null);
    }
}
