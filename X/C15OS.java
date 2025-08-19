package X;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15OS, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15OS extends AbstractC1572370quW {
    public static final C15OP LIZJ = new C15OT() { // from class: X.15OP
        @Override // X.C15OT
        public final float LIZJ() {
            return 10.0f;
        }

        @Override // X.C15OT
        public final int LIZ() {
            if (TiktokSkinHelper.isNightMode()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99FFFFFF");
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#99161823");
        }

        @Override // X.C15OT
        public final Drawable LIZIZ() {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor;
            if (TiktokSkinHelper.isNightMode()) {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#19FFFFFF");
            } else {
                iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#0C161823");
            }
            GradientDrawable gradientDrawable = new GradientDrawable();
            gradientDrawable.setColor(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            gradientDrawable.setShape(0);
            gradientDrawable.setCornerRadius(UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 4.0f));
            return gradientDrawable;
        }
    };
    public static final C15OR LIZLLL = new C15OT() { // from class: X.15OR
        @Override // X.C15OT
        public final int LIZ() {
            return -1;
        }

        @Override // X.C15OT
        public final Drawable LIZIZ() {
            return null;
        }

        @Override // X.C15OT
        public final float LIZJ() {
            return 11.0f;
        }
    };
    public final C15OT LIZIZ;

    @Override // X.AbstractC1572370quW
    public final String LIZIZ() {
        return "1269";
    }

    @Override // X.AbstractC1572370quW
    public final int LIZJ() {
        return R.layout.__res_0x7f0d01ba;
    }

    public C15OS(C15OT style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.LIZIZ = style;
    }

    @Override // X.AbstractC1572370quW
    public final void LJ(ViewGroup viewContainer, JSONObject componentData, Aweme aweme, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewContainer, R.id._2v_res_0x7f0a04d6);
        if (duxTextView != null) {
            duxTextView.setTextSize(this.LIZIZ.LIZJ());
            String strOptString = componentData.optString("text");
            if (strOptString != null && strOptString.length() != 0) {
                duxTextView.setText(strOptString);
            } else {
                duxTextView.setText("广告");
            }
            duxTextView.setTextColor(this.LIZIZ.LIZ());
            duxTextView.setBackground(this.LIZIZ.LIZIZ());
        }
    }
}
