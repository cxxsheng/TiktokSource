package X;

import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import com.ss.android.ugc.aweme.search.utils.SearchTouchDelegate;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hxu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228510hxu extends TouchDelegate {
    public final ArrayList<TouchDelegate> LIZ;
    public final ArrayList<TouchDelegate> LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1228510hxu(View view) {
        super(SearchTouchDelegate.LJI, view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = new ArrayList<>();
        this.LIZIZ = new ArrayList<>();
    }

    @Override // android.view.TouchDelegate
    public final boolean onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        float x = event.getX();
        float y = event.getY();
        Iterator<TouchDelegate> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            TouchDelegate next = it.next();
            event.setLocation(x, y);
            if (next.onTouchEvent(event)) {
                return true;
            }
        }
        Iterator<TouchDelegate> it2 = this.LIZ.iterator();
        while (it2.hasNext()) {
            TouchDelegate next2 = it2.next();
            event.setLocation(x, y);
            if (next2.onTouchEvent(event)) {
                return true;
            }
        }
        return false;
    }
}
