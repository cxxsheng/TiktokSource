package X;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DVM, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DVM implements View.OnTouchListener {
    public final C1D8D a;
    public final View b;
    public final ViewGroup c;
    public final boolean d;
    public double e;
    public float f;
    public float g;
    public float h;
    public float i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public long f4702m;
    public final int n;
    public final GestureDetector o;

    public final void LIZ() {
        int i;
        if (this.l) {
            C1D8D c1d8d = this.a;
            long jCurrentTimeMillis = System.currentTimeMillis() - this.f4702m;
            C1D89 c1d89 = (C1D89) c1d8d;
            c1d89.getClass();
            User user = c1d89.LIZ.w;
            if (user != null) {
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                String uid = user.getUid();
                if (uid == null) {
                    uid = "";
                }
                eventMapBuilder.appendParam("to_user_id", uid);
                if (C19315810an.LJFF(user)) {
                    i = 0;
                } else if (C19315810an.LIZIZ(user)) {
                    i = 1;
                } else if (C19315810an.LIZJ(user)) {
                    i = 2;
                } else {
                    i = -1;
                }
                eventMapBuilder.appendParam("relation_tag", i);
                eventMapBuilder.appendParam("duration", jCurrentTimeMillis);
                eventMapBuilder.appendParam("is_self", C10W6.LJIL(user) ? 1 : 0);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("pinch_zoom_avatar", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "com.ss.android.ugc.aweme.profile.ui.avatar.statistics.AvatarDetailMobUtils", "mobPinchAvatar", "(Lcom/ss/android/ugc/aweme/profile/model/User;J)V", "0");
            }
        }
        this.b.animate().scaleX(1.0f).scaleY(1.0f).translationX(0.0f).translationY(0.0f).setDuration(200L).withEndAction(new Runnable() { // from class: X.1DVL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1DVM c1dvm = this.a;
                float width = c1dvm.b.getWidth() / 2;
                float height = this.a.b.getHeight() / 2;
                c1dvm.b.setPivotX(width);
                c1dvm.b.setPivotY(height);
                C1DVM c1dvm2 = this.a;
                c1dvm2.l = false;
                ((C1D89) c1dvm2.a).LIZIZ(1.0f, 1.0f, true);
                ((C1D89) this.a.a).LIZJ(false);
            }
        }).start();
    }

    public static double LIZIZ(MotionEvent motionEvent) {
        if (motionEvent.getPointerCount() == 2) {
            float x = motionEvent.getX(0) - motionEvent.getX(1);
            float y = motionEvent.getY(0) - motionEvent.getY(1);
            return Math.sqrt((x * x) + (y * y));
        }
        return 0.0d;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View v, MotionEvent event) {
        Intrinsics.checkNotNullParameter(v, "v");
        Intrinsics.checkNotNullParameter(event, "event");
        int pointerCount = event.getPointerCount();
        int action = event.getAction() & 255;
        if (action != 0) {
            if (action != 1) {
                if (action != 2) {
                    if (action != 3) {
                        if (action == 5 && pointerCount == 2) {
                            this.l = true;
                            this.f4702m = System.currentTimeMillis();
                            this.f = event.getX(0);
                            this.g = event.getX(1);
                            this.h = event.getY(0);
                            this.i = event.getY(1);
                            this.e = LIZIZ(event);
                            ((C1D89) this.a).LIZJ(true);
                        }
                    } else {
                        if ((Math.abs(this.b.getTranslationY()) > this.b.getHeight() * 0.3d || Math.abs(this.b.getTranslationX()) > this.b.getHeight() * 0.3d) && !this.l) {
                            ((C1D89) this.a).LIZ();
                            return false;
                        }
                        LIZ();
                    }
                } else if (pointerCount == 2) {
                    float x = event.getX(0);
                    float x2 = event.getX(1);
                    float y = event.getY(0);
                    float y2 = event.getY(1);
                    float f = x - this.f;
                    float f2 = x2 - this.g;
                    float f3 = y - this.h;
                    float f4 = y2 - this.i;
                    this.f = x;
                    this.g = x2;
                    this.h = y;
                    this.i = y2;
                    if (this.b.getScaleX() > 1.0f) {
                        float scaleX = (f + f2) / this.b.getScaleX();
                        float scaleX2 = (f3 + f4) / this.b.getScaleX();
                        float f5 = -scaleX;
                        float f6 = -scaleX2;
                        float pivotX = this.b.getPivotX() + f5;
                        float pivotY = this.b.getPivotY() + f6;
                        if (pivotX < this.b.getWidth() * (-0.1f)) {
                            pivotX = this.b.getWidth() * (-0.1f);
                        } else if (pivotX > this.b.getWidth() * 1.1f) {
                            pivotX = this.b.getWidth() * 1.1f;
                        }
                        if (pivotY < this.b.getHeight() * (-0.1f)) {
                            pivotY = this.b.getHeight() * (-0.1f);
                        } else if (pivotY > this.b.getHeight() * 1.1f) {
                            pivotY = this.b.getHeight() * 1.1f;
                        }
                        this.b.setPivotX(pivotX);
                        this.b.setPivotY(pivotY);
                    }
                    double dLIZIZ = LIZIZ(event);
                    double d = dLIZIZ - this.e;
                    this.e = dLIZIZ;
                    float scaleX3 = (float) (this.b.getScaleX() + ((5 * d) / v.getWidth()));
                    if (scaleX3 < 1.0f) {
                        this.b.setScaleX(1.0f);
                        this.b.setScaleY(1.0f);
                    } else if (scaleX3 > 5.0f) {
                        this.b.setScaleX(5.0f);
                        this.b.setScaleY(5.0f);
                    } else {
                        this.b.setScaleX(scaleX3);
                        this.b.setScaleY(scaleX3);
                    }
                } else if (pointerCount == 1 && !this.l && !this.d) {
                    float rawX = event.getRawX() - this.j;
                    float rawY = event.getRawY() - this.k;
                    if (rawX >= 0.0f) {
                        this.b.setTranslationX(rawX);
                    }
                    if (rawY >= 0.0f) {
                        this.b.setTranslationY(rawY);
                    }
                    float fMin = Math.min(Math.abs((rawX + rawY) / (this.n + this.b.getHeight())), 0.5f);
                    float fAbs = Math.abs((this.b.getTranslationX() + this.b.getTranslationY()) / (this.b.getHeight() * 0.6f));
                    if (fAbs > 1.0f) {
                        fAbs = 1.0f;
                    }
                    ((C1D89) this.a).LIZIZ(1 - fMin, 1.0f - fAbs, false);
                }
            } else {
                if ((Math.abs(this.b.getTranslationY()) > this.b.getHeight() * 0.3d || Math.abs(this.b.getTranslationX()) > this.b.getHeight() * 0.3d) && !this.l) {
                    ((C1D89) this.a).LIZ();
                    return false;
                }
                LIZ();
            }
        } else if (pointerCount == 1 && !this.d) {
            this.j = event.getRawX();
            this.k = event.getRawY();
        }
        this.o.onTouchEvent(event);
        return true;
    }

    public C1DVM(Context context, C1D89 callback, RemoteImageView target, ViewGroup rootView, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = callback;
        this.b = target;
        this.c = rootView;
        this.d = z;
        this.n = ScreenUtil.INSTANCE.getScreenHeight();
        this.o = new GestureDetector(context, new GestureDetector.SimpleOnGestureListener() { // from class: X.1DVN
            @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
            public final boolean onSingleTapUp(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                ((C1D89) this.a.a).LIZ();
                return true;
            }
        });
    }
}
