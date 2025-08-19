package X;

import O.O;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.alliance.settings.AllianceLocalSetting;
import com.bytedance.alliance.utils.Utils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.huawei.hmf.tasks.OnFailureListener;
import com.huawei.hmf.tasks.OnSuccessListener;
import com.huawei.hmf.tasks.Task;
import com.huawei.hms.api.HuaweiApiAvailability;
import com.huawei.hms.kit.awareness.Awareness;
import com.huawei.hms.kit.awareness.barrier.AwarenessBarrier;
import com.huawei.hms.kit.awareness.barrier.BarrierUpdateRequest;
import com.huawei.hms.kit.awareness.barrier.TimeBarrier;
import com.huawei.hms.kit.awareness.capture.CapabilityResponse;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HYF, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HYF implements C0HWH {
    public int[] LIZ = new int[0];
    public boolean LIZIZ;

    public final void LIZIZ() {
        C0HTH.LIZ("AwarenessService", "[onWakedUpForPreLoad]try start main process");
        try {
            Application application = C0HAY.LIZ;
            Uri.Builder builderBuildUpon = Uri.parse(O.C("content://", application.getPackageName(), ".depths.pre.load")).buildUpon();
            builderBuildUpon.appendQueryParameter("pre_load_reason", "awareness");
            application.getContentResolver().getType(builderBuildUpon.build());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService", "onWakedUpForPreLoad", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AwarenessService", "error when start main process ", th);
        }
    }

    public static boolean LJFF(Context context) {
        try {
            if (!((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZLLL(context).LJI()) {
                C0HTH.LIZIZ("AwarenessService", "[supportAwarenessAbility]return false because settings of enableAwareness is false");
                return false;
            }
            if (HuaweiApiAvailability.getInstance().isHuaweiMobileServicesAvailable(context) != 0) {
                return false;
            }
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService", "supportAwarenessAbility", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AwarenessService", "[supportAwarenessAbility]error: ", th);
            return false;
        }
    }

    public static void LJI(Context context) {
        C0HTH.LIZ("AwarenessService", "[tryMarkUserAsActiveStatus]markUserAsActiveStatus");
        if (!C0HI4.LJIIIIZZ()) {
            C0HTH.LIZ("AwarenessService", "[tryMarkUserAsActiveStatus]do nothing because invalid os");
            return;
        }
        C0HWX c0hwx = C443700HLh.LIZ;
        AllianceLocalSetting allianceLocalSettingLIZJ = ((C0HWM) c0hwx.LJIIJJI()).LIZJ(context);
        if (allianceLocalSettingLIZJ.LLJJIJIIJIL()) {
            C0HTH.LIZ("AwarenessService", "[tryMarkUserAsActiveStatus]do nothing because hasMarkUserAsActiveStatus is true");
            return;
        }
        if (TextUtils.isEmpty(C441120HBj.LIZIZ().LIZ())) {
            C0HTH.LIZ("AwarenessService", "[tryMarkUserAsActiveStatus]do nothing because cur is un active user");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("setting_type", 4);
        bundle.putInt("fence_switch", 1);
        String strLJII = LJII(context, bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[tryMarkUserAsActiveStatus]markUserAsActiveStatusInternal result:");
        sb.append(strLJII);
        C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb));
        if (TextUtils.equals(strLJII, ProfileManager.VERSION)) {
            C0HTH.LIZ("AwarenessService", "[tryMarkUserAsActiveStatus]set setHasMarkUserAsActiveStatus to true");
            allianceLocalSettingLIZJ.LLIFFJFJJ();
            ((C0HWL) c0hwx.LJII()).LJI(context, "active", null, "success", true);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[tryMarkUserAsActiveStatus]failed to markUserAsActiveStatus:");
            sb2.append(strLJII);
            C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb2));
            ((C0HWL) c0hwx.LJII()).LJI(context, "active", null, strLJII, false);
        }
    }

    public final synchronized int[] LIZJ(Context context) {
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService", "querySupportingCapabilities", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AwarenessService", "return empty supporting capabilities because exception ", th);
        }
        if (this.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("querySupportingCapabilities return mSupportCapabilities:");
            sb.append(Arrays.toString(this.LIZ));
            sb.append(" because mHasDetectedSupportCapabilities is true");
            C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb));
            return this.LIZ;
        }
        if (LJFF(context)) {
            Task<CapabilityResponse> taskQuerySupportingCapabilities = Awareness.getCaptureClient(context).querySupportingCapabilities();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            taskQuerySupportingCapabilities.addOnSuccessListener(new OnSuccessListener<CapabilityResponse>() { // from class: X.0HYJ
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(CapabilityResponse capabilityResponse) {
                    this.LIZIZ.LIZ = capabilityResponse.getCapabilityStatus().getCapabilities();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("querySupportingCapabilities success,support capabilities:");
                    sb2.append(Arrays.toString(this.LIZIZ.LIZ));
                    C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb2));
                    countDownLatch.countDown();
                }
            });
            taskQuerySupportingCapabilities.addOnFailureListener(new OnFailureListener() { // from class: X.0HYL
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    C0HTH.LIZJ("AwarenessService", "return empty supporting capabilities because awareness exception ", exc);
                    countDownLatch.countDown();
                }
            });
            if (!countDownLatch.await(5000L, TimeUnit.MILLISECONDS)) {
                C0HTH.LJ("AwarenessService", "return empty supporting capabilities because apiCallbackCountDownLatch await timeout");
            }
        } else {
            C0HTH.LJ("AwarenessService", "return empty supporting capabilities because cur device is not support awareness ability");
        }
        this.LIZIZ = true;
        return this.LIZ;
    }

    public static C0HYA LIZ(Context context, String str) {
        final C0HYA c0hya = new C0HYA();
        try {
            BarrierUpdateRequest.Builder builder = new BarrierUpdateRequest.Builder();
            builder.deleteBarrier(str);
            BarrierUpdateRequest barrierUpdateRequestBuild = builder.build();
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            Task<Void> taskUpdateBarriers = Awareness.getBarrierClient(context).updateBarriers(barrierUpdateRequestBuild);
            taskUpdateBarriers.addOnSuccessListener(new OnSuccessListener<Void>() { // from class: X.0HYK
                @Override // com.huawei.hmf.tasks.OnSuccessListener
                public final void onSuccess(Void r3) {
                    C0HTH.LIZ("AwarenessService", "delete barrier success");
                    C0HYA c0hya2 = c0hya;
                    c0hya2.LIZ = true;
                    c0hya2.LIZIZ = "success";
                    countDownLatch.countDown();
                }
            });
            taskUpdateBarriers.addOnFailureListener(new OnFailureListener() { // from class: X.0HYH
                @Override // com.huawei.hmf.tasks.OnFailureListener
                public final void onFailure(Exception exc) {
                    String localizedMessage;
                    C0HTH.LIZJ("AwarenessService", "delete barrier failed ", exc);
                    C0HYA c0hya2 = c0hya;
                    c0hya2.LIZ = false;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("hw exception:");
                    if (exc == null) {
                        localizedMessage = "null exception";
                    } else {
                        localizedMessage = exc.getLocalizedMessage();
                    }
                    sb.append(localizedMessage);
                    c0hya2.LIZIZ = StringBuilderCache.release(sb);
                    countDownLatch.countDown();
                }
            });
            if (!countDownLatch.await(5000L, TimeUnit.MILLISECONDS)) {
                c0hya.LIZ = false;
                c0hya.LIZIZ = "timeout for barrier api invoke";
                return c0hya;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService", "deleteTimeBarrier", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AwarenessService", "error when deleteBarrier,reason: ", th);
            c0hya.LIZ = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception:");
            sb.append(th.getLocalizedMessage());
            c0hya.LIZIZ = StringBuilderCache.release(sb);
        }
        return c0hya;
    }

    public static String LJII(Context context, Bundle bundle) {
        if (!C0HI4.LJIIIIZZ()) {
            C0HTH.LIZ("AwarenessService", "[updateLocationFenceSettings]do nothing because invalid os");
            return "invalid os";
        }
        try {
            int iLJ = Utils.LJ(context);
            if (iLJ == -1) {
                C0HTH.LIZ("AwarenessService", "[updateLocationFenceSettings]failed because hwAppIdFromManifest is -1");
                return "hwAppIdFromManifest is -1";
            }
            bundle.putString("hms_cp_bundle_key", "content://com.huawei.hms.contentprovider/com.huawei.hms.location.features");
            bundle.putString("calling_package", context.getPackageName());
            bundle.putString(Constants.APP_ID, String.valueOf(iLJ));
            Bundle bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call = GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), Uri.parse("content://com.huawei.hms.contentprovider"), "location_fence_settings", null, bundle);
            if (bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call != null) {
                int i = bundleCom_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call.getInt("statusCode", -1);
                if (i == 0) {
                    C0HTH.LIZ("AwarenessService", "[updateLocationFenceSettings]success");
                    return ProfileManager.VERSION;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[updateLocationFenceSettings]failed because statusCode is:");
                sb.append(i);
                C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("invalid statusCode:");
                sb2.append(i);
                return StringBuilderCache.release(sb2);
            }
            C0HTH.LIZ("AwarenessService", "[updateLocationFenceSettings]failed because invoke contentProvider failed");
            return "contentProvider result is null";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService", "updateLocationFenceSettings", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[updateLocationFenceSettings]failed because exception:");
            sb3.append(th.getLocalizedMessage());
            C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("exception:");
            sb4.append(th.getLocalizedMessage());
            return StringBuilderCache.release(sb4);
        }
    }

    public final C0HYA LIZLLL(Context context, int i, JSONObject jSONObject, String str, Intent intent) {
        C0HYA c0hya = new C0HYA();
        try {
            if (C0HI4.LJIIIIZZ()) {
                if (C0HYE.LIZ(Integer.valueOf(i), LIZJ(context))) {
                    if (i == 20005) {
                        if (Build.VERSION.SDK_INT >= 24) {
                            if (jSONObject != null) {
                                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("times");
                                boolean zOptBoolean = jSONObject.optBoolean("delete_before_add", true);
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("[startBarrier]timeArray:");
                                sb.append(jSONArrayOptJSONArray);
                                sb.append(" deleteBeforeAdd:");
                                sb.append(zOptBoolean);
                                C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb));
                                long j = -1;
                                if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                    int i2 = 0;
                                    while (i2 < jSONArrayOptJSONArray.length()) {
                                        JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i2);
                                        long jOptLong = jSONObject2.optLong("start_timestamp", j);
                                        long jOptLong2 = jSONObject2.optLong("end_timestamp", j);
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("[startBarrier]start array TimeBarrier of ");
                                        sb2.append(jOptLong);
                                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                        sb2.append(jOptLong2);
                                        C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb2));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append(str);
                                        sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                                        sb3.append(i2);
                                        c0hya = LJ(context, zOptBoolean, jOptLong, jOptLong2, StringBuilderCache.release(sb3), intent);
                                        if (c0hya.LIZ) {
                                            i2++;
                                            j = -1;
                                        } else {
                                            return c0hya;
                                        }
                                    }
                                    return c0hya;
                                }
                                return LJ(context, zOptBoolean, jSONObject.optLong("start_timestamp", -1L), jSONObject.optLong("end_timestamp", -1L), str, intent);
                            }
                            c0hya.LIZ = false;
                            c0hya.LIZIZ = "barrier params is null";
                            return c0hya;
                        }
                        c0hya.LIZ = false;
                        c0hya.LIZIZ = "cur os version not support time barrier";
                        return c0hya;
                    }
                    c0hya.LIZ = false;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("unsupported barrier type:");
                    sb4.append(i);
                    c0hya.LIZIZ = StringBuilderCache.release(sb4);
                    return c0hya;
                }
                c0hya.LIZ = false;
                c0hya.LIZIZ = "cur capability type not in supporting capabilities set";
                return c0hya;
            }
            c0hya.LIZ = false;
            c0hya.LIZIZ = "cur is not harmony device";
            return c0hya;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService", "startBarrier", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AwarenessService", "error when startBarrier,reason: ", th);
            c0hya.LIZ = false;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("exception:");
            sb5.append(th.getLocalizedMessage());
            c0hya.LIZIZ = StringBuilderCache.release(sb5);
            return c0hya;
        }
    }

    public final C0HYA LJ(Context context, boolean z, long j, long j2, String str, Intent intent) {
        final C0HYA c0hya = new C0HYA();
        try {
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.all.ser.im.AwarenessService", "startTimeBarrierInternal", "java/lang/Throwable", ProfileManager.VERSION);
            C0HTH.LIZJ("AwarenessService", "error when startBarrier,reason: ", th);
            c0hya.LIZ = false;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception:");
            sb.append(th.getLocalizedMessage());
            c0hya.LIZIZ = StringBuilderCache.release(sb);
        }
        if (C0HYE.LIZ(20005, LIZJ(context))) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (z) {
                    C0HYA c0hyaLIZ = LIZ(context, str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delete barrier result:");
                    sb2.append(c0hyaLIZ);
                    C0HTH.LIZ("AwarenessService", StringBuilderCache.release(sb2));
                    if (!c0hyaLIZ.LIZ) {
                        c0hya.LIZ = false;
                        c0hya.LIZIZ = "delete old barrier failed";
                        return c0hya;
                    }
                }
                if (j > System.currentTimeMillis() && j2 > j) {
                    AwarenessBarrier awarenessBarrierDuringTimePeriod = TimeBarrier.duringTimePeriod(j, j2);
                    PendingIntent broadcast = PendingIntent.getBroadcast(context, (int) (System.currentTimeMillis() % 2147483647L), intent, 134217728);
                    BarrierUpdateRequest.Builder builder = new BarrierUpdateRequest.Builder();
                    builder.addBarrier(str, awarenessBarrierDuringTimePeriod, broadcast);
                    BarrierUpdateRequest barrierUpdateRequestBuild = builder.build();
                    final CountDownLatch countDownLatch = new CountDownLatch(1);
                    Task<Void> taskUpdateBarriers = Awareness.getBarrierClient(context).updateBarriers(barrierUpdateRequestBuild);
                    taskUpdateBarriers.addOnSuccessListener(new OnSuccessListener<Void>() { // from class: X.0HYI
                        @Override // com.huawei.hmf.tasks.OnSuccessListener
                        public final void onSuccess(Void r3) {
                            C0HTH.LIZ("AwarenessService", "add barrier success");
                            C0HYA c0hya2 = c0hya;
                            c0hya2.LIZ = true;
                            c0hya2.LIZIZ = "success";
                            countDownLatch.countDown();
                        }
                    });
                    taskUpdateBarriers.addOnFailureListener(new OnFailureListener() { // from class: X.0HYG
                        @Override // com.huawei.hmf.tasks.OnFailureListener
                        public final void onFailure(Exception exc) {
                            String localizedMessage;
                            C0HTH.LIZJ("AwarenessService", "add barrier failed ", exc);
                            C0HYA c0hya2 = c0hya;
                            c0hya2.LIZ = false;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("hw exception:");
                            if (exc == null) {
                                localizedMessage = "null exception";
                            } else {
                                localizedMessage = exc.getLocalizedMessage();
                            }
                            sb3.append(localizedMessage);
                            c0hya2.LIZIZ = StringBuilderCache.release(sb3);
                            countDownLatch.countDown();
                        }
                    });
                    if (!countDownLatch.await(5000L, TimeUnit.MILLISECONDS)) {
                        c0hya.LIZ = false;
                        c0hya.LIZIZ = "timeout for barrier api invoke";
                        return c0hya;
                    }
                    return c0hya;
                }
                c0hya.LIZ = false;
                c0hya.LIZIZ = "barrier timestamp is invalid";
                return c0hya;
            }
            c0hya.LIZ = false;
            c0hya.LIZIZ = "cur os version not support time barrier";
            return c0hya;
        }
        c0hya.LIZ = false;
        c0hya.LIZIZ = "cur capability type not in supporting capabilities set";
        return c0hya;
    }
}
