package cn.ever.cloud.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.clientreport.data.Config;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__IndentKt;

/* loaded from: classes16.dex */
public final class MemUtil {
    public static final MemUtil INSTANCE = new MemUtil();

    /* loaded from: classes6.dex */
    public static final class AllMemInfo {
        public final float jMaxMem;
        public final float jUsedMem;
        public final float jUsedRatio;
        public final float nativeMaxMem;
        public final float nativeUsedMem;
        public final float nativeUsedRatio;
        public final float sysMaxMem;
        public final float sysUsedMem;
        public final float sysUsedRatio;

        public final float getJMaxMem() {
            return this.jMaxMem;
        }

        public final float getJUsedMem() {
            return this.jUsedMem;
        }

        public final float getJUsedRatio() {
            return this.jUsedRatio;
        }

        public final float getNativeMaxMem() {
            return this.nativeMaxMem;
        }

        public final float getNativeUsedMem() {
            return this.nativeUsedMem;
        }

        public final float getNativeUsedRatio() {
            return this.nativeUsedRatio;
        }

        public final float getSysMaxMem() {
            return this.sysMaxMem;
        }

        public final float getSysUsedMem() {
            return this.sysUsedMem;
        }

        public final float getSysUsedRatio() {
            return this.sysUsedRatio;
        }

        public AllMemInfo(float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8, float f9) {
            this.jUsedMem = f;
            this.jMaxMem = f2;
            this.jUsedRatio = f3;
            this.sysUsedMem = f4;
            this.sysMaxMem = f5;
            this.sysUsedRatio = f6;
            this.nativeUsedMem = f7;
            this.nativeMaxMem = f8;
            this.nativeUsedRatio = f9;
        }
    }

    private final long getSystemAvailMem() {
        return getSystemMemoryInfo().availMem;
    }

    public final boolean isSystemLowMemoryOrNotEnough() {
        if (!isSystemLowMemory() && getSystemAvailMem() / Config.DEFAULT_MAX_FILE_LENGTH >= 150) {
            return false;
        }
        return true;
    }

    public final void logHeap() {
        LogHelper logHelper = LogHelper.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("memory:");
        sb.append(getHeapInfo());
        logHelper.d("MemUtil", StringBuilderCache.release(sb));
    }

    private final ActivityManager.MemoryInfo getSystemMemoryInfo() {
        Object systemService;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Context contextAppContext = CtxUtil.INSTANCE.appContext();
        if (contextAppContext != null && (systemService = contextAppContext.getSystemService("activity")) != null) {
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            return memoryInfo;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    private final boolean isSystemLowMemory() {
        Object systemService;
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Context contextAppContext = CtxUtil.INSTANCE.appContext();
        if (contextAppContext != null && (systemService = contextAppContext.getSystemService("activity")) != null) {
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo);
            return memoryInfo.lowMemory;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    }

    public final String nativeHeapInfo() {
        long j = 1024;
        String str = String.format("native: free:%sMB total:%sMB max:%sMB", Arrays.copyOf(new Object[]{Long.valueOf((Debug.getNativeHeapFreeSize() / j) / j), Long.valueOf((Debug.getNativeHeapAllocatedSize() / j) / j), Long.valueOf((Debug.getNativeHeapSize() / j) / j)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public final AllMemInfo pickAllMemInfo() {
        Runtime runtime = Runtime.getRuntime();
        float f = (runtime.totalMemory() / 1024.0f) / 1024.0f;
        float fMaxMemory = (runtime.maxMemory() / 1024.0f) / 1024.0f;
        float f2 = ((r2 - r0.availMem) / 1024.0f) / 1024.0f;
        float f3 = (getSystemMemoryInfo().totalMem / 1024.0f) / 1024.0f;
        float nativeHeapAllocatedSize = (Debug.getNativeHeapAllocatedSize() / 1024.0f) / 1024.0f;
        float nativeHeapSize = (Debug.getNativeHeapSize() / 1024.0f) / 1024.0f;
        return new AllMemInfo(f, fMaxMemory, f / fMaxMemory, f2, f3, f2 / f3, nativeHeapAllocatedSize, nativeHeapSize, nativeHeapAllocatedSize / nativeHeapSize);
    }

    private final String getHeapInfo() {
        Object systemService;
        LogHelper.INSTANCE.d("MemUtil", "memory.checking...");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        Context contextAppContext = CtxUtil.INSTANCE.appContext();
        if (contextAppContext != null && (systemService = contextAppContext.getSystemService("activity")) != null) {
            ActivityManager activityManager = (ActivityManager) systemService;
            activityManager.getMemoryInfo(memoryInfo);
            Runtime runtime = Runtime.getRuntime();
            long j = 1024;
            String str = String.format("free:%s%% %sMB total:%sMB max:%sMB ", Arrays.copyOf(new Object[]{Float.valueOf((runtime.freeMemory() * 100.0f) / runtime.totalMemory()), Long.valueOf((runtime.freeMemory() / j) / j), Long.valueOf((runtime.totalMemory() / j) / j), Long.valueOf((runtime.maxMemory() / j) / j)}, 4));
            Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            String str2 = String.format("\nnative heap: free:%sMB total:%sMB max:%sMB", Arrays.copyOf(new Object[]{Long.valueOf((Debug.getNativeHeapFreeSize() / j) / j), Long.valueOf((Debug.getNativeHeapAllocatedSize() / j) / j), Long.valueOf((Debug.getNativeHeapSize() / j) / j)}, 3));
            Intrinsics.checkNotNullExpressionValue(str2, "java.lang.String.format(format, *args)");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            Debug.MemoryInfo memoryInfo2 = activityManager.getProcessMemoryInfo(new int[]{Process.myPid()})[0];
            Intrinsics.checkNotNullExpressionValue(memoryInfo2, "memoryInfo[0]");
            int totalPss = memoryInfo2.getTotalPss();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(strRelease);
            String str3 = String.format("\ntotalPss:%sMB, availMem:%sMB", Arrays.copyOf(new Object[]{Integer.valueOf(totalPss / 1024), Long.valueOf((memoryInfo.availMem / j) / j)}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
            sb2.append(str3);
            String strRelease2 = StringBuilderCache.release(sb2);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease2);
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("\n        \n        lowMemory:");
            sb4.append(memoryInfo.lowMemory);
            sb4.append("\n        ");
            sb3.append(StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb4)));
            return StringBuilderCache.release(sb3);
        }
        throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
    }
}
