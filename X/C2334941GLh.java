package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.scheduler.fluency.FluencyTaskType;
import com.ss.android.ugc.aweme.im.scheduler.fluency.TaskNode;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import java.util.concurrent.LinkedBlockingDeque;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GLh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2334941GLh implements InterfaceC2334881GLb {
    public final InterfaceC2334911GLe a;
    public int b;
    public boolean c;
    public final LinkedBlockingDeque<TaskNode> d;
    public final int e;

    @Override // X.InterfaceC2334881GLb
    public final void LIZ(int i) {
        this.b = i;
    }

    public C2334941GLh(InterfaceC2334911GLe taskPool) {
        Intrinsics.checkNotNullParameter(taskPool, "taskPool");
        this.a = taskPool;
        this.c = true;
        this.d = new LinkedBlockingDeque<>();
        this.e = PlatformAbility.LIZIZ.getBullet().LIZ();
    }

    @Override // X.InterfaceC2334881GLb
    public final boolean LIZIZ(final TaskNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (node.getScheduleType() != FluencyTaskType.THROTTLE || this.b == 2) {
            return false;
        }
        if (this.c) {
            if (node.LJ) {
                return false;
            }
            node.LIZJ = true;
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                node.LIZIZ();
                return true;
            }
            C580930Mjg.LIZIZ(new Runnable() { // from class: X.1GLj
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    node.LIZIZ();
                }
            });
            return true;
        }
        this.a.LIZLLL(node);
        this.d.offer(node);
        return true;
    }

    @Override // X.InterfaceC2334881GLb
    public final void LIZJ(Map<String, ? extends Object> env) {
        Integer num;
        int iIntValue;
        boolean z;
        Intrinsics.checkNotNullParameter(env, "env");
        Object obj = env.get("env_key_scroll_y");
        if (obj instanceof Integer) {
            num = (Integer) obj;
        } else {
            num = null;
        }
        boolean z2 = false;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (Math.abs(iIntValue) <= this.e) {
            z = true;
            if (!this.c && (!this.d.isEmpty())) {
                z2 = true;
            }
        } else {
            z = false;
        }
        this.c = z;
        if (!z2) {
            return;
        }
        while (true) {
            final TaskNode taskNodePoll = this.d.poll();
            if (taskNodePoll != null) {
                if (!taskNodePoll.LIZLLL && !taskNodePoll.LIZJ) {
                    C580930Mjg.LIZIZ(new Runnable() { // from class: X.1GLf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            this.a.a.LIZIZ(taskNodePoll);
                        }
                    });
                }
            } else {
                return;
            }
        }
    }
}
