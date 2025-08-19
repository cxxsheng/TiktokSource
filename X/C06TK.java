package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPagerLayout;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.DoubleClickUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06TK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06TK implements C06OH {
    public static final /* synthetic */ int LJIJI = 0;
    public final String LIZ;
    public final int LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final int LJ;
    public VelocityTracker LJFF;
    public final Lazy LJI;
    public boolean LJII;
    public float LJIIIIZZ;
    public float LJIIIZ;
    public float LJIIJ;
    public float LJIIJJI;
    public float LJIIL;
    public float LJIILIIL;
    public boolean LJIILJJIL;
    public final Rect LJIILL;
    public boolean LJIILLIIL;
    public WeakReference<View> LJIIZILJ;
    public final C06VP LJIJ;

    @Override // X.C06OH
    public final C06OM getConfig() {
        return this.LJIJ;
    }

    @Override // X.C06OH
    public final boolean LIZLLL(ViewGroup gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        return false;
    }

    public static ViewGroup LJ(View view) {
        int childCount;
        if (view instanceof PublicScreenAreaPagerLayout) {
            return (ViewGroup) view;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0 && (childCount = viewGroup.getChildCount()) >= 0) {
                int i = 0;
                while (true) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt != null) {
                        ViewGroup viewGroupLJ = LJ(childAt);
                        if (viewGroupLJ instanceof PublicScreenAreaPagerLayout) {
                            return viewGroupLJ;
                        }
                    }
                    if (i != childCount) {
                        i++;
                    } else {
                        return null;
                    }
                }
            } else {
                return null;
            }
        } else {
            return null;
        }
    }

    @Override // X.C06OH
    public final boolean LIZJ(MotionEvent motionEvent, ViewGroup viewGroup) {
        C1542005u3.LIZ(viewGroup, motionEvent);
        return false;
    }

    public C06TK(Context ctx, View gestureDetectLayout) {
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.LIZ = "RightScroll2LeaveRoomGestureBehavior";
        this.LIZIZ = ViewConfiguration.get(ctx).getScaledTouchSlop();
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(257));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(258));
        this.LJ = ViewConfiguration.getMaximumFlingVelocity();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(gestureDetectLayout, 328));
        this.LJIIIIZZ = Float.MIN_VALUE;
        this.LJIIIZ = Float.MIN_VALUE;
        this.LJIILL = new Rect();
        this.LJIJ = C06VP.LIZJ;
    }

    @Override // X.C06OH
    public final boolean LIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        View view;
        boolean z;
        View view2;
        boolean z2;
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        int action = ev.getAction() & 255;
        if (action != 0) {
            if (action != 2 || !this.LJII || !this.LJIILLIIL) {
                return false;
            }
            float x = ev.getX();
            float y = ev.getY();
            float f = x - this.LJIIIIZZ;
            float f2 = y - this.LJIIIZ;
            this.LJIIL = x - this.LJIIJ;
            this.LJIILIIL = y - this.LJIIJJI;
            if (!this.LJIILJJIL) {
                if (Math.abs(f) > Math.abs(f2) && f >= this.LIZIZ) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.LJIILJJIL = z2;
            }
            WeakReference<View> weakReference = this.LJIIZILJ;
            if (weakReference != null && (view2 = weakReference.get()) != null && view2.canScrollHorizontally(-1)) {
                z = true;
            } else {
                z = false;
            }
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInterceptTouchEvent, dx=");
            sb.append(this.LJIIL);
            sb.append(", dy=");
            sb.append(this.LJIILIIL);
            sb.append(", totalDx=");
            sb.append(f);
            sb.append(", totalDy=");
            sb.append(f2);
            sb.append(", touchSlop=");
            sb.append(this.LIZIZ);
            sb.append(", isScrollRight=");
            sb.append(this.LJIILJJIL);
            sb.append(", canPSScrollRight=");
            sb.append(z);
            ALogger.d(str, StringBuilderCache.release(sb));
            this.LJIIJ = x;
            this.LJIIJJI = y;
            if (this.LJIILJJIL && this.LJIILLIIL && !z) {
                ALogger.d(this.LIZ, "开始在公屏上右滑了，拦截事件");
                return true;
            }
        } else {
            this.LJIIIIZZ = ev.getX();
            float y2 = ev.getY();
            this.LJIIIZ = y2;
            this.LJIIJ = this.LJIIIIZZ;
            this.LJIIJJI = y2;
            this.LJIIL = 0.0f;
            this.LJIILIIL = 0.0f;
            this.LJIILLIIL = false;
            this.LJIILJJIL = false;
            this.LJII = ((Rect) this.LJI.getValue()).contains((int) this.LJIIIIZZ, (int) this.LJIIIZ);
            WeakReference<View> weakReference2 = this.LJIIZILJ;
            if (weakReference2 == null || weakReference2.get() == null) {
                Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(gestureDetectLayout, R.id.u4__res_0x7f0a8a6e);
                if (objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
                    objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = LJ(gestureDetectLayout);
                }
                this.LJIIZILJ = new WeakReference<>(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            }
            float f3 = this.LJIIIIZZ;
            float f4 = this.LJIIIZ;
            WeakReference<View> weakReference3 = this.LJIIZILJ;
            if (weakReference3 != null && (view = weakReference3.get()) != null) {
                int i = (int) f3;
                int i2 = (int) f4;
                C0QIH.LIZ(gestureDetectLayout, view, this.LJIILL);
                try {
                    boolean zContains = this.LJIILL.contains(i, i2);
                    this.LJIILL.setEmpty();
                    this.LJIILLIIL = zContains;
                    String str2 = this.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("是否点击了公屏：");
                    sb2.append(this.LJIILLIIL);
                    ALogger.d(str2, StringBuilderCache.release(sb2));
                    return false;
                } catch (Throwable th) {
                    this.LJIILL.setEmpty();
                    throw th;
                }
            }
        }
        return false;
    }

    @Override // X.C06OH
    public final boolean LIZIZ(MotionEvent ev, ViewGroup gestureDetectLayout) {
        float yVelocity;
        float xVelocity;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(gestureDetectLayout, "gestureDetectLayout");
        Intrinsics.checkNotNullParameter(ev, "ev");
        if (this.LJFF == null) {
            this.LJFF = VelocityTracker.obtain();
        }
        VelocityTracker velocityTracker = this.LJFF;
        if (velocityTracker != null) {
            velocityTracker.addMovement(ev);
        }
        int action = ev.getAction();
        boolean z3 = false;
        if (action != 0) {
            boolean z4 = true;
            if (action != 1) {
                if (action != 2) {
                    if (action == 3) {
                        ALogger.d(this.LIZ, "ACTION_CANCEL");
                        VelocityTracker velocityTracker2 = this.LJFF;
                        if (velocityTracker2 != null) {
                            velocityTracker2.recycle();
                        }
                        this.LJFF = null;
                    }
                    return false;
                }
                if (!this.LJII) {
                    return false;
                }
                float x = ev.getX();
                float y = ev.getY();
                float f = x - this.LJIIJ;
                this.LJIIL = f;
                this.LJIILIIL = y - this.LJIIJJI;
                if (!this.LJIILJJIL) {
                    if (Math.abs(f) <= Math.abs(this.LJIILIIL) * 1.5f || x - this.LJIIIIZZ < this.LIZIZ) {
                        z4 = false;
                    }
                    this.LJIILJJIL = z4;
                }
                this.LJIIJ = x;
                this.LJIIJJI = y;
                return false;
            }
            if (this.LJII) {
                VelocityTracker velocityTracker3 = this.LJFF;
                if (velocityTracker3 != null) {
                    velocityTracker3.computeCurrentVelocity(1000, this.LJ);
                    yVelocity = velocityTracker3.getYVelocity();
                    xVelocity = velocityTracker3.getXVelocity();
                } else {
                    yVelocity = 0.0f;
                    xVelocity = 0.0f;
                }
                float x2 = ev.getX() - this.LJIIIIZZ;
                float y2 = ev.getY() - this.LJIIIZ;
                float f2 = this.LJIIL;
                if (f2 >= this.LJIILIIL && f2 >= 0.0f && this.LJIILJJIL && x2 > y2 && x2 >= ((Number) this.LIZJ.getValue()).intValue()) {
                    z = true;
                } else {
                    z = false;
                }
                if (Math.abs(xVelocity) > Math.abs(yVelocity) && xVelocity > ((Number) this.LIZLLL.getValue()).intValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z && z2) {
                    z3 = true;
                }
                ALogger.d(this.LIZ, "onTouchEvent, consume=" + z3 + ", dx=" + this.LJIIL + ", dy=" + this.LJIILIIL + ", totalX=" + x2 + ", totalY=" + y2 + "， minScrollDistance=" + ((Number) this.LIZJ.getValue()).intValue() + ", isScrollRight=" + this.LJIILJJIL + ", velocityX=" + xVelocity + ", velocityY=" + yVelocity + ", minVelocity=" + ((Number) this.LIZLLL.getValue()).intValue() + ", isScrollSatisfy=" + z + ", isVelocitySatisfy=" + z2);
                if (z3 && !DoubleClickUtil.isDoubleClick(-1996)) {
                    ALogger.d(this.LIZ, "ACTION_UP, 右滑退出直播间");
                    RxBus.LIZJ().LIZ(new LiveEvent(78));
                }
            }
            VelocityTracker velocityTracker4 = this.LJFF;
            if (velocityTracker4 != null) {
                velocityTracker4.recycle();
            }
            this.LJFF = null;
            return z3;
        }
        this.LJIIIIZZ = ev.getX();
        float y3 = ev.getY();
        this.LJIIIZ = y3;
        this.LJIIJ = this.LJIIIIZZ;
        this.LJIIJJI = y3;
        this.LJIIL = 0.0f;
        this.LJIILIIL = 0.0f;
        this.LJII = ((Rect) this.LJI.getValue()).contains((int) this.LJIIIIZZ, (int) this.LJIIIZ);
        return false;
    }
}
