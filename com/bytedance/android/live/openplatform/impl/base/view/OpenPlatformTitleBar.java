package com.bytedance.android.live.openplatform.impl.base.view;

import X.C0XNL;
import X.C304930Bqa;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.core.widget.bubble.LiveBubbleView;
import com.bytedance.android.live.openplatform.impl.base.view.OpenPlatformTitleBar;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes52.dex */
public final class OpenPlatformTitleBar extends RelativeLayout {
    public Map<Integer, View> a;

    public final void setLeftIconDrawable(int i) {
        ((ImageView) LIZ(R.id.nxa)).setImageResource(i);
    }

    public final void setOnLeftIconClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.nxa), onClickListener);
    }

    public final void setOnLeftNetIconClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.oo0), onClickListener);
    }

    public final void setOnLeftTvClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.opv), onClickListener);
    }

    public final void setOnRightIconClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.r0c), onClickListener);
    }

    public final void setOnRightTvClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.v_6_res_0x7f0a91fc), onClickListener);
    }

    public final void setOnSecondRightTvClickListener(View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(LIZ(R.id.xky), onClickListener);
    }

    public final void setRightIconDrawable(int i) {
        ((ImageView) LIZ(R.id.r0c)).setImageResource(i);
    }

    public final void setLeftIconVisibility(boolean z) {
        int i;
        ImageView imageView = (ImageView) LIZ(R.id.nxa);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void setLeftNetIconUrl(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ImageLoader.LJIIJ((HSImageView) LIZ(R.id.oo0), url);
    }

    public final void setLeftNetIconVisibility(boolean z) {
        int i;
        ImageView imageView = (ImageView) LIZ(R.id.oo0);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void setLeftTvText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.opv)).setText(text);
    }

    public final void setLeftTvVisibility(boolean z) {
        int i;
        View viewLIZ = LIZ(R.id.opv);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewLIZ.setVisibility(i);
    }

    public final void setRightIconVisibility(boolean z) {
        int i;
        ImageView imageView = (ImageView) LIZ(R.id.r0c);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void setRightTvText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.v_6_res_0x7f0a91fc)).setText(text);
    }

    public final void setRightTvVisibility(boolean z) {
        int i;
        View viewLIZ = LIZ(R.id.v_6_res_0x7f0a91fc);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewLIZ.setVisibility(i);
    }

    public final void setSecondRightTvText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        ((TextView) LIZ(R.id.xky)).setText(text);
    }

    public final void setSecondRightTvVisibility(boolean z) {
        int i;
        View viewLIZ = LIZ(R.id.xky);
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        viewLIZ.setVisibility(i);
    }

    public final void setTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        ((TextView) LIZ(R.id.vz6)).setText(title);
    }

    public final View LIZ(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.a.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                this.a.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.ba.v.OpenPlatformTitleBar", "com_bytedance_android_live_openplatform_impl_base_view_OpenPlatformTitleBar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenPlatformTitleBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new LinkedHashMap();
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d42b4, this);
    }

    public final void LIZIZ(final Activity activity, final int i, final C304930Bqa info) {
        Intrinsics.checkNotNullParameter(info, "info");
        if (activity == null) {
            return;
        }
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Bqd
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View viewLIZ;
                LiveBubbleView.Builder builder = new LiveBubbleView.Builder(activity);
                String str = info.LIZ;
                Intrinsics.checkNotNullParameter(str, "str");
                builder.LJIIJ = str;
                builder.LJFF = info.LIZIZ;
                LiveBubbleView liveBubbleView = new LiveBubbleView(builder);
                C304930Bqa c304930Bqa = info;
                int i2 = i;
                OpenPlatformTitleBar openPlatformTitleBar = this;
                liveBubbleView.setPriorityLevel(c304930Bqa.LIZJ);
                if (i2 == 2) {
                    viewLIZ = openPlatformTitleBar.LIZ(R.id.v_6_res_0x7f0a91fc);
                } else {
                    viewLIZ = openPlatformTitleBar.LIZ(R.id.r0c);
                }
                liveBubbleView.LJII();
                liveBubbleView.LJIIJ(viewLIZ, 80, liveBubbleView.LJI(), (viewLIZ.getMeasuredWidth() + ((UtilityKotlinExtentionsKt.LJIIJ(7) * 8) / 3)) - liveBubbleView.LJI());
            }
        });
    }
}
