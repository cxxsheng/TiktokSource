package com.bytedance.android.bytehook;

import X.C1278640jGl;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes21.dex */
public class ByteHook {
    public static final ILibLoader defaultLibLoader = null;
    public static final int defaultMode = Mode.AUTOMATIC.getValue();
    public static long initCostMs = -1;
    public static int initStatus = 1;
    public static boolean inited;

    public static class Config {
        public ILibLoader LIZ;
        public int LIZIZ;
        public boolean LIZJ;
        public boolean LIZLLL;
    }

    public enum RecordItem {
        TIMESTAMP,
        CALLER_LIB_NAME,
        OP,
        LIB_NAME,
        SYM_NAME,
        NEW_ADDR,
        ERRNO,
        STUB
    }

    public static native int nativeAddIgnore(String str);

    public static native String nativeGetArch();

    public static native boolean nativeGetDebug();

    public static native int nativeGetMode();

    public static native boolean nativeGetRecordable();

    public static native String nativeGetRecords(int i);

    public static native String nativeGetVersion();

    public static native int nativeInit(int i, boolean z);

    public static native void nativeSetDebug(boolean z);

    public static native void nativeSetRecordable(boolean z);

    /* loaded from: classes13.dex */
    public enum Mode {
        AUTOMATIC(0),
        MANUAL(1);

        public final int value;

        public int getValue() {
            return this.value;
        }

        Mode(int i) {
            this.value = i;
        }
    }

    public static long getInitCostMs() {
        return initCostMs;
    }

    public static int getInitErrno() {
        return initStatus;
    }

    public static String getVersion() {
        return nativeGetVersion();
    }

    public static int init() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ByteHookLancet_init(null);
    }

    public static String getArch() {
        if (initStatus == 0) {
            return nativeGetArch();
        }
        return "unknown";
    }

    public static boolean getDebug() {
        if (initStatus == 0) {
            return nativeGetDebug();
        }
        return false;
    }

    public static boolean getRecordable() {
        if (initStatus == 0) {
            return nativeGetRecordable();
        }
        return false;
    }

    public static class ConfigBuilder {
        public ILibLoader LIZ = ByteHook.defaultLibLoader;
        public int LIZIZ = ByteHook.defaultMode;
        public boolean LIZJ;

        public Config build() {
            Config config = new Config();
            config.LIZ = this.LIZ;
            config.LIZIZ = this.LIZIZ;
            config.LIZJ = this.LIZJ;
            config.LIZLLL = false;
            return config;
        }

        public ConfigBuilder setLibLoader(ILibLoader iLibLoader) {
            this.LIZ = iLibLoader;
            return this;
        }
    }

    public static Mode getMode() {
        if (initStatus == 0) {
            Mode mode = Mode.AUTOMATIC;
            if (mode.getValue() != nativeGetMode()) {
                return Mode.MANUAL;
            }
            return mode;
        }
        return Mode.AUTOMATIC;
    }

    public static void setDebug(boolean z) {
        if (initStatus == 0) {
            nativeSetDebug(z);
        }
    }

    public static void setRecordable(boolean z) {
        if (initStatus == 0) {
            nativeSetRecordable(z);
        }
    }

    public static int addIgnore(String str) {
        int i = initStatus;
        if (i == 0) {
            return nativeAddIgnore(str);
        }
        return i;
    }

    public static String getRecords(RecordItem... recordItemArr) {
        if (initStatus == 0) {
            int i = 0;
            for (RecordItem recordItem : recordItemArr) {
                switch (C1278640jGl.LIZ[recordItem.ordinal()]) {
                    case 1:
                        i |= 1;
                        break;
                    case 2:
                        i |= 2;
                        break;
                    case 3:
                        i |= 4;
                        break;
                    case 4:
                        i |= 8;
                        break;
                    case 5:
                        i |= 16;
                        break;
                    case 6:
                        i |= 32;
                        break;
                    case 7:
                        i |= 64;
                        break;
                    case 8:
                        i |= 128;
                        break;
                }
            }
            if (i == 0) {
                i = 255;
            }
            return nativeGetRecords(i);
        }
        return null;
    }

    public static synchronized int init(Config config) {
        if (inited) {
            return initStatus;
        }
        inited = true;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (config == null) {
            config = new ConfigBuilder().build();
        }
        try {
            ILibLoader iLibLoader = config.LIZ;
            if (iLibLoader == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bytehook");
            } else {
                iLibLoader.loadLibrary("bytehook");
            }
            try {
                initStatus = nativeInit(config.LIZIZ, config.LIZJ);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bytehook.ByteHook", "in", "java/lang/Throwable", ProfileManager.VERSION);
                initStatus = 101;
            }
            boolean z = config.LIZLLL;
            if (z) {
                try {
                    nativeSetRecordable(z);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.bytehook.ByteHook", "in", "java/lang/Throwable", ProfileManager.VERSION);
                    initStatus = 101;
                }
            }
            initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
            return initStatus;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.bytehook.ByteHook", "in", "java/lang/Throwable", ProfileManager.VERSION);
            initStatus = 100;
            initCostMs = System.currentTimeMillis() - jCurrentTimeMillis;
            return initStatus;
        }
    }
}
