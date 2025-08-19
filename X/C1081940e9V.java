package X;

import Y.ACListenerS14S0300000_13;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.common.utils.UExKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.im.abtest.IMSharePanelMoreBtnStyleExp;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.service.experiment.ImSharePanelMoreBtnExp;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0e9V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1081940e9V extends AbstractC1081900e9R {
    public static final /* synthetic */ int f = 0;
    public final AvatarImageView d;
    public final int e;

    @Override // X.AbstractC1081900e9R
    public final Pair<View, List<View>> i2() {
        return new Pair<>(this.itemView, CollectionsKt__CollectionsJVMKt.listOf(this.d));
    }

    @Override // X.AbstractC1081900e9R
    public final void h2(IMContact contact) {
        Context contextLIZJ;
        Bundle extras;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(contact, "contact");
        super.h2(contact);
        Activity activityLJ = C1740710vI2.LJ();
        if (activityLJ == null || (contextLIZJ = activityLJ.getBaseContext()) == null) {
            contextLIZJ = C1740710vI2.LIZJ();
        }
        Drawable drawable = ContextCompat.getDrawable(contextLIZJ, this.e);
        if (drawable != null) {
            drawable.setAutoMirrored(true);
        }
        if (IMSharePanelMoreBtnStyleExp.LIZ()) {
            this.d.setImageResource(this.e);
        } else {
            this.d.setImageDrawable(drawable);
        }
        try {
            SharePackage sharePackage = this.a.b;
            if (sharePackage != null && (extras = sharePackage.getExtras()) != null && extras.getBoolean("has_benefit")) {
                ViewGroup.LayoutParams layoutParams = this.d.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.sd.sha.pa.vie.sha164", "ubenpoi1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1081940e9V(View itemView, SharePanelViewModel viewModel, boolean z) {
        int i;
        super(itemView, viewModel, false);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.bqe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.dml);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        AvatarImageView avatarImageView = (AvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.d = avatarImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.si5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        if (viewModel.f10870t) {
            if (IMSharePanelMoreBtnStyleExp.LIZ()) {
                i = R.drawable.im_ic_im_morewhite_douyin_light_new;
            } else {
                i = R.drawable.im_ic_im_morewhite_douyin_light;
            }
        } else if (viewModel.l) {
            if (IMSharePanelMoreBtnStyleExp.LIZ()) {
                i = R.drawable.im_ic_im_morewhite_douyin_night_new;
            } else {
                i = R.drawable.im_ic_im_more_landscape;
            }
        } else if (IMSharePanelMoreBtnStyleExp.LIZ()) {
            i = R.drawable.im_ic_im_morewhite_douyin_new;
        } else {
            i = R.drawable.im_ic_im_morewhite_douyin;
        }
        this.e = i;
        if (Intrinsics.areEqual(ImSharePanelMoreBtnExp.LIZ().LIZJ(), Boolean.TRUE)) {
            textView.setText(ImSharePanelMoreBtnExp.LIZ().LIZ());
        }
        if (viewModel.f10870t) {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(itemView.getContext(), R.color.__res_0x7f0610dc));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(itemView, new ACListenerS14S0300000_13(this, itemView, viewModel, 13));
        if (viewModel.q) {
            int iLIZIZ = UExKt.LIZIZ(4);
            avatarImageView.setScaleType(ImageView.ScaleType.FIT_XY);
            avatarImageView.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
        }
        C1435805cv.LIZJ(avatarImageView, textView.getText().toString());
        if (z && PlatformAbility.LIZIZ.getShare().enableElderMode()) {
            C1081990e9a.LIZ(textView, Float.valueOf(18.0f));
            C1081990e9a.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 134, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 9);
        }
    }
}
