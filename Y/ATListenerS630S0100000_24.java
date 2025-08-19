package Y;

import X.C0HHR;
import X.C0O3W;
import X.C1033870cty;
import X.C1035290cwG;
import X.C1035300cwH;
import X.C1035680cwt;
import X.C1037960d0Z;
import X.C1038260d13;
import X.C1038390d1G;
import X.C1039500d33;
import X.C1039670d3K;
import X.C1039820d3Z;
import X.C1040510d4g;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1042300d7Z;
import X.C1043750d9u;
import X.C1043910dAA;
import X.C1044620dBJ;
import X.C1051990dNC;
import X.C1053310dPK;
import X.C1064550dhS;
import X.C1065910dje;
import X.C1065920djf;
import X.C1068210dnM;
import X.C1068390dne;
import X.C1071660dsv;
import X.C1079570e5g;
import X.C1079610e5k;
import X.C1079640e5n;
import X.C644350P9a;
import X.InterfaceC1051350dMA;
import X.InterfaceC1057950dWo;
import X.InterfaceC1076600e0t;
import android.app.Activity;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.gestureguide.DuxGuestureGuideLottieAnimationView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.ui.ClickUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.bar.CmtEditPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.comment.FastCommentPresenter2;
import com.bytedance.lottie.LottieAnimationView;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.FoldableViewComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoCommengLongPanelConfig;
import com.ss.android.ugc.aweme.comment.audiocomment.CommentAudioWaveProgress;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.model.CommentReplyButtonStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.diggbury.view.BuryView2;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForCommentMerge;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForSearchParamTracker;
import com.ss.android.ugc.aweme.feed.share.long_click.FeedQuickSharePopupWindow;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.RecallableMessageButtonNoPlane;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.layout.RecallableMessageButtonWithPlane;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes18.dex */
public class ATListenerS630S0100000_24 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            case 7:
                return onTouch$7(this, view, motionEvent);
            case 8:
                return onTouch$8(this, view, motionEvent);
            case 9:
                return onTouch$9(this, view, motionEvent);
            case 10:
                return onTouch$10(this, view, motionEvent);
            case 11:
                return onTouch$11(this, view, motionEvent);
            case 12:
                return onTouch$12(this, view, motionEvent);
            case 13:
                return onTouch$13(this, view, motionEvent);
            case 14:
                return onTouch$14(this, view, motionEvent);
            case 15:
                return onTouch$15(this, view, motionEvent);
            case 16:
                return onTouch$16(this, view, motionEvent);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return onTouch$17(this, view, motionEvent);
            case 18:
                return onTouch$18(this, view, motionEvent);
            case 19:
                return onTouch$19(this, view, motionEvent);
            case 20:
                return onTouch$20(this, view, motionEvent);
            case 21:
                return onTouch$21(this, view, motionEvent);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return onTouch$22(this, view, motionEvent);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return onTouch$23(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS630S0100000_24(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$12(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        return ((GestureDetector) aTListenerS630S0100000_24.l0).onTouchEvent(motionEvent);
    }

    public static final boolean onTouch$14(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        return ((InterfaceC1057950dWo) aTListenerS630S0100000_24.l0).dQ0(true, view, motionEvent);
    }

    public static final boolean onTouch$21(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        return ((InterfaceC1057950dWo) aTListenerS630S0100000_24.l0).dQ0(true, view, motionEvent);
    }

    public ATListenerS630S0100000_24(ImageCommentComponent imageCommentComponent, String str, int i) {
        this.$t = i;
        this.l0 = imageCommentComponent;
    }

    public static final boolean onTouch$0(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            LottieAnimationView lottieAnimationView = ((C1065920djf) aTListenerS630S0100000_24.l0).f;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
                return true;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            DuxGuestureGuideLottieAnimationView duxGuestureGuideLottieAnimationView = ((C1064550dhS) aTListenerS630S0100000_24.l0).f;
            if (duxGuestureGuideLottieAnimationView != null) {
                duxGuestureGuideLottieAnimationView.cancelAnimation();
                return true;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$10(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        C1042300d7Z c1042300d7Z;
        C1043750d9u c1043750d9u;
        MutableLiveData<CommentReplyButtonStruct> mutableLiveData;
        if (motionEvent.getAction() == 0 && (c1043750d9u = (c1042300d7Z = (C1042300d7Z) aTListenerS630S0100000_24.l0).o) != null && (mutableLiveData = c1043750d9u.l) != null) {
            mutableLiveData.setValue(c1042300d7Z.f2840m);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$15(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        FeedQuickSharePopupWindow feedQuickSharePopupWindow = (FeedQuickSharePopupWindow) aTListenerS630S0100000_24.l0;
        feedQuickSharePopupWindow.getClass();
        FeedQuickSharePopupWindow.LIZ(feedQuickSharePopupWindow);
        View view2 = feedQuickSharePopupWindow.c;
        if (view2 != null) {
            view2.requestLayout();
            return true;
        }
        return true;
    }

    public static final boolean onTouch$2(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            LottieAnimationView lottieAnimationView = ((C1065910dje) aTListenerS630S0100000_24.l0).f;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
                return true;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$20(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            C1068390dne c1068390dne = ((C1068210dnM) aTListenerS630S0100000_24.l0).c;
            if (c1068390dne == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                c1068390dne = null;
            }
            c1068390dne.h = "click_text_bar";
            return false;
        }
        return false;
    }

    public static final boolean onTouch$23(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            LottieAnimationView lottieAnimationView = (LottieAnimationView) aTListenerS630S0100000_24.l0;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
                return true;
            }
            return true;
        }
        return false;
    }

    public static final boolean onTouch$3(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((CmtEditPresenter) aTListenerS630S0100000_24.l0).LJJJJ().y = "click_text_bar";
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            ((FastCommentPresenter2) aTListenerS630S0100000_24.l0).LJJJIL().y = "click_top_text_bar";
            return false;
        }
        return false;
    }

    public static final boolean onTouch$17(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        TextView textView;
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            ((RecallableMessageButtonNoPlane) aTListenerS630S0100000_24.l0).LJ();
            return false;
        }
        if (((RecallableMessageButtonNoPlane) aTListenerS630S0100000_24.l0).getMMessageButtonCurrentState() == 2 || (textView = ((RecallableMessageButtonNoPlane) aTListenerS630S0100000_24.l0).l) == null) {
            return false;
        }
        textView.setAlpha(0.75f);
        textView.getBackground().setAlpha(BuildConfig.VERSION_CODE);
        return false;
    }

    public static final boolean onTouch$18(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1079640e5n c1079640e5n = (C1079640e5n) aTListenerS630S0100000_24.l0;
            c1079640e5n.h2(c1079640e5n.b, false);
            return false;
        }
        C1079640e5n c1079640e5n2 = (C1079640e5n) aTListenerS630S0100000_24.l0;
        c1079640e5n2.h2(c1079640e5n2.b, true);
        return false;
    }

    public static final boolean onTouch$19(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        String str;
        if (motionEvent.getAction() == 0) {
            C1068390dne c1068390dne = ((SearchAiOriginalCommentModule) aTListenerS630S0100000_24.l0).f12016t;
            if (c1068390dne == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                c1068390dne = null;
            }
            if (Intrinsics.areEqual(((SearchAiOriginalCommentModule) aTListenerS630S0100000_24.l0).q, Boolean.TRUE)) {
                str = "click_zero_comment_text_bar";
            } else {
                str = "click_top_text_bar";
            }
            c1068390dne.h = str;
            return false;
        }
        return false;
    }

    public static final boolean onTouch$22(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1079570e5g c1079570e5g = (C1079570e5g) aTListenerS630S0100000_24.l0;
            c1079570e5g.h2(c1079570e5g.b, false);
            return false;
        }
        C1079570e5g c1079570e5g2 = (C1079570e5g) aTListenerS630S0100000_24.l0;
        c1079570e5g2.h2(c1079570e5g2.b, true);
        return false;
    }

    public static final boolean onTouch$4(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        String str;
        if (motionEvent.getAction() == 0) {
            C1071660dsv c1071660dsvLJJJIL = ((FastCommentPresenter) aTListenerS630S0100000_24.l0).LJJJIL();
            if (Intrinsics.areEqual(((FastCommentPresenter) aTListenerS630S0100000_24.l0).o, Boolean.TRUE)) {
                str = "click_zero_comment_text_bar";
            } else {
                str = "click_top_text_bar";
            }
            c1071660dsvLJJJIL.y = str;
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        View.OnTouchListener onTouchListener = (View.OnTouchListener) aTListenerS630S0100000_24.l0;
        if (onTouchListener != null) {
            onTouchListener.onTouch(view, motionEvent);
        }
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(40L).start();
            return false;
        }
        view.setScaleX(0.8f);
        view.setScaleY(0.8f);
        return false;
    }

    public static final boolean onTouch$7(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1 && action != 3) {
                return false;
            }
            C1079610e5k c1079610e5k = (C1079610e5k) aTListenerS630S0100000_24.l0;
            c1079610e5k.h2(c1079610e5k.a, false);
            return false;
        }
        C1079610e5k c1079610e5k2 = (C1079610e5k) aTListenerS630S0100000_24.l0;
        c1079610e5k2.h2(c1079610e5k2.a, true);
        return false;
    }

    public static final boolean onTouch$13(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        Comment comment;
        BravoCommengLongPanelConfig bravoLongPanelConfig;
        if (view == null || motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                C1040510d4g c1040510d4g = (C1040510d4g) aTListenerS630S0100000_24.l0;
                if (c1040510d4g.q <= 0 || c1040510d4g.r == null) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1040510d4g c1040510d4g2 = (C1040510d4g) aTListenerS630S0100000_24.l0;
                if (jCurrentTimeMillis - c1040510d4g2.q < 500 && !ClickUtils.LIZ.isDoubleClick(view, 500L) && (comment = c1040510d4g2.r) != null) {
                    RemoteImageView remoteImageView = c1040510d4g2.e;
                    VideoCommentPageParam videoCommentPageParam = ((C1035300cwH) c1040510d4g2.a.bl1()).LIZJ;
                    if (videoCommentPageParam != null) {
                        bravoLongPanelConfig = videoCommentPageParam.getBravoLongPanelConfig();
                    } else {
                        bravoLongPanelConfig = null;
                    }
                    C1051990dNC.LIZ(view, comment, 0, remoteImageView, bravoLongPanelConfig);
                }
            }
            return true;
        }
        ((C1040510d4g) aTListenerS630S0100000_24.l0).q = System.currentTimeMillis();
        return true;
    }

    public static final boolean onTouch$16(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    RecallableMessageButtonWithPlane recallableMessageButtonWithPlane = (RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0;
                    TextView textView = recallableMessageButtonWithPlane.f10116m;
                    if (textView != null && recallableMessageButtonWithPlane.getVisibility() == 0) {
                        textView.setAlpha(1.0f);
                        textView.getBackground().setAlpha(255);
                    }
                    ((RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0).setBackgroundColor(0);
                }
            } else if (((RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0).getMMessageButtonCurrentState() != 2) {
                ((RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0).setBackgroundColor(0);
                view.performClick();
                return true;
            }
        } else if (((RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0).getMMessageButtonCurrentState() == 1) {
            TextView textView2 = ((RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0).f10116m;
            if (textView2 != null) {
                textView2.setAlpha(0.75f);
                textView2.getBackground().setAlpha(BuildConfig.VERSION_CODE);
                return true;
            }
        } else if (((RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0).getMMessageButtonCurrentState() == 0) {
            RecallableMessageButtonWithPlane recallableMessageButtonWithPlane2 = (RecallableMessageButtonWithPlane) aTListenerS630S0100000_24.l0;
            recallableMessageButtonWithPlane2.setBackgroundResource(recallableMessageButtonWithPlane2.getMOnPressBackgroundResId());
            return true;
        }
        return true;
    }

    public static final boolean onTouch$11(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        InterfaceC1076600e0t listener = ((CommentAudioWaveProgress) aTListenerS630S0100000_24.l0).getListener();
        boolean z = true;
        if (listener == null || !listener.LJII() || view == null || motionEvent == null) {
            return false;
        }
        CommentAudioWaveProgress commentAudioWaveProgress = (CommentAudioWaveProgress) aTListenerS630S0100000_24.l0;
        commentAudioWaveProgress.getClass();
        if (motionEvent.getAction() == 0) {
            view.getParent().requestDisallowInterceptTouchEvent(true);
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(commentAudioWaveProgress, iArr);
            int i = iArr[0];
            commentAudioWaveProgress.w = i;
            commentAudioWaveProgress.y = iArr[1];
            commentAudioWaveProgress.x = i + commentAudioWaveProgress.getWidth();
            commentAudioWaveProgress.z = commentAudioWaveProgress.y + commentAudioWaveProgress.getHeight();
            if (motionEvent.getRawX() < commentAudioWaveProgress.w || motionEvent.getRawX() > commentAudioWaveProgress.x || motionEvent.getRawY() > commentAudioWaveProgress.z || motionEvent.getRawY() < commentAudioWaveProgress.y) {
                z = false;
            }
            commentAudioWaveProgress.v = z;
            if (z) {
                commentAudioWaveProgress.f8958t = motionEvent.getRawX();
                motionEvent.getRawY();
                System.currentTimeMillis();
                commentAudioWaveProgress.u = false;
            } else {
                commentAudioWaveProgress.f8958t = 0.0f;
                commentAudioWaveProgress.v = false;
                commentAudioWaveProgress.u = false;
            }
            return commentAudioWaveProgress.v;
        }
        if (!commentAudioWaveProgress.v) {
            return false;
        }
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action != 2) {
                if (action != 3) {
                    return true;
                }
                InterfaceC1076600e0t interfaceC1076600e0t = commentAudioWaveProgress.r;
                if (interfaceC1076600e0t != null) {
                    interfaceC1076600e0t.LJIIJJI(commentAudioWaveProgress.LIZLLL(motionEvent));
                }
                commentAudioWaveProgress.f8958t = 0.0f;
                commentAudioWaveProgress.v = false;
                commentAudioWaveProgress.u = false;
                return true;
            }
            if (Math.abs(motionEvent.getRawX() - commentAudioWaveProgress.f8958t) < commentAudioWaveProgress.A && !commentAudioWaveProgress.u) {
                return true;
            }
            commentAudioWaveProgress.u = true;
            InterfaceC1076600e0t interfaceC1076600e0t2 = commentAudioWaveProgress.r;
            if (interfaceC1076600e0t2 == null) {
                return true;
            }
            interfaceC1076600e0t2.LJIIIIZZ(commentAudioWaveProgress.LIZLLL(motionEvent));
            return true;
        }
        if (Math.abs(motionEvent.getRawX() - commentAudioWaveProgress.f8958t) < commentAudioWaveProgress.A && !commentAudioWaveProgress.u) {
            InterfaceC1076600e0t interfaceC1076600e0t3 = commentAudioWaveProgress.r;
            if (interfaceC1076600e0t3 != null) {
                interfaceC1076600e0t3.LJIIIZ();
            }
        } else {
            InterfaceC1076600e0t interfaceC1076600e0t4 = commentAudioWaveProgress.r;
            if (interfaceC1076600e0t4 != null) {
                interfaceC1076600e0t4.LJIIJ(commentAudioWaveProgress.LIZLLL(motionEvent));
            }
        }
        commentAudioWaveProgress.f8958t = 0.0f;
        commentAudioWaveProgress.v = false;
        commentAudioWaveProgress.u = false;
        return true;
    }

    public static final boolean onTouch$9(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        CommentRoot<?> commentRootLJJIII;
        Comment comment;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        C644350P9a c644350P9a;
        Comment comment3;
        VideoCommentPageParam videoCommentPageParamLJJIIZI2;
        CommentRoot<?> commentRootLJJIII2;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        Comment comment4;
        int uploadProgress;
        CommentImageStruct commentImageStruct;
        CommentItemViewState commentItemViewState5;
        CommentItemViewState commentItemViewState6;
        Comment comment5;
        List<CommentImageStruct> imageList;
        if (view == null || motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        boolean z = true;
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                ImageCommentComponent imageCommentComponent = (ImageCommentComponent) aTListenerS630S0100000_24.l0;
                if (imageCommentComponent.LJJIIJ > 0) {
                    C1037960d0Z c1037960d0Z = (C1037960d0Z) imageCommentComponent.LIZLLL;
                    InterfaceC1051350dMA commentTrackNode = null;
                    commentImageStruct = null;
                    commentImageStruct = null;
                    commentImageStruct = null;
                    CommentImageStruct commentImageStruct2 = null;
                    commentTrackNode = null;
                    if (c1037960d0Z != null && c1037960d0Z.LIZ != null) {
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        ImageCommentComponent imageCommentComponent2 = (ImageCommentComponent) aTListenerS630S0100000_24.l0;
                        if (jCurrentTimeMillis - imageCommentComponent2.LJJIIJ < 500) {
                            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) imageCommentComponent2.LIZLLL;
                            if (c1037960d0Z2 != null && (commentItemViewState5 = c1037960d0Z2.LIZ) != null && commentItemViewState5.LIZ() == -1) {
                                View view2 = imageCommentComponent2.LJIILIIL;
                                if (view2 != null) {
                                    ViewExtensionsKt.makeGone(view2);
                                }
                                C1037960d0Z c1037960d0Z3 = (C1037960d0Z) imageCommentComponent2.LIZLLL;
                                if (c1037960d0Z3 != null && (commentItemViewState6 = c1037960d0Z3.LIZ) != null && (comment5 = commentItemViewState6.getComment()) != null && (imageList = comment5.getImageList()) != null) {
                                    commentImageStruct2 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList, 0);
                                }
                                imageCommentComponent2.LJJIII(commentImageStruct2);
                            } else {
                                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(imageCommentComponent2);
                                if ((vHSharedDataComponentLIZIZ == null || !vHSharedDataComponentLIZIZ.LJJ(6)) && !ClickUtils.LIZ.isDoubleClick(view, 500L)) {
                                    IntRange intRangeUntil = RangesKt___RangesKt.until(0, 100);
                                    C1037960d0Z c1037960d0Z4 = (C1037960d0Z) imageCommentComponent2.LIZLLL;
                                    if (c1037960d0Z4 != null && (commentItemViewState4 = c1037960d0Z4.LIZ) != null && (comment4 = commentItemViewState4.getComment()) != null) {
                                        List<CommentImageStruct> imageList2 = comment4.getImageList();
                                        if (imageList2 != null && (commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, 0)) != null) {
                                            uploadProgress = commentImageStruct.getUploadProgress();
                                        } else {
                                            uploadProgress = 0;
                                        }
                                        Integer numValueOf = Integer.valueOf(uploadProgress);
                                        if (numValueOf != null && intRangeUntil.contains(numValueOf.intValue())) {
                                            DmtToast.makeNegativeToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f110aaa).show();
                                            return true;
                                        }
                                    }
                                    if (CommentFeatureSettingsForCommentMerge.LIZ()) {
                                        C1037960d0Z c1037960d0Z5 = (C1037960d0Z) imageCommentComponent2.LIZLLL;
                                        if (c1037960d0Z5 != null && (commentItemViewState3 = c1037960d0Z5.LIZ) != null) {
                                            comment3 = commentItemViewState3.getComment();
                                        } else {
                                            comment3 = null;
                                        }
                                        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(imageCommentComponent2);
                                        if (vHSharedDataComponentLIZIZ2 != null) {
                                            videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ2.LJJIIZI();
                                        } else {
                                            videoCommentPageParamLJJIIZI2 = null;
                                        }
                                        VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(imageCommentComponent2);
                                        if (vHSharedDataComponentLIZIZ3 != null) {
                                            commentRootLJJIII2 = vHSharedDataComponentLIZIZ3.LJJIII();
                                        } else {
                                            commentRootLJJIII2 = null;
                                        }
                                        C1035680cwt.LIZ(comment3, videoCommentPageParamLJJIIZI2, commentRootLJJIII2, "picture_video");
                                    }
                                    C1037960d0Z c1037960d0Z6 = (C1037960d0Z) imageCommentComponent2.LIZLLL;
                                    if (c1037960d0Z6 != null && (commentItemViewState2 = c1037960d0Z6.LIZ) != null && (comment2 = commentItemViewState2.getComment()) != null) {
                                        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(imageCommentComponent2);
                                        if (vHSharedDataComponentLIZIZ4 != null) {
                                            c644350P9a = vHSharedDataComponentLIZIZ4.LJIIIIZZ;
                                        } else {
                                            c644350P9a = null;
                                        }
                                        RemoteImageView remoteImageView = imageCommentComponent2.LJII;
                                        if (remoteImageView != null) {
                                            view = remoteImageView;
                                        }
                                        C1039670d3K.LJIILL(c644350P9a, view, comment2, 0);
                                    }
                                    String str = "cell_image_tap";
                                    String strLIZ = C0O3W.LIZ(imageCommentComponent2.LJIIL());
                                    VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(imageCommentComponent2);
                                    if (vHSharedDataComponentLIZIZ5 != null) {
                                        commentRootLJJIII = vHSharedDataComponentLIZIZ5.LJJIII();
                                    } else {
                                        commentRootLJJIII = null;
                                    }
                                    C1037960d0Z c1037960d0Z7 = (C1037960d0Z) imageCommentComponent2.LIZLLL;
                                    if (c1037960d0Z7 != null && (commentItemViewState = c1037960d0Z7.LIZ) != null) {
                                        comment = commentItemViewState.getComment();
                                    } else {
                                        comment = null;
                                    }
                                    C1041850d6q c1041850d6q = new C1041850d6q(str, strLIZ, commentRootLJJIII, comment, z, 96);
                                    VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(imageCommentComponent2);
                                    if (vHSharedDataComponentLIZIZ6 != null && (videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ6.LJJIIZI()) != null) {
                                        commentTrackNode = videoCommentPageParamLJJIIZI.getCommentTrackNode();
                                    }
                                    C1041840d6p.LIZ(c1041850d6q, commentTrackNode);
                                    return true;
                                }
                            }
                        }
                    }
                }
                return false;
            }
            return true;
        }
        ((ImageCommentComponent) aTListenerS630S0100000_24.l0).LJJIIJ = System.currentTimeMillis();
        return true;
    }

    public static final boolean onTouch$8(ATListenerS630S0100000_24 aTListenerS630S0100000_24, View view, MotionEvent motionEvent) {
        C1037960d0Z c1037960d0Z;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        Comment comment;
        VideoCommentPageParam videoCommentPageParamLJJIIZI;
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        C644350P9a c644350P9a;
        User userLIZIZ;
        InterfaceC1051350dMA commentTrackNode;
        VideoCommentPageParam videoCommentPageParamLJJIIZI2;
        CommentRoot<?> commentRootLJJIII;
        CommentItemViewState commentItemViewState3;
        Comment comment3;
        Integer numValueOf;
        C1037960d0Z c1037960d0Z2;
        CommentItemViewState commentItemViewState4;
        String strLJJIIJ;
        String strLIZ;
        String strLJIIJ;
        String strLJJIIJZLJL;
        String strLJJIFFI;
        String strLIZIZ;
        String strLJJIFFI2;
        String strLJJIIJ2;
        String strLIZ2;
        String strLJIIJ2;
        String strLJJIIJZLJL2;
        String strLJJIFFI3;
        String strLIZIZ2;
        String strLJJIFFI4;
        CommentRoot<?> commentRootLJJIII2;
        Comment comment4;
        CommentItemViewState commentItemViewState5;
        CommentItemViewState commentItemViewState6;
        Comment comment5;
        User user;
        CommentItemViewState commentItemViewState7;
        Comment comment6;
        CommentItemViewState commentItemViewState8;
        CommentItemViewState commentItemViewState9;
        Comment comment7;
        User user2;
        CommentItemViewState commentItemViewState10;
        Comment comment8;
        CommentItemViewState commentItemViewState11;
        VHSharedDataComponent vHSharedDataComponentLIZIZ2;
        C1037960d0Z c1037960d0Z3;
        CommentItemViewState commentItemViewState12;
        Comment comment9;
        C644350P9a c644350P9a2;
        User userLIZIZ2;
        InterfaceC1051350dMA commentTrackNode2;
        VideoCommentPageParam videoCommentPageParamLJJIIZI3;
        CommentRoot<?> commentRootLJJIII3;
        CommentItemViewState commentItemViewState13;
        Comment comment10;
        Integer numValueOf2;
        if (view == null || motionEvent == null) {
            return false;
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                C1039820d3Z c1039820d3Z = (C1039820d3Z) aTListenerS630S0100000_24.l0;
                if (c1039820d3Z.LJIIJ <= 0 || (c1037960d0Z = (C1037960d0Z) c1039820d3Z.LIZLLL) == null || c1037960d0Z.LIZ == null) {
                    return false;
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                final C1039820d3Z c1039820d3Z2 = (C1039820d3Z) aTListenerS630S0100000_24.l0;
                if (jCurrentTimeMillis - c1039820d3Z2.LJIIJ < 500) {
                    if (c1039820d3Z2.LJIIJJI() instanceof C1039500d33) {
                        if (!C1033870cty.LIZ("comment_item") && ((vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(c1039820d3Z2)) == null || !vHSharedDataComponentLIZIZ2.LJJ(6))) {
                            IntRange intRangeUntil = RangesKt___RangesKt.until(0, 100);
                            C1037960d0Z c1037960d0Z4 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                            if ((c1037960d0Z4 == null || (commentItemViewState13 = c1037960d0Z4.LIZ) == null || (comment10 = commentItemViewState13.getComment()) == null || (numValueOf2 = Integer.valueOf(comment10.getVideoPublishProgress())) == null || !intRangeUntil.contains(numValueOf2.intValue())) && (c1037960d0Z3 = (C1037960d0Z) c1039820d3Z2.LIZLLL) != null && (commentItemViewState12 = c1037960d0Z3.LIZ) != null && (comment9 = commentItemViewState12.getComment()) != null) {
                                VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ3 != null) {
                                    c644350P9a2 = vHSharedDataComponentLIZIZ3.LJIIIIZZ;
                                } else {
                                    c644350P9a2 = null;
                                }
                                C1053310dPK c1053310dPK = new C1053310dPK();
                                c1053310dPK.LIZ = "click_comment";
                                VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ4 != null && (commentRootLJJIII3 = vHSharedDataComponentLIZIZ4.LJJIII()) != null) {
                                    userLIZIZ2 = commentRootLJJIII3.LIZIZ();
                                } else {
                                    userLIZIZ2 = null;
                                }
                                c1053310dPK.LJFF = C1035290cwG.LIZ(userLIZIZ2);
                                c1053310dPK.LJI = C1035290cwG.LIZIZ(comment9.getUser());
                                VHSharedDataComponent vHSharedDataComponentLIZIZ5 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ5 != null && (videoCommentPageParamLJJIIZI3 = vHSharedDataComponentLIZIZ5.LJJIIZI()) != null) {
                                    commentTrackNode2 = videoCommentPageParamLJJIIZI3.getCommentTrackNode();
                                } else {
                                    commentTrackNode2 = null;
                                }
                                c1053310dPK.LJIILIIL = commentTrackNode2;
                                C1039670d3K.LJII(c644350P9a2, comment9, new CommentMobParameters(c1053310dPK));
                            }
                        }
                    } else {
                        FoldableViewComponent foldableViewComponent = (FoldableViewComponent) c1039820d3Z2.LJIIIIZZ(FoldableViewComponent.class);
                        if (foldableViewComponent != null && foldableViewComponent.LJJIFFI() && (c1037960d0Z2 = (C1037960d0Z) c1039820d3Z2.LIZLLL) != null && (commentItemViewState4 = c1037960d0Z2.LIZ) != null && commentItemViewState4.LJIJJ()) {
                            VHSharedDataComponent vHSharedDataComponentLIZIZ6 = C1038390d1G.LIZIZ(c1039820d3Z2);
                            if (vHSharedDataComponentLIZIZ6 != null) {
                                strLJJIIJ = vHSharedDataComponentLIZIZ6.LJJIIJ();
                            } else {
                                strLJJIIJ = null;
                            }
                            C1037960d0Z c1037960d0Z5 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                            if (c1037960d0Z5 != null && (commentItemViewState11 = c1037960d0Z5.LIZ) != null) {
                                strLIZ = C1043910dAA.LIZ(commentItemViewState11);
                            } else {
                                strLIZ = null;
                            }
                            C1037960d0Z c1037960d0Z6 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                            if (c1037960d0Z6 != null && (commentItemViewState10 = c1037960d0Z6.LIZ) != null && (comment8 = commentItemViewState10.getComment()) != null) {
                                strLJIIJ = C1044620dBJ.LJIIJ(comment8);
                            } else {
                                strLJIIJ = null;
                            }
                            VHSharedDataComponent vHSharedDataComponentLIZIZ7 = C1038390d1G.LIZIZ(c1039820d3Z2);
                            if (vHSharedDataComponentLIZIZ7 != null) {
                                strLJJIIJZLJL = vHSharedDataComponentLIZIZ7.LJJIIJZLJL();
                            } else {
                                strLJJIIJZLJL = null;
                            }
                            VHSharedDataComponent vHSharedDataComponentLIZIZ8 = C1038390d1G.LIZIZ(c1039820d3Z2);
                            if (vHSharedDataComponentLIZIZ8 != null) {
                                strLJJIFFI = vHSharedDataComponentLIZIZ8.LJJIFFI();
                            } else {
                                strLJJIFFI = null;
                            }
                            C1037960d0Z c1037960d0Z7 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                            if (c1037960d0Z7 != null && (commentItemViewState9 = c1037960d0Z7.LIZ) != null && (comment7 = commentItemViewState9.getComment()) != null && (user2 = comment7.getUser()) != null) {
                                strLIZIZ = C1035290cwG.LIZIZ(user2);
                            } else {
                                strLIZIZ = null;
                            }
                            VHSharedDataComponent vHSharedDataComponentLIZIZ9 = C1038390d1G.LIZIZ(c1039820d3Z2);
                            if (vHSharedDataComponentLIZIZ9 != null) {
                                strLJJIFFI2 = vHSharedDataComponentLIZIZ9.LJJIFFI();
                            } else {
                                strLJJIFFI2 = null;
                            }
                            boolean zAreEqual = Intrinsics.areEqual(strLJJIFFI2, AccountProxyService.userService().getCurUserId());
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", strLJJIIJ);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("comment_id", strLIZ);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("comment_category", strLJIIJ);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("group_id", strLJJIIJZLJL);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("author_id", strLJJIFFI);
                            eventMapBuilderNewBuilder.appendParamIfNotNull("comment_relation_tag", strLIZIZ);
                            eventMapBuilderNewBuilder.appendParam("is_author", zAreEqual ? 1 : 0);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_comment_fold_to_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCommentFoldedTipsClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
                            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                            if (currentActivity != null) {
                                DuxPopover.Builder builder = new DuxPopover.Builder(currentActivity);
                                builder.setBubbleText(C1044620dBJ.LJJJJZ(R.string.__res_0x7f11093a));
                                builder.setAutoDismissDelayMillis(PageSessionHandleDelay.DEFAULT);
                                DuxPopover duxPopoverBuild = builder.build();
                                AppContextManager appContextManager = AppContextManager.INSTANCE;
                                if (C0HHR.LIZIZ(appContextManager.getApplicationContext())) {
                                    duxPopoverBuild.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: X.0d1H
                                        @Override // android.widget.PopupWindow.OnDismissListener
                                        public final void onDismiss() {
                                            BuryView2 buryView2LJJ = c1039820d3Z2.LJJ();
                                            if (buryView2LJJ != null) {
                                                buryView2LJJ.requestFocus();
                                                buryView2LJJ.sendAccessibilityEvent(8);
                                            }
                                        }
                                    });
                                }
                                duxPopoverBuild.show(c1039820d3Z2.LJJ(), 8388611, true);
                                if (C0HHR.LIZIZ(appContextManager.getApplicationContext())) {
                                    C1038260d13.LIZ(c1039820d3Z2.LJJ(), C1044620dBJ.LJJJJZ(R.string.__res_0x7f11093a));
                                }
                                VHSharedDataComponent vHSharedDataComponentLIZIZ10 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ10 != null) {
                                    strLJJIIJ2 = vHSharedDataComponentLIZIZ10.LJJIIJ();
                                } else {
                                    strLJJIIJ2 = null;
                                }
                                C1037960d0Z c1037960d0Z8 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                                if (c1037960d0Z8 != null && (commentItemViewState8 = c1037960d0Z8.LIZ) != null) {
                                    strLIZ2 = C1043910dAA.LIZ(commentItemViewState8);
                                } else {
                                    strLIZ2 = null;
                                }
                                C1037960d0Z c1037960d0Z9 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                                if (c1037960d0Z9 != null && (commentItemViewState7 = c1037960d0Z9.LIZ) != null && (comment6 = commentItemViewState7.getComment()) != null) {
                                    strLJIIJ2 = C1044620dBJ.LJIIJ(comment6);
                                } else {
                                    strLJIIJ2 = null;
                                }
                                VHSharedDataComponent vHSharedDataComponentLIZIZ11 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ11 != null) {
                                    strLJJIIJZLJL2 = vHSharedDataComponentLIZIZ11.LJJIIJZLJL();
                                } else {
                                    strLJJIIJZLJL2 = null;
                                }
                                VHSharedDataComponent vHSharedDataComponentLIZIZ12 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ12 != null) {
                                    strLJJIFFI3 = vHSharedDataComponentLIZIZ12.LJJIFFI();
                                } else {
                                    strLJJIFFI3 = null;
                                }
                                C1037960d0Z c1037960d0Z10 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                                if (c1037960d0Z10 != null && (commentItemViewState6 = c1037960d0Z10.LIZ) != null && (comment5 = commentItemViewState6.getComment()) != null && (user = comment5.getUser()) != null) {
                                    strLIZIZ2 = C1035290cwG.LIZIZ(user);
                                } else {
                                    strLIZIZ2 = null;
                                }
                                VHSharedDataComponent vHSharedDataComponentLIZIZ13 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ13 != null) {
                                    strLJJIFFI4 = vHSharedDataComponentLIZIZ13.LJJIFFI();
                                } else {
                                    strLJJIFFI4 = null;
                                }
                                boolean zAreEqual2 = Intrinsics.areEqual(strLJJIFFI4, AccountProxyService.userService().getCurUserId());
                                EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder2.appendParamIfNotNull("enter_from", strLJJIIJ2);
                                eventMapBuilderNewBuilder2.appendParamIfNotNull("comment_id", strLIZ2);
                                eventMapBuilderNewBuilder2.appendParamIfNotNull("comment_category", strLJIIJ2);
                                eventMapBuilderNewBuilder2.appendParamIfNotNull("group_id", strLJJIIJZLJL2);
                                eventMapBuilderNewBuilder2.appendParamIfNotNull("author_id", strLJJIFFI3);
                                eventMapBuilderNewBuilder2.appendParamIfNotNull("comment_relation_tag", strLIZIZ2);
                                eventMapBuilderNewBuilder2.appendParam("is_author", zAreEqual2 ? 1 : 0);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("cancel_dislike_comment_toast_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "com.ss.android.ugc.aweme.comment.statistics.CommentBizStatistics", "mobCancelBuryUnfoldCommentBubbleShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", ProfileManager.VERSION);
                                String str = "cell_unfoldtip_tap";
                                String strLIZ3 = C0O3W.LIZ(c1039820d3Z2.LJIIL());
                                VHSharedDataComponent vHSharedDataComponentLIZIZ14 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                if (vHSharedDataComponentLIZIZ14 != null) {
                                    commentRootLJJIII2 = vHSharedDataComponentLIZIZ14.LJJIII();
                                } else {
                                    commentRootLJJIII2 = null;
                                }
                                C1037960d0Z c1037960d0Z11 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                                if (c1037960d0Z11 != null && (commentItemViewState5 = c1037960d0Z11.LIZ) != null) {
                                    comment4 = commentItemViewState5.getComment();
                                } else {
                                    comment4 = null;
                                }
                                C1041840d6p.LIZ(new C1041850d6q(str, strLIZ3, commentRootLJJIII2, comment4, false, 112), null);
                            }
                        } else {
                            CommentRoot<?> commentRootLJJIII4 = null;
                            if (!C1033870cty.LIZ("comment_item") && ((vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(c1039820d3Z2)) == null || !vHSharedDataComponentLIZIZ.LJJ(6))) {
                                IntRange intRangeUntil2 = RangesKt___RangesKt.until(0, 100);
                                C1037960d0Z c1037960d0Z12 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                                if (c1037960d0Z12 == null || (commentItemViewState3 = c1037960d0Z12.LIZ) == null || (comment3 = commentItemViewState3.getComment()) == null || (numValueOf = Integer.valueOf(comment3.getVideoPublishProgress())) == null || !intRangeUntil2.contains(numValueOf.intValue())) {
                                    C1037960d0Z c1037960d0Z13 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                                    if (c1037960d0Z13 != null && (commentItemViewState2 = c1037960d0Z13.LIZ) != null && (comment2 = commentItemViewState2.getComment()) != null) {
                                        VHSharedDataComponent vHSharedDataComponentLIZIZ15 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                        if (vHSharedDataComponentLIZIZ15 != null) {
                                            c644350P9a = vHSharedDataComponentLIZIZ15.LJIIIIZZ;
                                        } else {
                                            c644350P9a = null;
                                        }
                                        C1053310dPK c1053310dPK2 = new C1053310dPK();
                                        c1053310dPK2.LIZ = "click_comment";
                                        VHSharedDataComponent vHSharedDataComponentLIZIZ16 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                        if (vHSharedDataComponentLIZIZ16 != null && (commentRootLJJIII = vHSharedDataComponentLIZIZ16.LJJIII()) != null) {
                                            userLIZIZ = commentRootLJJIII.LIZIZ();
                                        } else {
                                            userLIZIZ = null;
                                        }
                                        c1053310dPK2.LJFF = C1035290cwG.LIZ(userLIZIZ);
                                        c1053310dPK2.LJI = C1035290cwG.LIZIZ(comment2.getUser());
                                        VHSharedDataComponent vHSharedDataComponentLIZIZ17 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                        if (vHSharedDataComponentLIZIZ17 != null && (videoCommentPageParamLJJIIZI2 = vHSharedDataComponentLIZIZ17.LJJIIZI()) != null) {
                                            commentTrackNode = videoCommentPageParamLJJIIZI2.getCommentTrackNode();
                                        } else {
                                            commentTrackNode = null;
                                        }
                                        c1053310dPK2.LJIILIIL = commentTrackNode;
                                        if (((Boolean) CommentFeatureSettingsForSearchParamTracker.LIZ.getValue()).booleanValue()) {
                                            c1053310dPK2.LJIIJ = comment2.getCid();
                                        }
                                        C1039670d3K.LJII(c644350P9a, comment2, new CommentMobParameters(c1053310dPK2));
                                    }
                                    C1037960d0Z c1037960d0Z14 = (C1037960d0Z) c1039820d3Z2.LIZLLL;
                                    if (c1037960d0Z14 != null && (commentItemViewState = c1037960d0Z14.LIZ) != null) {
                                        comment = commentItemViewState.getComment();
                                    } else {
                                        comment = null;
                                    }
                                    VHSharedDataComponent vHSharedDataComponentLIZIZ18 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                    if (vHSharedDataComponentLIZIZ18 != null) {
                                        videoCommentPageParamLJJIIZI = vHSharedDataComponentLIZIZ18.LJJIIZI();
                                    } else {
                                        videoCommentPageParamLJJIIZI = null;
                                    }
                                    VHSharedDataComponent vHSharedDataComponentLIZIZ19 = C1038390d1G.LIZIZ(c1039820d3Z2);
                                    if (vHSharedDataComponentLIZIZ19 != null) {
                                        commentRootLJJIII4 = vHSharedDataComponentLIZIZ19.LJJIII();
                                    }
                                    C1035680cwt.LIZ(comment, videoCommentPageParamLJJIIZI, commentRootLJJIII4, MiPushMessage.KEY_CONTENT);
                                }
                            }
                        }
                    }
                }
            }
        } else {
            ((C1039820d3Z) aTListenerS630S0100000_24.l0).LJIIJ = System.currentTimeMillis();
        }
        return true;
    }
}
