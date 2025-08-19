package com.bytedance.android.live.openplatform.impl.base.context;

import X.AbstractC1465370o7w;
import X.AbstractC1469030oDq;
import X.C04YG;
import X.C1469020oDp;
import X.C639570Ow4;
import X.InterfaceC1162204Zt;
import X.InterfaceC1429805bx;
import X.InterfaceC1702406ep;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.lang.annotation.Annotation;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class OpenPlatformContext implements InterfaceC1429805bx {
    public final /* synthetic */ C639570Ow4 a;
    public final Context b;
    public final DataCenter c;
    public final Map<Class<?>, AbstractC1465370o7w> d;
    public final Lazy e;
    public final long f;
    public final Room g;
    public C1469020oDp h;

    public abstract boolean LIZLLL();

    public abstract boolean LJ();

    public void LJFF() {
    }

    public void LJII(C1469020oDp manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return getLifecycleCompat();
    }

    @Override // X.InterfaceC1429805bx
    public final Lifecycle getLifecycleCompat() {
        return (Lifecycle) this.e.getValue();
    }

    public void LJI() {
        this.a.LIZIZ();
        ((HashMap) this.d).clear();
        C1469020oDp c1469020oDp = this.h;
        if (c1469020oDp != null) {
            Iterator<AbstractC1469030oDq<?>> it = c1469020oDp.LIZIZ.iterator();
            while (it.hasNext()) {
                AbstractC1469030oDq<?> next = it.next();
                next.LIZ.LIZIZ();
                IMessageManager iMessageManager = c1469020oDp.LIZ;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(next.LIZJ);
                }
            }
            c1469020oDp.LIZIZ.clear();
        }
    }

    public final void LIZ(Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ((LifecycleRegistry) this.e.getValue()).handleLifecycleEvent(event);
        if (event == Lifecycle.Event.ON_CREATE) {
            LJFF();
        }
        if (event == Lifecycle.Event.ON_DESTROY) {
            LJI();
        }
    }

    public final <T extends AbstractC1465370o7w> T LIZIZ(Class<T> serviceClass) {
        T t2;
        String strAudienceService;
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        synchronized (this.d) {
            Annotation[] annotations = serviceClass.getAnnotations();
            Intrinsics.checkNotNullExpressionValue(annotations, "getAnnotations(...)");
            int length = annotations.length - 1;
            if (length >= 0) {
                while (true) {
                    int i = length - 1;
                    Annotation annotation = annotations[length];
                    if (!(annotation instanceof ContextServiceImpl)) {
                        if (i < 0) {
                            break;
                        }
                        length = i;
                    } else if (annotation != null && (annotation instanceof ContextServiceImpl)) {
                        if (LIZLLL()) {
                            if (LJ()) {
                                strAudienceService = ((ContextServiceImpl) annotation).liveAnchorService();
                            } else {
                                strAudienceService = ((ContextServiceImpl) annotation).previewAnchorService();
                            }
                        } else {
                            strAudienceService = ((ContextServiceImpl) annotation).audienceService();
                        }
                        serviceClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strAudienceService);
                    }
                }
            }
            t2 = (T) ((HashMap) this.d).get(serviceClass);
            if (t2 == null) {
                T tNewInstance = serviceClass.getConstructor(OpenPlatformContext.class).newInstance(this);
                Intrinsics.checkNotNull(tNewInstance, "null cannot be cast to non-null type T of com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext.getService");
                t2 = tNewInstance;
                ((HashMap) this.d).put(serviceClass, t2);
                t2.init$liveopenplatform_impl_release();
            }
        }
        return t2;
    }

    public OpenPlatformContext(Context context, DataCenter dataCenter) {
        long roomId;
        Room value;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1162204Zt<Room> room2;
        Room value2;
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new C639570Ow4();
        this.b = context;
        this.c = dataCenter;
        this.d = new HashMap();
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 575));
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (room2 = roomContextLIZLLL.getRoom()) != null && (value2 = room2.getValue()) != null) {
            roomId = value2.getRoomId();
        } else {
            roomId = 0;
        }
        this.f = roomId;
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL2 != null && (room = roomContextLIZLLL2.getRoom()) != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.g = value;
        RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, dataCenter, 0L, 2);
        if (roomContextLIZLLL3 != null && (interfaceC1702406epLJIIL = roomContextLIZLLL3.LJIIL()) != null) {
            interfaceC1702406epLJIIL.LIZ(new ALambdaS914S0100000_30(this, 859));
        }
    }
}
