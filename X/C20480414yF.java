package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.util.SharePrefHelper;
import com.bytedance.ug.sdk.luckydog.task.newTimer.LuckyNewTimerManager;
import com.bytedance.ug.sdk.luckyhost.api.api.countTimer.LuckyCounterTaskStatus;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.reflect.KProperty;

/* renamed from: X.14yF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20480414yF implements InterfaceC20478014xr {
    public final /* synthetic */ String LIZ;

    public C20480414yF(String str) {
        this.LIZ = str;
    }

    @Override // X.InterfaceC20478014xr
    public final void LIZ(C20476814xf c20476814xf) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess() 任务创建成功，crossToken = ");
        sb.append(this.LIZ);
        LuckyDogLogger.i("LuckyNewTimerManager", StringBuilderCache.release(sb));
        LuckyNewTimerManager.LJFF = c20476814xf;
        if (c20476814xf != null) {
            c20476814xf.LIZ(new InterfaceC20476514xc() { // from class: X.14yG
                @Override // X.InterfaceC20476514xc
                public final void LJ(LuckyCounterTaskStatus luckyCounterTaskStatus) {
                    if (luckyCounterTaskStatus == LuckyCounterTaskStatus.TASK_STATUS_COMPLETE || luckyCounterTaskStatus == LuckyCounterTaskStatus.TASK_STATUS_EXPIRED) {
                        LuckyDogLogger.i("LuckyNewTimerManager", "onTaskStateChange() 任务结束, 移除掉token");
                        KProperty[] kPropertyArr = LuckyNewTimerManager.LIZ;
                        CopyOnWriteArraySet<String> copyOnWriteArraySet = LuckyNewTimerManager.LJI;
                        copyOnWriteArraySet.remove(this.a.LIZ);
                        SharePrefHelper.getInstance().LIZJ(this.a.LIZ);
                        C20465214vn.LIZLLL(copyOnWriteArraySet);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC20478014xr
    public final void onError(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError() 创建任务错误，crossToken = ");
        sb.append(this.LIZ);
        sb.append(", errorCode = ");
        sb.append(i);
        sb.append(", errorMsg = ");
        sb.append(str);
        LuckyDogLogger.i("LuckyNewTimerManager", StringBuilderCache.release(sb));
        if (i == 19000 || i == 5 || i == 6 || i == 10) {
            LuckyDogLogger.i("LuckyNewTimerManager", "token不再消费，移除掉");
            KProperty[] kPropertyArr = LuckyNewTimerManager.LIZ;
            CopyOnWriteArraySet<String> copyOnWriteArraySet = LuckyNewTimerManager.LJI;
            copyOnWriteArraySet.remove(this.LIZ);
            SharePrefHelper.getInstance().LIZJ(this.LIZ);
            C20465214vn.LIZLLL(copyOnWriteArraySet);
        }
    }
}
