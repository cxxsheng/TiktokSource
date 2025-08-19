package X;

import android.app.ActivityManager;
import android.content.Context;
import kotlin.coroutines.jvm.internal.Boxing;

/* renamed from: X.0qqh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1570000qqh implements InterfaceC1570100qqr {
    public final Context LIZ;
    public final Integer LIZIZ;

    @Override // X.InterfaceC1570100qqr
    public final int LIZIZ() {
        return 12;
    }

    @Override // X.InterfaceC1570100qqr
    public final Object LIZ() {
        Object systemService;
        int iIntValue;
        Context context = this.LIZ;
        ActivityManager activityManager = null;
        if (context == null) {
            systemService = null;
        } else {
            systemService = context.getSystemService("activity");
        }
        if (systemService instanceof ActivityManager) {
            activityManager = (ActivityManager) systemService;
        }
        boolean z = false;
        if (activityManager == null) {
            return Boxing.boxBoolean(false);
        }
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        Integer num = this.LIZIZ;
        if (num == null) {
            iIntValue = 0;
        } else {
            iIntValue = num.intValue();
        }
        if (memoryInfo.availMem > iIntValue) {
            z = true;
        }
        return Boxing.boxBoolean(z);
    }

    public C1570000qqh(Context context, Integer num) {
        this.LIZ = context;
        this.LIZIZ = num;
    }
}
