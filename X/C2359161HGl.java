package X;

import android.widget.ImageView;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.1HGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2359161HGl {
    public final ImageView LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final ImageView LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final /* synthetic */ C2359141HGj LJI;

    public C2359161HGl(C2359141HGj c2359141HGj) {
        this.LJI = c2359141HGj;
        ImageView imageView = new ImageView(c2359141HGj.getContext());
        this.LIZ = imageView;
        this.LIZIZ = (int) c2359141HGj.LIZ(12.0f);
        this.LIZJ = (int) c2359141HGj.LIZ(8.0f);
        ImageView imageView2 = new ImageView(c2359141HGj.getContext());
        this.LIZLLL = imageView2;
        this.LJ = (int) c2359141HGj.LIZ(12.0f);
        this.LJFF = (int) c2359141HGj.LIZ(2.0f);
        int i = c2359141HGj.getBean().LIZLLL;
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    imageView.setVisibility(8);
                } else {
                    imageView.setImageResource(R.drawable.__res_0x7f083141);
                }
            } else {
                imageView.setImageResource(R.drawable.__res_0x7f083140);
            }
        } else {
            imageView.setImageResource(R.drawable.__res_0x7f083142);
        }
        c2359141HGj.addView(imageView);
        imageView2.setImageResource(R.drawable.__res_0x7f08313e);
        c2359141HGj.addView(imageView2);
    }
}
