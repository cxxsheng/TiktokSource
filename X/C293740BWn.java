package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.0BWn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C293740BWn extends RecyclerView.ItemDecoration {
    public static final int e = C1621630sBy.LIZJ(32.0f);
    public static final int f = C1621630sBy.LIZJ(16.0f);
    public static final int g = C1621630sBy.LIZJ(13.0f);
    public final Paint a;
    public final Paint b;
    public final Rect c = new Rect();
    public IRoom d;

    public C293740BWn() {
        Paint paint = new Paint(1);
        this.a = paint;
        paint.setColor(-1);
        Paint paint2 = new Paint(1);
        this.b = paint2;
        paint2.setTextSize(g);
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#57161823"));
    }

    public final String LIZLLL(int i, List list) {
        Object obj = list.get(i);
        if (!(obj instanceof ILinkPlayerInfoBridge) && !(obj instanceof C0BX5) && !(obj instanceof C1269704rE) && !(obj instanceof C0BX1)) {
            if (list.get(i) instanceof C0B78) {
                if (!C0BQO.LIZ() && !C0BQO.LIZIZ()) {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119cd6);
                }
                if (C0BQO.LIZ()) {
                    IRoom iRoom = this.d;
                    if (iRoom != null && iRoom.getRoomVisibilityRange() == 15) {
                        return C1621630sBy.LJJIII(R.string.__res_0x7f119d4c);
                    }
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119d4d);
                }
                if (C0BQO.LIZIZ()) {
                    return C1621630sBy.LJJIII(R.string.__res_0x7f119d4e);
                }
                return C1621630sBy.LJJIII(R.string.__res_0x7f119cd6);
            }
            if (list.get(i) instanceof C293730BWm) {
                return C1621630sBy.LJJIII(R.string.__res_0x7f119cd6);
            }
            return "";
        }
        return C1621630sBy.LJJIII(R.string.__res_0x7f119cd4);
    }

    public final boolean LJ(int i, List list) {
        if (i > 0 && i < list.size()) {
            if (list.get(i) instanceof ILinkPlayerInfoBridge) {
                boolean z = list.get(i - 1) instanceof C0BX0;
                if (!(!(r2 instanceof ILinkPlayerInfoBridge)) || z) {
                    return false;
                }
                return true;
            }
            if (list.get(i) instanceof C293730BWm) {
                return !(list.get(i - 1) instanceof C293730BWm);
            }
            if (list.get(i) instanceof C0B78) {
                return !(list.get(i - 1) instanceof C0B78);
            }
            if (list.get(i) instanceof C0BX1) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getAdapter() != null) {
            List<?> list = ((C849740XEz) recyclerView.getAdapter()).a;
            int childCount = recyclerView.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = recyclerView.getChildAt(i);
                int childLayoutPosition = recyclerView.getChildLayoutPosition(childAt);
                if (LJ(childLayoutPosition, list)) {
                    int top = childAt.getTop();
                    int i2 = e;
                    canvas.drawRect(0.0f, top - i2, recyclerView.getWidth(), childAt.getTop(), this.a);
                    this.b.getTextBounds(LIZLLL(childLayoutPosition, list), 0, LIZLLL(childLayoutPosition, list).length(), this.c);
                    canvas.drawText(LIZLLL(childLayoutPosition, list), f, (childAt.getTop() - (i2 / 2)) + (this.c.height() / 2), this.b);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getAdapter() != null && recyclerView.getLayoutManager() != null) {
            List<?> list = ((C849740XEz) recyclerView.getAdapter()).a;
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) recyclerView.getLayoutManager()).findFirstVisibleItemPosition();
            if (recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition) != null) {
                View view = recyclerView.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition).itemView;
                if (LJ(iFindFirstVisibleItemPosition + 1, list)) {
                    if (iFindFirstVisibleItemPosition != 0) {
                        canvas.drawRect(0.0f, view.getTop() - recyclerView.getWidth(), recyclerView.getWidth(), Math.min(e, view.getBottom()), this.a);
                        this.b.getTextBounds(LIZLLL(iFindFirstVisibleItemPosition, list), 0, LIZLLL(iFindFirstVisibleItemPosition, list).length(), this.c);
                        canvas.drawText(LIZLLL(iFindFirstVisibleItemPosition, list), f, ((this.c.height() / 2) - (r6 / 2)) + r5, this.b);
                    }
                } else if (iFindFirstVisibleItemPosition != 0) {
                    canvas.drawRect(0.0f, 0.0f, recyclerView.getWidth(), e, this.a);
                    this.b.getTextBounds(LIZLLL(iFindFirstVisibleItemPosition, list), 0, LIZLLL(iFindFirstVisibleItemPosition, list).length(), this.c);
                    canvas.drawText(LIZLLL(iFindFirstVisibleItemPosition, list), f, (r5 / 2) + (this.c.height() / 2), this.b);
                }
                canvas.save();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        if (recyclerView.getAdapter() != null) {
            if (LJ(recyclerView.getChildLayoutPosition(view), ((C849740XEz) recyclerView.getAdapter()).a)) {
                rect.top = e;
            }
        }
    }
}
