package X;

import Y.ACListenerS16S0200000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.utils.ScreenUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0k5f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1310200k5f extends RecyclerView.ViewHolder implements InterfaceC1310170k5c, InterfaceC1310180k5d {
    public Aweme a;
    public int b;
    public final /* synthetic */ C1310220k5h c;

    @Override // X.InterfaceC1310180k5d
    public abstract InterfaceC1309980k5J W();

    public abstract void j2(View view);

    public abstract void k2(int i);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1310200k5f(C1310220k5h c1310220k5h, View v) {
        super(v);
        Intrinsics.checkNotNullParameter(v, "v");
        this.c = c1310220k5h;
    }

    public final void i2(View view, Aweme aweme) {
        Float fValueOf;
        if (aweme == null) {
            return;
        }
        Video video = aweme.getVideo();
        Integer numValueOf = null;
        if (video != null) {
            fValueOf = Float.valueOf(video.getHeight());
        } else {
            fValueOf = null;
        }
        float fLJFF = C0G0D.LJFF(fValueOf);
        if (video != null) {
            numValueOf = Integer.valueOf(video.getWidth());
        }
        float fLJI = fLJFF / C0G0D.LJI(numValueOf);
        C1310220k5h c1310220k5h = this.c;
        Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
        c1310220k5h.getClass();
        final float screenWidth = fLJI * ((ScreenUtils.getScreenWidth(r0) * 2) / 3);
        C1310220k5h c1310220k5h2 = this.c;
        Intrinsics.checkNotNullExpressionValue(view.getContext(), "getContext(...)");
        c1310220k5h2.getClass();
        final float screenWidth2 = (((((ScreenUtils.getScreenWidth(r0) * 2) / 3) * 395) / 247) - screenWidth) / 2;
        final boolean z = false;
        UiExtKt.LJ(view, new Function1<ViewGroup.MarginLayoutParams, Unit>() { // from class: com.ss.android.ugc.aweme.teen.search.general.card.large_author.video_list.HorizontalVideoAdapter$BaseViewHolder$doAdaption$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup.MarginLayoutParams marginLayoutParams) {
                ViewGroup.MarginLayoutParams configMarginLayoutParams = marginLayoutParams;
                Intrinsics.checkNotNullParameter(configMarginLayoutParams, "$this$configMarginLayoutParams");
                if (z) {
                    configMarginLayoutParams.topMargin = (int) screenWidth2;
                }
                configMarginLayoutParams.height = (int) screenWidth;
                return Unit.INSTANCE;
            }
        });
    }

    public void h2(int i, int i2, Aweme aweme) {
        boolean z;
        String strLIZ;
        int i3;
        View view = this.itemView;
        i2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_d_res_0x7f0aaad2), aweme);
        i2(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_a_res_0x7f0aaacf), aweme);
        int i4 = 0;
        if (aweme != null && aweme.getAwemeType() == 68) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z8__res_0x7f0aaaa3)).setVisibility(0);
        } else {
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z8__res_0x7f0aaaa3)).setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z_c_res_0x7f0aaad1), new ACListenerS16S0200000_2(this, view, 1123));
        this.a = aweme;
        this.b = i;
        if (aweme != null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            C2203208dP.LIZ(itemView, C2203208dP.LIZJ(new ALambdaS888S0100000_4(aweme, 744)));
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.z_6_res_0x7f0aaaef)).setText(aweme.getDesc());
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.or__res_0x7f0a62a4);
            AwemeStatistics statistics = aweme.getStatistics();
            if (statistics != null) {
                strLIZ = C874400YBv.LIZ(statistics.getDiggCount());
            } else {
                strLIZ = null;
            }
            textView.setText(strLIZ);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fo__res_0x7f0a2916)).setText(C454410Hl6.LIZ(aweme.getCreateTime() * 1000, this.itemView.getContext()));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.fo__res_0x7f0a2916);
            if (aweme.getCreateTime() == 0) {
                i3 = 8;
            } else {
                i3 = 0;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i3);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_b_res_0x7f0a7859)).setText(aweme.teenSearchTag);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r_b_res_0x7f0a7859);
            String str = aweme.teenSearchTag;
            if (str == null || StringsKt__StringsKt.isBlank(str)) {
                i4 = 8;
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(i4);
        }
    }
}
