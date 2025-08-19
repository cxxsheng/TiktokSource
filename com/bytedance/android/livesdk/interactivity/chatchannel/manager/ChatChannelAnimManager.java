package com.bytedance.android.livesdk.interactivity.chatchannel.manager;

import X.C0ZPW;
import X.C1580300r7J;
import X.C1606580rnh;
import X.C1606590rni;
import X.C1606610rnk;
import X.C2354271Gz0;
import X.C2354331Gz6;
import X.C636650OrM;
import X.InterfaceC1605650rmC;
import X.InterfaceC1606650rno;
import X.InterfaceC1640410sgG;
import X.InterfaceC2354451GzI;
import Y.AComparatorS812S0100000_32;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.gift.IGiftServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.Iterator;
import java.util.Objects;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS445S0000000_32;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class ChatChannelAnimManager {
    public AnimTask LIZIZ;
    public boolean LIZLLL;
    public final Queue<AnimTask> LIZ = new PriorityQueue(8, new AComparatorS812S0100000_32((Function2) AFLambdaS445S0000000_32.get$arr$(19), 8));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ChatChannelAnimManager$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelAnimManager$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ChatChannelAnimManager$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    public final Handler LIZIZ() {
        return (Handler) this.LIZJ.getValue();
    }

    public static void LIZJ(String str) {
        ALogger.i("ChatChannelAnimManager", str);
    }

    public final void LIZLLL(final C1606580rnh c1606580rnh) {
        if (!this.LIZLLL) {
            return;
        }
        if (!Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ().post(new Runnable() { // from class: X.0rnl
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZLLL(c1606580rnh);
                }
            });
            return;
        }
        Iterator it = ((PriorityQueue) this.LIZ).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(((AnimTask) it.next()).LIZ, c1606580rnh)) {
                it.remove();
            }
        }
    }

    public static final class AnimTask {
        public final C1606580rnh LIZ;
        public final C1580300r7J LIZIZ;
        public Disposable LIZJ;

        public final Object[] LIZ() {
            return new Object[]{this.LIZ, this.LIZIZ};
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof AnimTask) {
                return CheckNpe.checkEqual(((AnimTask) obj).LIZ(), LIZ());
            }
            return false;
        }

        public final int hashCode() {
            return Objects.hash(LIZ());
        }

        public final String toString() {
            return CheckNpe.toStringFormat("ChatChannelAnimManager$AnimTask:%s,%s", LIZ());
        }

        public final void LIZIZ(Function1<? super AnimTask, Unit> timeoutAction) {
            InterfaceC1640410sgG interfaceC1640410sgGGiftPlayControllerManager;
            LifecycleOwner lifecycleOwner;
            Intrinsics.checkNotNullParameter(timeoutAction, "timeoutAction");
            this.LIZJ = Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, (AnimTask) timeoutAction, (Function1<? super AnimTask, Unit>) 155), 279));
            C1606580rnh c1606580rnh = this.LIZ;
            C1580300r7J params = this.LIZIZ;
            c1606580rnh.getClass();
            Intrinsics.checkNotNullParameter(params, "params");
            ChatChannelAnimManager chatChannelAnimManager = c1606580rnh.LJII;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startPlay ");
            sb.append(params);
            String strRelease = StringBuilderCache.release(sb);
            chatChannelAnimManager.getClass();
            ChatChannelAnimManager.LIZJ(strRelease);
            InterfaceC1605650rmC interfaceC1605650rmC = c1606580rnh.LJ;
            InterfaceC1605650rmC interfaceC1605650rmC2 = interfaceC1605650rmC;
            if (interfaceC1605650rmC == null) {
                IGiftServiceExternal iGiftServiceExternal = (IGiftServiceExternal) ServiceManager.getService(IGiftServiceExternal.class);
                if (iGiftServiceExternal != null && (interfaceC1640410sgGGiftPlayControllerManager = iGiftServiceExternal.giftPlayControllerManager()) != null) {
                    Object obj = c1606580rnh.LIZ;
                    if (obj instanceof LifecycleOwner) {
                        lifecycleOwner = (LifecycleOwner) obj;
                    } else {
                        lifecycleOwner = null;
                    }
                    C2354331Gz6 c2354331Gz6LIZJ = interfaceC1640410sgGGiftPlayControllerManager.LIZJ(lifecycleOwner);
                    if (c2354331Gz6LIZJ != null) {
                        c1606580rnh.LJ = c2354331Gz6LIZJ;
                        if (C636650OrM.LJIIIZ) {
                            C1606610rnk monitor = new InterfaceC2354451GzI() { // from class: X.0rnk
                                @Override // X.InterfaceC2354451GzI
                                public final void LIZ(int i, int i2, String str, String str2, boolean z) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("state=");
                                    sb2.append(z);
                                    sb2.append(" playerType=");
                                    sb2.append(str);
                                    sb2.append(" what=");
                                    sb2.append(i);
                                    sb2.append(" errorInfo=");
                                    sb2.append(str2);
                                    ALogger.i("ChatChannelAnimManager", StringBuilderCache.release(sb2));
                                }
                            };
                            Intrinsics.checkNotNullParameter(monitor, "monitor");
                            c2354331Gz6LIZJ.LJFF = monitor;
                        }
                        C1606590rni listener = c1606580rnh.LIZLLL;
                        Intrinsics.checkNotNullParameter(listener, "listener");
                        c2354331Gz6LIZJ.LIZJ = listener;
                        c2354331Gz6LIZJ.LIZ(c1606580rnh.LIZIZ);
                        interfaceC1605650rmC2 = c2354331Gz6LIZJ;
                    }
                }
                c1606580rnh.LJII.LJ(c1606580rnh);
                return;
            }
            ChatChannelAnimManager chatChannelAnimManager2 = c1606580rnh.LJII;
            if (c1606580rnh.LJFF) {
                c1606580rnh.LJFF = false;
                QmiHandler.removeCallbacks2(chatChannelAnimManager2.LIZIZ(), c1606580rnh.LJI);
            }
            C2354271Gz0.LIZ(interfaceC1605650rmC2, params.LIZ, false, false, false, new C0ZPW(params.LIZJ, params.LIZLLL), 12);
        }

        public AnimTask(C1606580rnh player, C1580300r7J params) {
            Intrinsics.checkNotNullParameter(player, "player");
            Intrinsics.checkNotNullParameter(params, "params");
            this.LIZ = player;
            this.LIZIZ = params;
        }
    }

    public final void LJ(C1606580rnh c1606580rnh) {
        AnimTask animTask = this.LIZIZ;
        Object obj = null;
        if (animTask != null && !Intrinsics.areEqual(animTask.LIZ, c1606580rnh)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryStartNextTask failed. invoke by another player ");
            sb.append(c1606580rnh);
            sb.append(". cur is ");
            AnimTask animTask2 = this.LIZIZ;
            if (animTask2 != null) {
                obj = animTask2.LIZ;
            }
            sb.append(obj);
            LIZJ(StringBuilderCache.release(sb));
            return;
        }
        if (this.LIZIZ != null) {
            LIZJ("tryStartNextTask. end cur task");
            AnimTask animTask3 = this.LIZIZ;
            if (animTask3 != null) {
                Disposable disposable = animTask3.LIZJ;
                if (disposable != null) {
                    disposable.dispose();
                }
                animTask3.LIZJ = null;
            }
            this.LIZIZ = null;
        }
        if (!this.LIZ.isEmpty()) {
            this.LIZIZ = (AnimTask) ((PriorityQueue) this.LIZ).poll();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("startNextTask: ");
            AnimTask animTask4 = this.LIZIZ;
            if (animTask4 != null) {
                obj = animTask4.LIZIZ;
            }
            sb2.append(obj);
            LIZJ(StringBuilderCache.release(sb2));
            AnimTask animTask5 = this.LIZIZ;
            if (animTask5 != null) {
                animTask5.LIZIZ(new ALambdaS916S0100000_32(this, 558));
            }
        }
    }

    public final C1606580rnh LIZ(Context activity, ViewGroup container, InterfaceC1606650rno listener, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C1606580rnh(this, activity, container, listener, Math.max(i, 1) * 1000);
    }
}
