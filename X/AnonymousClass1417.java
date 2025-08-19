package X;

import X.C0WTC;
import X.C0WTD;
import X.C0XW4;
import Y.AObjectS158S0100000_20;
import Y.AObjectS177S0100000_40;
import Y.AUListenerS205S0100000_20;
import Y.AUListenerS4S0102000_20;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Outline;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.degrade.experiment.AwemeLiveDegradeAB;
import com.ss.android.ugc.aweme.experiment.FollowSkyLightUnreadDotUnderTakeStyle;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.VideoViewHolder;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.feed.presenter.SkylightRequestType;
import com.ss.android.ugc.aweme.feed.skylight.biz.highunread.SkyLightHighValueUnreadDataUtil;
import com.ss.android.ugc.aweme.feed.skylight.biz.live.FollowSkyLightLiveBiz;
import com.ss.android.ugc.aweme.feed.skylight.container.FollowSkyLiveMonitor;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.follow.monitor.FollowSkyLightLogger;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* renamed from: X.1417, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1417 implements C141H, AnonymousClass1422 {
    public static boolean LJJIIJZLJL = true;
    public final C202386140v LIZ;
    public C141K LIZIZ;
    public C141C LIZJ;
    public C202385140u LIZLLL;
    public C141Q LJ;
    public ViewGroup LJFF;
    public LiveSkyLightTouchEventFrameLayout LJI;
    public ViewGroup LJII;
    public boolean LJIIJJI;
    public WeakReference<View> LJIILIIL;
    public Fragment LJIILLIIL;
    public long LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIL;
    public C0XW4 LJJ;
    public boolean LJJIFFI;
    public boolean LJJII;
    public C141D LJJIIJ;
    public final List<SecType> LJIIIIZZ = CollectionsKt___CollectionsKt.toMutableList((Collection) SecType.LIZLLL.getValue());
    public C141Z LJIIIZ = new C141Z();
    public List<C141Y> LJIIJ = new ArrayList();
    public final List<? extends C141Y> LJIIL = CollectionsKt__CollectionsKt.emptyList();
    public final AnonymousClass1418 LJIILJJIL = new AnonymousClass1418();
    public final AnonymousClass1412 LJIILL = new AnonymousClass1412();
    public Pair<Boolean, String> LJIJJLI = new Pair<>(Boolean.FALSE, "");
    public final AObjectS177S0100000_40 LJJI = new AObjectS177S0100000_40(this, 50);
    public final AObjectS158S0100000_20 LJJIII = new AObjectS158S0100000_20(this, 34);

    @Override // X.AnonymousClass1422
    public final boolean LIZ() {
        if (!this.LJIL) {
            return false;
        }
        return true;
    }

    @Override // X.AnonymousClass1422
    public final C141Y getLastVisibleItem() {
        return this.LJIILJJIL.getLastVisibleItem();
    }

    public final boolean LJIIL() {
        C141I c141i;
        C141Q c141q = this.LJ;
        if (c141q == null || (c141i = c141q.LIZJ) == null) {
            return false;
        }
        return c141i.LJ;
    }

    @Override // X.C141H
    public final void LIZJ() {
        MutableLiveData<Boolean> mutableLiveData;
        if (this.LJIIJ.size() == 0) {
            LJIIJ();
            C202386140v c202386140v = this.LIZ;
            if (c202386140v != null && (mutableLiveData = c202386140v.g) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
        }
        LJJIIJZLJL = false;
        this.LJIILJJIL.LIZIZ();
    }

    public final void LJIIJ() {
        ViewGroup viewGroup = this.LJFF;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            viewGroup = null;
        }
        viewGroup.setVisibility(8);
        C0XW4 c0xw4 = this.LJJ;
        if (c0xw4 != null) {
            c0xw4.LIZ();
        }
        if (this.LJIL) {
            LJIJI(false, false, false, false, false);
        }
    }

    @Override // X.AnonymousClass1422
    public final void LJFF(FollowSkyLightLiveBiz followSkyLightLiveBiz) {
        this.LJIILL.LJII = followSkyLightLiveBiz;
    }

    @Override // X.AnonymousClass1422
    public final void LJI(C202418142b listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJJIIJ = listener;
    }

    @Override // X.AnonymousClass1422
    public final List LJ(C202393141c secType) {
        Intrinsics.checkNotNullParameter(secType, "secType");
        return this.LJIILJJIL.LIZJ(secType);
    }

    @Subscribe
    public final void onLiveRoomScrollEventWrap(C141P event) {
        Intrinsics.checkNotNullParameter(event, "event");
        onLiveRoomScrollEvent(event);
    }

    public final void onLiveRoomScrollEvent(C141P liveRoomScrollEvent) {
        Intrinsics.checkNotNullParameter(liveRoomScrollEvent, "liveRoomScrollEvent");
        C141J.LIZ.getClass();
        if (C141J.LIZ()) {
            return;
        }
        this.LJIILJJIL.LJIIIIZZ(liveRoomScrollEvent.LIZ);
    }

    public final void LJIILL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        C0XW4 c0xw4 = this.LJJ;
        if (c0xw4 != null) {
            c0xw4.LJ.setText(content);
            TextView textView = c0xw4.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(content);
            sb.append(c0xw4.LIZ.getContext().getString(R.string.__res_0x7f113170));
            textView.setContentDescription(StringBuilderCache.release(sb));
        }
    }

    public final void LJIILLIIL(List<C141Y> data) {
        C202386140v c202386140v = this.LIZ;
        if (c202386140v != null) {
            Intrinsics.checkNotNullParameter(data, "data");
            c202386140v.o = data;
            Iterator<C141Y> it = data.iterator();
            while (it.hasNext() && !it.next().LIZ()) {
            }
        }
        this.LJIIJ = data;
    }

    @Subscribe
    public final void onFollowPublishVideoEvent(C1024710cfC event) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(event, "event");
        C141C c141c = this.LIZJ;
        if (c141c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            c141c = null;
        }
        if (c141c.getUserVisibleHint() && (fragment = this.LJIILLIIL) != null && fragment.isResumed() && event.LIZ != null && !Intrinsics.areEqual(event.LJ, "FAMILIAR") && this.LJIL) {
            LJIIJ();
        }
    }

    @Subscribe
    public final void onPublishStatusChanged(C16EX status) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.LIZ == 2 && this.LJIL && (fragment = this.LJIILLIIL) != null && fragment.isResumed()) {
            C141C c141c = this.LIZJ;
            if (c141c == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
                c141c = null;
            }
            if (c141c.getUserVisibleHint()) {
                LJIIJJI(this, true);
            }
        }
    }

    public AnonymousClass1417(C202386140v c202386140v) {
        this.LIZ = c202386140v;
    }

    @Override // X.C141H
    public final void LIZIZ(FollowSkylightRefreshStatusAndAction refreshStatusAndAction) {
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(refreshStatusAndAction, "refreshStatusAndAction");
        C202386140v c202386140v = this.LIZ;
        if (c202386140v != null && (mutableLiveData = c202386140v.g) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        FollowSkyLiveMonitor.LIZ.monitorSkyEmpty();
        this.LJIILJJIL.LIZIZ();
        C141Z c141z = new C141Z();
        LJIILLIIL(c141z.LIZ());
        this.LJIIIZ = c141z;
        this.LJIIJJI = true;
        C141C c141c = null;
        LJIILL(C141W.LIZ(null, this.LJIILL));
        LJIIJ();
        C23543094g c23543094g = C23542094f.b;
        C141C c141c2 = this.LIZJ;
        if (c141c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
        } else {
            c141c = c141c2;
        }
        FragmentActivity activity = c141c.getActivity();
        c23543094g.getClass();
        C23543094g.LIZ(activity).a.setValue(new C23547094k(false, 0));
        LJJIIJZLJL = false;
    }

    @Subscribe
    public final void onMaskLayerCancelFollowEvent(C2032507qy event) {
        String uid;
        boolean z;
        String uid2;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null && aweme.getAuthor() != null) {
            User author = aweme.getAuthor();
            if (author != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            if (!TextUtils.isEmpty(uid)) {
                Iterator<T> it = this.LJIILL.LIZLLL.iterator();
                loop0: while (true) {
                    z = false;
                    while (it.hasNext()) {
                        C141R c141r = (C141R) it.next();
                        String[] strArr = new String[1];
                        User author2 = aweme.getAuthor();
                        if (author2 == null || (uid2 = author2.getUid()) == null) {
                            uid2 = "";
                        }
                        strArr[0] = uid2;
                        boolean zLJIIIIZZ = c141r.LJIIIIZZ(CollectionsKt__CollectionsKt.arrayListOf(strArr));
                        if (z || zLJIIIIZZ) {
                            z = true;
                        }
                    }
                }
                if (z) {
                    LJIILIIL(null);
                }
            }
        }
    }

    public final void LJIIIIZZ(boolean z) {
        if (!z && !this.LJIIJJI && C018A.LIZ) {
            this.LJIILJJIL.LJIIJ();
        } else {
            AnonymousClass1418 anonymousClass1418 = this.LJIILJJIL;
            C141Z sortedRoomItemData = this.LJIIIZ;
            anonymousClass1418.getClass();
            Intrinsics.checkNotNullParameter(sortedRoomItemData, "sortedRoomItemData");
            anonymousClass1418.d = sortedRoomItemData.LIZ();
            ViewGroup viewGroup = anonymousClass1418.b;
            AnonymousClass1431 anonymousClass1431 = null;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                viewGroup = null;
            }
            AnonymousClass1431 anonymousClass14312 = anonymousClass1418.a;
            if (anonymousClass14312 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mListView");
                anonymousClass14312 = null;
            }
            if (viewGroup.indexOfChild(anonymousClass14312) == -1) {
                ViewGroup viewGroup2 = anonymousClass1418.b;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                    viewGroup2 = null;
                }
                AnonymousClass1431 anonymousClass14313 = anonymousClass1418.a;
                if (anonymousClass14313 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mListView");
                    anonymousClass14313 = null;
                }
                viewGroup2.addView(anonymousClass14313);
            }
            AnonymousClass1431 anonymousClass14314 = anonymousClass1418.a;
            if (anonymousClass14314 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mListView");
                anonymousClass14314 = null;
            }
            anonymousClass14314.setData(sortedRoomItemData);
            AnonymousClass1431 anonymousClass14315 = anonymousClass1418.a;
            if (anonymousClass14315 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mListView");
            } else {
                anonymousClass1431 = anonymousClass14315;
            }
            anonymousClass1418.c = anonymousClass1431;
            this.LJIIJJI = false;
        }
        if (this.LJIJJLI.getFirst().booleanValue()) {
            String uid = this.LJIJJLI.getSecond();
            Intrinsics.checkNotNullParameter(uid, "uid");
            this.LJIILJJIL.LJIIIZ(uid);
            this.LJIJJLI = new Pair<>(Boolean.FALSE, "");
        }
    }

    public final void LJIILIIL(C202413141w c202413141w) {
        List<C141R<Object>> listSlice;
        List<? extends com.bytedance.android.live.base.model.user.User> list;
        Animator animator;
        List<String> urls;
        MutableLiveData<Boolean> mutableLiveData;
        int iIndexOf;
        ArrayList arrayList = new ArrayList();
        C141J.LIZ.getClass();
        if (C141J.LIZ()) {
            AnonymousClass1412 anonymousClass1412 = this.LJIILL;
            C141R<Object> c141r = anonymousClass1412.LJII;
            if (c141r != null && (iIndexOf = anonymousClass1412.LIZLLL.indexOf(c141r)) >= 0) {
                listSlice = CollectionsKt___CollectionsKt.slice((List) anonymousClass1412.LIZLLL, new IntRange(0, iIndexOf));
            } else {
                listSlice = anonymousClass1412.LIZLLL;
            }
        } else {
            listSlice = this.LJIILL.LIZLLL;
        }
        Iterator<T> it = listSlice.iterator();
        while (it.hasNext()) {
            arrayList.addAll(((C141R) it.next()).currentData());
        }
        if (FollowSkyLightUnreadDotUnderTakeStyle.LIZIZ()) {
            this.LJIIIIZZ.remove(C202393141c.LJFF);
        }
        C141Z c141zLIZ = C202401141k.LIZ(this.LJIILL.LJ().LIZ, this.LJIIIIZZ, SkyLightHighValueUnreadDataUtil.LIZ(arrayList), this.LJIILL);
        LJIILLIIL(c141zLIZ.LIZ());
        this.LJIIIZ = c141zLIZ;
        C202386140v c202386140v = this.LIZ;
        if (c202386140v != null && (mutableLiveData = c202386140v.g) != null) {
            mutableLiveData.setValue(Boolean.valueOf(this.LJIIJ.isEmpty()));
        }
        if (this.LJIIJ.isEmpty()) {
            LIZIZ(new FollowSkylightRefreshStatusAndAction(0));
            return;
        }
        if (!this.LJIL) {
            this.LJIIJJI = true;
        } else {
            AnonymousClass1418 anonymousClass1418 = this.LJIILJJIL;
            anonymousClass1418.getClass();
            anonymousClass1418.d = c141zLIZ.LIZ();
            ViewGroup viewGroup = anonymousClass1418.b;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                viewGroup = null;
            }
            AnonymousClass1431 anonymousClass1431 = anonymousClass1418.a;
            if (anonymousClass1431 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mListView");
                anonymousClass1431 = null;
            }
            if (viewGroup.indexOfChild(anonymousClass1431) == -1) {
                ViewGroup viewGroup2 = anonymousClass1418.b;
                if (viewGroup2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootView");
                    viewGroup2 = null;
                }
                AnonymousClass1431 anonymousClass14312 = anonymousClass1418.a;
                if (anonymousClass14312 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mListView");
                    anonymousClass14312 = null;
                }
                viewGroup2.addView(anonymousClass14312);
            }
            AnonymousClass1431 anonymousClass14313 = anonymousClass1418.a;
            if (anonymousClass14313 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mListView");
                anonymousClass14313 = null;
            }
            anonymousClass14313.setDataWithDiffUtil(c141zLIZ);
            AnonymousClass1431 anonymousClass14314 = anonymousClass1418.a;
            if (anonymousClass14314 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mListView");
                anonymousClass14314 = null;
            }
            anonymousClass1418.c = anonymousClass14314;
            if (c202413141w != null && c202413141w.LIZIZ > 0) {
                this.LJIILJJIL.LJIIIIZZ(c202413141w.LIZIZ);
            }
        }
        LJIILL(C141W.LIZ(this.LJIIJ, this.LJIILL));
        if (!LIZ()) {
            LJIJ(true, false);
        }
        final C0XW4 c0xw4 = this.LJJ;
        if (c0xw4 != null && c202413141w != null && (list = c202413141w.LIZ) != null && (!list.isEmpty())) {
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            for (com.bytedance.android.live.base.model.user.User user : list) {
                UrlModel urlModel = new UrlModel();
                ImageModel avatarThumb = user.getAvatarThumb();
                if (avatarThumb != null) {
                    urls = avatarThumb.getUrls();
                } else {
                    urls = null;
                }
                urlModel.setUrlList(urls);
                arrayList2.add(AppImageUri.LJ(urlModel));
            }
            int measuredWidth = c0xw4.LJ.getMeasuredWidth();
            int size = arrayList2.size();
            final C0WTD c0wtd = c0xw4.LJII;
            if (c0wtd != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(size);
                sb.append("个新直播");
                String updateHintTxt = StringBuilderCache.release(sb);
                Intrinsics.checkNotNullParameter(updateHintTxt, "updateHintTxt");
                if (c0wtd.LIZ.getVisibility() != 0) {
                    c0wtd.LIZ.setVisibility(0);
                }
                c0wtd.LIZLLL.LIZ(arrayList2);
                c0wtd.LIZLLL.setVisibility(4);
                int iMeasureText = (int) c0wtd.LJ.getPaint().measureText(updateHintTxt);
                ViewExtensionFunctionsKt.updateLayoutSize(measuredWidth, -1, c0wtd.LJ);
                c0wtd.LJ.setText(updateHintTxt);
                ValueAnimator duration = ValueAnimator.ofInt(measuredWidth, iMeasureText).setDuration(350L);
                duration.addUpdateListener(new AUListenerS205S0100000_20(c0wtd, 63));
                c0wtd.LIZJ.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                int measuredWidth2 = c0wtd.LIZJ.getMeasuredWidth();
                int measuredHeight = c0wtd.LIZJ.getMeasuredHeight();
                ValueAnimator duration2 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(300L);
                duration2.addUpdateListener(new AUListenerS4S0102000_20(measuredWidth2, measuredHeight, c0wtd, 1));
                ValueAnimator duration3 = ValueAnimator.ofFloat(0.0f, 1.0f).setDuration(350L);
                duration3.setStartDelay(200L);
                duration3.setInterpolator(new C0XUJ(0.6f));
                duration3.addUpdateListener(new AUListenerS205S0100000_20(c0wtd, 64));
                TimonTransmit.android_animation_Animator_addListener(duration3, new C0WTC() { // from class: X.0WTB
                    public DelegateAnimatorListener _d_p;

                    @Override // X.C0WTC, android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // X.C0WTC, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                        c0wtd.LIZLLL.setScaleX(0.0f);
                        c0wtd.LIZLLL.setScaleY(0.0f);
                        c0wtd.LIZLLL.setVisibility(0);
                    }
                });
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(duration, duration2, duration3);
                WeakReference<Animator> weakReference = c0wtd.LIZIZ;
                if (weakReference != null && (animator = weakReference.get()) != null) {
                    animator.cancel();
                }
                animatorSet.start();
                c0wtd.LIZIZ = new WeakReference<>(animatorSet);
            }
            c0xw4.LJFF.setVisibility(8);
            ((Handler) c0xw4.LIZJ.getValue()).postDelayed(new Runnable() { // from class: com.ss.android.ugc.aweme.feed.skylight.container.SkylightEntranceHelper$notifySkylightUpdate$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Animator animator2;
                    int measuredWidth3 = c0xw4.LJ.getMeasuredWidth();
                    C0XW4 c0xw42 = c0xw4;
                    final C0WTD c0wtd2 = c0xw42.LJII;
                    if (c0wtd2 != null) {
                        CharSequence text = c0xw42.LJ.getText();
                        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
                        final ALambdaS851S0100000_20 aLambdaS851S0100000_20 = new ALambdaS851S0100000_20(c0xw4, 400);
                        int measuredWidth4 = c0wtd2.LJ.getMeasuredWidth();
                        c0wtd2.LJ.setText(text);
                        ValueAnimator duration4 = ValueAnimator.ofInt(measuredWidth4, measuredWidth3).setDuration(300L);
                        duration4.addUpdateListener(new AUListenerS205S0100000_20(c0wtd2, 62));
                        TimonTransmit.android_animation_Animator_addListener(duration4, new C0WTC() { // from class: X.0WTA
                            public DelegateAnimatorListener _d_p;

                            @Override // X.C0WTC, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator3) {
                                Intrinsics.checkNotNullParameter(animator3, "animator");
                                Function0<Unit> function0 = aLambdaS851S0100000_20;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                c0wtd2.LIZ.setVisibility(8);
                            }

                            @Override // android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animation) {
                                Intrinsics.checkNotNullParameter(animation, "animation");
                                Function0<Unit> function0 = aLambdaS851S0100000_20;
                                if (function0 != null) {
                                    function0.invoke();
                                }
                                c0wtd2.LIZ.setVisibility(8);
                            }
                        });
                        int measuredWidth5 = c0wtd2.LIZJ.getMeasuredWidth();
                        int measuredHeight2 = c0wtd2.LIZJ.getMeasuredHeight();
                        ValueAnimator duration5 = ValueAnimator.ofFloat(1.0f, 0.0f).setDuration(300L);
                        duration5.addUpdateListener(new AUListenerS4S0102000_20(measuredWidth5, measuredHeight2, c0wtd2, 0));
                        AnimatorSet animatorSet2 = new AnimatorSet();
                        animatorSet2.playTogether(duration4, duration5);
                        WeakReference<Animator> weakReference2 = c0wtd2.LIZIZ;
                        if (weakReference2 != null && (animator2 = weakReference2.get()) != null) {
                            animator2.cancel();
                        }
                        animatorSet2.start();
                        c0wtd2.LIZIZ = new WeakReference<>(animatorSet2);
                    }
                }
            }, C152400bP.LIZ * 1000);
        }
    }

    @Override // X.AnonymousClass1422
    public final void LIZLLL(C141R<Object> biz, C202413141w c202413141w) {
        Intrinsics.checkNotNullParameter(biz, "biz");
        LJIILIIL(c202413141w);
    }

    public static void LJIIJJI(AnonymousClass1417 anonymousClass1417, boolean z) {
        if (anonymousClass1417.LJIL) {
            anonymousClass1417.LJIJI(false, z, false, false, false);
        }
        C141C c141c = anonymousClass1417.LIZJ;
        if (c141c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            c141c = null;
        }
        if (!c141c.LJI()) {
            anonymousClass1417.LJIJ(true, z);
        }
    }

    public final void LJIIZILJ(Boolean bool, boolean z) {
        WeakReference<View> weakReference;
        View view;
        Boolean bool2 = Boolean.FALSE;
        C141C c141c = null;
        boolean zBooleanValue = false;
        if (Intrinsics.areEqual(bool, bool2) && ABManager.getInstance().getBooleanValue(true, "is_release_window_background", 31744, false) && (weakReference = this.LJIILIIL) != null && (view = weakReference.get()) != null) {
            view.setBackground(null);
        }
        if (Intrinsics.areEqual(bool, bool2)) {
            ViewGroup viewGroup = this.LJFF;
            if (viewGroup == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                viewGroup = null;
            }
            viewGroup.setVisibility(4);
            C141C c141c2 = this.LIZJ;
            if (c141c2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            } else {
                c141c = c141c2;
            }
            c141c.LIZIZ(false);
        }
        AnonymousClass1418 anonymousClass1418 = this.LJIILJJIL;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        }
        anonymousClass1418.LJII(zBooleanValue, z);
    }

    @Override // X.C141H
    public final void LJII(C141Z sortedRoomItemData, FollowSkylightRefreshStatusAndAction refreshStatusAndAction) {
        C202386140v c202386140v;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(sortedRoomItemData, "sortedRoomItemData");
        Intrinsics.checkNotNullParameter(refreshStatusAndAction, "refreshStatusAndAction");
        FollowSkyLiveMonitor.LIZ.monitorSkySuccess(sortedRoomItemData.LIZ());
        if (LJJIIJZLJL && refreshStatusAndAction.LIZ() == 1) {
            this.LJIJJ = true;
        }
        this.LJIILJJIL.LIZIZ();
        C141C c141c = this.LIZJ;
        C141C c141c2 = null;
        if (c141c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            c141c = null;
        }
        if (c141c.isViewValid()) {
            boolean z = this.LJIL;
            LJIILLIIL(sortedRoomItemData.LIZ());
            this.LJIIIZ = sortedRoomItemData;
            if (z) {
                this.LJIIJJI = false;
                LJIIIIZZ(true);
            } else {
                this.LJIIJJI = true;
            }
            if (refreshStatusAndAction.LIZ() == 1) {
                C141C c141c3 = this.LIZJ;
                if (c141c3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
                    c141c3 = null;
                }
                if (!c141c3.LJIIIIZZ()) {
                    LJIIIZ(refreshStatusAndAction, false);
                }
            } else {
                LJIIIZ(refreshStatusAndAction, false);
            }
            C141X c141x = C141Y.LJ;
            List<C141Y> listLIZ = sortedRoomItemData.LIZ();
            c141x.getClass();
            int iLIZ = C141X.LIZ(listLIZ);
            C23543094g c23543094g = C23542094f.b;
            C141C c141c4 = this.LIZJ;
            if (c141c4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            } else {
                c141c2 = c141c4;
            }
            FragmentActivity activity = c141c2.getActivity();
            c23543094g.getClass();
            C23543094g.LIZ(activity).a.setValue(new C23547094k(this.LJIL, iLIZ));
            LJIILL(C141W.LIZ(sortedRoomItemData.LIZ(), this.LJIILL));
        }
        if (this.LJIIJ.size() != 0 && (c202386140v = this.LIZ) != null && (mutableLiveData = c202386140v.g) != null) {
            mutableLiveData.setValue(Boolean.FALSE);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x00fd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1417.LJIIIZ(com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction, boolean):void");
    }

    public final void LJIILJJIL(FollowSkylightRefreshStatusAndAction refreshStatusAndAction, List<Long> insertRoomIds) {
        boolean z;
        String str;
        Intrinsics.checkNotNullParameter(refreshStatusAndAction, "refreshStatusAndAction");
        Intrinsics.checkNotNullParameter(insertRoomIds, "insertRoomIds");
        if (!AccountProxyService.userService().isLogin()) {
            return;
        }
        C141Q c141q = this.LJ;
        if (c141q == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c141q = null;
        }
        C141I c141i = c141q.LIZJ;
        if (c141i != null) {
            z = c141i.LJ;
        } else {
            z = false;
        }
        if (!z) {
            int iLIZ = refreshStatusAndAction.LIZ();
            C920630ZxK.LIZ.getClass();
            if (!C920630ZxK.LIZIZ) {
                HashMap map = new HashMap();
                map.put("enter_from_merge", "homepage_follow");
                if (iLIZ != 1 && iLIZ != 2) {
                    if (iLIZ != 4) {
                        if (iLIZ != 7) {
                            if (iLIZ != 8) {
                                str = "unknow";
                            } else {
                                str = "detect_active_refresh";
                            }
                        } else {
                            str = "manual_refresh";
                        }
                    } else {
                        str = "time_refresh";
                    }
                } else {
                    str = "homepage_follow_refresh";
                }
                map.put("refresh_reason", str);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_top_window_refresh", map, "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightRefresh", "(I)V", "0");
            }
        }
        C141Q c141q2 = this.LJ;
        if (c141q2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            c141q2 = null;
        }
        C141A c141a = new C141A(refreshStatusAndAction, insertRoomIds, SkylightRequestType.REQUEST_TYPE_THUMB, this.LJIL, null, 0L, 216);
        c141q2.getClass();
        LiveOuterService.LLLLLLIL().isLiveAvailable();
        if (!AwemeLiveDegradeAB.LIZ("live_skylight_degrade")) {
            FollowSkyLightLogger followSkyLightLogger = FollowSkyLightLogger.LIZ;
            StringBuilder sb = new StringBuilder("fix dispose config enable = ");
            boolean z2 = C00DZ.LIZ;
            sb.append(z2);
            String string = sb.toString();
            followSkyLightLogger.getClass();
            FollowSkyLightLogger.LIZ(string);
            if (z2) {
                if (c141q2.LIZJ == null) {
                    c141q2.LIZJ = new C141I(c141q2.LIZIZ);
                }
                C141I c141i2 = c141q2.LIZJ;
                if (c141i2 != null && !c141i2.LJ) {
                    c141i2.LIZIZ(c141q2.LIZ, c141a);
                }
            } else {
                C141I c141i3 = c141q2.LIZJ;
                if (c141i3 != null) {
                    c141i3.LIZLLL.dispose();
                }
                C141I c141i4 = new C141I(c141q2.LIZIZ);
                c141q2.LIZJ = c141i4;
                c141i4.LIZIZ(c141q2.LIZ, c141a);
            }
            if (c141a.LIZ.LIZ() == 7) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_method", "first_level_page");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_manual_refresh", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.presenter.FollowLiveSkyLightPresenter", "com.ss.android.ugc.aweme.feed.presenter.FollowLiveSkyLightPresenter", "fetchLiveFeed", "(Lcom/ss/android/ugc/aweme/feed/presenter/FollowSkylightRequestModel;)V", "0");
            }
        }
    }

    public final void LJIJ(boolean z, boolean z2) {
        C141D c141d;
        if (z && (c141d = this.LJJIIJ) != null) {
            c141d.LIZIZ();
        }
        if (!z) {
            if (z2) {
                final C0XW4 c0xw4 = this.LJJ;
                if (c0xw4 != null && c0xw4.LIZLLL.getVisibility() == 0) {
                    if (c0xw4.LJIIIZ.isRunning() && Intrinsics.areEqual(c0xw4.LJIIIIZZ, Boolean.FALSE)) {
                        return;
                    }
                    c0xw4.LJIIIIZZ = Boolean.FALSE;
                    AnimatorSet animatorSet = c0xw4.LJIIIZ;
                    animatorSet.cancel();
                    animatorSet.removeAllListeners();
                    animatorSet.setDuration(300L);
                    animatorSet.setInterpolator(new DecelerateInterpolator());
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.0XW5
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            c0xw4.LIZLLL.setVisibility(8);
                            c0xw4.LIZIZ();
                        }
                    });
                    animatorSet.playTogether(ObjectAnimator.ofFloat(c0xw4.LIZ, "alpha", 1.0f, 0.0f), ObjectAnimator.ofFloat(c0xw4.LIZ, "scaleX", 1.0f, 0.0f), ObjectAnimator.ofFloat(c0xw4.LIZ, "scaleY", 1.0f, 0.0f));
                    animatorSet.start();
                    return;
                }
                return;
            }
            C0XW4 c0xw42 = this.LJJ;
            if (c0xw42 == null) {
                return;
            }
            c0xw42.LIZ();
            return;
        }
        if (this.LJJII) {
            return;
        }
        if (z2) {
            final C0XW4 c0xw43 = this.LJJ;
            if (c0xw43 == null || c0xw43.LIZLLL.getVisibility() == 0) {
                return;
            }
            if (c0xw43.LJIIIZ.isRunning() && Intrinsics.areEqual(c0xw43.LJIIIIZZ, Boolean.TRUE)) {
                return;
            }
            c0xw43.LJIIIIZZ = Boolean.TRUE;
            AnimatorSet animatorSet2 = c0xw43.LJIIIZ;
            animatorSet2.cancel();
            animatorSet2.removeAllListeners();
            animatorSet2.setDuration(300L);
            animatorSet2.setInterpolator(new DecelerateInterpolator());
            TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.0XW8
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    c0xw43.LIZLLL.setVisibility(0);
                }
            });
            animatorSet2.playTogether(ObjectAnimator.ofFloat(c0xw43.LIZ, "alpha", 0.0f, 1.0f), ObjectAnimator.ofFloat(c0xw43.LIZ, "scaleX", 0.0f, 1.0f), ObjectAnimator.ofFloat(c0xw43.LIZ, "scaleY", 0.0f, 1.0f));
            animatorSet2.start();
            SkyLightLogger.LIZ();
            return;
        }
        C0XW4 c0xw44 = this.LJJ;
        if (c0xw44 == null || c0xw44.LIZLLL.getVisibility() == 0) {
            return;
        }
        ViewGroup viewGroup = c0xw44.LIZLLL;
        viewGroup.setVisibility(0);
        viewGroup.setAlpha(1.0f);
        viewGroup.setScaleX(1.0f);
        viewGroup.setScaleY(1.0f);
        ViewGroup viewGroup2 = c0xw44.LIZ;
        viewGroup2.setVisibility(0);
        viewGroup2.setAlpha(1.0f);
        viewGroup2.setScaleX(1.0f);
        viewGroup2.setScaleY(1.0f);
        SkyLightLogger.LIZ();
    }

    public final void LJIJJLI(final boolean z, final boolean z2, final boolean z3, final boolean z4) throws Resources.NotFoundException {
        View viewLJIIL;
        int iLJIIJJI;
        int listHeight;
        int iDp2px;
        int statusBarHeight;
        View viewLJIIL2;
        View viewLIZLLL;
        boolean z5;
        String str;
        View viewLIZLLL2;
        View viewLIZLLL3;
        View viewLJIIL3;
        View viewLJIIL4;
        ViewGroup.LayoutParams layoutParams;
        C141C c141c = this.LIZJ;
        ViewGroup viewGroup = null;
        if (c141c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            c141c = null;
        }
        if (!c141c.isViewValid()) {
            FollowSkyLightLogger.LIZ.getClass();
            FollowSkyLightLogger.LIZ("toggleLiveSkyLightTopContainerReal return, isViewValid=false");
            return;
        }
        if (z && this.LJIILJJIL.getListHeight() == 0 && !z4) {
            ViewGroup viewGroup2 = this.LJFF;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            } else {
                viewGroup = viewGroup2;
            }
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.141E
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Resources.NotFoundException {
                    this.a.LJIJJLI(z, z2, z3, z4);
                }
            });
            return;
        }
        if (this.LJIL == z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is skylight already ");
            sb.append(z);
            CrashlyticsWrapper.log("SkyLightHelper", StringBuilderCache.release(sb));
            return;
        }
        C141C c141c2 = this.LIZJ;
        if (c141c2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            c141c2 = null;
        }
        if (c141c2.getActivity() != null) {
            C23543094g c23543094g = C23542094f.b;
            C141C c141c3 = this.LIZJ;
            if (c141c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
                c141c3 = null;
            }
            FragmentActivity activity = c141c3.getActivity();
            c23543094g.getClass();
            C23543094g.LIZ(activity).a.setValue(new C23547094k(z, this.LJIIJ.size()));
        }
        C141K c141k = this.LIZIZ;
        if (c141k != null) {
            viewLJIIL = c141k.LJIIL();
        } else {
            viewLJIIL = null;
        }
        if (viewLJIIL != null) {
            C141K c141k2 = this.LIZIZ;
            if (c141k2 != null && (viewLJIIL4 = c141k2.LJIIL()) != null && (layoutParams = viewLJIIL4.getLayoutParams()) != null) {
                iLJIIJJI = layoutParams.height;
            } else {
                iLJIIJJI = 0;
            }
            listHeight = this.LJIILJJIL.getListHeight();
            iDp2px = UnitUtils.dp2px(50.0d);
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        } else {
            iLJIIJJI = C14HE.LJIIJJI();
            listHeight = this.LJIILJJIL.getListHeight();
            iDp2px = UnitUtils.dp2px(50.0d);
            statusBarHeight = ScreenUtils.getStatusBarHeight();
        }
        int i = (listHeight + (iDp2px + statusBarHeight)) - iLJIIJJI;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("isShow = ");
        sb2.append(z);
        sb2.append(" height = ");
        sb2.append(i);
        sb2.append(", topSpaceHeight = ");
        sb2.append(iLJIIJJI);
        CrashlyticsWrapper.log("SkyLightHelper", StringBuilderCache.release(sb2));
        if (z) {
            C141K c141k3 = this.LIZIZ;
            if (c141k3 != null && (viewLJIIL3 = c141k3.LJIIL()) != null) {
                viewLJIIL3.setAlpha(0.0f);
            }
            float f = iLJIIJJI;
            float f2 = i;
            ViewGroup viewGroup3 = this.LJII;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOutContainer");
                viewGroup3 = null;
            }
            LJIL(viewGroup3, f, f2, z2, Boolean.valueOf(z), z3);
        } else {
            C141K c141k4 = this.LIZIZ;
            if (c141k4 != null && (viewLJIIL2 = c141k4.LJIIL()) != null) {
                viewLJIIL2.setAlpha(1.0f);
            }
            this.LJIILJJIL.LIZ();
            AnonymousClass1414.LIZ("toggleLiveSkyLightTopContainer hide");
            this.LJIILJJIL.LJFF();
            ViewGroup viewGroup4 = this.LJII;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOutContainer");
                viewGroup4 = null;
            }
            float translationY = viewGroup4.getTranslationY();
            ViewGroup viewGroup5 = this.LJII;
            if (viewGroup5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mOutContainer");
                viewGroup5 = null;
            }
            LJIL(viewGroup5, translationY, 0.0f, z2, Boolean.valueOf(z), z3);
        }
        LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout = this.LJI;
        if (liveSkyLightTouchEventFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
            liveSkyLightTouchEventFrameLayout = null;
        }
        liveSkyLightTouchEventFrameLayout.setNeedIntercept(z);
        C141C c141c4 = this.LIZJ;
        if (c141c4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            c141c4 = null;
        }
        IFeedViewHolder iFeedViewHolderLIZ = c141c4.LIZ();
        if (iFeedViewHolderLIZ instanceof VideoViewHolder) {
            ((VideoViewHolder) iFeedViewHolderLIZ).LJJLL(!z);
        }
        Fragment fragment = this.LJIILLIIL;
        CleanModeService cleanModeService = CleanModeService.INSTANCE;
        CleanModeCommand cleanModeCommand = new CleanModeCommand(z, "FollowSkyHelper");
        cleanModeCommand.LJFF = false;
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZLLL();
        cleanModeService.toggleCleanMode(fragment, "homepage_follow", cleanModeCommand);
        LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout2 = this.LJI;
        if (liveSkyLightTouchEventFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
            liveSkyLightTouchEventFrameLayout2 = null;
        }
        liveSkyLightTouchEventFrameLayout2.setBackground(null);
        if (z) {
            ViewGroup viewGroup6 = this.LJFF;
            if (viewGroup6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                viewGroup6 = null;
            }
            viewGroup6.setVisibility(0);
            final float fDip2Px = UIUtils.dip2Px(12.0f);
            C141K c141k5 = this.LIZIZ;
            if (c141k5 != null && (viewLIZLLL3 = c141k5.LIZLLL()) != null) {
                viewLIZLLL3.setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JG
                    @Override // android.view.ViewOutlineProvider
                    public final void getOutline(View view, Outline outline) {
                        if (view == null || outline == null) {
                            return;
                        }
                        outline.setRoundRect(0, 0, view.getWidth(), view.getHeight(), fDip2Px);
                    }
                });
            }
            C141K c141k6 = this.LIZIZ;
            if (c141k6 != null && (viewLIZLLL2 = c141k6.LIZLLL()) != null) {
                viewLIZLLL2.setClipToOutline(true);
            }
        } else {
            C141K c141k7 = this.LIZIZ;
            if (c141k7 != null && (viewLIZLLL = c141k7.LIZLLL()) != null) {
                viewLIZLLL.setClipToOutline(false);
            }
        }
        if (this.LJIL != z) {
            if (z3) {
                str = "manual_click";
            } else {
                str = "auto_show";
            }
            if (z) {
                C141C c141c5 = this.LIZJ;
                if (c141c5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
                    c141c5 = null;
                }
                if (c141c5.getUserVisibleHint()) {
                    this.LJIIZILJ = System.currentTimeMillis();
                    List<C141Y> list = this.LJIIJ;
                    C141Y.LJ.getClass();
                    SkyLightLogger.LIZLLL(C141X.LIZIZ(list) ? 1 : 0, C141X.LIZ(this.LJIIJ), str, list);
                }
                EventBusWrapper.post(new C0UOT(true));
            } else {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_follow");
                eventMapBuilderNewBuilder.appendParam("enter_method", str);
                eventMapBuilderNewBuilder.appendParam("action_type", "click");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_skylight_close", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightClose", "(Ljava/lang/String;)V", "0");
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from", "homepage_follow");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_close", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightClose", "(Ljava/lang/String;)V", "0");
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIZILJ;
                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder3.appendParam("enter_from_merge", "homepage_follow");
                eventMapBuilderNewBuilder3.appendParam("enter_method", str);
                eventMapBuilderNewBuilder3.appendParam("duration", jCurrentTimeMillis);
                eventMapBuilderNewBuilder3.appendParam("action_type", "click");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_skylight_duration", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightDuration", "(Ljava/lang/String;J)V", "0");
                EventBusWrapper.post(new C0UOT(false));
            }
        }
        this.LJIL = z;
        if (z) {
            C141C c141c6 = this.LIZJ;
            if (c141c6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
                z5 = true;
                c141c6 = null;
            } else {
                z5 = true;
            }
            c141c6.LIZIZ(z5);
        }
    }

    public final void LJIJI(boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData;
        MutableLiveData<Pair<Boolean, Boolean>> mutableLiveData2;
        MutableLiveData<Boolean> mutableLiveData3;
        FollowSkyLightLogger followSkyLightLogger = FollowSkyLightLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toggleLiveSkyLightTopContainer, isShow=");
        sb.append(z);
        sb.append(", needAnim=");
        sb.append(z2);
        sb.append(", fromClick=");
        sb.append(z3);
        String strRelease = StringBuilderCache.release(sb);
        followSkyLightLogger.getClass();
        FollowSkyLightLogger.LIZ(strRelease);
        if (z4) {
            if (z) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from_merge", "homepage_follow");
                eventMapBuilderNewBuilder.appendParam("enter_method", "live_cover");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_topwindow_expand", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightExpandByUser", "()V", "0");
            } else {
                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder2.appendParam("enter_from_merge", "homepage_follow");
                eventMapBuilderNewBuilder2.appendParam("enter_method", "live_cover");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_topwindow_close", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger", "logSkyLightCloseByUser", "()V", "0");
            }
        }
        C141C c141c = this.LIZJ;
        ViewGroup viewGroup = null;
        C141C c141c2 = null;
        if (c141c == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            c141c = null;
        }
        if (!c141c.isViewValid()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("toggleLiveSkyLightTopContainer return, mSkyLightHelper=");
            sb2.append(this);
            sb2.append(", isViewValid=");
            C141C c141c3 = this.LIZJ;
            if (c141c3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
            } else {
                c141c2 = c141c3;
            }
            sb2.append(c141c2.isViewValid());
            FollowSkyLightLogger.LIZ(StringBuilderCache.release(sb2));
            return;
        }
        if (z) {
            C141C c141c4 = this.LIZJ;
            if (c141c4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
                c141c4 = null;
            }
            c141c4.LIZJ();
        }
        if (z) {
            ViewGroup viewGroup2 = this.LJFF;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                viewGroup2 = null;
            }
            if (viewGroup2.getVisibility() != 0) {
                ViewGroup viewGroup3 = this.LJFF;
                if (viewGroup3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                    viewGroup3 = null;
                }
                viewGroup3.setVisibility(0);
            }
            LJIIIIZZ(!z3);
        }
        if (FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
            ViewGroup viewGroup4 = this.LJFF;
            if (viewGroup4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            } else {
                viewGroup = viewGroup4;
            }
            Context context = viewGroup.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            ((C202392141b) ViewModelProviders.of((FragmentActivity) context).get(C202392141b.class)).f.setValue(Boolean.valueOf(z));
        }
        C202386140v c202386140v = this.LIZ;
        if (c202386140v != null && (mutableLiveData3 = c202386140v.b) != null) {
            mutableLiveData3.setValue(Boolean.valueOf(z));
        }
        C202386140v c202386140v2 = this.LIZ;
        if (c202386140v2 != null && (mutableLiveData2 = c202386140v2.c) != null) {
            mutableLiveData2.setValue(new Pair<>(Boolean.valueOf(z), Boolean.valueOf(z2)));
        }
        C202386140v c202386140v3 = this.LIZ;
        if (c202386140v3 != null && (mutableLiveData = c202386140v3.d) != null) {
            mutableLiveData.setValue(new Pair<>(Boolean.valueOf(z), Boolean.valueOf(z3)));
        }
        LJIJJLI(z, z2, z3, z5);
    }

    public final void LJIL(View container, float f, float f2, boolean z, final Boolean bool, final boolean z2) {
        Intrinsics.checkNotNullParameter(container, "container");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjust container translationY, start=");
        sb.append(f);
        sb.append(", end=");
        sb.append(f2);
        CrashlyticsWrapper.log("SkyLightHelper", StringBuilderCache.release(sb));
        container.animate().cancel();
        container.setTag(Float.valueOf(f2));
        if (z) {
            container.setTranslationY(f);
            container.animate().setDuration(300L).setInterpolator(new InterpolatorC836940Wld(0.33f, 1.0f, 0.68f, 1.0f)).translationY(f2).setListener(new AnimatorListenerAdapter() { // from class: X.140x
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout = this.a.LJI;
                    if (liveSkyLightTouchEventFrameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
                        liveSkyLightTouchEventFrameLayout = null;
                    }
                    liveSkyLightTouchEventFrameLayout.setSkyLightAnimating(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout = this.a.LJI;
                    if (liveSkyLightTouchEventFrameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
                        liveSkyLightTouchEventFrameLayout = null;
                    }
                    liveSkyLightTouchEventFrameLayout.setSkyLightAnimating(false);
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout = this.a.LJI;
                    if (liveSkyLightTouchEventFrameLayout == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
                        liveSkyLightTouchEventFrameLayout = null;
                    }
                    liveSkyLightTouchEventFrameLayout.setSkyLightAnimating(true);
                }
            }).withEndAction(new Runnable() { // from class: X.141F
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIZILJ(bool, z2);
                }
            }).start();
        } else {
            container.setTranslationY(f2);
            LJIIZILJ(bool, z2);
        }
    }
}
