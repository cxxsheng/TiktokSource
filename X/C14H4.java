package X;

import Y.AObserverS270S0100000_40;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.aweme.LiveAppointmentDetail;
import io.reactivex.disposables.Disposable;
import java.util.Arrays;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.14H4, reason: invalid class name */
/* loaded from: classes36.dex */
public abstract class C14H4 extends AbstractC1076190e0E {
    public static final /* synthetic */ int K = 0;
    public Disposable E;

    /* renamed from: J, reason: collision with root package name */
    public boolean f4148J;
    public final String r = "live_appointment";
    public final String s = "FEED_LIVE_RESERVE_BOTTOM_MODULE_KEVAKEY";

    /* renamed from: t, reason: collision with root package name */
    public final String f4149t = "FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK";
    public final String u = "FEED_LIVE_RESERVE_BOTTOM_MODULE_NOT_CLICK_AWEME";
    public final String v = "FEED_LIVE_RESERVE_BOTTOM_MODULE_DONT_SHOW";
    public final long w = 300;
    public final float x = 36.0f;
    public String y = "";
    public final long z = 1;
    public final long A = 2;
    public final int B = 1;
    public final int C = 2;
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 128));
    public final Lazy F = FeedDescExternalKt.LIZLLL(new ALambdaS871S0100000_40(this, 129));
    public final Lazy G = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 271));
    public final Lazy H = FeedDescExternalKt.LIZLLL(new ALambdaS871S0100000_40(this, 130));
    public final Lazy I = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 270));

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        View viewLJJJZ = LJJJZ();
        if (viewLJJJZ != null) {
            TimonTransmit.android_view_View_post(viewLJJJZ, new Runnable() { // from class: X.08EX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJJJZ2 = this.a.LJJJZ();
                    if (viewLJJJZ2 != null) {
                        viewLJJJZ2.setVisibility(8);
                    }
                }
            });
        }
    }

    public final Keva LJJJLIIL() {
        return (Keva) this.D.getValue();
    }

    public final TextView LJJJLL() {
        return (TextView) this.I.getValue();
    }

    public final View LJJJZ() {
        return (View) this.F.getValue();
    }

    public final LiveAppointmentDetail LJJL() {
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            return awemeLJJIJLIJ.liveAppointmentInfo;
        }
        return null;
    }

    public final void LJJJJLL() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(this.w);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 83));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08EW
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(animation, "animation");
                View viewLJJJZ = this.a.LJJJZ();
                if (viewLJJJZ != null) {
                    viewLJJJZ.setVisibility(8);
                }
                View viewLJJJZ2 = this.a.LJJJZ();
                if (viewLJJJZ2 != null) {
                    layoutParams = viewLJJJZ2.getLayoutParams();
                    if (layoutParams != null) {
                        layoutParams.height = (int) UIUtils.dip2Px(this.a.getQContext().context(), this.a.x);
                    }
                } else {
                    layoutParams = null;
                }
                View viewLJJJZ3 = this.a.LJJJZ();
                if (viewLJJJZ3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewLJJJZ3, layoutParams);
                }
            }
        });
        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.ih2);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        asyncQueryLJIIJ.LJJIFFI(valueAnimatorOfFloat);
    }

    public final void LJJLIIIIJ() {
        String str = this.r;
        if (str != null) {
            Lazy lazy = BottomActionTracker.LIZ;
            BottomActionTracker.LIZIZ(str, LJJIZ().getAweme(), LJJIZ().getEventType(), "btn", null, null, false, false, null);
        }
    }

    public final Boolean LJJJJLI() {
        long j;
        String str;
        Context contextP;
        String nickname;
        String uid;
        User author;
        User author2;
        LiveAppointmentDetail liveAppointmentDetailLJJL = LJJL();
        if (liveAppointmentDetailLJJL != null) {
            long j2 = liveAppointmentDetailLJJL.liveStartTime;
            LiveAppointmentDetail liveAppointmentDetailLJJL2 = LJJL();
            if (liveAppointmentDetailLJJL2 != null) {
                j = liveAppointmentDetailLJJL2.type;
            } else {
                j = 0;
            }
            if (j == this.z) {
                str = "video_button_appoint";
            } else if (j == this.A) {
                str = "video_button_auto";
            } else {
                str = "";
            }
            C20841816aL c20841816aLLLD = LiveOuterService.LLLLLLIL().LLD();
            InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
            Long lValueOf = null;
            if (interfaceC1659530tB6 != null) {
                contextP = interfaceC1659530tB6.getContextP();
            } else {
                contextP = null;
            }
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ == null || (author2 = awemeLJJIJLIJ.getAuthor()) == null || (nickname = author2.getNickname()) == null) {
                nickname = "用户";
            }
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (author = awemeLJJIJLIJ2.getAuthor()) != null) {
                uid = author.getUid();
            } else {
                uid = null;
            }
            String strValueOf = String.valueOf(uid);
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("enter_from_merge", this.y);
            pairArr[1] = TuplesKt.to("enter_method", str);
            LiveAppointmentDetail liveAppointmentDetailLJJL3 = LJJL();
            if (liveAppointmentDetailLJJL3 != null) {
                lValueOf = Long.valueOf(liveAppointmentDetailLJJL3.appointmentId);
            }
            pairArr[2] = TuplesKt.to("appointment_id", String.valueOf(lValueOf));
            return Boolean.valueOf(c20841816aLLLD.LIZ(contextP, j2, strValueOf, nickname, MapsKt__MapsKt.mutableMapOf(pairArr)));
        }
        return Boolean.FALSE;
    }

    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    public boolean handleModuleVisibility(int i) {
        if (i == 0) {
            LJJLIIIJ(false);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        ((FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment)).b.observe(fragment, new AObserverS270S0100000_40(this, 8));
    }

    public final void LJJLIIIJ(boolean z) {
        View viewLJJJZ;
        if (this.r != null && this.f4148J && hasBind()) {
            if (!z || ((viewLJJJZ = LJJJZ()) != null && viewLJJJZ.getVisibility() == 0)) {
                this.f4148J = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL(this.r, LJJIZ().getAweme(), LJJIZ().getEventType(), null, null, false, null);
            }
        }
    }

    public final String LJJJJZ(Long l) {
        if (l != null) {
            l.longValue();
            if (l.longValue() < ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                return l.toString();
            }
            StringBuilder sb = StringBuilderCache.get();
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(l.longValue() / 10000.0f)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            sb.append(str);
            sb.append(" 万");
            return StringBuilderCache.release(sb);
        }
        return "0";
    }

    public final void LJJLI(boolean z) {
        String str;
        long j;
        String str2;
        String uid;
        String uid2;
        String aid;
        String str3;
        User author;
        User author2;
        if (z) {
            str = "livesdk_live_announce_card_click";
        } else {
            str = "livesdk_live_announce_card_show";
        }
        LiveAppointmentDetail liveAppointmentDetailLJJL = LJJL();
        if (liveAppointmentDetailLJJL != null) {
            j = liveAppointmentDetailLJJL.type;
        } else {
            j = 0;
        }
        if (j == this.z) {
            str2 = "video_button_appoint";
        } else if (j == this.A) {
            str2 = "video_button_auto";
        } else {
            str2 = "";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        String string = null;
        if (awemeLJJIJLIJ != null && (author2 = awemeLJJIJLIJ.getAuthor()) != null) {
            uid = author2.getUid();
        } else {
            uid = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (author = awemeLJJIJLIJ2.getAuthor()) != null) {
            uid2 = author.getUid();
        } else {
            uid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", uid2);
        eventMapBuilderNewBuilder.appendParam("is_anchor", C2125008Eb.LIZ(LJJIJLIJ()) ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("enter_from", this.y);
        eventMapBuilderNewBuilder.appendParam("enter_from_merge", this.y);
        eventMapBuilderNewBuilder.appendParam("enter_method", str2);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null) {
            aid = awemeLJJIJLIJ3.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("video_id", aid);
        eventMapBuilderNewBuilder.appendParam("announce_type", "single");
        LiveAppointmentDetail liveAppointmentDetailLJJL2 = LJJL();
        if (liveAppointmentDetailLJJL2 != null) {
            string = Long.valueOf(liveAppointmentDetailLJJL2.appointmentId).toString();
        }
        eventMapBuilderNewBuilder.appendParam("appointment_id", string);
        LiveAppointmentDetail liveAppointmentDetailLJJL3 = LJJL();
        if (liveAppointmentDetailLJJL3 != null && liveAppointmentDetailLJJL3.status == 0) {
            str3 = "not_booking";
        } else {
            str3 = "booking";
        }
        eventMapBuilderNewBuilder.appendParam("booking_status", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.AbsFeedLiveReserveBottomPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.AbsFeedLiveReserveBottomPresenter", "mobLiveReserve", "(Z)V", "0");
    }

    @Override // X.AbstractC1076190e0E, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QIMust
    public final void mustBind(QModel qModel, QUIManager qUIManager) {
        super.mustBind(qModel, qUIManager);
        if (qModel instanceof VideoItemParams) {
            String eventType = ((VideoItemParams) qModel).getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            this.y = eventType;
            this.q.LIZ = true;
        }
    }
}
