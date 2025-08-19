package X;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ShY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C732490ShY implements InterfaceC726790SWc {
    public final ViewGroup a;
    public final C732470ShW b;
    public final InterfaceC2312851FYi c;
    public final GestureDetectorOnGestureListenerC2312791FYc d;

    @Override // X.InterfaceC726790SWc
    public final FrameLayout getRootView() {
        return this.d;
    }

    public final void LJI() {
        View contentView;
        Iterator<C2312821FYf> it = this.b.LIZIZ.iterator();
        float f = 0.0f;
        while (it.hasNext()) {
            InterfaceC732500ShZ interfaceC732500ShZ = it.next().c;
            if (interfaceC732500ShZ != null && (contentView = interfaceC732500ShZ.getContentView()) != null) {
                ViewCompat.setZ(contentView, f);
                f = 1.0f + f;
            }
        }
    }

    @Override // X.InterfaceC726790SWc
    public final void LIZ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        C732470ShW c732470ShW = this.b;
        c732470ShW.getClass();
        ((ArrayList) c732470ShW.LIZ).remove(interactItem);
        InterfaceC732500ShZ interfaceC732500ShZ = interactItem.c;
        if (interfaceC732500ShZ != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.d, interfaceC732500ShZ.getContentView());
        }
    }

    @Override // X.InterfaceC726790SWc
    public final void LJ(C2312821FYf interactItem) {
        Intrinsics.checkNotNullParameter(interactItem, "interactItem");
        C732470ShW c732470ShW = this.b;
        c732470ShW.getClass();
        ((ArrayList) c732470ShW.LIZ).add(0, interactItem);
        CollectionsKt__MutableCollectionsJVMKt.sortWith(c732470ShW.LIZ, c732470ShW.LIZJ);
        InterfaceC732500ShZ interfaceC732500ShZ = interactItem.c;
        if (interfaceC732500ShZ != null) {
            if (interfaceC732500ShZ.getContentView().getLayoutParams() == null) {
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(interfaceC732500ShZ.getContentView(), layoutParams);
            }
            this.d.addView(interfaceC732500ShZ.getContentView());
            LJI();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Sha] */
    public C732490ShY(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewGroup;
        final C732470ShW c732470ShW = new C732470ShW();
        this.b = c732470ShW;
        final ?? r0 = new InterfaceC732530Shc() { // from class: X.0Sha
            @Override // X.InterfaceC732530Shc
            public final void LIZ(C2312821FYf item) {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ.b.LIZ(item);
                this.LIZ.LJI();
            }
        };
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(C732490ShY.class.getClassLoader(), new Class[]{InterfaceC2312851FYi.class}, new InvocationHandler(c732470ShW, r0) { // from class: X.0Shb
            public final C732470ShW a;
            public final InterfaceC732530Shc b;
            public final boolean c = CukaieManifest.LIZJ();

            {
                this.a = c732470ShW;
                this.b = r0;
            }

            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
                InterfaceC732530Shc interfaceC732530Shc;
                boolean z = false;
                if (method.getReturnType().equals(Boolean.TYPE)) {
                    int i = 0;
                    while (true) {
                        if (i >= ((ArrayList) this.a.LIZIZ).size()) {
                            break;
                        }
                        C2312821FYf c2312821FYf = (C2312821FYf) ((ArrayList) this.a.LIZIZ).get(i);
                        if (((Boolean) method.invoke(c2312821FYf, objArr)).booleanValue()) {
                            if (method.getName().equals("onDown") && (interfaceC732530Shc = this.b) != null) {
                                interfaceC732530Shc.LIZ(c2312821FYf);
                            }
                            if (this.c) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("handleBoolean: methodName=");
                                sb.append(method.getName());
                                sb.append(",i=");
                                sb.append(i);
                                sb.append(",size=");
                                sb.append(((ArrayList) this.a.LIZIZ).size());
                                sb.append(",item=");
                                sb.append(c2312821FYf);
                                C713550Rs6.LIZ(StringBuilderCache.release(sb));
                            }
                            z = true;
                        } else {
                            i++;
                        }
                    }
                    return Boolean.valueOf(z);
                }
                int size = ((ArrayList) this.a.LIZIZ).size();
                for (int i2 = 0; i2 < size; i2++) {
                    Object obj2 = ((ArrayList) this.a.LIZIZ).get(i2);
                    method.invoke(obj2, objArr);
                    if (this.c) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("i=");
                        sb2.append(i2);
                        sb2.append(",size=");
                        sb2.append(size);
                        sb2.append(",methodName=");
                        sb2.append(method.getName());
                        sb2.append(",item=");
                        sb2.append(obj2);
                        C713550Rs6.LIZ(StringBuilderCache.release(sb2));
                    }
                }
                return null;
            }
        });
        Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "null cannot be cast to non-null type com.bytedance.createx.editor.gesture.GestureLayout.OnGestureListener");
        InterfaceC2312851FYi interfaceC2312851FYi = (InterfaceC2312851FYi) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
        this.c = interfaceC2312851FYi;
        GestureDetectorOnGestureListenerC2312791FYc gestureDetectorOnGestureListenerC2312791FYc = new GestureDetectorOnGestureListenerC2312791FYc(context);
        gestureDetectorOnGestureListenerC2312791FYc.setOnGestureListener(interfaceC2312851FYi);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(gestureDetectorOnGestureListenerC2312791FYc, new ViewGroup.LayoutParams(-1, -1));
        if (viewGroup != null) {
            viewGroup.addView(gestureDetectorOnGestureListenerC2312791FYc);
        }
        this.d = gestureDetectorOnGestureListenerC2312791FYc;
    }
}
