package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.oat.BdpHostOatVerifyService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HtD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C459440HtD implements BdpHostOatVerifyService {
    public final String a = "OatVerifyHelper";
    public final String b = "base.odex";
    public final int c = 5000;
    public final byte[] d = {Byte.MAX_VALUE, 69, 76, 70};
    public String e;

    @Override // com.bytedance.bdp.serviceapi.hostimpl.oat.BdpHostOatVerifyService
    public final boolean needToVerifyOat() {
        return true;
    }

    public final String LIZ() throws NoSuchMethodException, SecurityException {
        try {
            Method declaredMethod = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("dalvik.system.VMRuntime").getDeclaredMethod("getCurrentInstructionSet", new Class[0]);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
            Intrinsics.checkNotNull(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.oat.BdpHostOatVerifyServiceImpl", "getInstructionSet", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e(this.a, "getInstructionSet fail", e);
            return "";
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.oat.BdpHostOatVerifyService
    public final BdpHostOatVerifyService.OatVerificationResult verifyOatResult() throws Throwable {
        RandomAccessFile randomAccessFile;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        String str = "";
        String str2 = this.e;
        if (str2 != null) {
            str = str2;
        } else {
            try {
                String str3 = this.b;
                String packageCodePath = applicationContext.getPackageCodePath();
                String strLIZ = LIZ();
                if (strLIZ.length() != 0) {
                    File parentFile = new File(packageCodePath).getParentFile();
                    if (parentFile != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(parentFile.getAbsolutePath());
                        sb.append("/oat/");
                        sb.append(strLIZ);
                        sb.append('/');
                        sb.append(str3);
                        String strRelease = StringBuilderCache.release(sb);
                        this.e = strRelease;
                        String str4 = this.a;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getOdexFilePath: ");
                        sb2.append(strRelease);
                        BdpLogger.i(str4, StringBuilderCache.release(sb2));
                        str = strRelease;
                    } else {
                        BdpLogger.e(this.a, "#getOdexFilePath fail, parent of code dir is null");
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.oat.BdpHostOatVerifyServiceImpl", "getOdexFilePath", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.a, "#getOdexFilePath fail, catch exception", e);
            }
        }
        if (str.length() == 0) {
            return BdpHostOatVerifyService.OatVerificationResult.EXCEPTION;
        }
        File file = new File(str);
        if (!file.exists()) {
            return BdpHostOatVerifyService.OatVerificationResult.NOT_EXIST;
        }
        if (file.length() < this.c) {
            return BdpHostOatVerifyService.OatVerificationResult.INVALID_NO_ENOUGH_LENGTH;
        }
        byte[] bArr = new byte[4];
        RandomAccessFile randomAccessFile2 = null;
        try {
            try {
                randomAccessFile = new RandomAccessFile(file, "r");
            } catch (Exception e2) {
                e = e2;
            }
        } catch (Throwable th) {
            th = th;
            if (randomAccessFile2 == null) {
                throw th;
            }
        }
        try {
            randomAccessFile.seek(0L);
            randomAccessFile.read(bArr);
            if (!Arrays.equals(this.d, bArr)) {
                BdpHostOatVerifyService.OatVerificationResult oatVerificationResult = BdpHostOatVerifyService.OatVerificationResult.INVALID_ELF_MAGIC;
                randomAccessFile.close();
                return oatVerificationResult;
            }
            randomAccessFile.close();
            return BdpHostOatVerifyService.OatVerificationResult.VALID;
        } catch (Exception e3) {
            e = e3;
            randomAccessFile2 = randomAccessFile;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.bd.se.oat.BdpHostOatVerifyServiceImpl", "verifyOatResult", "java/lang/Exception", ProfileManager.VERSION);
            BdpHostOatVerifyService.OatVerificationResult oatVerificationResult2 = BdpHostOatVerifyService.OatVerificationResult.EXCEPTION;
            if (randomAccessFile2 != null) {
                randomAccessFile2.close();
            }
            return oatVerificationResult2;
        } catch (Throwable th2) {
            th = th2;
            randomAccessFile2 = randomAccessFile;
            randomAccessFile2.close();
            throw th;
        }
    }
}
