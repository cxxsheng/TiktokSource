package X;

import android.graphics.Rect;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.GlobalHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0hy5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1228620hy5 {
    public final ViewGroup LIZ;
    public final String LIZIZ;
    public View LIZJ;
    public final C1228630hy6 LIZLLL;
    public float LJ;
    public float LJFF;
    public boolean LJI;
    public final AtomicBoolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final void LIZ() {
        if (this.LIZLLL.LIZ() && this.LIZLLL.LIZJ() && !this.LJII.get() && this.LIZJ != null) {
            this.LJII.set(true);
            GlobalHandler.LJFF(new Runnable() { // from class: X.0hy4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    C1228620hy5 c1228620hy5 = this.a;
                    View view2 = c1228620hy5.LIZJ;
                    if (view2 != null) {
                        Rect rect = new Rect();
                        View view3 = c1228620hy5.LIZJ;
                        Intrinsics.checkNotNull(view3);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view3, rect);
                        new Rect(rect);
                        rect.top -= C1621630sBy.LIZJ(c1228620hy5.LIZLLL.LIZLLL());
                        Object parent = view2.getParent();
                        if ((parent instanceof View) && (view = (View) parent) != null) {
                            view.setTouchDelegate(new TouchDelegate(rect, c1228620hy5, view2) { // from class: X.0hxx
                                public final Rect LIZ;
                                public final C1228620hy5 LIZIZ;
                                public final View LIZJ;
                                public final int LIZLLL;
                                public final int LJ;

                                @Override // android.view.TouchDelegate
                                public final boolean onTouchEvent(MotionEvent event) {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    if (this.LIZ.contains((int) event.getX(), (int) event.getY())) {
                                        return this.LIZIZ.LIZIZ(event.getRawX() - this.LIZLLL, event.getRawY() - this.LJ, event.getAction(), "3");
                                    }
                                    return super.onTouchEvent(event);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(rect, view2);
                                    Intrinsics.checkNotNullParameter(rect, "bounds");
                                    Intrinsics.checkNotNullParameter(c1228620hy5, "expand");
                                    Intrinsics.checkNotNullParameter(view2, "delegateView");
                                    this.LIZ = rect;
                                    this.LIZIZ = c1228620hy5;
                                    this.LIZJ = view2;
                                    int[] iArr = new int[2];
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view2, iArr);
                                    this.LIZLLL = iArr[0];
                                    this.LJ = iArr[1];
                                }
                            });
                        }
                    }
                    this.a.LJII.set(false);
                }
            });
        }
    }

    public C1228620hy5(ViewGroup mToolbarContainer) {
        Intrinsics.checkNotNullParameter(mToolbarContainer, "mToolbarContainer");
        this.LIZ = mToolbarContainer;
        this.LIZIZ = "LiveToolbarExpand";
        C1228630hy6 value = C1228640hy7.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZLLL = value;
        this.LJ = -1.0f;
        this.LJFF = -1.0f;
        this.LJII = new AtomicBoolean(false);
        this.LJIIIZ = true;
    }

    public final boolean LIZIZ(final float f, final float f2, int i, final String type) {
        boolean z;
        final String string;
        Intrinsics.checkNotNullParameter(type, "type");
        if (!this.LJIIIZ || this.LJIIIIZZ || this.LIZ.getVisibility() != 0) {
            return false;
        }
        if (i != 0) {
            if (i != 1) {
                if (i == 2 && (Math.abs(f - this.LJ) > ViewConfiguration.getTouchSlop() || Math.abs(f2 - this.LJFF) > ViewConfiguration.getTouchSlop())) {
                    this.LJI = true;
                }
            } else {
                if (!this.LJI) {
                    if (this.LJ != -1.0f && this.LJFF != -1.0f && Math.abs(f - r1) < ViewConfiguration.getTouchSlop() && Math.abs(f2 - this.LJFF) < ViewConfiguration.getTouchSlop()) {
                        if (f > 0.0f && f < this.LIZ.getWidth()) {
                            int childCount = this.LIZ.getChildCount();
                            final int i2 = 0;
                            int width = 0;
                            while (true) {
                                if (i2 >= childCount) {
                                    break;
                                }
                                View childAt = this.LIZ.getChildAt(i2);
                                if (childAt.getVisibility() != 8) {
                                    if (childAt.getLayoutParams() != null) {
                                        ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
                                        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                        width += marginLayoutParams.leftMargin + childAt.getWidth() + marginLayoutParams.rightMargin;
                                    } else {
                                        width += childAt.getWidth();
                                    }
                                    if (f < width) {
                                        if (i2 >= 0 && i2 < this.LIZ.getChildCount()) {
                                            View childAt2 = this.LIZ.getChildAt(i2);
                                            if ((childAt2 instanceof View) && childAt2 != null) {
                                                ArrayList<View> touchables = childAt2.getTouchables();
                                                Intrinsics.checkNotNullExpressionValue(touchables, "getTouchables(...)");
                                                Object tag = childAt2.getTag(R.id._1fl_res_0x7f0ab2a1);
                                                if (Intrinsics.areEqual(tag, (Object) 29)) {
                                                    z = this.LJI;
                                                } else {
                                                    if (tag == null) {
                                                        String str = this.LIZIZ;
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("toolbar tag is null, view:");
                                                        sb.append(childAt2);
                                                        ALogger.d(str, StringBuilderCache.release(sb));
                                                        string = childAt2.toString();
                                                    } else {
                                                        string = tag.toString();
                                                    }
                                                    Intrinsics.checkNotNull(string);
                                                    if (touchables.size() == 1) {
                                                        touchables.get(0).performClick();
                                                    } else if (touchables.size() > 1 && this.LIZLLL.LIZIZ()) {
                                                        long jUptimeMillis = SystemClock.uptimeMillis();
                                                        childAt2.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 0, childAt2.getWidth() / 2.0f, childAt2.getHeight() / 2.0f, 0));
                                                        long jUptimeMillis2 = SystemClock.uptimeMillis();
                                                        childAt2.dispatchTouchEvent(MotionEvent.obtain(jUptimeMillis2, jUptimeMillis2, 1, childAt2.getWidth() / 2.0f, childAt2.getHeight() / 2.0f, 0));
                                                    }
                                                    TimonTransmit.android_view_View_post(childAt2, new Runnable() { // from class: X.0ZdQ
                                                        public CallbackRunnable _d_p;

                                                        @Override // java.lang.Runnable
                                                        public final void run() throws JSONException {
                                                            C1228620hy5 c1228620hy5 = this.a;
                                                            String type2 = type;
                                                            float f3 = f;
                                                            float f4 = f2;
                                                            int i3 = i2;
                                                            String info = string;
                                                            c1228620hy5.getClass();
                                                            Intrinsics.checkNotNullParameter(type2, "type");
                                                            Intrinsics.checkNotNullParameter(info, "info");
                                                            HashMap map = new HashMap();
                                                            JSONObject jSONObject = new JSONObject();
                                                            jSONObject.put("x", Float.valueOf(f3));
                                                            jSONObject.put("y", Float.valueOf(f4));
                                                            jSONObject.put("position", i3);
                                                            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("info", info));
                                                            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                                                            map.put(Scene.SCENE_SERVICE, "3");
                                                            map.put("time", String.valueOf(System.currentTimeMillis()));
                                                            map.put("type", type2);
                                                            map.put("detail", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                                                            C04QF c04qfLJI = C936980aNh.LJI();
                                                            if (c04qfLJI != null) {
                                                                c04qfLJI.sendLog("livesdk_use_behavior_recognition", map, new Object[0]);
                                                            }
                                                        }
                                                    });
                                                }
                                            } else {
                                                z = this.LJI;
                                            }
                                        }
                                    }
                                }
                                i2++;
                            }
                        }
                        this.LJ = -1.0f;
                        this.LJFF = -1.0f;
                    }
                }
                return !z;
            }
        } else {
            this.LJ = f;
            this.LJFF = f2;
            this.LJI = false;
        }
        z = this.LJI;
        return !z;
    }
}
