package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Cs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20269514Cs {
    public final ReentrantLock LIZ;
    public final Condition LIZIZ;
    public int LIZJ;
    public volatile int LIZLLL;

    public C20269514Cs() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZ = reentrantLock;
        this.LIZIZ = reentrantLock.newCondition();
    }

    public static String LIZIZ(int[] iArr) {
        StringBuilder sb = new StringBuilder();
        int length = iArr.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            sb.append(C14D6.LIZ(iArr[i]));
            if (i2 != iArr.length - 1) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            i++;
            i2 = i3;
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void LIZ(int i) {
        this.LIZ.lock();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.LIZJ);
        sb.append(" ChangeState ");
        sb.append(C14D6.LIZ(i));
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        this.LIZLLL = i;
        this.LIZIZ.signalAll();
        this.LIZ.unlock();
    }

    public final boolean LIZJ(int... iArr) throws InterruptedException {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.LIZJ);
        sb.append(" Syncing TargetStates ");
        sb.append(LIZIZ(iArr));
        sb.append(" currentState=");
        sb.append(C14D6.LIZ(this.LIZLLL));
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        this.LIZ.lock();
        while (!ArraysKt___ArraysKt.contains(iArr, this.LIZLLL)) {
            if (this.LIZLLL != -1 && this.LIZLLL != 6) {
                this.LIZIZ.await();
            } else {
                z = false;
                break;
            }
        }
        z = true;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("PlayerTaskExecutor");
        sb2.append(this.LIZJ);
        sb2.append(" SyncToTargetStates ");
        sb2.append(LIZIZ(new int[]{this.LIZLLL}));
        sb2.append(" success=");
        sb2.append(z);
        C20269114Co.LIZ(StringBuilderCache.release(sb2));
        this.LIZ.unlock();
        return z;
    }
}
