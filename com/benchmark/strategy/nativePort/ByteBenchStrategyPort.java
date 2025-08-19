package com.benchmark.strategy.nativePort;

import X.C1377340lpx;
import X.C1784050wPw;
import X.C1787380wVJ;
import X.C1787430wVO;
import X.C1787450wVQ;
import X.C2268001Dj9;
import X.InterfaceC1377360lpz;
import X.InterfaceC1787460wVR;
import com.benchmark.ByteBenchBundle;
import com.benchmark.port.BXDefined$BXStrategyInfoEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ByteBenchStrategyPort {
    public int mOriginId;
    public C1787430wVO mSettings;
    public InterfaceC1377360lpz mStrategyInfoCallback;
    public ConcurrentHashMap<String, C1787450wVQ> mStrategyRegisterMap = new ConcurrentHashMap<>();

    private native void native_clearStrategyCache(int i, String str);

    private native boolean native_contains(int i, String str);

    private native String native_getAllChildrenSpaceID(int i);

    private native String native_getDeviceAllFeatureForServer(int i);

    private native String native_getOneSpaceKeyList(int i, String str);

    private native String native_getOneSpaceStrategyList(int i, String str, String str2);

    private native void native_init(long j);

    private native boolean native_obtainBoolStrategy(int i, String str, boolean z, String str2, String str3, boolean z2);

    private native float native_obtainFloatStrategy(int i, String str, float f, String str2, String str3, boolean z);

    private native int native_obtainIntStrategy(int i, String str, int i2, String str2, String str3, boolean z);

    private native long native_obtainLongStrategy(int i, String str, long j, String str2, String str3, boolean z);

    private native boolean native_obtainStaticBoolStrategy(int i, String str, boolean z);

    private native float native_obtainStaticFloatStrategy(int i, String str, float f);

    private native int native_obtainStaticIntStrategy(int i, String str, int i2);

    private native long native_obtainStaticLongStrategy(int i, String str, long j);

    private native String native_obtainStaticStrStrategy(int i, String str, String str2);

    private native String native_obtainStrStrategy(int i, String str, String str2, String str3, String str4, boolean z);

    private native void native_openRepo(int i);

    private native void native_registerBXStrategyInfoCallback(int i);

    private native void native_registerBoolStrategy(int i, String str, boolean z, long j);

    private native void native_registerFloatStrategy(int i, String str, float f, long j);

    private native void native_registerIntStrategy(int i, String str, int i2, long j);

    private native void native_registerLongStrategy(int i, String str, long j, long j2);

    private native void native_registerStrStrategy(int i, String str, String str2, long j);

    private native void native_release(int i);

    private native void native_unregisterStrategy(int i, String str);

    public int getRepoName() {
        int i = this.mOriginId;
        if (i > 0) {
            return i;
        }
        C2268001Dj9 c2268001Dj9 = C2268001Dj9.LJIJI;
        if (c2268001Dj9 != null) {
            return c2268001Dj9.LIZLLL;
        }
        return 0;
    }

    public void openRepo() {
        if (C1787380wVJ.LIZJ) {
            native_openRepo(getRepoName());
        }
    }

    public String[] getAllChildrenSpaceID() {
        if (C1787380wVJ.LIZJ) {
            return native_getAllChildrenSpaceID(getRepoName()).split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        return null;
    }

    public void release(int i) {
        if (C1787380wVJ.LIZJ) {
            native_release(i);
        }
    }

    public ByteBenchStrategyPort(int i) {
        this.mOriginId = i;
    }

    public void clearStrategyCache(String str) {
        if (C1787380wVJ.LIZJ) {
            native_clearStrategyCache(getRepoName(), str);
        }
    }

    public boolean contains(String str) {
        if (C1787380wVJ.LIZJ) {
            return native_contains(getRepoName(), str);
        }
        return false;
    }

    public void registerBXStrategyInfoCallback(InterfaceC1377360lpz interfaceC1377360lpz) {
        this.mStrategyInfoCallback = interfaceC1377360lpz;
        if (C1787380wVJ.LIZJ) {
            native_registerBXStrategyInfoCallback(getRepoName());
        }
    }

    public boolean registerStrStrategy(C1787450wVQ<String> c1787450wVQ) {
        if (C1787380wVJ.LIZJ) {
            this.mStrategyRegisterMap.put(c1787450wVQ.LIZIZ, c1787450wVQ);
            native_registerStrStrategy(getRepoName(), c1787450wVQ.LIZIZ, c1787450wVQ.LIZJ, c1787450wVQ.LIZ);
            return false;
        }
        return false;
    }

    public void unregisterStrategy(String str) {
        if (C1787380wVJ.LIZJ) {
            native_unregisterStrategy(getRepoName(), str);
        }
        this.mStrategyRegisterMap.remove(str);
    }

    public void getDeviceFeatureForServer(HashMap<String, String> map) {
        if (C1787380wVJ.LIZJ) {
            try {
                JSONObject jSONObject = new JSONObject(native_getDeviceAllFeatureForServer(getRepoName()));
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, String.valueOf((float) jSONObject.optDouble(next)));
                }
            } catch (Exception unused) {
            }
        }
    }

    public boolean registerBoolStrategy(C1787450wVQ<Boolean> c1787450wVQ) {
        if (C1787380wVJ.LIZJ) {
            this.mStrategyRegisterMap.put(c1787450wVQ.LIZIZ, c1787450wVQ);
            native_registerBoolStrategy(getRepoName(), c1787450wVQ.LIZIZ, c1787450wVQ.LIZJ.booleanValue(), c1787450wVQ.LIZ);
            return false;
        }
        return false;
    }

    public boolean registerFloatStrategy(C1787450wVQ<Float> c1787450wVQ) {
        if (C1787380wVJ.LIZJ) {
            this.mStrategyRegisterMap.put(c1787450wVQ.LIZIZ, c1787450wVQ);
            native_registerFloatStrategy(getRepoName(), c1787450wVQ.LIZIZ, c1787450wVQ.LIZJ.floatValue(), c1787450wVQ.LIZ);
            return false;
        }
        return false;
    }

    public boolean registerIntStrategy(C1787450wVQ<Integer> c1787450wVQ) {
        if (C1787380wVJ.LIZJ) {
            this.mStrategyRegisterMap.put(c1787450wVQ.LIZIZ, c1787450wVQ);
            native_registerIntStrategy(getRepoName(), c1787450wVQ.LIZIZ, c1787450wVQ.LIZJ.intValue(), c1787450wVQ.LIZ);
            return true;
        }
        return false;
    }

    public boolean registerLongStrategy(C1787450wVQ<Long> c1787450wVQ) {
        if (C1787380wVJ.LIZJ) {
            this.mStrategyRegisterMap.put(c1787450wVQ.LIZIZ, c1787450wVQ);
            native_registerLongStrategy(getRepoName(), c1787450wVQ.LIZIZ, c1787450wVQ.LIZJ.longValue(), c1787450wVQ.LIZ);
            return false;
        }
        return false;
    }

    public List<C1377340lpx> getOneSpaceKeyList(String str) {
        if (!C1787380wVJ.LIZJ) {
            return null;
        }
        String strNative_getOneSpaceKeyList = native_getOneSpaceKeyList(getRepoName(), str);
        if (strNative_getOneSpaceKeyList.isEmpty()) {
            return null;
        }
        String[] strArrSplit = strNative_getOneSpaceKeyList.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        ArrayList arrayList = new ArrayList();
        for (String str2 : strArrSplit) {
            C1377340lpx c1377340lpx = new C1377340lpx();
            String[] strArrSplit2 = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            if (strArrSplit2.length >= 3) {
                c1377340lpx.LIZ = strArrSplit2[0];
                c1377340lpx.LIZIZ = Integer.parseInt(strArrSplit2[1]);
                c1377340lpx.LIZJ = Integer.parseInt(strArrSplit2[2]);
                arrayList.add(c1377340lpx);
            }
        }
        return arrayList;
    }

    public int init(C1787430wVO c1787430wVO) {
        this.mSettings = c1787430wVO;
        if (!C1787380wVJ.LIZJ) {
            return -3;
        }
        ByteBenchBundle byteBenchBundleObtain = ByteBenchBundle.obtain();
        C1784050wPw.LIZ("ByteBenchStrategyPort");
        c1787430wVO.getClass();
        byteBenchBundleObtain.setLong("update_interval_time", 0L);
        byteBenchBundleObtain.setBool("open_real_time_decision", true);
        byteBenchBundleObtain.setInt("second_app_id", c1787430wVO.LIZIZ);
        byteBenchBundleObtain.setString("access_key", c1787430wVO.LIZLLL);
        byteBenchBundleObtain.setString("secret_key", c1787430wVO.LJ);
        byteBenchBundleObtain.setInt("try_count", c1787430wVO.LIZJ);
        byteBenchBundleObtain.setInt("origin_id", this.mOriginId);
        byteBenchBundleObtain.setInt("bytebench_app_id", this.mSettings.LJFF);
        HashMap<String, String> map = c1787430wVO.LIZ;
        if (map != null) {
            String[] strArr = new String[map.size()];
            String[] strArr2 = new String[map.size()];
            int i = 0;
            for (Map.Entry<String, String> entry : map.entrySet()) {
                strArr[i] = entry.getKey();
                strArr2[i] = entry.getValue();
                i++;
            }
            byteBenchBundleObtain.setStringArray("client_info_key", strArr);
            byteBenchBundleObtain.setStringArray("client_info_value", strArr2);
        }
        native_init(byteBenchBundleObtain.getHandle());
        byteBenchBundleObtain.recycle();
        return 0;
    }

    public void strategyNativeCallback(String str, String str2) {
        update(str, str2);
    }

    public void strategyNativeCallback(String str, float f) {
        update(str, Float.valueOf(f));
    }

    public boolean obtainStaticBoolStrategy(String str, boolean z) {
        if (C1787380wVJ.LIZJ) {
            return native_obtainStaticBoolStrategy(getRepoName(), str, z);
        }
        return z;
    }

    public float obtainStaticFloatStrategy(String str, float f) {
        if (C1787380wVJ.LIZJ) {
            return native_obtainStaticFloatStrategy(getRepoName(), str, f);
        }
        return f;
    }

    public int obtainStaticIntStrategy(String str, int i) {
        if (C1787380wVJ.LIZJ) {
            return native_obtainStaticIntStrategy(getRepoName(), str, i);
        }
        return i;
    }

    public long obtainStaticLongStrategy(String str, long j) {
        if (C1787380wVJ.LIZJ) {
            return native_obtainStaticLongStrategy(getRepoName(), str, j);
        }
        return j;
    }

    public String obtainStaticStrStrategy(String str, String str2) {
        if (C1787380wVJ.LIZJ) {
            return native_obtainStaticStrStrategy(getRepoName(), str, str2);
        }
        return str2;
    }

    public void strategyNativeCallback(String str, int i) {
        update(str, Integer.valueOf(i));
    }

    private void update(String str, Object obj) {
        InterfaceC1787460wVR<T> interfaceC1787460wVR;
        C1787450wVQ c1787450wVQ = this.mStrategyRegisterMap.get(str);
        if (c1787450wVQ != null && (interfaceC1787460wVR = c1787450wVQ.LIZLLL) != 0) {
            interfaceC1787460wVR.update(obj);
        }
    }

    public JSONObject getOneSpaceStrategyList(String str, String str2) {
        String strNative_getOneSpaceStrategyList;
        if (C1787380wVJ.LIZJ && (strNative_getOneSpaceStrategyList = native_getOneSpaceStrategyList(getRepoName(), str, str2)) != null && !strNative_getOneSpaceStrategyList.isEmpty()) {
            try {
                return new JSONObject(strNative_getOneSpaceStrategyList);
            } catch (Exception unused) {
            }
        }
        return null;
    }

    public void strategyNativeCallback(String str, boolean z) {
        update(str, Boolean.valueOf(z));
    }

    public void strategyNativeCallback(String str, long j) {
        update(str, Long.valueOf(j));
    }

    public void strategyInfoCallback(int i, int i2, String str) {
        if (this.mStrategyInfoCallback != null) {
            BXDefined$BXStrategyInfoEvent bXDefined$BXStrategyInfoEvent = BXDefined$BXStrategyInfoEvent.BX_STRATEGY_PULL_DONE;
            if (i == bXDefined$BXStrategyInfoEvent.ordinal()) {
                this.mStrategyInfoCallback.LIZ(bXDefined$BXStrategyInfoEvent);
            }
        }
    }

    public boolean obtainBoolStrategy(String str, boolean z, String str2, String str3, boolean z2) {
        if (!C1787380wVJ.LIZJ) {
            return z;
        }
        return native_obtainBoolStrategy(getRepoName(), str, z, str2, str3, z2);
    }

    public float obtainFloatStrategy(String str, float f, String str2, String str3, boolean z) {
        if (!C1787380wVJ.LIZJ) {
            return f;
        }
        return native_obtainFloatStrategy(getRepoName(), str, f, str2, str3, z);
    }

    public int obtainIntStrategy(String str, int i, String str2, String str3, boolean z) {
        if (!C1787380wVJ.LIZJ) {
            return i;
        }
        return native_obtainIntStrategy(getRepoName(), str, i, str2, str3, z);
    }

    public long obtainLongStrategy(String str, long j, String str2, String str3, boolean z) {
        if (!C1787380wVJ.LIZJ) {
            return j;
        }
        return native_obtainLongStrategy(getRepoName(), str, j, str2, str3, z);
    }

    public String obtainStrStrategy(String str, String str2, String str3, String str4, boolean z) {
        if (!C1787380wVJ.LIZJ) {
            return str2;
        }
        return native_obtainStrStrategy(getRepoName(), str, str2, str3, str4, z);
    }
}
