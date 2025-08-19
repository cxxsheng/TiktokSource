package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.task.tribute.IPayTributeRuleInit;
import com.ss.android.ugc.aweme.task.tribute.rule.PayTributeRuleManager;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0fKx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1127480fKx {
    public Disposable LIZIZ;
    public final String LIZ = "pay_tribute_video_scene";
    public volatile boolean LIZJ = true;
    public final CopyOnWriteArrayList<InterfaceC1127520fL1> LIZLLL = new CopyOnWriteArrayList<>();

    public final void LIZ() {
        boolean z;
        IPayTributeRuleInit iPayTributeRuleInitLIZLLL;
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause ");
        if (this.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c1127440fKt.LIZIZ("TimerSecondTick", StringBuilderCache.release(sb));
        this.LIZJ = true;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPayTributeRuleInit.class, false);
        if (serviceFromMap != null) {
            iPayTributeRuleInitLIZLLL = (IPayTributeRuleInit) serviceFromMap;
        } else {
            iPayTributeRuleInitLIZLLL = PayTributeRuleManager.LIZLLL();
        }
        iPayTributeRuleInitLIZLLL.LIZ("抖音进贡计时暂停");
    }

    public final void LIZIZ() {
        boolean z;
        IPayTributeRuleInit iPayTributeRuleInitLIZLLL;
        C1127440fKt c1127440fKt = C1127440fKt.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resume ");
        if (this.LIZIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        c1127440fKt.LIZIZ("TimerSecondTick", StringBuilderCache.release(sb));
        this.LIZJ = false;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPayTributeRuleInit.class, false);
        if (serviceFromMap != null) {
            iPayTributeRuleInitLIZLLL = (IPayTributeRuleInit) serviceFromMap;
        } else {
            iPayTributeRuleInitLIZLLL = PayTributeRuleManager.LIZLLL();
        }
        iPayTributeRuleInitLIZLLL.LIZ("抖音进贡计时开始");
    }
}
