package com.bytedance.android.livesdk.ktvimpl.ktvroom.challenge.ui;

import X.C0XNL;
import X.C1621630sBy;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.ktv.common.util.KtvUtilsKt;
import com.bytedance.android.livesdk.message.model.KtvChallengeType;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class KtvRoomChallengeProgressView extends ConstraintLayout {
    public ProgressBar a;
    public TextView b;
    public TextView c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;
    public View h;
    public boolean i;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KtvRoomChallengeProgressView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setHideSongNameChallenging(boolean z) {
        this.i = z;
    }

    public final void E1(int i) {
        ProgressBar progressBar = this.a;
        if (progressBar != null) {
            progressBar.setProgress(i);
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText(String.valueOf(i));
        }
    }

    public final void D1(long j) {
        String str;
        if (j <= 10) {
            str = "#FF3372";
        } else {
            str = "#FFFFFF";
        }
        TextView textView = this.e;
        if (textView != null) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
        }
        TextView textView2 = this.e;
        if (textView2 != null) {
            textView2.setText(KtvUtilsKt.LJ(j));
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.ui.KtvRoomChallengeProgressView", "com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_ui_KtvRoomChallengeProgressView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setProgressBarRange(int i) {
        ProgressBar progressBar = this.a;
        if (progressBar != null) {
            progressBar.setProgress(0);
        }
        TextView textView = this.c;
        if (textView != null) {
            textView.setText("0");
        }
        ProgressBar progressBar2 = this.a;
        if (progressBar2 != null) {
            progressBar2.setMax(i);
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('/');
            sb.append(i);
            textView2.setText(StringBuilderCache.release(sb));
        }
    }

    public final void setChallengeTypeText(int i) {
        if (i == KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue()) {
            TextView textView = this.d;
            if (textView != null) {
                textView.setText("");
            }
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086e05);
            drawableLJIIJJI.setBounds(0, 0, UtilityKotlinExtentionsKt.LJIIJ(15), UtilityKotlinExtentionsKt.LJIIJ(15));
            TextView textView2 = this.d;
            if (textView2 != null) {
                textView2.setCompoundDrawables(drawableLJIIJJI, null, null, null);
                return;
            }
            return;
        }
        if (i == KtvChallengeType.KTV_CHALLENGE_TYPE_MIDI.getValue()) {
            TextView textView3 = this.d;
            if (textView3 != null) {
                textView3.setCompoundDrawables(null, null, null, null);
            }
            TextView textView4 = this.d;
            if (textView4 == null) {
                return;
            }
            textView4.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119da8));
            return;
        }
        if (i != KtvChallengeType.KTV_CHALLENGE_TYPE_LIKE.getValue()) {
            return;
        }
        TextView textView5 = this.d;
        if (textView5 != null) {
            textView5.setCompoundDrawables(null, null, null, null);
        }
        TextView textView6 = this.d;
        if (textView6 == null) {
            return;
        }
        textView6.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119da7));
    }

    public final void H1(String songName, boolean z) {
        TextView textView;
        Intrinsics.checkNotNullParameter(songName, "songName");
        TextView textView2 = this.f;
        if (textView2 != null && textView2.getVisibility() == 0 && !z && (textView = this.f) != null) {
            textView.setVisibility(8);
        }
        TextView textView3 = this.f;
        if (textView3 != null) {
            textView3.setText(songName);
        }
        TextView textView4 = this.f;
        if (textView4 != null) {
            textView4.setMaxEms(5);
        }
        GlobalHandler.LIZIZ().post(new Runnable() { // from class: X.0Pdh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TextView textView5 = this.a.f;
                if (textView5 != null) {
                    textView5.setEllipsize(TextUtils.TruncateAt.MARQUEE);
                }
                TextView textView6 = this.a.f;
                if (textView6 != null) {
                    textView6.setSingleLine(true);
                }
                TextView textView7 = this.a.f;
                if (textView7 != null) {
                    textView7.setSelected(true);
                }
                TextView textView8 = this.a.f;
                if (textView8 != null) {
                    textView8.setEnabled(true);
                }
                TextView textView9 = this.a.f;
                if (textView9 != null) {
                    textView9.setFocusable(true);
                }
                TextView textView10 = this.a.f;
                if (textView10 != null) {
                    textView10.setFocusableInTouchMode(true);
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvRoomChallengeProgressView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d3db1, this);
        this.a = (ProgressBar) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nyf);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nyp);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nyb);
        this.d = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nya);
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nx_);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nym);
        this.h = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nx__res_0x7f0a5d49);
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.nyh);
        TextView textView = this.d;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.0PSD
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C0PSD.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C0PSD c0psd, View view) {
                    String simpleName;
                    C0PSC c0pscLIZIZ;
                    C651420Pa5 c651420Pa5Yc0;
                    c0psd.getClass();
                    C0PR1 c0pr1 = C0PR0.d;
                    if (c0pr1 != null && (c0pscLIZIZ = C0PR1.LIZIZ()) != null && (c651420Pa5Yc0 = c0pscLIZIZ.Yc0()) != null && c651420Pa5Yc0.LJFF == KtvChallengeType.KTV_CHALLENGE_TYPE_GIFT.getValue()) {
                        c0pr1.getClass();
                        C0PSC c0pscLIZIZ2 = C0PR1.LIZIZ();
                        if (c0pscLIZIZ2 != null) {
                            c0pscLIZIZ2.bY0();
                        }
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(c0psd.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.cha2.ui.KtvRoomChallengeProgressView$initView$1", "com_bytedance_android_livesdk_ktvimpl_ktvroom_challenge_ui_KtvRoomChallengeProgressView$initView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public /* synthetic */ KtvRoomChallengeProgressView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }
}
