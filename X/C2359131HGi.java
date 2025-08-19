package X;

import android.text.TextUtils;
import android.widget.TextView;

/* renamed from: X.1HGi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359131HGi {
    public final int LIZ;
    public final int LIZIZ;
    public final TextView LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final /* synthetic */ C2359141HGj LJI;

    public C2359131HGi(C2359141HGj c2359141HGj) {
        this.LJI = c2359141HGj;
        this.LIZ = (int) c2359141HGj.LIZ(5.0f);
        this.LIZIZ = (int) c2359141HGj.LIZ(1.0f);
        TextView textView = new TextView(c2359141HGj.getContext());
        textView.setTextSize(c2359141HGj.b);
        textView.setTextColor(-1);
        textView.setGravity(19);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setSingleLine();
        this.LIZJ = textView;
        this.LIZLLL = (int) c2359141HGj.LIZ(12.0f);
        this.LJ = (int) c2359141HGj.LIZ(24.0f);
        this.LJFF = (int) c2359141HGj.LIZ(20.0f);
        textView.setText(c2359141HGj.getBean().LIZJ);
        c2359141HGj.addView(textView);
    }
}
