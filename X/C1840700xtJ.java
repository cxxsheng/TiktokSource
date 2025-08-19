package X;

import android.graphics.Bitmap;
import android.graphics.drawable.VectorDrawable;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.GestureDetectorCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xtJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840700xtJ extends C858520XfL {
    public final RecyclerView a;
    public final boolean b;
    public final Function2<View, Integer, Unit> c;
    public final GestureDetectorCompat d;

    @Override // X.C858520XfL, androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        return this.d.onTouchEvent(e);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1840700xtJ(RecyclerView recyclerView, boolean z, Function2<? super View, ? super Integer, Unit> sectionClickListener) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(sectionClickListener, "sectionClickListener");
        this.a = recyclerView;
        this.b = z;
        this.c = sectionClickListener;
        this.d = new GestureDetectorCompat(recyclerView.getContext(), new GestureDetector.SimpleOnGestureListener() { // from class: X.0xtI
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                int i;
                C1840680xtH c1840680xtH;
                int width;
                int intrinsicWidth;
                Intrinsics.checkNotNullParameter(e, "e");
                float x = e.getX();
                float y = e.getY();
                this.a.a.findChildViewUnder(x, y);
                this.a.a.getItemDecorationCount();
                RecyclerView recyclerView2 = this.a.a;
                RecyclerView.ItemDecoration itemDecorationAt = null;
                if (recyclerView2 != null) {
                    itemDecorationAt = recyclerView2.getItemDecorationAt(0);
                }
                if ((itemDecorationAt instanceof C1840680xtH) && (c1840680xtH = (C1840680xtH) itemDecorationAt) != null) {
                    int iWidth = c1840680xtH.f.width();
                    Bitmap bitmap = c1840680xtH.g;
                    if (bitmap != null) {
                        width = bitmap.getWidth();
                    } else {
                        width = 0;
                    }
                    int i2 = iWidth + width;
                    VectorDrawable vectorDrawable = c1840680xtH.h;
                    if (vectorDrawable != null) {
                        intrinsicWidth = vectorDrawable.getIntrinsicWidth();
                    } else {
                        intrinsicWidth = 0;
                    }
                    i = i2 + intrinsicWidth + ((int) c1840680xtH.i);
                } else {
                    i = 0;
                }
                int childCount = this.a.a.getChildCount();
                float fDp2px = DuxUnitExtensionKt.dp2px(35.0f);
                for (int i3 = 0; i3 < childCount; i3++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.a.a, i3);
                    float y2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getY() - fDp2px;
                    if (this.a.a.findChildViewUnder(x, y) == null && y >= y2 && y < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getY() && (this.a.b || (x >= (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth()) - i && x < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getX() + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth()))) {
                        if (C1373505Ja.LIZ(1200)) {
                            return false;
                        }
                        this.a.c.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, Integer.valueOf(this.a.a.getChildAdapterPosition(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)));
                        return true;
                    }
                }
                return false;
            }
        });
    }
}
