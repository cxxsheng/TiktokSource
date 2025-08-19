package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.utils.VrUtils;
import com.bytedance.android.livesdk.utils.SettingKeyUtils;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdk.widget.LiveVerticalViewPager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06VG, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06VG implements C06OH {
    public final C06VI LIZ;
    public final View LIZIZ;
    public final DataCenter LIZJ;
    public WeakReference<LiveVerticalViewPager> LIZLLL;
    public WeakReference<GestureDetectLayout> LJ;
    public float LJFF;
    public float LJI;
    public boolean LJII;
    public final int LJIIIIZZ;
    public boolean LJIIIZ;
    public final Rect LJIIJ;
    public final GestureDetector LJIIJJI;
    public final C06VT LJIIL;

    @Override // X.C06OH
    public final C06OM getConfig() {
        return this.LJIIL;
    }

    @Override // X.C06OH
    public final boolean LIZLLL(ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        return false;
    }

    public final boolean LJFF(MotionEvent motionEvent) {
        if (motionEvent.getActionMasked() != 3 || motionEvent.getX() != 0.0f || motionEvent.getY() != 0.0f) {
            return false;
        }
        return true;
    }

    public final ViewGroup LJI(View view) {
        if (view instanceof LiveVerticalViewPager) {
            return (ViewGroup) view;
        }
        Object parent = view.getParent();
        if (parent instanceof View) {
            return LJI((View) parent);
        }
        return null;
    }

    public final boolean LJ(MotionEvent motionEvent) {
        boolean z;
        InterfaceC1162704Zy<ArrayList<C06VK>> interfaceC1162704ZyJn1;
        ArrayList<C06VK> value;
        C06VI c06vi = this.LIZ;
        if (c06vi != null && c06vi.JG()) {
            z = true;
        } else {
            z = false;
        }
        boolean z2 = !z;
        boolean z3 = !VrUtils.LJIIZILJ(this.LIZJ, false);
        if (z2 && z3) {
            return false;
        }
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL == null || (interfaceC1162704ZyJn1 = roomContextLIZLLL.jn1()) == null || (value = interfaceC1162704ZyJn1.getValue()) == null) {
            return true;
        }
        Iterator<C06VK> it = value.iterator();
        while (it.hasNext()) {
            C06VK next = it.next();
            View view = next.LIZ.get();
            if (view != null && view.getVisibility() == 0) {
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                int i = iArr[0];
                Rect rect = new Rect(i, iArr[1], view.getWidth() + i, iArr[1] + view.getHeight());
                if (view.getGlobalVisibleRect(new Rect()) && rect.contains((int) motionEvent.getRawX(), (int) motionEvent.getRawY()) && !next.LIZIZ) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // X.C06OH
    public final boolean LIZJ(MotionEvent motionEvent, ViewGroup viewGroup) {
        C1542005u3.LIZ(viewGroup, motionEvent);
        return false;
    }

    @Override // X.C06OH
    public final boolean LIZIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        boolean zLJ;
        C06VI c06vi;
        C06VI c06vi2;
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
            zLJ = LJ(ev);
            if (zLJ) {
                if (!this.LJIIIZ) {
                    c06vi2.fi1(ev);
                }
            }
        } else {
            C06VI c06vi3 = this.LIZ;
            if (c06vi3 != null && c06vi3.JG() && !this.LJIIIZ && VrUtils.LJFF()) {
                zLJ = true;
                if (!this.LJIIIZ && (c06vi = this.LIZ) != null && c06vi.JG() && !LJFF(ev) && (c06vi2 = this.LIZ) != null) {
                    c06vi2.fi1(ev);
                }
            } else {
                zLJ = false;
            }
        }
        if (!LJFF(ev) && !this.LJIIIZ) {
            this.LJIIJJI.onTouchEvent(ev);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("consume:");
        sb.append(zLJ);
        sb.append("\tonTouchEvent:");
        sb.append(ev);
        ALogger.d("behavior-VrPlayerGestureBehavior", StringBuilderCache.release(sb));
        return zLJ;
    }

    @Override // X.C06OH
    public final boolean LIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        LiveVerticalViewPager liveVerticalViewPager;
        WeakReference<GestureDetectLayout> weakReference;
        LiveVerticalViewPager liveVerticalViewPager2;
        LiveVerticalViewPager liveVerticalViewPager3;
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        float x = ev.getX();
        float y = ev.getY();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInterceptTouchEvent: ");
        sb.append(ev);
        ALogger.d("behavior-VrPlayerGestureBehavior", StringBuilderCache.release(sb));
        int action = ev.getAction() & 255;
        if (action != 0) {
            if (action != 2) {
                if (action == 3) {
                    this.LJIIIZ = false;
                    this.LJII = false;
                }
            } else if (!this.LJIIIZ) {
                WeakReference<LiveVerticalViewPager> weakReference2 = this.LIZLLL;
                if (weakReference2 != null && (liveVerticalViewPager3 = weakReference2.get()) != null) {
                    liveVerticalViewPager3.requestDisallowInterceptTouchEvent(true);
                }
                if (this.LJFF == Float.MIN_VALUE) {
                    this.LJFF = x;
                }
                if (this.LJI == Float.MIN_VALUE) {
                    this.LJI = y;
                }
                float f = y - this.LJI;
                float f2 = x - this.LJFF;
                if (Math.abs(f) > this.LJIIIIZZ || Math.abs(f2) > this.LJIIIIZZ) {
                    this.LJII = true;
                    ALogger.d("behavior-VrPlayerGestureBehavior", "onInterceptTouchEvent: 拦截消费啦");
                }
            } else {
                WeakReference<LiveVerticalViewPager> weakReference3 = this.LIZLLL;
                if (weakReference3 != null && (liveVerticalViewPager2 = weakReference3.get()) != null) {
                    liveVerticalViewPager2.requestDisallowInterceptTouchEvent(false);
                }
            }
        } else {
            this.LJFF = ev.getX();
            this.LJI = ev.getY();
            this.LJII = false;
            this.LJIIIZ = false;
            WeakReference<LiveVerticalViewPager> weakReference4 = this.LIZLLL;
            if (weakReference4 == null || weakReference4.get() == null) {
                ViewGroup viewGroupLJI = LJI(gestureDetectLayout);
                if (viewGroupLJI instanceof LiveVerticalViewPager) {
                    this.LIZLLL = new WeakReference<>(viewGroupLJI);
                }
            }
            if ((gestureDetectLayout instanceof GestureDetectLayout) && ((weakReference = this.LJ) == null || weakReference.get() == null)) {
                this.LJ = new WeakReference<>(gestureDetectLayout);
            }
            float f3 = this.LJFF;
            float f4 = this.LJI;
            C0QIG.LIZ(gestureDetectLayout, this.LIZIZ, this.LJIIJ);
            try {
                boolean zContains = this.LJIIJ.contains((int) f3, (int) f4);
                this.LJIIJ.setEmpty();
                this.LJIIIZ = zContains;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("是否点击了方向指示器：");
                sb2.append(this.LJIIIZ);
                ALogger.d("behavior-VrPlayerGestureBehavior", StringBuilderCache.release(sb2));
                WeakReference<LiveVerticalViewPager> weakReference5 = this.LIZLLL;
                if (weakReference5 != null && (liveVerticalViewPager = weakReference5.get()) != null) {
                    liveVerticalViewPager.requestDisallowInterceptTouchEvent(true);
                }
            } catch (Throwable th) {
                this.LJIIJ.setEmpty();
                throw th;
            }
        }
        if (SettingKeyUtils.LJI() && SettingKeyUtils.LJFF()) {
            return LJ(ev);
        }
        C06VI c06vi = this.LIZ;
        if (c06vi != null && c06vi.JG() && this.LJII && VrUtils.LJFF()) {
            return true;
        }
        return false;
    }

    public C06VG(Context ctx, C06VI c06vi, View vrDirectionIndicator, DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(vrDirectionIndicator, "vrDirectionIndicator");
        this.LIZ = c06vi;
        this.LIZIZ = vrDirectionIndicator;
        this.LIZJ = dataCenter;
        this.LJFF = Float.MIN_VALUE;
        this.LJI = Float.MIN_VALUE;
        int scaledTouchSlop = ViewConfiguration.get(vrDirectionIndicator.getContext()).getScaledTouchSlop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("touchSlop:");
        sb.append(scaledTouchSlop);
        ALogger.d("behavior-VrPlayerGestureBehavior", StringBuilderCache.release(sb));
        this.LJIIIIZZ = scaledTouchSlop;
        this.LJIIJ = new Rect();
        this.LJIIJJI = new GestureDetector(ctx, new GestureDetector.SimpleOnGestureListener() { // from class: X.06VJ
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
            public final boolean onDoubleTap(MotionEvent e) {
                boolean zBooleanValue;
                InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtKh0;
                InterfaceC1162204Zt<? extends Boolean> interfaceC1162204ZtAw0;
                Intrinsics.checkNotNullParameter(e, "e");
                C06VI c06vi2 = this.a.LIZ;
                if (c06vi2 != null) {
                    c06vi2.cC0();
                }
                C06VI c06vi3 = this.a.LIZ;
                boolean zBooleanValue2 = false;
                if (c06vi3 != null && (interfaceC1162204ZtAw0 = c06vi3.aw0()) != null) {
                    zBooleanValue = interfaceC1162204ZtAw0.getValue().booleanValue();
                } else {
                    zBooleanValue = false;
                }
                C06VI c06vi4 = this.a.LIZ;
                if (c06vi4 != null && (interfaceC1162204ZtKh0 = c06vi4.kh0()) != null) {
                    zBooleanValue2 = interfaceC1162204ZtKh0.getValue().booleanValue();
                }
                C059H.LIZIZ("doubleclick", zBooleanValue, zBooleanValue2);
                return true;
            }
        });
        this.LJIIL = C06VT.LIZJ;
    }
}
