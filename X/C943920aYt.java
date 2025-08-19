package X;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

/* renamed from: X.0aYt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943920aYt {
    public static final Map<TextView, C1652710t06> LIZ = new HashMap(32);
    public static final Queue<Pair<String, List<SoftReference<TextView>>>> LIZIZ = new LinkedList();

    public static void LIZ(View view, List<SoftReference<TextView>> list) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                LIZ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i), list);
            }
            return;
        }
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (textView.getShadowRadius() != 0.0f && textView.getVisibility() == 0) {
                ((ArrayList) list).add(new SoftReference(textView));
            }
        }
    }
}
