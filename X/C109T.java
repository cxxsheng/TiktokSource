package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.PadChannelSectionType;
import com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.109T, reason: invalid class name */
/* loaded from: classes33.dex */
public class C109T extends PadChannelMultiRowGridSection {

    /* renamed from: J, reason: collision with root package name */
    public final PadChannelSectionType f3874J;

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection
    public PadChannelSectionType getSectionType() {
        return this.f3874J;
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection
    public C109M LJIILIIL(BreakPointClass windowSizeClass) {
        Intrinsics.checkNotNullParameter(windowSizeClass, "windowSizeClass");
        return C109Z.LIZ(windowSizeClass);
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection, com.ss.android.ugc.aweme.pad_impl.channel.common.section.base.BasePadChannelSection, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.cha1.chi.sec4.four_column.PadChannelGridFourColumnSection", "com_ss_android_ugc_aweme_pad_impl_channel_child_section_four_column_PadChannelGridFourColumnSection_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.pad_impl.channel.common.section.genre.multi_row.PadChannelMultiRowGridSection
    public void setMoreHeaderFunc(View container) {
        Intrinsics.checkNotNullParameter(container, "container");
        List<C10CJ> list = C10CH.LIZ;
        if (C10CH.LIZIZ(getMPageKey(), getMFromPage())) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.suq);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                C1214150hak.LJII(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.height = -2;
                layoutParams.width = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
            }
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(container, R.id.sus);
            if (textView != null) {
                textView.setTextSize(17.0f);
            }
        }
        super.setMoreHeaderFunc(container);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C109T(Context context, AttributeSet attributeSet, PadChannelSectionType sectionType) {
        super(context, attributeSet, sectionType);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sectionType, "sectionType");
        this.f3874J = sectionType;
    }
}
