package X;

import Y.ACListenerS41S0100000_3;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback;
import com.bytedance.android.livesdk.dislike.action.OptionAction;
import com.bytedance.android.livesdk.dislike.action.RecommendToFriendsAction;
import com.bytedance.android.livesdk.widget.CircleImageView;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06th, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1794606th extends FrameLayout {
    public final TextView a;
    public final CircleImageView b;
    public final HSImageView c;
    public OptionAction d;
    public Disposable e;
    public long f;

    private final boolean getRecommendStatus() {
        boolean zLIZJ = C1794006tb.LIZJ(this.f);
        setRecommendStatus(zLIZJ);
        return zLIZJ;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        Room room;
        String str;
        super.onAttachedToWindow();
        OptionAction optionAction = this.d;
        if (optionAction != null) {
            room = optionAction.LIZIZ;
        } else {
            room = null;
        }
        RecommendToFriendsAction recommendToFriendsAction = (RecommendToFriendsAction) optionAction;
        if (recommendToFriendsAction != null && recommendToFriendsAction.LJFF) {
            str = "shared";
        } else {
            str = "not_shared";
        }
        C1794006tb.LJ(room, str, "long_press");
    }

    public final void setRecommendStatus(boolean z) {
        RecommendToFriendsAction recommendToFriendsAction = (RecommendToFriendsAction) this.d;
        if (recommendToFriendsAction != null) {
            recommendToFriendsAction.LJFF = z;
        }
    }

    public final void LIZ(C1797006u5 item) {
        long roomId;
        Room room;
        Intrinsics.checkNotNullParameter(item, "item");
        OptionAction optionAction = item.LIZIZ;
        this.d = optionAction;
        if (optionAction != null && (room = optionAction.LIZIZ) != null) {
            roomId = room.getRoomId();
        } else {
            roomId = 0;
        }
        this.f = roomId;
        LIZIZ(getRecommendStatus());
        this.e = C1794006tb.LIZ(this.f, new ILiveRecommendToFriendsCallback() { // from class: X.06ti
            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onFailed() {
            }

            @Override // com.bytedance.android.livehostapi.business.depend.dislike.ILiveRecommendToFriendsCallback
            public final void onSuccess(long j) {
                boolean z;
                if (j == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.LIZ.setRecommendStatus(z);
                this.LIZ.LIZIZ(z);
            }
        });
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.lay.RecommendToFriendsLayout", "com_bytedance_android_livesdk_dislike_layout_RecommendToFriendsLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1794606th(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        CircleImageView circleImageView = null;
        View.inflate(context, R.layout.__res_0x7f0d3a81, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new ACListenerS41S0100000_3(this, 475));
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.title);
        if (textView != null) {
            textView.setText(R.string.__res_0x7f11acf8);
        } else {
            textView = null;
        }
        this.a = textView;
        CircleImageView circleImageView2 = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.icon);
        if (circleImageView2 != null) {
            circleImageView2.setImageResource(R.drawable.__res_0x7f081406);
            circleImageView = circleImageView2;
        }
        this.b = circleImageView;
        this.c = (HSImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.ev__res_0x7f0a23e7);
    }

    public final void LIZIZ(boolean z) {
        String strLIZJ;
        TextView textView;
        String strLIZIZ;
        int i;
        String strLIZLLL;
        TextView textView2;
        CircleImageView circleImageView = this.b;
        if (circleImageView != null) {
            circleImageView.setVisibility(0);
        }
        HSImageView hSImageView = this.c;
        if (hSImageView != null) {
            hSImageView.setVisibility(4);
        }
        C1795006tl value = C1794906tk.LIZ.getValue();
        if (!z) {
            TextView textView3 = this.a;
            if (textView3 != null) {
                textView3.setText(R.string.__res_0x7f11acf8);
            }
            if (value != null && (strLIZLLL = value.LIZLLL()) != null && (textView2 = this.a) != null) {
                textView2.setText(strLIZLLL);
            }
        } else {
            TextView textView4 = this.a;
            if (textView4 != null) {
                textView4.setText(R.string.__res_0x7f11acf5);
            }
            if (value != null && (strLIZJ = value.LIZJ()) != null && (textView = this.a) != null) {
                textView.setText(strLIZJ);
            }
        }
        CircleImageView circleImageView2 = this.b;
        if (circleImageView2 != null) {
            if (z) {
                i = R.drawable.__res_0x7f081405;
            } else {
                i = R.drawable.__res_0x7f081406;
            }
            circleImageView2.setImageResource(i);
        }
        if (!z) {
            if (value != null) {
                strLIZIZ = value.LIZ();
            } else {
                return;
            }
        } else if (value == null) {
            return;
        } else {
            strLIZIZ = value.LIZIZ();
        }
        if (strLIZIZ != null) {
            CircleImageView circleImageView3 = this.b;
            if (circleImageView3 != null) {
                circleImageView3.setVisibility(4);
            }
            HSImageView hSImageView2 = this.c;
            if (hSImageView2 != null) {
                hSImageView2.setVisibility(0);
            }
            ImageLoader.LJIIJ(this.c, strLIZIZ);
        }
    }
}
