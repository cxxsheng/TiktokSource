package X;

import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.activity.SearchResultActivity;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217930hgq {
    public final AppCompatActivity LIZ;
    public final Function0<Unit> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final GestureDetector LJI;
    public final GestureDetector LJII;
    public final Lazy LJIIIIZZ;

    public C1217930hgq(SearchResultActivity activity, Function0 onBack) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        this.LIZ = activity;
        this.LIZIZ = onBack;
        int screenWidth2 = ScreenUtils.getScreenWidth2(activity);
        this.LIZJ = screenWidth2;
        this.LIZLLL = (int) (screenWidth2 * 0.1282051282051282d);
        this.LJ = 100.0f;
        this.LJFF = 100.0f;
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 912));
        this.LJI = new GestureDetector(activity, new GestureDetector.SimpleOnGestureListener() { // from class: X.0hgr
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent == null) {
                    return false;
                }
                if (motionEvent.getX() > this.a.LIZLLL) {
                    float x = motionEvent.getX();
                    C1217930hgq c1217930hgq = this.a;
                    if (x < c1217930hgq.LIZJ - c1217930hgq.LIZLLL) {
                        return false;
                    }
                }
                return true;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    float x = motionEvent.getX();
                    float x2 = e2.getX() - motionEvent.getX();
                    float y = e2.getY() - motionEvent.getY();
                    if ((x <= this.a.LIZLLL || x >= r2.LIZJ - r1) && Math.abs(x2) > Math.abs(y) && Math.abs(x2) > this.a.LJ) {
                        float fAbs = Math.abs(f);
                        C1217930hgq c1217930hgq = this.a;
                        if (fAbs > c1217930hgq.LJFF) {
                            if ((x2 > 0.0f && x <= c1217930hgq.LIZLLL) || (x2 < 0.0f && x >= c1217930hgq.LIZJ - c1217930hgq.LIZLLL)) {
                                c1217930hgq.LIZIZ.invoke();
                                return true;
                            }
                            return false;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            }
        });
        this.LJII = new GestureDetector(activity, new GestureDetector.SimpleOnGestureListener() { // from class: X.0hgp
            public List<C1778206r3> a = new ArrayList();

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ((ArrayList) this.a).clear();
                ViewGroup viewGroup = (ViewGroup) this.b.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(viewGroup, "access$getRootView(...)");
                this.a = C1217930hgq.LIZ(e.getRawX(), e.getRawY(), viewGroup);
                return false;
            }

            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onFling(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (motionEvent != null) {
                    float x = e2.getX() - motionEvent.getX();
                    if (Math.abs(x) > Math.abs(e2.getY() - motionEvent.getY()) && Math.abs(x) > this.b.LIZLLL && Math.abs(f) > this.b.LJFF && x > 0.0f) {
                        if (!((ArrayList) this.a).isEmpty()) {
                            List<C1778206r3> list = this.a;
                            if (!(list instanceof Collection) || !list.isEmpty()) {
                                Iterator<C1778206r3> it = list.iterator();
                                while (it.hasNext()) {
                                    if (!(!it.next().LIZIZ)) {
                                    }
                                }
                            }
                        }
                        this.b.LIZIZ.invoke();
                        return true;
                    }
                }
                return false;
            }
        });
    }

    public static List LIZ(float f, float f2, ViewGroup viewGroup) {
        ArrayList arrayList = new ArrayList();
        for (int childCount = viewGroup.getChildCount() - 1; -1 < childCount; childCount--) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getVisibility() == 0) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, iArr);
                float f3 = iArr[0];
                float f4 = iArr[1];
                if (f >= f3 && f <= f3 + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() && f2 >= f4 && f2 <= f4 + viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight()) {
                    if (ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, -1) || ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1)) {
                        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        arrayList.add(new C1778206r3(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, -1), ViewCompat.canScrollHorizontally(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, 1)));
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                        arrayList.addAll(LIZ(f, f2, (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt));
                    }
                }
            }
        }
        return arrayList;
    }
}
