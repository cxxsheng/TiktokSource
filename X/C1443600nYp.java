package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.widget.PreviewInteractModeChooserWidget;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1443600nYp {
    public final AudioInteractMode LIZ;
    public final C1443610nYq LIZIZ;
    public final String LIZJ;
    public final View LIZLLL;
    public final ImageView LJ;
    public final TextView LJFF;
    public boolean LJI;

    public final void LIZ() {
        if (this.LJI) {
            this.LJFF.setAlpha(1.0f);
            if (!C1443590nYo.LIZ(this.LIZJ)) {
                this.LJ.setImageResource(this.LIZIZ.LIZJ);
                return;
            }
            return;
        }
        this.LJFF.setAlpha(0.5f);
        if (C1443590nYo.LIZ(this.LIZJ)) {
            return;
        }
        this.LJ.setImageResource(this.LIZIZ.LIZIZ);
    }

    public C1443600nYp(Context context, AudioInteractMode mode, C1443610nYq tab, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(tab, "tab");
        this.LIZ = mode;
        this.LIZIZ = tab;
        this.LIZJ = str;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d386b, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.LIZLLL = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJ = imageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJFF = textView;
        textView.setText(tab.LIZ);
        if (C1443590nYo.LIZ(str)) {
            imageView.setVisibility(8);
            Lazy<String> lazy = PreviewInteractModeChooserWidget.r;
            String strLJJIII = tab.LIZ;
            if (mode == AudioInteractMode.Chorus) {
                if (StartPageAbConfig.LIZ()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119066);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                } else if (StartPageAbConfig.LIZIZ() || StartPageAbConfig.LIZJ()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119065);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                }
            } else if (mode == AudioInteractMode.Radio) {
                if (StartPageAbConfig.LIZ()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119069);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                } else if (StartPageAbConfig.LIZIZ() || StartPageAbConfig.LIZJ()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119068);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                }
            }
            textView.setText(strLJJIII);
        }
        LiveAccessibilityHelper.LIZ(viewInflate, String.valueOf(tab.LIZ));
        LIZ();
    }
}
