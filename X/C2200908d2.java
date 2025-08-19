package X;

import Y.ACListenerS42S0100000_4;
import Y.AConsumerS92S0100000_4;
import Y.AUListenerS162S0300000_4;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.base.constants.TeenPanelType;
import com.ss.android.ugc.aweme.teen.base.utils.ModelExtKt;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.FollowSubscribeGuideEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeAndBlockEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.SubscribeGuideEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.utils.SubscribeGuideHelper;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.08d2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2200908d2 extends AbstractC1309630k4k implements Observer<C09BC> {
    public final int j;
    public final Context k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Disposable f1290m;
    public boolean n;
    public int o;
    public FrameLayout p;
    public DmtTextView q;
    public long r;
    public long s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f1291t;
    public long u;

    @Override // X.AbstractC1309630k4k
    public final void LJIIL() {
        this.i = true;
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            frameLayout.setVisibility(8);
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        Disposable disposable;
        EventBusWrapper.unregister(this);
        Disposable disposable2 = this.f1290m;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.f1290m) != null) {
            disposable.dispose();
        }
        this.f1290m = null;
    }

    public final void LJIILIIL() {
        String aid;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
        eventMapBuilderNewBuilder.appendParam("enter_position", "recom_author");
        Aweme aweme = this.d;
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent("teen_follow_guide_popup", mapBuilder);
    }

    public final void LJIILL() {
        ViewGroup.LayoutParams layoutParams;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(0, UnitUtils.dp2px(46));
        valueAnimatorOfInt.setDuration(300L);
        FrameLayout frameLayout = this.p;
        if (frameLayout != null) {
            layoutParams = frameLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        valueAnimatorOfInt.addUpdateListener(new AUListenerS162S0300000_4(booleanRef, this, layoutParams, 2));
        valueAnimatorOfInt.start();
    }

    public final void LJIILLIIL() {
        Aweme aweme;
        User author;
        String hotId;
        String title;
        User author2;
        ITeenProfileService iTeenProfileService;
        HashMap<String, String> extraMob;
        TeenHotSpot teenHotSpot;
        TeenHotSpot teenHotSpot2;
        if (!this.l) {
            Disposable disposable = this.f1290m;
            if ((disposable != null && !disposable.isDisposed()) || (aweme = this.d) == null || (author = aweme.getAuthor()) == null || author.getUid() == null) {
                return;
            }
            AConsumerS92S0100000_4 aConsumerS92S0100000_4 = new AConsumerS92S0100000_4(this, 45);
            AConsumerS92S0100000_4 aConsumerS92S0100000_42 = new AConsumerS92S0100000_4(this, 44);
            Pair[] pairArr = new Pair[4];
            pairArr[0] = TuplesKt.to("enter_from", this.f);
            pairArr[1] = TuplesKt.to("enter_method", "follow_guide_button");
            Aweme aweme2 = this.d;
            Disposable disposableLJIIIZ = null;
            User author3 = null;
            User author4 = null;
            if (aweme2 != null && (teenHotSpot2 = aweme2.teenHotSpot) != null) {
                hotId = teenHotSpot2.getHotId();
            } else {
                hotId = null;
            }
            pairArr[2] = TuplesKt.to("trending_topic_id", hotId);
            Aweme aweme3 = this.d;
            if (aweme3 != null && (teenHotSpot = aweme3.teenHotSpot) != null) {
                title = teenHotSpot.getTitle();
            } else {
                title = null;
            }
            pairArr[3] = TuplesKt.to("trending_topic_name", title);
            HashMap<String, String> mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            MobParams mobParams = this.g;
            if (mobParams != null && (extraMob = mobParams.getExtraMob()) != null) {
                mapHashMapOf.putAll(extraMob);
            }
            Aweme aweme4 = this.d;
            if (aweme4 == null || (author2 = aweme4.getAuthor()) == null) {
                return;
            }
            if (ModelExtKt.LJII(author2)) {
                Fragment fragment = this.e;
                if (fragment == null || (iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class))) == null) {
                    return;
                }
                Aweme aweme5 = this.d;
                if (aweme5 != null) {
                    author3 = aweme5.getAuthor();
                }
                iTeenProfileService.LJFF(1, aweme5, author3, "follow_guide_button", fragment, "teen_feed_guide_follow_button");
                return;
            }
            ITeenProfileService iTeenProfileService2 = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
            if (iTeenProfileService2 != null) {
                Aweme aweme6 = this.d;
                if (aweme6 != null) {
                    author4 = aweme6.getAuthor();
                }
                disposableLJIIIZ = iTeenProfileService2.LJIIIZ(aweme6, author4, mapHashMapOf, "teen_feed_guide_follow_button", aConsumerS92S0100000_4, aConsumerS92S0100000_42);
            }
            this.f1290m = disposableLJIIIZ;
        }
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("on_play_progress_change", this, false);
        c1318760kJT.al1("on_play_completed", this, false);
        c1318760kJT.al1("photos_loop_times", this, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002e  */
    @Override // X.AbstractC1309630k4k
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(X.C1309640k4l r4) {
        /*
            r3 = this;
            super.LJII(r4)
            if (r4 == 0) goto L30
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LIZ
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            r2 = 0
            if (r0 == 0) goto L2e
            int r1 = r0.getMinorSubscribeStatus()
            r0 = 1
            if (r1 != r0) goto L2e
        L17:
            r3.LJIIZILJ(r0, r2)
            r3.n = r2
            r3.o = r2
            r0 = 0
            r3.u = r0
            android.widget.FrameLayout r1 = r3.p
            if (r1 == 0) goto L2b
            r0 = 8
            r1.setVisibility(r0)
        L2b:
            r3.f1291t = r2
            return
        L2e:
            r0 = 0
            goto L17
        L30:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2200908d2.LJII(X.0k4l):void");
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        if (view instanceof FrameLayout) {
            EventBusWrapper.register(this);
            ViewGroup viewGroup = (ViewGroup) view;
            View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.__res_0x7f0d365a, (ViewGroup) null);
            this.p = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z3f);
            DmtTextView dmtTextView = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.z_9_res_0x7f0aaaf2);
            this.q = dmtTextView;
            if (dmtTextView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS42S0100000_4(this, 545));
            }
            viewGroup.addView(viewInflate);
        }
    }

    public final void LJIILJJIL(int i) {
        User author;
        String uid;
        if (!this.n && !this.f1291t && i == 3 && SubscribeGuideHelper.LIZ(this.d)) {
            LJIILL();
            this.n = true;
            LJIILIIL();
            Aweme aweme = this.d;
            if (aweme != null && (author = aweme.getAuthor()) != null && (uid = author.getUid()) != null) {
                SubscribeGuideHelper.LIZ.add(uid);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeGuideEvent(SubscribeGuideEvent event) {
        String aid;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.j == 0) {
            String aid2 = event.getAid();
            Aweme aweme = this.d;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid2, aid)) {
                this.f1291t = true;
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onFollowSubscribeEvent(FollowSubscribeGuideEvent event) {
        String aid;
        User author;
        String uid;
        Intrinsics.checkNotNullParameter(event, "event");
        String aid2 = event.getAid();
        Aweme aweme = this.d;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid2, aid) && event.isThirdVideo() && TeenPanelType.Companion.isAuthorWorks(this.j) && !this.f1291t && SubscribeGuideHelper.LIZ(this.d) && !this.l) {
            LJIILL();
            LJIILIIL();
            Aweme aweme2 = this.d;
            if (aweme2 != null && (author = aweme2.getAuthor()) != null && (uid = author.getUid()) != null) {
                SubscribeGuideHelper.LIZ.add(uid);
            }
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSubscribeEvent(SubscribeAndBlockEvent event) {
        String uid;
        User author;
        Intrinsics.checkNotNullParameter(event, "event");
        String uid2 = event.getUid();
        Aweme aweme = this.d;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            uid = author.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid2, uid) && this.l != event.getSubscribe()) {
            if (!Intrinsics.areEqual(event.getSubscribeScenesType(), "teen_feed_follow_icon") && !Intrinsics.areEqual(event.getSubscribeScenesType(), "teen_feed_guide_follow_button")) {
                LJIIZILJ(event.getSubscribe(), false);
            } else {
                LJIIZILJ(event.getSubscribe(), true);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        boolean z;
        Aweme aweme;
        Video video;
        User author;
        String uid;
        List<ImageUrlStruct> list;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            int iHashCode = str.hashCode();
            Object obj2 = null;
            if (iHashCode != -1922709399) {
                if (iHashCode != -1121670825) {
                    if (iHashCode == 1293554016 && str.equals("on_play_completed")) {
                        this.s = this.r;
                        this.o++;
                        return;
                    }
                    return;
                }
                if (!str.equals("on_play_progress_change")) {
                    return;
                }
                Object obj3 = c09bc.LIZIZ;
                if (obj3 != null) {
                    obj2 = obj3;
                }
                Long l = (Long) obj2;
                if (l == null) {
                    return;
                }
                long jLongValue = l.longValue();
                this.r = jLongValue;
                if (this.j == 3 || this.l) {
                    return;
                }
                Aweme aweme2 = this.d;
                if (aweme2 != null && aweme2.getAwemeType() == 68) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    Aweme aweme3 = this.d;
                    if (aweme3 == null || (list = aweme3.images) == null || list.size() != 1) {
                        return;
                    }
                    long j = this.u;
                    if (j < jLongValue) {
                        this.u = jLongValue;
                    } else {
                        long j2 = this.s;
                        if (j2 > 0) {
                            long j3 = jLongValue - (j % j2);
                            if (j3 > 0) {
                                this.u = j + j3;
                            }
                        }
                    }
                    LJIILJJIL(((int) this.u) / ReportExperiment.REPORT_RANDOM_MAX);
                    return;
                }
                if (this.r >= this.s || (aweme = this.d) == null || (video = aweme.getVideo()) == null) {
                    return;
                }
                int duration = video.getDuration();
                if (this.n || this.f1291t || this.o != 3 || jLongValue < duration * 0.0f || !SubscribeGuideHelper.LIZ(this.d)) {
                    return;
                }
                LJIILL();
                this.s = 0L;
                this.n = true;
                LJIILIIL();
                Aweme aweme4 = this.d;
                if (aweme4 == null || (author = aweme4.getAuthor()) == null || (uid = author.getUid()) == null) {
                    return;
                }
                SubscribeGuideHelper.LIZ.add(uid);
                return;
            }
            if (!str.equals("photos_loop_times")) {
                return;
            }
            Object obj4 = c09bc.LIZIZ;
            if (obj4 != null) {
                obj2 = obj4;
            }
            Integer num = (Integer) obj2;
            if (num == null) {
                return;
            }
            int iIntValue = num.intValue();
            if (this.j == 3 || this.l) {
                return;
            }
            LJIILJJIL(iIntValue);
        }
    }

    public final void LJIIZILJ(boolean z, boolean z2) {
        ViewGroup.LayoutParams layoutParams;
        if (this.j == 3) {
            return;
        }
        this.l = z;
        if (z) {
            if (z2) {
                DmtTextView dmtTextView = this.q;
                if (dmtTextView != null) {
                    dmtTextView.setBackground(UiExtKt.LJIIIZ(R.drawable.__res_0x7f085dfd));
                }
                DmtTextView dmtTextView2 = this.q;
                if (dmtTextView2 != null) {
                    dmtTextView2.setText(UiExtKt.LJIILJJIL(R.string.__res_0x7f118802));
                }
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(UnitUtils.dp2px(46), 0);
                valueAnimatorOfInt.setDuration(300L);
                valueAnimatorOfInt.setStartDelay(600L);
                FrameLayout frameLayout = this.p;
                if (frameLayout != null) {
                    layoutParams = frameLayout.getLayoutParams();
                } else {
                    layoutParams = null;
                }
                valueAnimatorOfInt.addUpdateListener(new AUListenerS211S0200000_4(this, layoutParams, 26));
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.07kf
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        super.onAnimationEnd(animation);
                        FrameLayout frameLayout2 = this.a.p;
                        if (frameLayout2 != null) {
                            frameLayout2.setVisibility(8);
                        }
                    }
                });
                valueAnimatorOfInt.start();
                return;
            }
            FrameLayout frameLayout2 = this.p;
            if (frameLayout2 == null) {
                return;
            }
            frameLayout2.setVisibility(8);
            return;
        }
        DmtTextView dmtTextView3 = this.q;
        if (dmtTextView3 != null) {
            dmtTextView3.setBackground(UiExtKt.LJIIIZ(R.drawable.__res_0x7f085df9));
        }
        DmtTextView dmtTextView4 = this.q;
        if (dmtTextView4 == null) {
            return;
        }
        C2190108bI.LIZ(dmtTextView4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2200908d2(Context mContext, int i, View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.j = i;
        this.k = mContext;
    }
}
