package X;

import Y.ACListenerS61S0100000_24;
import android.app.Activity;
import android.content.Intent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.experiment.ProfileChallengeTabLargeFontModeExp;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0dmf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067780dmf extends RecyclerView.ViewHolder implements InterfaceC1031000cpL {
    public final TextView a;
    public final RemoteImageView b;
    public final LinearLayout c;
    public final TextView d;
    public Challenge e;
    public Activity f;

    @Override // X.InterfaceC1031000cpL
    public final void K1() {
        String stringExtra;
        boolean z;
        Intent intent;
        Challenge challenge = this.e;
        if (challenge == null) {
            return;
        }
        Activity activity = this.f;
        if (activity != null && (intent = activity.getIntent()) != null) {
            stringExtra = intent.getStringExtra("enter_method");
        } else {
            stringExtra = null;
        }
        if (stringExtra != null && !StringsKt__StringsKt.isBlank(stringExtra)) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            String cid = challenge.getCid();
            String strLIZIZ = C1067770dme.LIZIZ(1);
            EventMapBuilder eventMapBuilderLIZ = C1067770dme.LIZ("tag", "collection_tag");
            eventMapBuilderLIZ.appendParam("tag_id", cid);
            eventMapBuilderLIZ.appendParam("enter_method", stringExtra);
            TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ, eventMapBuilderLIZ.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onTagItemAction", "(ILjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
            return;
        }
        String cid2 = challenge.getCid();
        String strLIZIZ2 = C1067770dme.LIZIZ(1);
        EventMapBuilder eventMapBuilderLIZ2 = C1067770dme.LIZ("tag", "collection_tag");
        eventMapBuilderLIZ2.appendParam("tag_id", cid2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(strLIZIZ2, eventMapBuilderLIZ2.builder(), "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "com.ss.android.ugc.aweme.favorites.utils.FavoritesMobUtils", "onTagItemAction", "(ILjava/lang/String;)V", ProfileManager.VERSION);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1067780dmf(View itemView) {
        boolean z;
        float fLJIJJ;
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c_0_res_0x7f0a19d6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.a = textView;
        this.b = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wzp);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.wdf);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pua);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        LinearLayout linearLayout = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.c = linearLayout;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.c_w_res_0x7f0a19d2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3iu_res_0x7f0abfbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.d = textView2;
        float textSize = textView.getTextSize();
        ProfileLargeFontModeUtil.LIZ.getClass();
        Lazy lazy = ProfileChallengeTabLargeFontModeExp.LIZ;
        if (((Number) lazy.getValue()).intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            fLJIJJ = ProfileLargeFontModeUtil.LJIJJ();
        } else {
            fLJIJJ = 1.0f;
        }
        textView.setTextSize(0, textSize * fLJIJJ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout, new ACListenerS61S0100000_24(this, 79));
        textView2.setTextSize(0, textView2.getTextSize() * (((Number) lazy.getValue()).intValue() == 1 ? ProfileLargeFontModeUtil.LJIJJ() : 1.0f));
    }
}
