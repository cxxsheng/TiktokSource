package X;

import Y.ACListenerS18S0200000_4;
import Y.ACListenerS79S0100000_42;
import Y.AConsumerS129S0100000_42;
import Y.AUListenerS225S0100000_42;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.res.ColorStateList;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.res.ResourcesCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.PoiMobServiceImpl;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiMobService;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS167S1100000_42;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.160e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207465160e {
    public final View LIZ;
    public final View LIZIZ;
    public final View LIZJ;
    public final AppCompatImageView LIZLLL;
    public final TextView LJ;
    public Animator LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final /* synthetic */ C16L8 LJIIIZ;

    public final void LIZ() {
        Animator animator = this.LJFF;
        if (animator != null) {
            animator.cancel();
        }
        this.LJFF = null;
        this.LJI = false;
        this.LIZ.setVisibility(0);
        View view = this.LIZJ;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final void LIZIZ() {
        Aweme aweme;
        final PoiStruct poiStruct;
        Aweme aweme2;
        String eventType;
        String aid;
        String str;
        Aweme aweme3;
        Aweme aweme4;
        String authorUid;
        VideoItemParams videoItemParams = this.LJIIIZ.videoItemParams;
        if (videoItemParams != null && (aweme = videoItemParams.getAweme()) != null && (poiStruct = aweme.getPoiStruct()) != null) {
            final boolean zT = this.LJIIIZ.T();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCollect, poi:");
            sb.append(poiStruct.poiName);
            sb.append(", id:");
            sb.append(poiStruct.poiId);
            sb.append(", originState:");
            sb.append(zT);
            ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
            final C16L8 c16l8 = this.LJIIIZ;
            final AbstractC207469160i abstractC207469160i = c16l8.c;
            if (abstractC207469160i == null) {
                abstractC207469160i = new AbstractC207469160i(c16l8, zT) { // from class: X.160f
                    public final /* synthetic */ C16L8 LJ;
                    public final /* synthetic */ boolean LJFF;

                    @Override // X.AbstractC207469160i
                    public final void LIZ(String str2) {
                        C207465160e c207465160e;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleCollect, onCollectFailed poi:");
                        sb2.append(this.LIZLLL.poiId);
                        sb2.append(", target:");
                        sb2.append(str2);
                        sb2.append(", originState:");
                        sb2.append(this.LJFF);
                        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb2));
                        if (TextUtils.equals(str2, this.LIZLLL.poiId) && (c207465160e = this.LJ.b) != null) {
                            c207465160e.LIZJ(this.LJFF, false);
                        }
                    }

                    @Override // X.AbstractC207469160i
                    public final void LIZIZ(int i, String str2) {
                        QLiveData<Integer> qLiveData;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("handleCollect, onCollectSucceed poi:");
                        sb2.append(str2);
                        sb2.append(", op_poi_id:");
                        sb2.append(this.LIZLLL.poiId);
                        sb2.append(", collectStatus:");
                        sb2.append(i);
                        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb2));
                        if (!Intrinsics.areEqual(str2, this.LIZLLL.poiId)) {
                            return;
                        }
                        FeedItemFragmentVM feedItemFragmentVM = this.LJ.a;
                        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.n) != null) {
                            qLiveData.setValue(-1);
                        }
                        this.LIZLLL.setCollectStatus(i);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(this.LIZLLL);
                        this.LJ = c16l8;
                        this.LJFF = zT;
                    }
                };
            }
            if (abstractC207469160i.LIZJ != null) {
                ALog.d("RecommendFeedCollectActionPresenter", "handleCollect, last request is running");
                return;
            }
            C16L8 c16l82 = this.LJIIIZ;
            c16l82.c = abstractC207469160i;
            boolean z = !c16l82.T();
            C16L8 c16l83 = this.LJIIIZ;
            C20742915zU c20742915zU = c16l83.d;
            VideoItemParams videoItemParams2 = c16l83.videoItemParams;
            String aid2 = null;
            if (videoItemParams2 != null) {
                aweme2 = videoItemParams2.getAweme();
            } else {
                aweme2 = null;
            }
            c20742915zU.getClass();
            C20745815zx c20745815zx = new C20745815zx();
            VideoItemParams videoItemParams3 = c20742915zU.LIZ;
            if (videoItemParams3 != null) {
                eventType = videoItemParams3.getEventType();
            } else {
                eventType = null;
            }
            c20745815zx.LIZLLL = eventType;
            String str2 = "";
            if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                aid = "";
            }
            c20745815zx.LJIIIZ = aid;
            if (aweme2 != null && (authorUid = aweme2.getAuthorUid()) != null) {
                str2 = authorUid;
            }
            c20745815zx.LJIJ = str2;
            c20745815zx.LJI = poiStruct.getPoiId();
            c20745815zx.LIZ(poiStruct.getBackendTypeCode());
            c20745815zx.LJJIJ = poiStruct.getCityCode();
            C20745915zy c20745915zy = new C20745915zy(c20745815zx);
            if (z) {
                str = "favourite_poi";
            } else {
                str = "cancel_favourite_poi";
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
            C20742915zU.LIZ("enter_from", c20745915zy.LIZLLL, eventMapBuilderNewBuilder);
            C20742915zU.LIZ("group_id", c20745915zy.LJIIIIZZ, eventMapBuilderNewBuilder);
            C20742915zU.LIZ("author_id", c20745915zy.LJIILJJIL, eventMapBuilderNewBuilder);
            C20742915zU.LIZ("poi_id", c20745915zy.LJI, eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_feed_button");
            VideoItemParams videoItemParams4 = c20742915zU.LIZ;
            if (videoItemParams4 != null) {
                aweme3 = videoItemParams4.getAweme();
            } else {
                aweme3 = null;
            }
            IPoiMobService iPoiMobServiceLJJIJIL = PoiMobServiceImpl.LJJIJIL();
            if (iPoiMobServiceLJJIJIL != null) {
                iPoiMobServiceLJJIJIL.LJIJJ(eventMapBuilderNewBuilder, aweme3);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.poi.RecommendFeedCollectActionPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.poi.RecommendFeedCollectActionPresenter$EventHelper", "mobCollectPoiEvent", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/poi/mob/PoiMobEventParams;)V", "0");
            VideoItemParams videoItemParams5 = this.LJIIIZ.videoItemParams;
            if (videoItemParams5 != null && (aweme4 = videoItemParams5.getAweme()) != null) {
                aid2 = aweme4.getAid();
            }
            final String str3 = abstractC207469160i.LIZ.poiId;
            if (str3 != null && abstractC207469160i.LIZJ == null) {
                abstractC207469160i.LIZJ = PoiRequestApiServiceImpl.LJIIL().LIZ(str3, z ? 1 : 0, aid2, null, "recommend_feed", null, null, false).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() { // from class: X.160h
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onCollectFinally ");
                        sb2.append(str3);
                        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb2));
                        abstractC207469160i.LIZJ = null;
                    }
                }).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS167S1100000_42(str3, abstractC207469160i, 8), 48), new AConsumerS129S0100000_42((Function1) new ALambdaS167S1100000_42(abstractC207469160i, str3, 9), 48));
                abstractC207469160i.LIZIZ = z ? 1 : 0;
            }
            ALog.d("RecommendFeedCollectActionPresenter", "handleCollect, change collection button state");
            C207465160e c207465160e = this.LJIIIZ.b;
            if (c207465160e != null) {
                c207465160e.LIZJ(z, true);
            }
        }
    }

    public final void LIZLLL(boolean z) {
        int i;
        int i2;
        int i3;
        if (z) {
            i = R.drawable.__res_0x7f084a78;
        } else {
            i = R.drawable.__res_0x7f084a72;
        }
        this.LIZLLL.setImageResource(i);
        if (z) {
            i2 = R.color.__res_0x7f060111;
        } else {
            i2 = R.color.ConstTextInverse;
        }
        ColorStateList colorStateListValueOf = ColorStateList.valueOf(ResourcesCompat.getColor(this.LIZJ.getResources(), i2, this.LIZJ.getResources().newTheme()));
        Intrinsics.checkNotNullExpressionValue(colorStateListValueOf, "valueOf(...)");
        this.LIZLLL.setImageTintList(colorStateListValueOf);
        if (z) {
            i3 = R.string.__res_0x7f111a19;
        } else {
            i3 = R.string.__res_0x7f111bbb;
        }
        this.LJ.setText(i3);
    }

    public C207465160e(C16L8 c16l8, View parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.LJIIIZ = c16l8;
        this.LIZ = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.skf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.d6__res_0x7f0a1f59);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.twp);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.d61);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        ACListenerS79S0100000_42 aCListenerS79S0100000_42 = new ACListenerS79S0100000_42(c16l8, 27);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS18S0200000_4(c16l8, this, 162));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, aCListenerS79S0100000_42);
        LIZLLL(this.LJI);
    }

    public final void LIZJ(final boolean z, boolean z2) {
        ValueAnimator valueAnimatorOfInt;
        int i;
        int measuredWidth = this.LIZ.getMeasuredWidth();
        this.LJII = measuredWidth;
        this.LJIIIIZZ = (measuredWidth - UnitUtils.dp2px(8.0d)) / 2;
        ViewGroup.LayoutParams layoutParams = this.LIZIZ.getLayoutParams();
        layoutParams.width = this.LJIIIIZZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZIZ, layoutParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("collection button init, mExpandWidth:");
        sb.append(this.LJII);
        sb.append(", mCollapseWidth:");
        sb.append(this.LJIIIIZZ);
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        Animator animator = this.LJFF;
        if (animator != null) {
            animator.cancel();
        }
        int i2 = this.LJII;
        if (i2 <= 0 && (i = this.LJIIIIZZ) <= 0 && i2 <= i) {
            return;
        }
        if (!z2) {
            LIZLLL(z);
            return;
        }
        if (this.LJI == z) {
            return;
        }
        this.LJI = z;
        LIZLLL(z);
        if (z) {
            valueAnimatorOfInt = ValueAnimator.ofInt(this.LJII, this.LJIIIIZZ);
        } else {
            valueAnimatorOfInt = ValueAnimator.ofInt(this.LJIIIIZZ, this.LJII);
        }
        valueAnimatorOfInt.setDuration(200L);
        valueAnimatorOfInt.addUpdateListener(new AUListenerS225S0100000_42(this, 10));
        final C16L8 c16l8 = this.LJIIIZ;
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new Animator.AnimatorListener() { // from class: X.160g
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                ALog.d("RecommendFeedCollectActionPresenter", "width reset");
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.LIZIZ.setVisibility(0);
                this.a.LIZLLL(z);
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    this.a.LIZIZ.setVisibility(0);
                    C20742915zU c20742915zU = c16l8.d;
                    c20742915zU.getClass();
                    Map<String, String> mapBuilder = c20742915zU.LIZIZ().builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("show_enter_poi_detail_button", mapBuilder);
                    return;
                }
                this.a.LIZIZ.setVisibility(8);
            }
        });
        valueAnimatorOfInt.start();
        this.LJFF = valueAnimatorOfInt;
    }
}
