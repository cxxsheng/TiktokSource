package X;

import android.text.TextPaint;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.1BVJ, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BVJ {
    public static final /* synthetic */ int LIZ = 0;

    static {
        Keva.getRepo("bottom_tab_fix");
    }

    @JvmStatic
    public static final void LIZ(DuxTextView duxTextView, String str) {
        int paddingLeft;
        if (duxTextView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = duxTextView.getLayoutParams();
        TextPaint textPaint = new TextPaint();
        textPaint.setTextSize(duxTextView.getTextSize());
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (c1fj4.y4() && c1fj4.P3(duxTextView, str)) {
            return;
        }
        if (str != null && str.length() <= 1) {
            layoutParams.width = duxTextView.getMinWidth();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
            return;
        }
        if (c1fj4.y4()) {
            paddingLeft = UnitUtils.dp2px(c1fj4.J4()) * 2;
        } else {
            paddingLeft = duxTextView.getPaddingLeft() + duxTextView.getPaddingRight();
        }
        layoutParams.width = Math.max(((int) (textPaint.measureText(str) + paddingLeft)) + ((int) Math.ceil(UnitUtils.dp2px(1.0d))), duxTextView.getMinWidth());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
    }
}
