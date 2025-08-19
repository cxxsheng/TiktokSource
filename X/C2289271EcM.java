package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;

/* renamed from: X.1EcM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2289271EcM {
    public boolean LIZ = true;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;
    public List<RecyclerView.ViewHolder> LJIIIZ;
    public boolean LJIIJ;

    public final void LIZ(View view) {
        int viewLayoutPosition;
        int size = this.LJIIIZ.size();
        View view2 = null;
        int i = UserPublishActiveness.INVALID_VALUE;
        int i2 = 0;
        while (true) {
            if (i2 < size) {
                View view3 = this.LJIIIZ.get(i2).itemView;
                RecyclerView.LayoutParams layoutParams = (RecyclerView.LayoutParams) view3.getLayoutParams();
                if (view3 != view && !layoutParams.isItemRemoved() && (viewLayoutPosition = (layoutParams.getViewLayoutPosition() - this.LIZLLL) * this.LJ) >= 0 && viewLayoutPosition < i) {
                    view2 = view3;
                    if (viewLayoutPosition == 0) {
                        break;
                    } else {
                        i = viewLayoutPosition;
                    }
                }
                i2++;
            } else if (view2 == null) {
                this.LIZLLL = -1;
                return;
            }
        }
        this.LIZLLL = ((RecyclerView.LayoutParams) view2.getLayoutParams()).getViewLayoutPosition();
    }
}
