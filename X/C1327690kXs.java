package X;

import Y.ACListenerS31S1100000_4;
import Y.ATListenerS248S0000000_4;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;

/* renamed from: X.0kXs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1327690kXs extends RecyclerView.ViewHolder {
    public final LinearLayout a;
    public final Context b;
    public final /* synthetic */ C1327680kXr c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1327690kXs(C1327680kXr c1327680kXr, View view) {
        super(view);
        this.c = c1327680kXr;
        this.a = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.r05);
        AppCompatTextView appCompatTextView = (AppCompatTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.title);
        ProfileLargeFontModeUtil.LIZ.getClass();
        appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(13));
        Drawable drawable = ContextCompat.getDrawable(view.getContext(), R.drawable.__res_0x7f08512e);
        if (drawable != null) {
            drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIIZILJ(15), ProfileLargeFontModeUtil.LJIIZILJ(15));
        }
        appCompatTextView.setCompoundDrawables(drawable, null, null, null);
        this.b = view.getContext();
    }

    public final void h2(String str, boolean z) {
        if (this.b != null) {
            CommonItemView commonItemView = new CommonItemView(this.b, null);
            PandaViewUtils.LIZ(commonItemView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commonItemView, new ViewGroup.LayoutParams(-1, -2));
            commonItemView.setRightIconRes(0);
            commonItemView.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b, R.color.__res_0x7f060004));
            this.c.getClass();
            if (commonItemView.getIvwRight() != null) {
                LayoutParamExtensionsKt.LJII(0, commonItemView.getIvwRight());
            }
            if (commonItemView.getIvwLeft() != null) {
                ProfileLargeFontModeUtil.LIZ.LIZLLL(20, commonItemView.getIvwLeft());
            }
            if (commonItemView.getTvwLeft() != null) {
                TextView tvwLeft = commonItemView.getTvwLeft();
                ProfileLargeFontModeUtil.LIZ.getClass();
                tvwLeft.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            if (commonItemView.getTvwRight() != null) {
                TextView tvwRight = commonItemView.getTvwRight();
                ProfileLargeFontModeUtil.LIZ.getClass();
                tvwRight.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
            }
            if (commonItemView.getIvwRight() != null) {
                ProfileLargeFontModeUtil.LIZ.LIZLLL(20, commonItemView.getIvwRight());
            }
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(commonItemView, new ATListenerS248S0000000_4(2));
            commonItemView.setLeftText(str);
            if (z) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(commonItemView, new ACListenerS31S1100000_4(this, str, 10));
            }
            this.a.addView(commonItemView, new LinearLayout.LayoutParams(-1, -2));
        }
    }
}
