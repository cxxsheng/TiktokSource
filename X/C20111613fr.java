package X;

import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.widget.TextView;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.13fr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20111613fr {
    public final C20111713fs LIZ;
    public final SparseArray<View> LIZIZ = new SparseArray<>();
    public final ConcurrentHashMap<String, View> LIZJ = new ConcurrentHashMap<>();

    public C20111613fr(Context context) {
        this.LIZ = new C20111713fs(context);
    }

    public final void LIZ(String str, String str2) throws Throwable {
        if (str == null) {
            return;
        }
        View view = this.LIZJ.get(str);
        if (view == null) {
            this.LIZJ.put(str, this.LIZ.LIZ(str, str2));
            return;
        }
        this.LIZ.getClass();
        TextView textView = C20111713fs.LIZIZ(view).LIZIZ;
        if (textView == null) {
            return;
        }
        textView.setText(str2);
    }

    public final void LIZIZ(int i, String str) throws Throwable {
        View view = this.LIZIZ.get(i);
        if (view == null) {
            C20111713fs c20111713fs = this.LIZ;
            this.LIZIZ.put(i, c20111713fs.LIZ(c20111713fs.LIZ.getString(i), str));
        } else {
            this.LIZ.getClass();
            TextView textView = C20111713fs.LIZIZ(view).LIZIZ;
            if (textView == null) {
                return;
            }
            textView.setText(str);
        }
    }
}
