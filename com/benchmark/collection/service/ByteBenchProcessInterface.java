package com.benchmark.collection.service;

import X.C1784050wPw;
import X.C1787370wVI;
import X.C2267951Dj4;
import X.InterfaceC2267171Dho;
import android.content.Context;
import android.content.res.AssetManager;
import android.os.RemoteException;
import com.benchmark.bytemonitor.BatteryMonitor;
import com.benchmark.bytemonitor.nativePort.ByteMonitorPort;

/* loaded from: classes46.dex */
public class ByteBenchProcessInterface {
    public InterfaceC2267171Dho mCallback;
    public long mHandler;

    private native long nativeInit(String str, String str2, String str3, String str4, AssetManager assetManager);

    private native void native_destory(long j);

    private native String[] native_getResult(long j);

    private native int native_loadByteBench(long j, String str);

    private native void native_release(long j);

    private native int native_startTest(long j, int i, String str);

    private native int native_stopByteBench(long j);

    static {
        C1787370wVI.LIZ();
        if (!C1787370wVI.LIZJ) {
            C1787370wVI.LIZ();
        }
    }

    public void destroy() {
        long j = this.mHandler;
        if (j == 0) {
            return;
        }
        native_destory(j);
        this.mHandler = 0L;
    }

    public String[] getResult() {
        long j = this.mHandler;
        if (j == 0) {
            return null;
        }
        return native_getResult(j);
    }

    public void release() {
        long j = this.mHandler;
        if (j == 0) {
            return;
        }
        native_release(j);
    }

    public int stopByteBench() {
        long j = this.mHandler;
        if (j == 0) {
            return -108;
        }
        return native_stopByteBench(j);
    }

    public void setByteBenchCallback(InterfaceC2267171Dho interfaceC2267171Dho) {
        this.mCallback = interfaceC2267171Dho;
    }

    public int loadByteBench(String str) {
        long j = this.mHandler;
        if (j == 0) {
            return -108;
        }
        return native_loadByteBench(j, str);
    }

    private void initByteMonitor(Context context) {
        if (C2267951Dj4.LIZ == null) {
            synchronized (C2267951Dj4.class) {
                if (C2267951Dj4.LIZ == null) {
                    C2267951Dj4.LIZ = new BatteryMonitor(context);
                }
            }
        }
        BatteryMonitor batteryMonitor = C2267951Dj4.LIZ;
        if (batteryMonitor != null) {
            ByteMonitorPort.LIZ(batteryMonitor);
        }
    }

    public void reportAndQuit(boolean z) {
        InterfaceC2267171Dho interfaceC2267171Dho = this.mCallback;
        if (interfaceC2267171Dho == null) {
            return;
        }
        try {
            interfaceC2267171Dho.onInfo(105, "report result");
            if (z) {
                this.mCallback.onInfo(104, "quit service");
            }
        } catch (RemoteException e) {
            if (e.getMessage() != null) {
                e.getMessage();
                C1784050wPw.LIZIZ("ByteBenchProcessInterface");
            } else {
                e.toString();
                C1784050wPw.LIZIZ("ByteBenchProcessInterface");
            }
        }
    }

    public int startTest(int i, String str) {
        long j = this.mHandler;
        if (j == 0) {
            return -108;
        }
        return native_startTest(j, i, str);
    }

    public int init(String str, String str2, String str3, String str4, Context context) {
        if (!C1787370wVI.LIZJ) {
            return -3;
        }
        if (C1787370wVI.LIZJ) {
            this.mHandler = nativeInit(str, str2, str3, str4, context.getAssets());
        }
        if (this.mHandler == 0) {
            return -1;
        }
        initByteMonitor(context);
        return 0;
    }
}
