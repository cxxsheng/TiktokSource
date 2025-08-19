package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.aweme.dito.utils.DimensUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView;
import com.ss.android.ugc.aweme.live.ui.RoundedLinearLayout;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aUq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941410aUq extends LinearLayout implements ILiveDistributeTagView {
    public final DuxTextView a;
    public final RoundedLinearLayout b;
    public final RoundedLinearLayout c;
    public final DuxTextView d;
    public final DuxTextView e;
    public final int f;

    private final int getFirstShowTagBackground() {
        return R.drawable.__res_0x7f08431f;
    }

    private final String getFirstShowTagText() {
        return "首播中";
    }

    private final int getLiveTagBackground() {
        return R.drawable.__res_0x7f084320;
    }

    private final String getLiveTagText() {
        return "直播中";
    }

    private final String getPaidTagText() {
        return "付费";
    }

    private final int getReplayTagBackground() {
        return R.drawable.__res_0x7f084321;
    }

    private final String getReplayTagText() {
        return "回放";
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView
    public View getView() {
        return this;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.dis20.LiveDistributeTagView", "com_ss_android_ugc_aweme_live_distribute_LiveDistributeTagView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(int i) {
        this.a.setVisibility(0);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.b.setRadius(DimensUtilKt.LIZIZ(2));
                    this.b.getLayoutParams().height = DimensUtilKt.LIZIZ(14);
                    this.b.getLayoutParams().width = DimensUtilKt.LIZIZ(36);
                    this.a.setTextSize(1, 10.0f);
                    return;
                }
                return;
            }
            this.b.setRadius(DimensUtilKt.LIZIZ(2));
            this.b.getLayoutParams().height = DimensUtilKt.LIZIZ(16);
            this.b.getLayoutParams().width = DimensUtilKt.LIZIZ(38);
            this.a.setTextSize(1, 10.0f);
            return;
        }
        this.b.setRadius(DimensUtilKt.LIZIZ(4));
        this.b.getLayoutParams().height = DimensUtilKt.LIZIZ(20);
        this.b.getLayoutParams().width = DimensUtilKt.LIZIZ(46);
        this.a.setTextSize(1, 12.0f);
    }

    public final void LIZJ(int i) {
        this.a.setVisibility(0);
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.b.setRadius(DimensUtilKt.LIZIZ(2));
                    this.b.getLayoutParams().height = DimensUtilKt.LIZIZ(14);
                    this.b.getLayoutParams().width = DimensUtilKt.LIZIZ(26);
                    this.a.setTextSize(1, 10.0f);
                    return;
                }
                return;
            }
            this.b.setRadius(DimensUtilKt.LIZIZ(2));
            this.b.getLayoutParams().height = DimensUtilKt.LIZIZ(16);
            this.b.getLayoutParams().width = DimensUtilKt.LIZIZ(26);
            this.a.setTextSize(1, 10.0f);
            return;
        }
        this.b.setRadius(DimensUtilKt.LIZIZ(4));
        this.b.getLayoutParams().height = DimensUtilKt.LIZIZ(20);
        this.b.getLayoutParams().width = DimensUtilKt.LIZIZ(32);
        this.a.setTextSize(1, 12.0f);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView
    public final void updateTagByScene(int i) {
        switch (i) {
            case 1001:
                this.c.setVisibility(8);
                this.b.setVisibility(0);
                this.a.setBackgroundResource(getLiveTagBackground());
                this.a.setText(getLiveTagText());
                LIZ(this.f);
                break;
            case 1002:
                this.c.setVisibility(8);
                this.b.setVisibility(0);
                this.a.setBackgroundResource(getFirstShowTagBackground());
                this.a.setText(getFirstShowTagText());
                LIZ(this.f);
                break;
            case 1003:
                this.c.setVisibility(8);
                this.b.setVisibility(0);
                this.a.setBackgroundResource(getReplayTagBackground());
                this.a.setText(getReplayTagText());
                LIZJ(this.f);
                break;
            case 1004:
                this.b.setVisibility(8);
                this.c.setVisibility(0);
                LIZIZ(this.f);
                break;
            case 1005:
                this.b.setVisibility(8);
                this.c.setVisibility(0);
                LIZIZ(this.f);
                updatePaidStatus(false, true, 0L);
                break;
            default:
                C1EWD.LIZJ(5, "LiveDistributeTagView", "updateTagByScene(): scene is illegal");
                break;
        }
    }

    public final void LIZIZ(int i) {
        this.c.setVisibility(0);
        this.d.setVisibility(0);
        this.e.setVisibility(8);
        this.d.setText(getPaidTagText());
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.c.setRadius(DimensUtilKt.LIZIZ(2));
                    this.c.getLayoutParams().height = DimensUtilKt.LIZIZ(14);
                    this.c.getLayoutParams().width = DimensUtilKt.LIZIZ(26);
                    this.d.setTextSize(1, 10.0f);
                    this.d.getLayoutParams().width = DimensUtilKt.LIZIZ(26);
                    this.e.setTextSize(1, 10.0f);
                    this.c.getLayoutParams().height = DimensUtilKt.LIZIZ(14);
                    return;
                }
                return;
            }
            this.c.setRadius(DimensUtilKt.LIZIZ(2));
            this.c.getLayoutParams().height = DimensUtilKt.LIZIZ(16);
            this.c.getLayoutParams().width = DimensUtilKt.LIZIZ(26);
            this.d.setTextSize(1, 10.0f);
            this.d.getLayoutParams().width = DimensUtilKt.LIZIZ(26);
            this.e.setTextSize(1, 10.0f);
            this.e.getLayoutParams().height = DimensUtilKt.LIZIZ(16);
            return;
        }
        this.c.setRadius(DimensUtilKt.LIZIZ(4));
        this.c.getLayoutParams().height = DimensUtilKt.LIZIZ(20);
        this.c.getLayoutParams().width = DimensUtilKt.LIZIZ(32);
        this.d.setTextSize(1, 12.0f);
        this.d.getLayoutParams().width = DimensUtilKt.LIZIZ(32);
        this.e.setTextSize(1, 12.0f);
        this.e.getLayoutParams().height = DimensUtilKt.LIZIZ(20);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C941410aUq(Context context, int i) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.f = 1;
        this.f = i;
        setOrientation(0);
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d21fd, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2l0_res_0x7f0ab9ef);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.plk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.b = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.plh);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.c = (RoundedLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2lu_res_0x7f0ab9e9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.d = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2lt_res_0x7f0ab9e8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.e = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView
    public final void updateLiveTag(Room room, boolean z) {
        int liveTagBackground;
        String liveTagText;
        Intrinsics.checkNotNullParameter(room, "room");
        this.b.setVisibility(0);
        DuxTextView duxTextView = this.a;
        if (room.isMergeVSRoom() && room.isMergeFirstShow()) {
            liveTagBackground = getFirstShowTagBackground();
        } else {
            liveTagBackground = getLiveTagBackground();
        }
        duxTextView.setBackgroundResource(liveTagBackground);
        DuxTextView duxTextView2 = this.a;
        if (room.isMergeVSRoom() && room.isMergeFirstShow()) {
            liveTagText = getFirstShowTagText();
        } else {
            liveTagText = getLiveTagText();
        }
        duxTextView2.setText(liveTagText);
        LIZ(this.f);
        if (z && room.isPaidRoom()) {
            this.c.setVisibility(0);
            LIZIZ(this.f);
            PaidLiveData paidLiveData = room.paidLiveData;
            if (paidLiveData != null && paidLiveData.viewRight > 0) {
                updatePaidStatus(false, true, 0L);
                return;
            }
            return;
        }
        this.c.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView
    public final void updateReplayTag(Episode episode, boolean z) {
        ReplayPaidInfo replayPaidInfo;
        Intrinsics.checkNotNullParameter(episode, "episode");
        this.b.setVisibility(0);
        this.a.setBackgroundResource(getReplayTagBackground());
        this.a.setText(getReplayTagText());
        LIZJ(this.f);
        if (z && (replayPaidInfo = episode.replayPaidInfo) != null && replayPaidInfo.isPaidEpisode()) {
            LIZIZ(this.f);
            ReplayPaidInfo replayPaidInfo2 = episode.replayPaidInfo;
            if (replayPaidInfo2 != null && replayPaidInfo2.hasViewRight()) {
                updatePaidStatus(false, true, 0L);
                return;
            }
            return;
        }
        this.c.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.live.distribute.ILiveDistributeTagView
    public final void updatePaidStatus(boolean z, boolean z2, long j) {
        String strRelease;
        if (z2) {
            this.d.setVisibility(8);
            this.e.setVisibility(0);
            this.e.setText("已购买");
            this.c.getLayoutParams().width = -2;
            int i = this.f;
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        this.e.getLayoutParams().width = DimensUtilKt.LIZIZ(44);
                        return;
                    }
                    return;
                }
                this.e.getLayoutParams().width = DimensUtilKt.LIZIZ(44);
                return;
            }
            this.e.getLayoutParams().width = DimensUtilKt.LIZIZ(44);
            return;
        }
        if (z) {
            this.d.setVisibility(0);
            this.e.setVisibility(8);
            return;
        }
        this.d.setVisibility(0);
        this.e.setVisibility(0);
        DuxTextView duxTextView = this.e;
        if (j <= 0) {
            strRelease = "试看结束";
        } else {
            long j2 = 60;
            long j3 = j / j2;
            String strLIZIZ = C934303eE.LIZIZ((j3 / j2) % j2);
            String strLIZIZ2 = C934303eE.LIZIZ(j3 % j2);
            String strLIZIZ3 = C934303eE.LIZIZ(j % j2);
            if (!TextUtils.isEmpty(strLIZIZ) && !TextUtils.equals(strLIZIZ, "00")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("试看");
                sb.append(strLIZIZ);
                sb.append(':');
                sb.append(strLIZIZ2);
                sb.append(':');
                sb.append(strLIZIZ3);
                strRelease = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("试看");
                sb2.append(strLIZIZ2);
                sb2.append(':');
                sb2.append(strLIZIZ3);
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        duxTextView.setText(strRelease);
        this.c.getLayoutParams().width = -2;
        int i2 = this.f;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    return;
                }
                this.e.getLayoutParams().width = DimensUtilKt.LIZIZ(65);
                return;
            }
            this.e.getLayoutParams().width = DimensUtilKt.LIZIZ(65);
            return;
        }
        this.e.getLayoutParams().width = DimensUtilKt.LIZIZ(65);
    }
}
