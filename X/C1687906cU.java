package X;

import android.view.View;
import android.widget.TextView;
import com.bytedance.android.livesdk.common.MarqueeTextView;

/* renamed from: X.06cU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1687906cU {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(View view, int i) {
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i);
        } else {
            if (!(view instanceof MarqueeTextView)) {
                return;
            }
            ((MarqueeTextView) view).setTextColor(i);
        }
    }
}
