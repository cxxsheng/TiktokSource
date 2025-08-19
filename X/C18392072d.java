package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.072d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18392072d extends RecyclerView.ItemDecoration {
    public static final int e = C1621630sBy.LIZJ(44.0f);
    public static final int f = C1621630sBy.LIZJ(16.0f);
    public static final int g = C1621630sBy.LIZJ(15.0f);
    public final Paint a;
    public final Paint b;
    public final Paint c;
    public final Rect d;

    public C18392072d() {
        Paint paint = new Paint(1);
        this.a = paint;
        Paint paint2 = new Paint(1);
        this.b = paint2;
        Paint paint3 = new Paint(1);
        this.c = paint3;
        this.d = new Rect();
        paint2.setColor(ViewCompat.MEASURED_STATE_MASK);
        paint.setColor(0);
        paint3.setTextSize(g);
        paint3.setColor(-1);
    }

    public final String LIZLLL(int i, List list) {
        Object obj = list.get(i);
        if (obj instanceof EpisodeGroup) {
            Object obj2 = list.get(i);
            Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup");
            return String.valueOf(((EpisodeGroup) obj2).groupName);
        }
        if (obj instanceof C18389072a) {
            Object obj3 = list.get(i);
            Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.replay.adapter.EpisodeWrapper");
            return String.valueOf(((C18389072a) obj3).LIZIZ);
        }
        return "";
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDraw(Canvas c, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getAdapter() != null) {
            RecyclerView.Adapter adapter = parent.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
            List<?> list = ((C849740XEz) adapter).a;
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            int childCount = parent.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = parent.getChildAt(i);
                int childLayoutPosition = parent.getChildLayoutPosition(childAt);
                if (list.size() > childLayoutPosition && (list.get(childLayoutPosition) instanceof EpisodeGroup)) {
                    int top = childAt.getTop();
                    int i2 = e;
                    c.drawRect(0.0f, top - i2, parent.getWidth(), childAt.getTop(), this.a);
                    this.c.getTextBounds(LIZLLL(childLayoutPosition, list), 0, LIZLLL(childLayoutPosition, list).length(), this.d);
                    c.drawText(LIZLLL(childLayoutPosition, list), f, (childAt.getTop() - ((i2 - 6) / 2)) + (this.d.height() / 2), this.c);
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void onDrawOver(Canvas c, RecyclerView parent, RecyclerView.State state) {
        View view;
        boolean z;
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getAdapter() != null && parent.getLayoutManager() != null) {
            RecyclerView.Adapter adapter = parent.getAdapter();
            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type me.drakeet.multitype.MultiTypeAdapter");
            List<?> list = ((C849740XEz) adapter).a;
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
            Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
            int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
            RecyclerView.ViewHolder viewHolderFindViewHolderForAdapterPosition = parent.findViewHolderForAdapterPosition(iFindFirstVisibleItemPosition);
            if (viewHolderFindViewHolderForAdapterPosition != null && (view = viewHolderFindViewHolderForAdapterPosition.itemView) != null) {
                int i = iFindFirstVisibleItemPosition + 1;
                if (list.size() <= i) {
                    z = false;
                } else {
                    z = list.get(i) instanceof EpisodeGroup;
                }
                if (z && iFindFirstVisibleItemPosition != 0) {
                    int i2 = e;
                    int iMin = Math.min(i2, view.getBottom());
                    this.c.getTextBounds(LIZLLL(iFindFirstVisibleItemPosition, list), 0, LIZLLL(iFindFirstVisibleItemPosition, list).length(), this.d);
                    if (C1833306zw.LIZLLL) {
                        Bitmap bitmapLIZ = C1833306zw.LIZ();
                        if (bitmapLIZ != null) {
                            Rect rect = new Rect(0, 0, parent.getWidth(), iMin);
                            if (view.getBottom() < i2) {
                                new Matrix().postTranslate(0.0f, i2 - iMin);
                                int i3 = (int) (iMin + 0.5d);
                                if (i3 > 0 && i3 <= bitmapLIZ.getHeight()) {
                                    int width = parent.getWidth();
                                    if (width > bitmapLIZ.getWidth()) {
                                        width = bitmapLIZ.getWidth();
                                    }
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapLIZ, 0, 0, width, i3);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                                    c.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, (Rect) null, rect, this.b);
                                }
                            } else {
                                c.drawBitmap(bitmapLIZ, (Rect) null, rect, this.b);
                            }
                        }
                        c.drawText(LIZLLL(iFindFirstVisibleItemPosition, list), f, ((this.d.height() / 2) - ((i2 - 6) / 2)) + iMin, this.c);
                    } else {
                        c.drawRect(new Rect(0, 0, parent.getWidth(), iMin), this.b);
                        c.drawText(LIZLLL(iFindFirstVisibleItemPosition, list), f, ((this.d.height() / 2) - ((i2 - 6) / 2)) + iMin, this.c);
                    }
                } else {
                    Rect rect2 = new Rect(0, 0, parent.getWidth(), e);
                    if (C1833306zw.LIZLLL) {
                        Bitmap bitmapLIZ2 = C1833306zw.LIZ();
                        if (bitmapLIZ2 != null) {
                            c.drawBitmap(bitmapLIZ2, (Rect) null, rect2, this.b);
                        }
                    } else {
                        c.drawRect(rect2, this.b);
                    }
                    this.c.getTextBounds(LIZLLL(iFindFirstVisibleItemPosition, list), 0, LIZLLL(iFindFirstVisibleItemPosition, list).length(), this.d);
                    c.drawText(LIZLLL(iFindFirstVisibleItemPosition, list), f, ((r7 + 6) / 2) + (this.d.height() / 2), this.c);
                }
                c.save();
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
    public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
        Intrinsics.checkNotNullParameter(outRect, "outRect");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(state, "state");
        if (parent.getAdapter() != null) {
            C849740XEz c849740XEz = (C849740XEz) parent.getAdapter();
            Intrinsics.checkNotNull(c849740XEz);
            List<?> list = c849740XEz.a;
            Intrinsics.checkNotNullExpressionValue(list, "getItems(...)");
            int childLayoutPosition = parent.getChildLayoutPosition(view);
            if (list.size() > childLayoutPosition && (list.get(childLayoutPosition) instanceof EpisodeGroup)) {
                outRect.top = e;
            }
        }
    }
}
