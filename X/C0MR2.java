package X;

import android.graphics.Rect;
import android.util.SparseArray;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MR2, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MR2 extends C858520XfL {
    public final RecyclerView a;
    public final C572580MQz b;
    public final InterfaceC572470MQo c;
    public final GestureDetectorCompat d;

    @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        return this.d.onTouchEvent(e);
    }

    public C0MR2(RecyclerView recyclerView, C572580MQz decor, C572340MQb c572340MQb) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(decor, "decor");
        this.a = recyclerView;
        this.b = decor;
        this.c = c572340MQb;
        this.d = new GestureDetectorCompat(recyclerView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0MR1
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Pair pair;
                Intrinsics.checkNotNullParameter(e, "e");
                C572580MQz c572580MQz = this.a.b;
                int x = (int) e.getX();
                int y = (int) e.getY();
                int size = c572580MQz.h.size();
                int i = 0;
                while (true) {
                    if (i < size) {
                        SparseArray<Rect> sparseArray = c572580MQz.h;
                        Rect rect = sparseArray.get(sparseArray.keyAt(i));
                        if (rect.contains(x, y)) {
                            pair = new Pair(Integer.valueOf(c572580MQz.h.keyAt(i)), rect);
                            break;
                        }
                        i++;
                    } else {
                        pair = new Pair(-1, new Rect());
                        break;
                    }
                }
                if (((Number) pair.getFirst()).intValue() != -1) {
                    C0MR2 c0mr2 = this.a;
                    C572580MQz c572580MQz2 = c0mr2.b;
                    View viewLIZ = c572580MQz2.e.LIZ(c0mr2.a, ((Number) pair.getFirst()).intValue());
                    if (viewLIZ != null) {
                        C0MR2 c0mr22 = this.a;
                        if (c0mr22.a.getAdapter() instanceof InterfaceC572550MQw) {
                            Object adapter = c0mr22.a.getAdapter();
                            Intrinsics.checkNotNull(adapter, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.picker.rips.list.sticky.StickyRecyclerHeadersAdapter<*>");
                            String strLJIIJJI = ((InterfaceC572550MQw) adapter).LJIIJJI(((Number) pair.getFirst()).intValue());
                            Intrinsics.checkNotNullExpressionValue(strLJIIJJI, "getHeaderId(...)");
                            InterfaceC572470MQo interfaceC572470MQo = this.a.c;
                            if (interfaceC572470MQo != null) {
                                interfaceC572470MQo.LIZ(viewLIZ, ((Number) pair.getFirst()).intValue(), (Rect) pair.getSecond(), strLJIIJJI, e);
                            }
                            this.a.a.playSoundEffect(0);
                            viewLIZ.onTouchEvent(e);
                            return true;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("A RecyclerView with ");
                        sb.append(C0MR2.class.getSimpleName());
                        sb.append(" requires a ");
                        sb.append(InterfaceC572550MQw.class.getSimpleName());
                        throw new IllegalStateException(StringBuilderCache.release(sb));
                    }
                }
                return false;
            }
        });
    }
}
