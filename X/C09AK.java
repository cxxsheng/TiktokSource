package X;

import Y.ACListenerS18S0200000_4;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.dux.duxswitch.DuxSwitch;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.chapter.ChapterListFragment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.experiment.ChapterAiRecommendExperimentV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09AK, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09AK extends C2302208tN<InterfaceC2315508vW> {
    public DuxTextView d;
    public View e;
    public List<C19UQ> f;
    public long g;
    public ChapterListFragment h;

    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/longervideo/landscape/chapter/LandscapeChapterFragment";
    }

    @Override // X.C2302208tN, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LandscapeChapterFragment";
    }

    public final Aweme getAweme() {
        InterfaceC2315508vW interfaceC2315508vW = (InterfaceC2315508vW) this.c;
        if (interfaceC2315508vW != null) {
            return interfaceC2315508vW.getCurrentAweme();
        }
        return null;
    }

    public final String getEventType() {
        InterfaceC2315508vW interfaceC2315508vW = (InterfaceC2315508vW) this.c;
        if (interfaceC2315508vW != null) {
            return interfaceC2315508vW.getEventType();
        }
        return null;
    }

    @Override // X.C2302208tN
    public final void onPanelShow() {
        ChapterListFragment chapterListFragment = this.h;
        if (chapterListFragment != null) {
            chapterListFragment.xV(true);
        }
        View view = this.e;
        if (view != null && view.getVisibility() == 0) {
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            String eventType = getEventType();
            Aweme aweme = getAweme();
            int i = C1672480tVz.LIZ;
            boolean zLIZIZ = C1672480tVz.LIZIZ(getAweme());
            c21588019Tv.getClass();
            C21588019Tv.LJIILLIIL(aweme, eventType, zLIZIZ, true);
        }
    }

    @Override // X.C2302208tN
    public final void uV() {
        String str;
        int size;
        boolean zHK;
        boolean zZH;
        long jCurrentTimeMillis = System.currentTimeMillis() - this.g;
        Aweme aweme = getAweme();
        if (aweme != null && aweme.chapterGenType == 1) {
            str = "aigc";
        } else {
            str = "ugc";
        }
        C21588019Tv c21588019Tv = C21588019Tv.LIZ;
        String eventType = getEventType();
        Aweme aweme2 = getAweme();
        List<C19UQ> list = this.f;
        if (list != null) {
            size = ((ArrayList) list).size();
        } else {
            size = 0;
        }
        Integer numValueOf = Integer.valueOf(size);
        ChapterListFragment chapterListFragment = this.h;
        if (chapterListFragment != null) {
            zHK = chapterListFragment.hK();
        } else {
            zHK = false;
        }
        ChapterListFragment chapterListFragment2 = this.h;
        if (chapterListFragment2 != null) {
            zZH = chapterListFragment2.zH();
        } else {
            zZH = false;
        }
        C21588019Tv.LJII(c21588019Tv, eventType, aweme2, numValueOf, jCurrentTimeMillis, zHK, zZH, true, str, null, 0, null, null, 15872);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        List<ChapterInfo> moreChapterList;
        DuxTextView duxTextView;
        int size;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        DuxSwitch duxSwitch;
        boolean zIsChecked;
        InterfaceC21590319Us callBack;
        Aweme aweme;
        String str;
        String str2;
        DuxImageView duxImageView;
        View view2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g = System.currentTimeMillis();
        List<C19UQ> list = this.f;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        Disposable disposable = ChapterUtil.LIZ;
        Aweme aweme2 = getAweme();
        Aweme aweme3 = getAweme();
        if (aweme3 != null) {
            moreChapterList = aweme3.getMoreChapterList();
        } else {
            moreChapterList = null;
        }
        this.f = ChapterUtil.LIZ(aweme2, moreChapterList);
        View view3 = getView();
        if (view3 != null) {
            duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id._1wo_res_0x7f0ab553);
        } else {
            duxTextView = null;
        }
        this.d = duxTextView;
        if (ChapterAiRecommendExperimentV2.LIZ()) {
            DuxTextView duxTextView2 = this.d;
            if (duxTextView2 != null) {
                duxTextView2.setText(getResources().getString(R.string.__res_0x7f1119f3));
            }
        } else {
            List<C19UQ> list2 = this.f;
            if (list2 != null) {
                size = ((ArrayList) list2).size();
            } else {
                size = 0;
            }
            String string = getResources().getString(R.string.__res_0x7f1119f5, String.valueOf(size));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            DuxTextView duxTextView3 = this.d;
            if (duxTextView3 != null) {
                duxTextView3.setText(string);
            }
        }
        Aweme aweme4 = getAweme();
        String eventType = getEventType();
        if (aweme4 != null && aweme4.chapterGenType == 1 && C1IUN.LIZJ.d(eventType) && (view2 = getView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id._1wp_res_0x7f0ab554)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        View view4 = getView();
        if (view4 != null && (duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.mp7)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxImageView, new ACListenerS18S0200000_4(duxImageView, this, 350));
        }
        View view5 = getView();
        if (view5 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view5, R.id._1wv_res_0x7f0ab55a);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        this.e = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int i = C1672480tVz.LIZ;
        if (!C1672480tVz.LIZ(getAweme(), "always_show")) {
            View view6 = this.e;
            if (view6 != null) {
                view6.setVisibility(8);
            }
        } else {
            View view7 = this.e;
            if (view7 != null) {
                view7.setVisibility(0);
            }
            View view8 = getView();
            if (view8 != null) {
                duxSwitch = (DuxSwitch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view8, R.id._1ww_res_0x7f0ab55b);
                if (duxSwitch != null) {
                    duxSwitch.setChecked(C1672480tVz.LIZIZ(getAweme()));
                    duxSwitch.setClickable(true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnCheckedChangeListener(duxSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.09AL
                        @Override // android.widget.CompoundButton.OnCheckedChangeListener
                        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                            String aid;
                            int i2 = C1672480tVz.LIZ;
                            Aweme aweme5 = this.a.getAweme();
                            if (aweme5 != null && (aid = aweme5.getAid()) != null) {
                                C1672480tVz.LIZJ.put(aid, Boolean.valueOf(z));
                                EventBusWrapper.post(new C09AM(aid, z, false));
                            }
                            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
                            String eventType2 = this.a.getEventType();
                            Aweme aweme6 = this.a.getAweme();
                            c21588019Tv.getClass();
                            C21588019Tv.LJIILL(aweme6, eventType2, z, true);
                        }
                    });
                }
            } else {
                duxSwitch = null;
            }
            C21588019Tv c21588019Tv = C21588019Tv.LIZ;
            String eventType2 = getEventType();
            Aweme aweme5 = getAweme();
            if (duxSwitch != null) {
                zIsChecked = duxSwitch.isChecked();
            } else {
                zIsChecked = false;
            }
            c21588019Tv.getClass();
            C21588019Tv.LJIILLIIL(aweme5, eventType2, zIsChecked, true);
        }
        FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
        Aweme aweme6 = getAweme();
        C21590619Uv c21590619Uv = new C21590619Uv(3, getEventType(), null, ChapterAiRecommendExperimentV2.LIZ(), null, null, null, null, 1012);
        ArrayList arrayList = new ArrayList();
        if (ChapterAiRecommendExperimentV2.LIZ() && (aweme = getAweme()) != null && (str = aweme.chapterAbstract) != null && str.length() != 0) {
            C19UV c19uv = new C19UV();
            Aweme aweme7 = getAweme();
            if (aweme7 != null) {
                str2 = aweme7.chapterAbstract;
            } else {
                str2 = null;
            }
            c19uv.LIZJ = str2;
            arrayList.add(c19uv);
        }
        List<C19UQ> list3 = this.f;
        if (list3 != null) {
            arrayList.addAll(list3);
        }
        InterfaceC2315508vW interfaceC2315508vW = (InterfaceC2315508vW) this.c;
        if (interfaceC2315508vW != null) {
            callBack = interfaceC2315508vW.getCallBack();
        } else {
            callBack = null;
        }
        ChapterListFragment chapterListFragmentLIZ = C19V3.LIZ(aweme6, c21590619Uv, arrayList, callBack, null);
        this.h = chapterListFragmentLIZ;
        fragmentTransactionBeginTransaction.replace(R.id.iwj, chapterListFragmentLIZ);
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2301, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
