package X;

import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.style.ImageSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VideoResolutionItem;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06kj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1739006kj extends AbstractC1711206gF {
    public final void LJIILL(VideoResolutionItem videoResolutionItem, TextView textView, View view) {
        int i;
        Drawable drawableMutate;
        String key;
        String name;
        Object obj = null;
        String key2 = null;
        if (!LJIIIZ() && !LJII()) {
            if (videoResolutionItem != null) {
                key2 = videoResolutionItem.getKey();
            }
            if (C907870Zck.LIZJ(key2)) {
                if (textView != null) {
                    Rect rect = new Rect(0, C1621630sBy.LIZJ(7.0f), C1621630sBy.LIZJ(63.0f), C1621630sBy.LIZJ(28.0f));
                    SpannableString spannableString = new SpannableString("音画增强");
                    Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086b4c);
                    Intrinsics.checkNotNullExpressionValue(drawableLJIIJJI, "getDrawable(...)");
                    drawableLJIIJJI.setBounds(rect);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ImageSpan(drawableLJIIJJI, 1), 0, 4, 17);
                    textView.setText(spannableString);
                    return;
                }
                return;
            }
            if (textView == null) {
                return;
            }
            if (videoResolutionItem == null || (name = videoResolutionItem.getName()) == null) {
                name = "";
            }
            textView.setText(C1738906ki.LIZ(name, LJIIIZ()));
            return;
        }
        if (view != null) {
            Iterator<T> it = C907870Zck.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                C1736406kJ c1736406kJ = (C1736406kJ) next;
                if (videoResolutionItem != null) {
                    key = videoResolutionItem.getKey();
                } else {
                    key = null;
                }
                if (Intrinsics.areEqual(key, c1736406kJ.LIZ)) {
                    obj = next;
                    break;
                }
            }
            C1736406kJ c1736406kJ2 = (C1736406kJ) obj;
            if (c1736406kJ2 != null) {
                i = c1736406kJ2.LIZJ;
            } else {
                i = R.drawable.__res_0x7f086d0d;
            }
            view.setBackgroundResource(i);
            Drawable background = view.getBackground();
            if (background != null && (drawableMutate = background.mutate()) != null) {
                drawableMutate.setColorFilter(-15329245, PorterDuff.Mode.SRC_ATOP);
            }
        }
    }
}
