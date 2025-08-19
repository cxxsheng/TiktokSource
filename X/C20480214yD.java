package X;

import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.task.newTimer.LuckyNewTimerManager;
import com.bytedance.ug.sdk.luckyhost.api.api.timer.LuckyTimerStatus;
import com.google.gson.Gson;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.14yD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20480214yD implements InterfaceC20478114xs {
    public final /* synthetic */ String LIZ;

    public C20480214yD(String str) {
        this.LIZ = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.14yE] */
    @Override // X.InterfaceC20478114xs
    public final void LIZ(C20479914yA c20479914yA) throws JSONException {
        C20473814xB c20473814xBLIZJ;
        String strLIZIZ;
        Gson gson = C1155680g4R.LIZ;
        JSONObject jSONObject = null;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "onSuccess() 计时任务创建成功", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("crossToken", this.LIZ)), null);
        LuckyNewTimerManager.LJ = c20479914yA;
        if (c20479914yA != null) {
            C1127650fLE.LIZIZ(InterfaceC1222240hnn.class, c20479914yA);
        }
        InterfaceC1222240hnn interfaceC1222240hnn = LuckyNewTimerManager.LJ;
        if (interfaceC1222240hnn != 0) {
            interfaceC1222240hnn.LIZLLL(new InterfaceC20480014yB() { // from class: X.14yE
                @Override // X.InterfaceC20480014yB
                public final void LIZ(LuckyTimerStatus luckyTimerStatus) {
                    if (luckyTimerStatus == LuckyTimerStatus.TASK_TIME_END || luckyTimerStatus == LuckyTimerStatus.TASK_TIMER_EXPIRE) {
                        LuckyDogLogger.i("LuckyNewTimerManager", "onTaskStateChange() 任务结束, 移除掉token");
                        KProperty[] kPropertyArr = LuckyNewTimerManager.LIZ;
                        CopyOnWriteArraySet<String> copyOnWriteArraySet = LuckyNewTimerManager.LJI;
                        copyOnWriteArraySet.remove(this.LIZ.LIZ);
                        C20465214vn.LIZLLL(copyOnWriteArraySet);
                    }
                }
            });
        }
        if (Intrinsics.areEqual(LuckyNewTimerManager.LJIILL, this.LIZ)) {
            LuckyNewTimerManager.LJIILL = null;
            InterfaceC1222240hnn interfaceC1222240hnn2 = LuckyNewTimerManager.LJ;
            if (interfaceC1222240hnn2 != null && (c20473814xBLIZJ = interfaceC1222240hnn2.LIZJ()) != null && (strLIZIZ = c20473814xBLIZJ.LIZIZ()) != null) {
                jSONObject = new JSONObject(strLIZIZ);
            }
            LuckyDogLogger.i("LuckyNewTimerManager", "onCreate handleCrossOverGuide");
            AnonymousClass1504.LJIIL.LIZIZ(jSONObject, LuckyNewTimerManager.LIZLLL);
        }
        CopyOnWriteArrayList<InterfaceC20480614yH> copyOnWriteArrayList = C1222230hnm.LIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<InterfaceC20480614yH> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
        }
        C1222230hnm.LIZIZ.set(true);
    }

    @Override // X.InterfaceC20478114xs
    public final void onError(int i, String str) {
        CopyOnWriteArrayList<InterfaceC20480614yH> copyOnWriteArrayList = C1222230hnm.LIZ;
        if (!copyOnWriteArrayList.isEmpty()) {
            Iterator<InterfaceC20480614yH> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(str);
            }
        }
        Gson gson = C1155680g4R.LIZ;
        C1155680g4R.LIZJ("LuckyDogTimerComponent", "onError() 创建计时任务错误", MapsKt__MapsKt.mapOf(TuplesKt.to("crossToken", this.LIZ), TuplesKt.to("errorCode", Integer.valueOf(i)), TuplesKt.to("errorMsg", str)), null);
        if (i == 19000 || i == 5 || i == 6 || i == 10) {
            LuckyDogLogger.i("LuckyNewTimerManager", "token非法过期，移除掉");
            CopyOnWriteArraySet<String> copyOnWriteArraySet = LuckyNewTimerManager.LJI;
            copyOnWriteArraySet.remove(this.LIZ);
            C20465214vn.LIZLLL(copyOnWriteArraySet);
        }
    }
}
