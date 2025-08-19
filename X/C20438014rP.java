package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.IMSDKDiskCleanABExperiment;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tencent.wcdb.base.WCDBException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* renamed from: X.14rP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20438014rP {
    public static int LIZ;
    public static boolean LIZIZ;

    public static boolean LIZ(final String str, final WCDBException wCDBException) {
        IMSDKDiskCleanABExperiment iMSDKDiskCleanABExperiment = IMSDKDiskCleanABExperiment.INSTANCE;
        if (!iMSDKDiskCleanABExperiment.isEnable() || LIZIZ) {
            return false;
        }
        if (LIZ >= iMSDKDiskCleanABExperiment.getMaxRetryCount()) {
            C20437814rN.LIZLLL();
            C20437914rO c20437914rO = C20437914rO.LIZ;
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.CLEAR_CHAT_STORAGE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("IMDiskCleanUtils.cleanDiskStorage,immediately=");
            sb.append(true);
            sb.append(",scene=");
            sb.append(str);
            sb.append(",exceed max retry count");
            C20429814q5.LIZ(c20437914rO, imsdkModuleTag, StringBuilderCache.release(sb));
            return false;
        }
        LIZIZ = true;
        LIZ++;
        try {
            new Runnable() { // from class: X.14rQ
                public CallbackRunnable _d_p;
                public final /* synthetic */ boolean a = true;
                public final /* synthetic */ Function1<Double, Unit> c = null;

                @Override // java.lang.Runnable
                public final void run() {
                    double dLJFF;
                    int iValue;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        dLJFF = PlatformAbility.LIZIZ.getUg().LJFF("IM-SDKAutoCleanStorage");
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.ie.i.co.ut.IMDiskCleanUtils$cleanDiskStorage$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C20437814rN.LIZLLL();
                        C20437914rO c20437914rO2 = C20437914rO.LIZ;
                        ImsdkModuleTag imsdkModuleTag2 = ImsdkModuleTag.CLEAR_CHAT_STORAGE;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("IMDiskCleanUtils.cleanDiskStorage,error=");
                        sb2.append(th.getMessage());
                        C20429814q5.LIZ(c20437914rO2, imsdkModuleTag2, StringBuilderCache.release(sb2));
                        dLJFF = 0.0d;
                    }
                    C20437814rN.LIZLLL();
                    C20429814q5.LIZ(C20437914rO.LIZ, ImsdkModuleTag.CLEAR_CHAT_STORAGE, "IMDiskCleanUtils.cleanDiskStorage,immediately=" + this.a + ",size=" + dLJFF + ",scene=" + str);
                    C20437714rM c20437714rM = C20437714rM.LIZ;
                    JSONObject jSONObject = new JSONObject();
                    String str2 = str;
                    WCDBException wCDBException2 = wCDBException;
                    try {
                        jSONObject.putOpt(Scene.SCENE_SERVICE, str2);
                        if (wCDBException2 != null) {
                            WCDBException.ExtendCode extendCode = wCDBException2.extendCode();
                            int iValue2 = -1;
                            if (extendCode != null) {
                                iValue = extendCode.value();
                            } else {
                                iValue = -1;
                            }
                            jSONObject.putOpt("extend_error_code", Integer.valueOf(iValue));
                            WCDBException.Code code = wCDBException2.code;
                            if (code != null) {
                                iValue2 = code.value();
                            }
                            jSONObject.putOpt("wcdb_error_code", Integer.valueOf(iValue2));
                        }
                        jSONObject.putOpt("duration", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                        jSONObject.putOpt("clean_count", Integer.valueOf(C20438014rP.LIZ));
                        Result.m1866constructorimpl(jSONObject.putOpt("size", Double.valueOf(dLJFF)));
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.i.co.ut.IMDiskCleanUtils$cleanDiskStorage$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th2));
                    }
                    c20437714rM.LJ("im_sdk_disk_clean", jSONObject);
                    Function1<Double, Unit> function1 = this.c;
                    if (function1 != null) {
                        function1.invoke(Double.valueOf(dLJFF));
                    }
                }
            }.run();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.ut.IMDiskCleanUtils", "cleanDiskStorage", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
        LIZIZ = false;
        return true;
    }
}
