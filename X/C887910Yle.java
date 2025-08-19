package X;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.OrientationHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;

/* renamed from: X.0Yle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C887910Yle extends RecyclerView.ItemDecoration {
    public float a;
    public final Paint b;
    public int c = 1;
    public boolean d;
    public int e;
    public int f;
    public int g;
    public OrientationHelper h;
    public OrientationHelper i;

    public C887910Yle() {
        Paint paint = new Paint();
        this.b = paint;
        paint.setAntiAlias(true);
        paint.setColor(0);
    }

    public final int LIZLLL(RecyclerView recyclerView, int i) {
        int iMin = Math.min(recyclerView.getChildCount(), i);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        OrientationHelper orientationHelper = null;
        if (layoutManager instanceof LinearLayoutManager) {
            LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
            if (linearLayoutManager.getOrientation() == 0) {
                OrientationHelper orientationHelper2 = this.i;
                if (orientationHelper2 == null || orientationHelper2.getLayoutManager() != linearLayoutManager) {
                    this.i = OrientationHelper.createHorizontalHelper(linearLayoutManager);
                }
                orientationHelper = this.i;
            } else if (linearLayoutManager.getOrientation() == 1) {
                OrientationHelper orientationHelper3 = this.h;
                if (orientationHelper3 == null || orientationHelper3.getLayoutManager() != linearLayoutManager) {
                    this.h = OrientationHelper.createVerticalHelper(linearLayoutManager);
                }
                orientationHelper = this.h;
            }
        }
        if (orientationHelper == null) {
            return 0;
        }
        int decoratedMeasurement = 0;
        for (int i2 = 0; i2 < iMin - 1; i2++) {
            decoratedMeasurement += orientationHelper.getDecoratedMeasurement(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i2));
        }
        return decoratedMeasurement;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas canvas, RecyclerView recyclerView, RecyclerView.State state) {
        super.onDraw(canvas, recyclerView, state);
        int childCount = recyclerView.getChildCount();
        for (int i = 0; i < childCount; i++) {
            if (recyclerView.getChildAdapterPosition(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(recyclerView, i)) != 0) {
                if (this.c == 1) {
                    canvas.drawRect(recyclerView.getPaddingLeft() + 0.0f, r3.getTop() - this.a, (recyclerView.getWidth() - recyclerView.getPaddingRight()) - 0.0f, r3.getTop(), this.b);
                } else {
                    canvas.drawRect(r3.getLeft() - this.a, recyclerView.getPaddingTop() + 0.0f, r3.getLeft(), (recyclerView.getHeight() - recyclerView.getPaddingBottom()) - 0.0f, this.b);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.State state) {
        int i;
        int width;
        int iLIZLLL;
        int iMax;
        super.getItemOffsets(rect, view, recyclerView, state);
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (adapter != null) {
            int itemCount = adapter.getItemCount();
            if (this.d && recyclerView.getChildAdapterPosition(view) == itemCount - this.e) {
                if (itemCount > 2 && recyclerView.getChildCount() == 2) {
                    iMax = 0;
                } else {
                    if (this.c == 1) {
                        width = recyclerView.getHeight();
                        iLIZLLL = LIZLLL(recyclerView, itemCount);
                    } else {
                        width = recyclerView.getWidth();
                        iLIZLLL = LIZLLL(recyclerView, itemCount);
                    }
                    iMax = Math.max(width - iLIZLLL, 0);
                }
                int i2 = iMax + this.g;
                if (this.c == 0) {
                    rect.left = i2;
                    return;
                } else {
                    rect.top = i2;
                    return;
                }
            }
        }
        if (recyclerView.getChildAdapterPosition(view) == 0 && (i = this.f) != 0) {
            if (this.c == 1) {
                rect.top = i;
                return;
            } else {
                rect.left = i;
                return;
            }
        }
        int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
        if (childAdapterPosition != 0) {
            if (this.c == 1) {
                rect.top = (int) this.a;
            } else {
                rect.left = (int) this.a;
            }
        } else {
            int i3 = this.f;
            if (this.c == 1) {
                rect.top = i3;
            } else {
                rect.left = i3;
            }
        }
        if (recyclerView.getAdapter() != null && childAdapterPosition == recyclerView.getAdapter().getItemCount() - 1) {
            int i4 = this.g;
            if (this.c == 1) {
                rect.bottom = i4;
            } else {
                rect.right = i4;
            }
        }
    }
}
