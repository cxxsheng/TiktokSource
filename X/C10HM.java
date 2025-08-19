package X;

import Y.ACListenerS26S0200000_13;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatButton;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ProfileCollectLargeFontModeExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10HM, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10HM extends AbstractC1331840keZ<C0MC9> {
    public final InterfaceC1477705jg B;

    public C10HM() {
        this(0);
    }

    public C10HM(int i) {
        C10HO onAwemeClickListener = new InterfaceC1477705jg() { // from class: X.10HO
            @Override // X.InterfaceC1477705jg
            public final void onClick(View view, Aweme aweme, String str) {
            }

            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickDiggItem(View view, Aweme aweme, int i2) {
            }

            @Override // X.InterfaceC1477705jg
            public final /* synthetic */ void onClickWithType(View view, Aweme aweme, String str, int i2) {
            }
        };
        Intrinsics.checkNotNullParameter(onAwemeClickListener, "onAwemeClickListener");
        this.B = onAwemeClickListener;
        this.mShowFooter = false;
    }

    @Override // X.AbstractC1331840keZ
    public final RecyclerView.ViewHolder LLLLZLLIL(int i, ViewGroup viewGroup) throws Throwable {
        Context context;
        if (viewGroup != null) {
            context = viewGroup.getContext();
        } else {
            context = null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d332d, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return new C10HN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, this.B);
    }

    @Override // X.AbstractC1331840keZ
    public final void LLLLZLL(int i, RecyclerView.ViewHolder viewHolder) {
        int size;
        C0MC9 c0mc9;
        String strLIZJ;
        int iIntValue;
        Integer numLIZIZ;
        List<T> list = this.mItems;
        if (list != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size > i) {
            Intrinsics.checkNotNull(viewHolder, "null cannot be cast to non-null type com.ss.android.ugc.aweme.favorites.ui.RecommendFolderHolder");
            C10HN c10hn = (C10HN) viewHolder;
            List<T> list2 = this.mItems;
            Aweme awemeLIZ = null;
            if (list2 != 0) {
                c0mc9 = (C0MC9) list2.get(i);
            } else {
                c0mc9 = null;
            }
            TextView textView = (TextView) c10hn.P0.getValue();
            if (c0mc9 == null || (strLIZJ = c0mc9.LIZJ()) == null) {
                strLIZJ = "";
            }
            textView.setText(strLIZJ);
            TextView textView2 = (TextView) c10hn.V0.getValue();
            StringBuilder sb = StringBuilderCache.get();
            if (c0mc9 != null && (numLIZIZ = c0mc9.LIZIZ()) != null) {
                iIntValue = numLIZIZ.intValue();
            } else {
                iIntValue = 0;
            }
            sb.append(iIntValue);
            sb.append("个作品");
            textView2.setText(StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener((View) c10hn.b1.getValue(), new ACListenerS26S0200000_13(c10hn, c0mc9, 15));
            if (ProfileCollectLargeFontModeExp.LIZ()) {
                AppCompatTextView appCompatTextView = (AppCompatTextView) c10hn.P0.getValue();
                ProfileLargeFontModeUtil.LIZ.getClass();
                appCompatTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(15));
                ((AppCompatTextView) c10hn.V0.getValue()).setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(14));
                ((AppCompatButton) c10hn.b1.getValue()).setTextSize(0, ProfileLargeFontModeUtil.LJIIZILJ(12));
                View view = (View) c10hn.b1.getValue();
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.View");
                IndicatorExternalsKt.LIZ(view, ProfileLargeFontModeUtil.LJIIZILJ(54));
                View view2 = (View) c10hn.b1.getValue();
                Intrinsics.checkNotNull(view2, "null cannot be cast to non-null type android.view.View");
                PandaViewUtils.LJIILIIL(view2, ProfileLargeFontModeUtil.LJIIZILJ(24));
            }
            if (c0mc9 != null) {
                awemeLIZ = c0mc9.LIZ();
            }
            c10hn.p2(awemeLIZ, i, true, "recommend_collection_folder", true, 16);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id.fcj);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id._2wp_res_0x7f0abb9e);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id._3gk_res_0x7f0abf60);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id._2jn_res_0x7f0ab98f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id._4oo_res_0x7f0ac6f7);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id.phr);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id.yxv);
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id.lkw);
            ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10hn.itemView, R.id.i_m_res_0x7f0a3f43);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
            imageView.setVisibility(8);
            imageView2.setVisibility(8);
        }
    }
}
