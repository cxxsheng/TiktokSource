package X;

import Y.ACListenerS34S0200000_21;
import Y.AObjectS159S0100000_21;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.player.widget.function.SearchVideoChapterPresenter$bindVideoChapters$1$1$1;
import com.ss.android.ugc.aweme.chapter.SearchChapterView;
import com.ss.android.ugc.aweme.chapter.VideoChapterResultPageUiOptimizeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimize;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchBackGestureOptimizeConfig;
import com.ss.android.ugc.aweme.search.utils.SearchDensityTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XjO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861030XjO extends SearchBasePresenter {
    public SearchChapterView i;
    public TextView j;
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 122);
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 120);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f2446m = new AObjectS159S0100000_21(this, BuildConfig.VERSION_CODE);

    public final void c0() {
        QLiveData<C861570XkG> qLiveData;
        C861140XjZ c861140XjZ = (C861140XjZ) getQContext().vmOfManager(C861140XjZ.class);
        if (c861140XjZ != null && (qLiveData = c861140XjZ.n) != null) {
            C861570XkG c861570XkG = new C861570XkG(null, 65535);
            c861570XkG.LJI = true;
            qLiveData.postValue(c861570XkG);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        InterfaceC862900XmP chapterDelegate;
        TextView textView;
        ViewGroup.LayoutParams layoutParams;
        SearchChapterView searchChapterView;
        C0Y5P listView;
        ViewGroup.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(model, "model");
        SearchChapterView searchChapterView2 = (SearchChapterView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w5g);
        this.i = searchChapterView2;
        if (searchChapterView2 != null && (layoutParams2 = searchChapterView2.getLayoutParams()) != null) {
            Lazy lazy = SearchTools.LIZ;
            layoutParams2.height = SearchDensityTool.LIZ(45);
        }
        SearchChapterView searchChapterView3 = this.i;
        if (searchChapterView3 != null) {
            searchChapterView3.LIZIZ();
        }
        SearchBackGestureOptimizeConfig searchBackGestureOptimizeConfig = SearchBackGestureOptimize.LIZ;
        if (SearchBackGestureOptimize.LJFF(C0YDK.LIZ(getView())) && (searchChapterView = this.i) != null && (listView = searchChapterView.getListView()) != null) {
            listView.setShouldInterceptTouchEvent(false);
        }
        this.j = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w5i);
        if (VideoChapterResultPageUiOptimizeExperiment.LIZ() && (textView = this.j) != null && (layoutParams = textView.getLayoutParams()) != null) {
            layoutParams.height = (int) C850710XIs.LIZIZ(34);
            TextView textView2 = this.j;
            if (textView2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, layoutParams);
            }
        }
        Aweme aweme = model.f8617m;
        if (aweme != null) {
            SearchChapterView searchChapterView4 = this.i;
            if (searchChapterView4 != null) {
                searchChapterView4.LIZ(aweme, model.LIZJ(), model.w);
            }
            SearchChapterView searchChapterView5 = this.i;
            if (searchChapterView5 != null) {
                searchChapterView5.setEnterDetail(new SearchVideoChapterPresenter$bindVideoChapters$1$1$1(this));
            }
        }
        SearchChapterView searchChapterView6 = this.i;
        if (searchChapterView6 != null && (chapterDelegate = searchChapterView6.getChapterDelegate()) != null) {
            if (chapterDelegate.LIZIZ()) {
                TextView textView3 = this.j;
                if (textView3 != null) {
                    textView3.setVisibility(8);
                }
                ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w5h);
                if (imageView != null) {
                    imageView.setVisibility(8);
                }
            } else {
                TextView textView4 = this.j;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.w5h);
                if (imageView2 != null) {
                    imageView2.setVisibility(0);
                }
                TextView textView5 = this.j;
                if (textView5 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS34S0200000_21(this, chapterDelegate, 3));
                }
            }
        }
        C865370XqO c865370XqO = (C865370XqO) getQContext().vmOfManager(C865370XqO.class);
        if (c865370XqO != null) {
            c865370XqO.g.observe(getQContext().lifecycleOwner(), this.k);
            c865370XqO.h.observe(getQContext().lifecycleOwner(), this.l);
            c865370XqO.k.observe(getQContext().lifecycleOwner(), this.f2446m);
        }
    }
}
