package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19508611Eb extends FrameLayout {
    public final Lazy a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public C19509011Ef e;

    private final TextView getBtnStart() {
        return (TextView) this.d.getValue();
    }

    private final ImageView getIvIcon() {
        return (ImageView) this.c.getValue();
    }

    private final TextView getTvSubtitle() {
        return (TextView) this.b.getValue();
    }

    private final TextView getTvTitle() {
        return (TextView) this.a.getValue();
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.so.rel1.use7.gu.ui.UserInfoGuideTaskItemView", "com_ss_android_ugc_aweme_social_relation_userinfo_guide_ui_UserInfoGuideTaskItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C19508611Eb(Context context) {
        int i;
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 759));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 758));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 757));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 756));
        View.inflate(context, R.layout.__res_0x7f0d2bc9, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wi8);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            if (TiktokSkinHelper.isNightMode()) {
                i = R.drawable.__res_0x7f085178;
            } else {
                i = R.drawable.__res_0x7f085177;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(i);
            ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ALambdaS922S0100000_38(this, 894));
        }
        TextView btnStart = getBtnStart();
        if (btnStart != null) {
            ViewExtentionKt.LIZ(btnStart);
        }
        TextView btnStart2 = getBtnStart();
        if (btnStart2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, btnStart2, new ALambdaS922S0100000_38(this, 895));
        }
    }

    public final void LIZ(C19509011Ef c19509011Ef) {
        String strLIZJ;
        this.e = c19509011Ef;
        C19508511Ea displayConfig = c19509011Ef.getDisplayConfig();
        if (displayConfig != null) {
            TextView tvTitle = getTvTitle();
            String str = "";
            if (tvTitle != null) {
                String strLJFF = displayConfig.LJFF();
                if (strLJFF == null) {
                    strLJFF = "";
                }
                tvTitle.setText(strLJFF);
            }
            TextView tvSubtitle = getTvSubtitle();
            if (tvSubtitle != null) {
                String strLIZLLL = displayConfig.LIZLLL();
                if (strLIZLLL == null) {
                    strLIZLLL = "";
                }
                tvSubtitle.setText(strLIZLLL);
            }
            TextView btnStart = getBtnStart();
            if (btnStart != null) {
                String strLIZ = displayConfig.LIZ();
                if (strLIZ == null) {
                    strLIZ = "";
                }
                btnStart.setText(strLIZ);
            }
            if (!TiktokSkinHelper.isNightMode() || (strLIZJ = displayConfig.LIZJ()) == null) {
                strLIZJ = "";
            }
            if (strLIZJ.length() == 0) {
                String strLIZIZ = displayConfig.LIZIZ();
                if (strLIZIZ != null) {
                    str = strLIZIZ;
                }
                strLIZJ = str;
            }
            if (strLIZJ.length() > 0) {
                LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(strLIZJ);
                lightenImageRequestBuilderLoad.actualImageScaleType(ScaleType.FIT_CENTER);
                lightenImageRequestBuilderLoad.intoImageView(getIvIcon());
                lightenImageRequestBuilderLoad.display();
            }
            if (c19509011Ef.LIZIZ) {
                ImageView ivIcon = getIvIcon();
                if (ivIcon != null) {
                    Lazy lazy = PandaViewUtils.LIZ;
                    ivIcon.setBackground(PandaViewUtils.LJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.BGInput)));
                    return;
                }
                return;
            }
            ImageView ivIcon2 = getIvIcon();
            if (ivIcon2 == null) {
                return;
            }
            ivIcon2.setBackgroundColor(0);
        }
    }
}
