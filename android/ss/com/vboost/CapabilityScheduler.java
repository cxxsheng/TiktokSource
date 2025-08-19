package android.ss.com.vboost;

import X.C20308014Rn;
import X.C2371831HmE;
import X.C2371841HmF;
import X.C2371951HmQ;
import X.C2371961HmR;
import X.C2371971HmS;
import X.C2372041HmZ;
import X.C2372121Hmh;
import android.content.Context;
import android.os.Bundle;
import android.os.Process;
import android.ss.com.vboost.IImageThumbFetch;
import android.ss.com.vboost.VboostListener;
import android.ss.com.vboost.utils.RomUtils;
import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class CapabilityScheduler {
    public static final FrequencyLevel DEFAULT_CORE_BOOST_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_CORE_BOOST_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_CORE_LIMIT_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_CORE_LIMIT_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_CPU_BOOST_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_CPU_BOOST_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_CPU_LIMIT_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_CPU_LIMIT_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_DDR_BOOST_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_DDR_BOOST_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_DDR_LIMIT_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_DDR_LIMIT_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_GPU_BOOST_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_GPU_BOOST_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_GPU_LIMIT_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_GPU_LIMIT_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_UFS_BOOST_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_UFS_BOOST_SHORT_LEVEL;
    public static final FrequencyLevel DEFAULT_UFS_LIMIT_LONG_LEVEL;
    public static final FrequencyLevel DEFAULT_UFS_LIMIT_SHORT_LEVEL;
    public static SparseArray<CustomRequest> curRequest;
    public static ISchedulerInitialConfigProvider mIInitialConfigProvider;
    public static volatile long start;

    static {
        FrequencyLevel frequencyLevel = FrequencyLevel.LEVEL_9;
        DEFAULT_CPU_BOOST_SHORT_LEVEL = frequencyLevel;
        DEFAULT_CPU_BOOST_LONG_LEVEL = frequencyLevel;
        FrequencyLevel frequencyLevel2 = FrequencyLevel.LEVEL_3;
        DEFAULT_CPU_LIMIT_SHORT_LEVEL = frequencyLevel2;
        DEFAULT_CPU_LIMIT_LONG_LEVEL = frequencyLevel2;
        DEFAULT_GPU_BOOST_SHORT_LEVEL = frequencyLevel;
        DEFAULT_GPU_BOOST_LONG_LEVEL = frequencyLevel;
        DEFAULT_GPU_LIMIT_SHORT_LEVEL = frequencyLevel2;
        DEFAULT_GPU_LIMIT_LONG_LEVEL = frequencyLevel2;
        DEFAULT_DDR_BOOST_SHORT_LEVEL = frequencyLevel;
        DEFAULT_DDR_BOOST_LONG_LEVEL = frequencyLevel;
        DEFAULT_DDR_LIMIT_SHORT_LEVEL = frequencyLevel2;
        DEFAULT_DDR_LIMIT_LONG_LEVEL = frequencyLevel2;
        DEFAULT_UFS_BOOST_SHORT_LEVEL = frequencyLevel;
        DEFAULT_UFS_BOOST_LONG_LEVEL = frequencyLevel;
        DEFAULT_UFS_LIMIT_SHORT_LEVEL = frequencyLevel2;
        DEFAULT_UFS_LIMIT_LONG_LEVEL = frequencyLevel2;
        DEFAULT_CORE_BOOST_SHORT_LEVEL = frequencyLevel;
        DEFAULT_CORE_BOOST_LONG_LEVEL = frequencyLevel;
        DEFAULT_CORE_LIMIT_SHORT_LEVEL = frequencyLevel2;
        DEFAULT_CORE_LIMIT_LONG_LEVEL = frequencyLevel2;
        curRequest = new SparseArray<>();
        mIInitialConfigProvider = null;
    }

    public static ISchedulerInitialConfigProvider getInitialConfigProvider() {
        return mIInitialConfigProvider;
    }

    public static int networkEnhance() {
        return 1;
    }

    public static void perfIn() {
        switchVboost(!ProfileManager.VERSION.equals(RomUtils.LIZ("debug.vboost.disable")));
        start = System.nanoTime();
    }

    public static void perfOut() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cost:");
        sb.append(String.valueOf(System.nanoTime() - start));
        StringBuilderCache.release(sb);
        C2371831HmE.LIZ("CapabilityScheduler");
    }

    public static int preloadIo() {
        return 1;
    }

    public static int resetPowerState() {
        return 1;
    }

    public static void setAffinity(int i) {
        setAffinity(Process.myTid(), i);
    }

    public static void setInitialConfigProvider(ISchedulerInitialConfigProvider iSchedulerInitialConfigProvider) {
        mIInitialConfigProvider = iSchedulerInitialConfigProvider;
    }

    public static int setPowerState() {
        return 1;
    }

    public static void setPriority(int i) {
        setPriority(Process.myTid(), i);
    }

    public static void restoreCpuBoost() {
        C2371961HmR.LIZ.LIZ(CapabilityType.CPU_FREQ_MIN);
    }

    public static void restoreCpuCoreBoost() {
        C2371961HmR.LIZ.LIZ(CapabilityType.CPU_CORE_MIN);
    }

    public static void restoreCpuCoreLimit() {
        C2371961HmR.LIZ.LIZ(CapabilityType.CPU_CORE_MAX);
    }

    public static void restoreCpuLimit() {
        C2371961HmR.LIZ.LIZ(CapabilityType.CPU_FREQ_MAX);
    }

    public static void restoreDdrBoost() {
        C2371961HmR.LIZ.LIZ(CapabilityType.BUS_FREQ_MIN);
    }

    public static void restoreDdrLimit() {
        C2371961HmR.LIZ.LIZ(CapabilityType.BUS_FREQ_MAX);
    }

    public static void restoreGpuBoost() {
        C2371961HmR.LIZ.LIZ(CapabilityType.GPU_FREQ_MIN);
    }

    public static void restoreGpuLimit() {
        C2371961HmR.LIZ.LIZ(CapabilityType.GPU_FREQ_MAX);
    }

    public static void restoreUfsBoost() {
        C2371961HmR.LIZ.LIZ(CapabilityType.UFS_FREQ_MIN);
    }

    public static void restoreUfsLimit() {
        C2371961HmR.LIZ.LIZ(CapabilityType.UFS_FREQ_MAX);
    }

    public static void requestCpuBoost() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_FREQ_MIN, DEFAULT_CPU_BOOST_SHORT_LEVEL, 1000L));
    }

    public static void requestCpuBoostLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_FREQ_MIN, DEFAULT_CPU_BOOST_LONG_LEVEL, 6000L));
    }

    public static void requestCpuCoreBoost() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_CORE_MIN, DEFAULT_CORE_BOOST_SHORT_LEVEL, 1000L));
    }

    public static void requestCpuCoreBoostLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_CORE_MIN, DEFAULT_CORE_BOOST_LONG_LEVEL, 6000L));
    }

    public static void requestCpuCoreLimit() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_CORE_MAX, DEFAULT_CORE_LIMIT_SHORT_LEVEL, PageSessionHandleDelay.DEFAULT));
    }

    public static void requestCpuCoreLimitLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_CORE_MAX, DEFAULT_CORE_LIMIT_LONG_LEVEL, 6000L));
    }

    public static void requestCpuLimit() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_FREQ_MAX, DEFAULT_CPU_LIMIT_SHORT_LEVEL, PageSessionHandleDelay.DEFAULT));
    }

    public static void requestCpuLimitLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.CPU_FREQ_MAX, DEFAULT_CPU_LIMIT_LONG_LEVEL, 6000L));
    }

    public static void requestDdrBoost() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.BUS_FREQ_MIN, DEFAULT_DDR_BOOST_SHORT_LEVEL, 1000L));
    }

    public static void requestDdrBoostLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.BUS_FREQ_MIN, DEFAULT_DDR_BOOST_LONG_LEVEL, 6000L));
    }

    public static void requestDdrLimit() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.BUS_FREQ_MIN, DEFAULT_DDR_LIMIT_SHORT_LEVEL, PageSessionHandleDelay.DEFAULT));
    }

    public static void requestDdrLimitLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.BUS_FREQ_MIN, DEFAULT_DDR_LIMIT_LONG_LEVEL, 6000L));
    }

    public static void requestGpuBoost() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.GPU_FREQ_MIN, DEFAULT_GPU_BOOST_SHORT_LEVEL, 1000L));
    }

    public static void requestGpuBoostLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.GPU_FREQ_MIN, DEFAULT_GPU_BOOST_LONG_LEVEL, 6000L));
    }

    public static void requestGpuLimit() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.GPU_FREQ_MAX, DEFAULT_GPU_LIMIT_SHORT_LEVEL, PageSessionHandleDelay.DEFAULT));
    }

    public static void requestGpuLimitLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.GPU_FREQ_MAX, DEFAULT_GPU_LIMIT_LONG_LEVEL, 6000L));
    }

    public static IImageThumbFetch.Fetcher requestImageThumbFetcher() {
        CustomRequest customRequest = new CustomRequest();
        customRequest.type = CapabilityType.THUMB_FETCH.getIndex();
        Object objLIZJ = C2371961HmR.LIZ.LIZJ(customRequest);
        if (objLIZJ instanceof IImageThumbFetch.Fetcher) {
            return (IImageThumbFetch.Fetcher) objLIZJ;
        }
        return null;
    }

    public static void requestUfsBoost() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.UFS_FREQ_MIN, DEFAULT_UFS_BOOST_SHORT_LEVEL, 1000L));
    }

    public static void requestUfsBoostLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.UFS_FREQ_MIN, DEFAULT_UFS_BOOST_LONG_LEVEL, 6000L));
    }

    public static void requestUfsLimit() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.UFS_FREQ_MIN, DEFAULT_UFS_LIMIT_SHORT_LEVEL, PageSessionHandleDelay.DEFAULT));
    }

    public static void requestUfsLimitLong() {
        C2371961HmR.LIZ.LIZJ(new CustomRequest(CapabilityType.UFS_FREQ_MIN, DEFAULT_UFS_LIMIT_LONG_LEVEL, 6000L));
    }

    public static Set<CapabilityType> getSupportCapabilities() {
        C2371961HmR.LIZ.getClass();
        if (!C2371971HmS.LJIIIZ.LIZ().booleanValue()) {
            C2371831HmE.LIZ("RequestManager");
            return null;
        }
        C2372041HmZ.LIZLLL().LIZJ.getClass();
        return C2372121Hmh.LIZ;
    }

    public static boolean isSupportCapability(CapabilityType capabilityType) {
        C2371961HmR.LIZ.getClass();
        return C2371971HmS.LJFF(capabilityType);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Integer] */
    public static void setLogLevel(int i) {
        C2371831HmE.LIZIZ.LIZIZ = Integer.valueOf(i);
        C2371831HmE.LIZ = true;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    public static void switchVboost(boolean z) {
        C2371971HmS.LJIIJ.LIZIZ = Boolean.valueOf(z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.ref.WeakReference] */
    /* JADX WARN: Type inference failed for: r1v1, types: [T, X.1HmH] */
    public static void registerApplogListener(VboostListener.VboostApplogListener vboostApplogListener) {
        C2371971HmS c2371971HmS = C2371961HmR.LIZ;
        c2371971HmS.LJII.LIZIZ = new WeakReference(vboostApplogListener);
        C2371841HmF.LIZ.LIZIZ = c2371971HmS.LJIIIIZZ;
    }

    public static void registerSystemListener(VboostListener.SystemListener systemListener) {
        C2371961HmR.LIZ.getClass();
        C2372041HmZ.LIZLLL().LIZLLL.LIZ().add(systemListener);
    }

    public static int requestCustomBoost(CustomRequest customRequest) {
        if (!customRequest.restore) {
            C2371961HmR.LIZ.LIZJ(customRequest);
            return 0;
        }
        C2371961HmR.LIZ.LIZIZ(customRequest);
        return 0;
    }

    public static int resetAffinity(int i) {
        CustomRequest customRequest = new CustomRequest();
        customRequest.type = CapabilityType.CPU_AFFINITY.getIndex();
        customRequest.tid = i;
        C2371961HmR.LIZ.LIZJ(customRequest);
        return 1;
    }

    public static int resetPriority(int i) {
        CustomRequest customRequest = new CustomRequest();
        customRequest.type = CapabilityType.TASK_PRIORITY.getIndex();
        customRequest.tid = i;
        C2371961HmR.LIZ.LIZJ(customRequest);
        return 1;
    }

    public static void setAllowedScenes(HashSet<Integer> hashSet) {
        C2371971HmS c2371971HmS = C2371961HmR.LIZ;
        c2371971HmS.getClass();
        Iterator<Integer> it = hashSet.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            synchronized (c2371971HmS.LJI) {
                c2371971HmS.LJI.LIZ().append(next.intValue(), true);
            }
        }
    }

    public static void unregisterSystemListener(VboostListener.SystemListener systemListener) {
        C2371961HmR.LIZ.getClass();
        C2372041HmZ c2372041HmZLIZLLL = C2372041HmZ.LIZLLL();
        c2372041HmZLIZLLL.LIZLLL.LIZ().remove(systemListener);
        Iterator<VboostListener.SystemListener> it = c2372041HmZLIZLLL.LIZLLL.LIZ().iterator();
        while (it.hasNext()) {
            if (systemListener == it.next()) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [T, java.lang.Boolean] */
    public static void registerApplication(Context context) throws JSONException {
        C2371961HmR.LIZ.getClass();
        if (C2371971HmS.LJIIJ.LIZ().booleanValue()) {
            C2371951HmQ c2371951HmQ = C2371971HmS.LJIIIZ;
            if (!c2371951HmQ.LIZ().booleanValue()) {
                C2371831HmE.LIZJ("RequestManager");
                C2372041HmZ.LJ.LIZIZ = context;
                C2372041HmZ.LIZLLL();
                c2371951HmQ.LIZIZ = Boolean.TRUE;
            }
            if (C2372041HmZ.LIZLLL() != null) {
                C2372041HmZ c2372041HmZLIZLLL = C2372041HmZ.LIZLLL();
                c2372041HmZLIZLLL.getClass();
                boolean z = true;
                if (C2371841HmF.LIZ.LIZ() != null) {
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("vendor", c2372041HmZLIZLLL.LIZ.name());
                        if (c2372041HmZLIZLLL.LIZIZ == null) {
                            z = false;
                        }
                        jSONObject.put("vendorInit", z);
                        jSONObject.put("platform", C20308014Rn.LIZIZ.name());
                        jSONObject.put("platformInit", C20308014Rn.LIZJ);
                        C2371841HmF.LIZ(jSONObject);
                        return;
                    } catch (JSONException e) {
                        e.getMessage();
                        C2371831HmE.LIZIZ("c");
                        return;
                    }
                }
                return;
            }
            return;
        }
        C2371831HmE.LIZJ("RequestManager");
    }

    public static int requestOptimizedScene(CustomScene customScene, int i) {
        CustomRequest customRequest = new CustomRequest(CapabilityType.PRESET_SCENE, customScene);
        customRequest.timeout = i;
        C2371961HmR.LIZ.LIZJ(customRequest);
        return 1;
    }

    public static int setAffinity(int i, int i2) {
        CustomRequest customRequest = new CustomRequest();
        customRequest.type = CapabilityType.CPU_AFFINITY.getIndex();
        customRequest.tid = i;
        customRequest.cluster = i2;
        C2371961HmR.LIZ.LIZJ(customRequest);
        return 1;
    }

    public static void setPriority(int i, int i2) {
        CustomRequest customRequest = new CustomRequest();
        customRequest.type = CapabilityType.TASK_PRIORITY.getIndex();
        customRequest.tid = i;
        customRequest.priority = i2;
        C2371961HmR.LIZ.LIZJ(customRequest);
    }

    public static int requestOptimizedScene(CustomScene customScene, Status status) {
        if (status == Status.END) {
            CustomRequest customRequest = curRequest.get(customScene.getId());
            if (customRequest == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("restore a not start scene: ");
                sb.append(customScene.getDesc());
                StringBuilderCache.release(sb);
                C2371831HmE.LJ("CapabilityScheduler");
                return 0;
            }
            customRequest.restore = true;
            C2371961HmR.LIZ.LIZJ(customRequest);
            curRequest.remove(customScene.getId());
        } else {
            CustomRequest customRequest2 = new CustomRequest(CapabilityType.PRESET_SCENE, customScene);
            customRequest2.restore = false;
            if (C2371961HmR.LIZ.LIZJ(customRequest2) != null) {
                curRequest.put(customScene.getId(), customRequest2);
                return 1;
            }
        }
        return 1;
    }

    public static void requestVibrateCapability(int i, float f, float f2, float f3, String str) {
        CustomRequest customRequest = new CustomRequest();
        Bundle bundle = new Bundle();
        customRequest.bundle = bundle;
        bundle.putInt("scene_type", i);
        customRequest.bundle.putFloat("intensity", f);
        customRequest.bundle.putFloat("sharpness", f2);
        customRequest.bundle.putFloat("duration", f3);
        customRequest.bundle.putString("jsonFilePath", str);
        customRequest.type = CapabilityType.VIBRATE_ENHANCE.getIndex();
        C2371961HmR.LIZ.LIZJ(customRequest);
    }
}
