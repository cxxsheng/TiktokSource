package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.DebugScreenLogOpenSettings;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uHj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1702080uHj {
    public boolean LIZIZ;
    public Drawable LIZJ;
    public Drawable LIZLLL;
    public String LJFF;
    public String LJI;
    public String LJII;
    public View.OnClickListener LJIIIIZZ;
    public FrescoLoadParams LJIILIIL;
    public String LJIILJJIL;
    public ViewGroup.MarginLayoutParams LJIILL;
    public String LJIJ;
    public boolean LJJ;
    public boolean LJJII;
    public CharSequence LJJIIJ;
    public View.OnClickListener LJJIIZ;
    public View.OnClickListener LJJIIZI;
    public View.OnClickListener LJJIJ;
    public FrescoLoadParams LJJIJIL;
    public String LJJIL;
    public CharSequence LJJJ;
    public String LJJJJL;
    public UrlModel LJJJJLI;
    public UrlModel LJJJLIIL;
    public String LJJJZ;
    public long LJJL;
    public boolean LJJLIIIIJ;
    public String LJJLIIIJ;
    public boolean LIZ = true;
    public boolean LJ = true;
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public int LJIIL = -1;
    public int LJIILLIIL = -1;
    public int LJIIZILJ = -1;
    public int LJIJI = -1;
    public int LJIJJ = -1;
    public int LJIJJLI = -1;
    public int LJIL = -1;
    public int LJJI = -1;
    public int LJJIFFI = -1;
    public int LJJIII = -1;
    public int LJJIIJZLJL = -1;
    public int LJJIJIIJI = -1;
    public int LJJIJIIJIL = -1;
    public int LJJIJL = -1;
    public int LJJIJLIJ = -1;
    public int LJJIZ = -1;
    public int LJJJI = -1;
    public int LJJJIL = -1;
    public int LJJJJ = -1;
    public int LJJJJI = -1;
    public int LJJJJIZL = -1;
    public int LJJJJJ = -1;
    public int LJJJJJL = -1;
    public int LJJJJLL = -1;
    public int LJJJJZ = -1;
    public boolean LJJJJZI = true;
    public int LJJJLL = -1;
    public int LJJJLZIJ = -1;
    public final StringBuilder LJJLI = new StringBuilder();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UiData(uiDataValid=");
        sb.append(this.LJJLIIIIJ);
        sb.append(", extraInfo=");
        sb.append(this.LJJLIIIJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (((Boolean) DebugScreenLogOpenSettings.LIZ.getValue()).booleanValue()) {
            long jNanoTime = System.nanoTime() / 1000;
            if (this.LJJJZ != null) {
                StringBuilder sb = this.LJJLI;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.LJJJZ);
                sb2.append(':');
                sb2.append(jNanoTime - this.LJJL);
                sb2.append(',');
                sb.append(StringBuilderCache.release(sb2));
            }
            this.LJJJZ = from;
            this.LJJL = jNanoTime;
        }
    }
}
