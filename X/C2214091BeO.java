package X;

import android.view.View;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1BeO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public class C2214091BeO {
    public float LIZ(View view) {
        Float f = (Float) view.getTag(R.id.wtn);
        if (f != null) {
            return view.getAlpha() / f.floatValue();
        }
        return view.getAlpha();
    }
}
