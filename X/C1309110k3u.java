package X;

import Y.ACListenerS40S0200000_28;
import android.animation.Animator;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.TeenHotSpot;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0k3u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1309110k3u extends AbstractC1309630k4k implements Observer<C09BC> {
    public LottieAnimationView j;
    public DmtTextView k;
    public final /* synthetic */ C1309120k3v l;

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        EventBusWrapper.unregister(this);
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:50:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIZILJ() {
        /*
            r5 = this;
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            r3 = 1
            r1 = 0
            if (r0 == 0) goto Ld
            boolean r0 = r0.isAnimating()
            if (r0 != r3) goto Ld
            return
        Ld:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.d
            if (r0 == 0) goto L78
            int r0 = r0.teenCollectStatus
            if (r0 != r3) goto L78
        L15:
            r2 = 34
            if (r3 == 0) goto L5b
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            if (r0 == 0) goto L20
            r0.setMinAndMaxFrame(r2, r2)
        L20:
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            if (r0 == 0) goto L27
            r0.setFrame(r2)
        L27:
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            if (r0 == 0) goto L2e
            r0.invalidate()
        L2e:
            com.airbnb.lottie.LottieAnimationView r1 = r5.j
            if (r1 == 0) goto L37
            r0 = 60
            r1.setMinAndMaxFrame(r2, r0)
        L37:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r5.d
            r3 = 0
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
            if (r0 == 0) goto L57
            long r1 = r0.getCollectCount()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L59
        L4b:
            com.bytedance.ies.dmt.ui.widget.DmtTextView r1 = r5.k
            if (r1 == 0) goto L56
            java.lang.String r0 = r5.LJIILJJIL(r3)
            r1.setText(r0)
        L56:
            return
        L57:
            r1 = 0
        L59:
            r3 = r1
            goto L4b
        L5b:
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            if (r0 == 0) goto L62
            r0.setMinAndMaxFrame(r1, r1)
        L62:
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            if (r0 == 0) goto L69
            r0.setFrame(r1)
        L69:
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            if (r0 == 0) goto L70
            r0.invalidate()
        L70:
            com.airbnb.lottie.LottieAnimationView r0 = r5.j
            if (r0 == 0) goto L37
            r0.setMinAndMaxFrame(r1, r2)
            goto L37
        L78:
            r3 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1309110k3u.LJIIZILJ():void");
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    @Override // X.AbstractC1309630k4k
    public final void LJII(C1309640k4l c1309640k4l) {
        super.LJII(c1309640k4l);
        LJIIZILJ();
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("collect_aweme", this, false);
    }

    public final void LJIILLIIL(int i) {
        if (!ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return;
        }
        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), this.b.getString(i)).show();
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        EventBusWrapper.register(this);
        if (view instanceof ViewGroup) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d5n);
            this.j = lottieAnimationView;
            if (lottieAnimationView != null) {
                lottieAnimationView.setImageAssetsFolder("images");
                lottieAnimationView.setAnimation("teen_feed_collect_lottie.json");
                lottieAnimationView.addAnimatorListener(new Animator.AnimatorListener() { // from class: X.0k3w
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.LJIIZILJ();
                    }
                });
            }
            this.k = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._1yo_res_0x7f0ab5a3);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, new ACListenerS40S0200000_28(this, this.l, 27));
        }
    }

    public final void LJIILIIL(boolean z) {
        long collectCount;
        long j;
        AwemeStatistics statistics;
        Aweme aweme = this.d;
        long j2 = 0;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            collectCount = statistics.getCollectCount();
        } else {
            collectCount = 0;
        }
        if (z) {
            j = collectCount + 1;
        } else {
            j = collectCount - 1;
        }
        if (j >= 0) {
            j2 = j;
        }
        DmtTextView dmtTextView = this.k;
        if (dmtTextView != null) {
            dmtTextView.setText(LJIILJJIL(j2));
        }
    }

    public final String LJIILJJIL(long j) {
        if (C1308570k32.LIZIZ(this.d)) {
            return this.b.getString(R.string.__res_0x7f118867);
        }
        if (j <= 0) {
            return this.b.getString(R.string.__res_0x7f118867);
        }
        return C874400YBv.LIZ(j);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onChangeCollectEvent(C1305070jxO event) {
        String aid;
        String aid2;
        AwemeStatistics statistics;
        long collectCount;
        AwemeStatistics statistics2;
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = this.d;
        Integer numValueOf = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        Aweme aweme2 = event.LIZ;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        if (TextUtils.equals(aid, aid2)) {
            Aweme aweme3 = this.d;
            if (aweme3 != null) {
                Aweme aweme4 = event.LIZ;
                if (aweme4 != null) {
                    numValueOf = Integer.valueOf(aweme4.teenCollectStatus);
                }
                Intrinsics.checkNotNull(numValueOf);
                aweme3.teenCollectStatus = numValueOf.intValue();
            }
            Aweme aweme5 = this.d;
            if (aweme5 != null && (statistics = aweme5.getStatistics()) != null) {
                Aweme aweme6 = event.LIZ;
                if (aweme6 != null && (statistics2 = aweme6.getStatistics()) != null) {
                    collectCount = statistics2.getCollectCount();
                } else {
                    collectCount = 0;
                }
                statistics.setCollectCount(collectCount);
            }
            LJIIZILJ();
        }
    }

    public final void LJIILL(String str) {
        HashMap<String, String> extraMob;
        String aid;
        String authorUid;
        String requestId;
        String requestId2;
        String requestId3;
        Object obj;
        String hotId;
        String title;
        Integer numValueOf;
        HashMap<String, String> mobParams;
        User author;
        TeenHotSpot teenHotSpot;
        TeenHotSpot teenHotSpot2;
        C1298460jmj c1298460jmj = C1298460jmj.LIZ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MobParams mobParams2 = this.g;
        String str2 = null;
        if (mobParams2 != null) {
            extraMob = mobParams2.getExtraMob();
        } else {
            extraMob = null;
        }
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) extraMob);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_feed_favourite_button");
        Aweme aweme = this.d;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        Aweme aweme2 = this.d;
        if (aweme2 != null) {
            authorUid = aweme2.getAuthorUid();
        } else {
            authorUid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
        Aweme aweme3 = this.d;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("impr_id", requestId);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme4 = this.d;
        if (aweme4 != null) {
            requestId2 = aweme4.getRequestId();
        } else {
            requestId2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LJFF(requestId2));
        Aweme aweme5 = this.d;
        if (aweme5 != null) {
            requestId3 = aweme5.getRequestId();
        } else {
            requestId3 = null;
        }
        eventMapBuilderNewBuilder.appendParam("request_id", requestId3);
        int minorSubscribeStatus = 0;
        if (this.l.i) {
            obj = ProfileManager.VERSION;
        } else {
            obj = 0;
        }
        eventMapBuilderNewBuilder.appendParam("is_landscape", obj);
        eventMapBuilderNewBuilder.appendParam("token_type", UGCMonitor.TYPE_VIDEO);
        Aweme aweme6 = this.d;
        if (aweme6 != null && (teenHotSpot2 = aweme6.teenHotSpot) != null) {
            hotId = teenHotSpot2.getHotId();
        } else {
            hotId = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_id", hotId);
        Aweme aweme7 = this.d;
        if (aweme7 != null && (teenHotSpot = aweme7.teenHotSpot) != null) {
            title = teenHotSpot.getTitle();
        } else {
            title = null;
        }
        eventMapBuilderNewBuilder.appendParam("trending_topic_name", title);
        Aweme aweme8 = this.d;
        if (aweme8 != null && (author = aweme8.getAuthor()) != null) {
            minorSubscribeStatus = author.getMinorSubscribeStatus();
        }
        eventMapBuilderNewBuilder.appendParam("if_follow", String.valueOf(minorSubscribeStatus));
        eventMapBuilderNewBuilder.appendParam("is_fullscreen", ProfileManager.VERSION);
        Aweme aweme9 = this.d;
        if (aweme9 != null) {
            numValueOf = Integer.valueOf(aweme9.getAwemeType());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf);
        Aweme aweme10 = this.d;
        if (aweme10 != null && (mobParams = aweme10.getMobParams()) != null) {
            str2 = mobParams.get("inner_rank");
        }
        eventMapBuilderNewBuilder.appendParam("inner_rank", str2);
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        c1298460jmj.onEvent(str, mapBuilder);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1309110k3u(View view, C1309120k3v c1309120k3v) {
        super(view);
        this.l = c1309120k3v;
    }
}
