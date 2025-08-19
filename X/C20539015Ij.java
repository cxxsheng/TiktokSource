package X;

import Y.ACListenerS79S0100000_42;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.AbsMissionCardStyle;
import com.ss.android.ugc.aweme.im.sdk.workbench.detail.model.MissionCardBody;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.15Ij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public class C20539015Ij extends RecyclerView.ViewHolder {
    public final C15IZ a;
    public final RemoteImageView b;
    public final DmtTextView c;
    public final ImageView d;
    public final DmtTextView e;
    public final RemoteImageView f;
    public final DmtTextView g;
    public final DmtTextView h;
    public AbsMissionCardStyle i;
    public MissionCardBody j;

    public final void h2() {
        String sourceIcon;
        String sourceName;
        String titleIcon;
        String title;
        boolean z;
        String type;
        boolean z2;
        AbsMissionCardStyle absMissionCardStyle;
        List<String> missionTags;
        List<String> missionTags2;
        String type2;
        C555440Ljf c555440Ljf = new C555440Ljf(this.b);
        AbsMissionCardStyle absMissionCardStyle2 = this.i;
        Integer status = null;
        if (absMissionCardStyle2 != null) {
            sourceIcon = absMissionCardStyle2.getSourceIcon();
        } else {
            sourceIcon = null;
        }
        c555440Ljf.LIZ.LIZLLL = sourceIcon;
        c555440Ljf.LIZ("cause_WorkBenchMissionViewHolder");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        DmtTextView dmtTextView = this.c;
        AbsMissionCardStyle absMissionCardStyle3 = this.i;
        if (absMissionCardStyle3 != null) {
            sourceName = absMissionCardStyle3.getSourceName();
        } else {
            sourceName = null;
        }
        dmtTextView.setText(sourceName);
        AbsMissionCardStyle absMissionCardStyle4 = this.i;
        if (absMissionCardStyle4 != null) {
            titleIcon = absMissionCardStyle4.getTitleIcon();
        } else {
            titleIcon = null;
        }
        if (titleIcon != null && titleIcon.length() != 0) {
            C555440Ljf c555440Ljf2 = new C555440Ljf(this.f);
            c555440Ljf2.LIZ.LIZLLL = titleIcon;
            c555440Ljf2.LIZ("cause_WorkBenchMissionViewHolder2");
            ImFrescoHelper.loadFresco(c555440Ljf2.LIZ);
        } else {
            ImFrescoHelper.LIZ.getClass();
            ImFrescoHelper.LJJIL("WorkBenchMissionViewHolder2", "");
        }
        DmtTextView dmtTextView2 = this.g;
        AbsMissionCardStyle absMissionCardStyle5 = this.i;
        if (absMissionCardStyle5 != null) {
            title = absMissionCardStyle5.getTitle();
        } else {
            title = null;
        }
        dmtTextView2.setText(title);
        MissionCardBody missionCardBody = this.j;
        if (missionCardBody != null && missionCardBody.getUnreadDot()) {
            z = true;
        } else {
            z = false;
        }
        if (z && !this.a.LIZIZ(this.j)) {
            this.d.setVisibility(0);
        } else {
            this.d.setVisibility(8);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        AbsMissionCardStyle absMissionCardStyle6 = this.i;
        if (absMissionCardStyle6 != null) {
            type = absMissionCardStyle6.getType();
        } else {
            type = null;
        }
        if (!TextUtils.isEmpty(type)) {
            AbsMissionCardStyle absMissionCardStyle7 = this.i;
            if (absMissionCardStyle7 != null) {
                type2 = absMissionCardStyle7.getType();
            } else {
                type2 = null;
            }
            spannableStringBuilder.append((CharSequence) type2).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h.getContext(), R.color.__res_0x7f0601f2)), 0, spannableStringBuilder.length(), 33);
        }
        AbsMissionCardStyle absMissionCardStyle8 = this.i;
        if (absMissionCardStyle8 != null && (missionTags2 = absMissionCardStyle8.getMissionTags()) != null && C1748690vUu.LIZIZ(missionTags2)) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 && (absMissionCardStyle = this.i) != null && (missionTags = absMissionCardStyle.getMissionTags()) != null) {
            int i = 0;
            for (Object obj : missionTags) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                spannableStringBuilder.append((CharSequence) " | ").append((CharSequence) obj).setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.h.getContext(), R.color.__res_0x7f060198)), spannableStringBuilder.length(), spannableStringBuilder.length(), 33);
                i = i2;
            }
        }
        if (spannableStringBuilder.length() > 0) {
            this.h.setText(spannableStringBuilder);
            this.h.setVisibility(0);
        } else {
            this.h.setVisibility(8);
        }
        DmtTextView dmtTextView3 = this.e;
        AbsMissionCardStyle absMissionCardStyle9 = this.i;
        if (absMissionCardStyle9 != null) {
            status = absMissionCardStyle9.getStatus();
        }
        if (status != null) {
            if (status.intValue() == 1) {
                dmtTextView3.setVisibility(0);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f060103);
                dmtTextView3.setText(C0FEA.LIZ(R.string.__res_0x7f114b36));
                dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                Context context = dmtTextView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                dmtTextView3.setBackground(i2(context, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2));
                return;
            }
            if (status.intValue() == 2) {
                dmtTextView3.setVisibility(0);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f0601e7);
                dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
                dmtTextView3.setText(C0FEA.LIZ(R.string.__res_0x7f114b39));
                Context context2 = dmtTextView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                dmtTextView3.setBackground(i2(context2, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22));
                return;
            }
            if (status.intValue() == 3) {
                dmtTextView3.setVisibility(0);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f060153);
                dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23);
                dmtTextView3.setText(C0FEA.LIZ(R.string.__res_0x7f114b38));
                Context context3 = dmtTextView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                dmtTextView3.setBackground(i2(context3, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor23));
                return;
            }
            if (status.intValue() == 4) {
                dmtTextView3.setVisibility(0);
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView3.getContext(), R.color.__res_0x7f060198);
                dmtTextView3.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24);
                dmtTextView3.setText(C0FEA.LIZ(R.string.__res_0x7f114b37));
                Context context4 = dmtTextView3.getContext();
                Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                dmtTextView3.setBackground(i2(context4, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor24));
                return;
            }
        }
        dmtTextView3.setVisibility(8);
    }

    public final void j2(String clickMethod) {
        String string;
        String missionId;
        String logExtra;
        Integer missionSource;
        Integer status;
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("page_type", "business_task");
        c1849320y7D.LJJIFFI("click_method", clickMethod);
        AbsMissionCardStyle absMissionCardStyle = this.i;
        String string2 = null;
        if (absMissionCardStyle != null && (status = absMissionCardStyle.getStatus()) != null) {
            string = status.toString();
        } else {
            string = null;
        }
        c1849320y7D.LJJIFFI("task_status", string);
        MissionCardBody missionCardBody = this.j;
        if (missionCardBody != null) {
            missionId = missionCardBody.getMissionId();
        } else {
            missionId = null;
        }
        c1849320y7D.LJJIFFI("task_id", missionId);
        MissionCardBody missionCardBody2 = this.j;
        if (missionCardBody2 != null) {
            logExtra = missionCardBody2.getLogExtra();
        } else {
            logExtra = null;
        }
        c1849320y7D.LJJIFFI("log_extra", logExtra);
        MissionCardBody missionCardBody3 = this.j;
        if (missionCardBody3 != null && (missionSource = missionCardBody3.getMissionSource()) != null) {
            string2 = missionSource.toString();
        }
        c1849320y7D.LJJIFFI("task_type", string2);
        C1866710yZG.LJFF("business_task_detail_click", c1849320y7D.builder());
    }

    public static Drawable i2(Context context, int i) {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColor((RangesKt___RangesKt.coerceAtMost(255, RangesKt___RangesKt.coerceAtLeast(0, (int) (0.1f * 255))) << 24) + (i & ViewCompat.MEASURED_SIZE_MASK));
        gradientDrawable.setCornerRadius(DuxUnitExtensionKt.LIZIZ(context, 4.0f));
        return gradientDrawable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20539015Ij(View itemView, C15IZ listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yp1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yp5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yp2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.yp3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0o4_res_0x7f0aadc4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vz6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS79S0100000_42(this, 80));
    }
}
