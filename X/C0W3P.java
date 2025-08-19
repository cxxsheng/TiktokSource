package X;

import Y.AObjectS157S0100000_19;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.HashSet;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0W3P, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3P extends C818380Vwn {

    /* renamed from: m, reason: collision with root package name */
    public View f2365m;
    public InterfaceC1657860t8P n;
    public final HashSet<String> o = new HashSet<>();

    public final void W() {
        String aid;
        String aid2;
        String authorUid;
        String aid3;
        String aid4;
        Aweme aweme = this.j;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!TextUtils.isEmpty(aid)) {
            HashSet<String> hashSet = this.o;
            Aweme aweme2 = this.j;
            if (aweme2 != null) {
                aid4 = aweme2.getAid();
            } else {
                aid4 = null;
            }
            if (CollectionsKt___CollectionsKt.contains(hashSet, aid4)) {
                return;
            }
        }
        Aweme aweme3 = this.j;
        if (aweme3 != null && (aid3 = aweme3.getAid()) != null) {
            this.o.add(aid3);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.h);
        Aweme aweme4 = this.j;
        if (aweme4 != null) {
            aid2 = aweme4.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        Aweme aweme5 = this.j;
        if (aweme5 != null) {
            authorUid = aweme5.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme6 = this.j;
        if (aweme6 != null) {
            numValueOf = Integer.valueOf(aweme6.getStoryTtl());
        }
        eventMapBuilderNewBuilder.appendParam("days_available", numValueOf);
        eventMapBuilderNewBuilder.appendParam("is_new_story", 1);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_temporary_tag_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.aggregation.story.presenter.Story24TagPresenter", "com.ss.android.ugc.aweme.aggregation.story.presenter.Story24TagPresenter", "logStoryTagShow", "()V", "0");
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f2365m = rootView;
    }

    public final void Y(String str) {
        View view;
        TextView textView;
        if (str != null && str.length() > 0 && (view = this.f2365m) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vaq)) != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
    }

    public final void X(String str) {
        GradientDrawable gradientDrawable;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str != null && str.length() > 0) {
            Drawable background = null;
            if (1 != 0) {
                View view = this.f2365m;
                if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.vao)) != null) {
                    background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getBackground();
                }
                if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                    gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
                }
            }
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        Fragment fragment;
        if (videoItemParams != null && (fragment = videoItemParams.fragment) != null && fragment.getActivity() != null) {
            IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
            Fragment fragment2 = videoItemParams.fragment;
            Intrinsics.checkNotNullExpressionValue(fragment2, "getFragment(...)");
            Fragment fragment3 = videoItemParams.fragment;
            Intrinsics.checkNotNullExpressionValue(fragment3, "getFragment(...)");
            this.n = familiarStoryService.LJIIL(fragment2, fragment3, this.h);
        }
        V(this.j);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        QLiveData<Boolean> qLiveData2;
        QLiveData<C2081007yn> qLiveData3;
        QLiveData<C1672530tW4> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qLiveData4 = c1655810t56.e) != null) {
            qLiveData4.observe(fragment, new AObjectS157S0100000_19(this, 18));
        }
        C1655810t56 c1655810t562 = this.f;
        if (c1655810t562 != null && (qLiveData3 = c1655810t562.f) != null) {
            qLiveData3.observe(fragment, new AObjectS157S0100000_19(this, 19));
        }
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.T) != null) {
            qLiveData2.observe(fragment, new AObjectS157S0100000_19(this, 20));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = this.e;
        if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.b) != null) {
            qLiveData.observe(fragment, new AObjectS157S0100000_19(this, 21));
        }
        C1655810t56 c1655810t563 = this.f;
        if (c1655810t563 != null && (qArchLiveData = c1655810t563.s) != null) {
            qArchLiveData.observe(fragment, new AObjectS157S0100000_19(this, 22));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:60:0x00d3, code lost:
    
        if (r0 == null) goto L61;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x018e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V(com.ss.android.ugc.aweme.feed.model.Aweme r12) {
        /*
            Method dump skipped, instructions count: 595
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0W3P.V(com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
