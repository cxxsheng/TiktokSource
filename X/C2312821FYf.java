package X;

import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FYf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2312821FYf implements InterfaceC2312851FYi {
    public final /* synthetic */ InterfaceC2312851FYi a;
    public final int b;
    public final InterfaceC732500ShZ c;
    public final InterfaceC2312851FYi d;
    public final boolean e;

    @Override // X.InterfaceC2312851FYi
    public final boolean onDoubleClick(MotionEvent motionEvent) {
        return this.a.onDoubleClick(motionEvent);
    }

    @Override // X.InterfaceC2312851FYi
    public boolean onDown(MotionEvent motionEvent) {
        return this.a.onDown(motionEvent);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onFling(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return this.a.onFling(motionEvent, motionEvent2, f, f2);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMove(C1FYK c1fyk) {
        return this.a.onMove(c1fyk);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onMoveBegin(C1FYK c1fyk, float f, float f2) {
        return this.a.onMoveBegin(c1fyk, f, f2);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMoveEnd(C1FYK c1fyk) {
        this.a.onMoveEnd(c1fyk);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerDown(MotionEvent motionEvent, int[] iArr) {
        this.a.onMultiPointerDown(motionEvent, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerMove(MotionEvent motionEvent, int[] iArr) {
        this.a.onMultiPointerMove(motionEvent, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapDown(MotionEvent motionEvent, int[] iArr) {
        this.a.onMultiPointerSingleTapDown(motionEvent, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerSingleTapUp(MotionEvent motionEvent, int[] iArr) {
        this.a.onMultiPointerSingleTapUp(motionEvent, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final void onMultiPointerUp(MotionEvent motionEvent, int[] iArr) {
        this.a.onMultiPointerUp(motionEvent, iArr);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerDown() {
        return this.a.onPointerDown();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onPointerUp() {
        return this.a.onPointerUp();
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotation(float f) {
        return this.a.onRotation(f);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationBegin(C1FYP c1fyp) {
        return this.a.onRotationBegin(c1fyp);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onRotationEnd(float f) {
        return this.a.onRotationEnd(f);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScale(ScaleGestureDetector scaleGestureDetector) {
        return this.a.onScale(scaleGestureDetector);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleBegin(ScaleGestureDetector scaleGestureDetector) {
        return this.a.onScaleBegin(scaleGestureDetector);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScaleEnd(float f) {
        return this.a.onScaleEnd(f);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        return this.a.onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapConfirmed(MotionEvent motionEvent) {
        return this.a.onSingleTapConfirmed(motionEvent);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onSingleTapUp(MotionEvent motionEvent) {
        return this.a.onSingleTapUp(motionEvent);
    }

    @Override // X.InterfaceC2312851FYi
    public void onTouchEvent(MotionEvent motionEvent) {
        this.a.onTouchEvent(motionEvent);
    }

    @Override // X.InterfaceC2312851FYi
    public final boolean onUp(MotionEvent motionEvent) {
        return this.a.onUp(motionEvent);
    }

    public final String toString() {
        String simpleName;
        View contentView;
        if (this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(super.toString());
            sb.append(",level=");
            sb.append(this.b);
            sb.append(",gestureInteractView=");
            InterfaceC732500ShZ interfaceC732500ShZ = this.c;
            String simpleName2 = null;
            if (interfaceC732500ShZ != null && (contentView = interfaceC732500ShZ.getContentView()) != null) {
                simpleName = contentView.getClass().getSimpleName();
            } else {
                simpleName = null;
            }
            sb.append(simpleName);
            sb.append(",gestureListener=");
            InterfaceC2312851FYi interfaceC2312851FYi = this.d;
            if (interfaceC2312851FYi != null) {
                simpleName2 = interfaceC2312851FYi.getClass().getSimpleName();
            }
            sb.append(simpleName2);
            return StringBuilderCache.release(sb);
        }
        return super.toString();
    }

    public C2312821FYf(int i, final InterfaceC2312851FYi interfaceC2312851FYi) {
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(InterfaceC732500ShZ.class.getClassLoader(), new Class[]{InterfaceC2312851FYi.class}, new InvocationHandler(interfaceC2312851FYi) { // from class: X.0Shg
            public final InterfaceC732500ShZ a = null;
            public final InterfaceC2312851FYi b;

            {
                this.b = interfaceC2312851FYi;
            }

            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                boolean zBooleanValue;
                boolean zBooleanValue2;
                boolean z = false;
                if (method.getReturnType().equals(Boolean.TYPE)) {
                    if (objArr != null) {
                        for (Object obj2 : objArr) {
                            if (obj2 == null) {
                                return Boolean.FALSE;
                            }
                        }
                    }
                    InterfaceC732500ShZ interfaceC732500ShZ = this.a;
                    if (interfaceC732500ShZ != null) {
                        zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, interfaceC732500ShZ, objArr)).booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    InterfaceC2312851FYi interfaceC2312851FYi2 = this.b;
                    if (interfaceC2312851FYi2 != null) {
                        zBooleanValue2 = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, interfaceC2312851FYi2, objArr)).booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    if (zBooleanValue || zBooleanValue2) {
                        z = true;
                    }
                    return Boolean.valueOf(z);
                }
                if (objArr != null) {
                    for (Object obj3 : objArr) {
                        if (obj3 == null) {
                            return null;
                        }
                    }
                }
                InterfaceC732500ShZ interfaceC732500ShZ2 = this.a;
                if (interfaceC732500ShZ2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, interfaceC732500ShZ2, objArr);
                }
                InterfaceC2312851FYi interfaceC2312851FYi3 = this.b;
                if (interfaceC2312851FYi3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, interfaceC2312851FYi3, objArr);
                }
                return null;
            }
        });
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "null cannot be cast to non-null type com.bytedance.createx.editor.gesture.GestureLayout.OnGestureListener");
        this.a = (InterfaceC2312851FYi) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        this.b = i;
        this.c = null;
        this.d = interfaceC2312851FYi;
        this.e = CukaieManifest.LIZJ();
    }
}
