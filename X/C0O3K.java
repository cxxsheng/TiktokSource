package X;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.widget.TextView;
import com.bytedance.common.utility.Logger;
import java.util.HashMap;

/* renamed from: X.0O3K, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3K {
    public static final HashMap<String, Typeface> LIZ = new HashMap<>();

    public static void LIZ(TextView textView) {
        if (!TextUtils.isEmpty("fonts/ByteNumber-Bold.ttf") && textView != null) {
            Context context = textView.getContext();
            Typeface typefaceCreateFromAsset = null;
            if (!TextUtils.isEmpty("fonts/ByteNumber-Bold.ttf")) {
                HashMap<String, Typeface> map = LIZ;
                if (!map.containsKey("fonts/ByteNumber-Bold.ttf") && context != null) {
                    try {
                        typefaceCreateFromAsset = Typeface.createFromAsset(context.getApplicationContext().getAssets(), "fonts/ByteNumber-Bold.ttf");
                    } catch (Throwable th) {
                        if (Logger.debug()) {
                            Logger.throwException(th);
                        }
                    }
                    LIZ.put("fonts/ByteNumber-Bold.ttf", typefaceCreateFromAsset);
                } else {
                    typefaceCreateFromAsset = map.get("fonts/ByteNumber-Bold.ttf");
                }
            }
            if (textView.getTypeface() != typefaceCreateFromAsset) {
                textView.setTypeface(typefaceCreateFromAsset);
            }
        }
    }
}
