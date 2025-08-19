package X;

import O.O;
import android.accounts.Account;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0I8V, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0I8V implements InterfaceC465730I8a {
    public static String LJI;
    public static String LJII;
    public static volatile String LJIIIIZZ;
    public final Context LIZ;
    public final boolean LIZIZ;
    public final C443680HLf LIZJ;
    public final C445740HTd LIZLLL;
    public final String LJ;
    public final SharedPreferences LJFF;

    public final String LIZIZ() {
        if (!TextUtils.isEmpty(LJII)) {
            return LJII;
        }
        try {
            SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(this.LIZ, C0I8S.LIZIZ(), 0);
            String string = sharedPreferences.getString("clientudid", null);
            if (!C0I8Z.LIZ(string)) {
                string = UUID.randomUUID().toString();
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putString("clientudid", string);
                editorEdit.commit();
            }
            if (!StringUtils.isEmpty(string)) {
                new StringBuilder();
                string = O.C(string, this.LJ);
            }
            LJII = string;
            return string;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dev4.AbsDeviceParamsProvider", "getClientUDID", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return "";
        }
    }

    public final String LIZJ() {
        synchronized (this) {
            if (!StringUtils.isEmpty(LJIIIIZZ)) {
                return LJIIIIZZ;
            }
            LJIIIIZZ = this.LIZJ.LIZLLL("", "");
            if (!TextUtils.isEmpty(LJIIIIZZ)) {
                C21657319ia.LIZ.LJIILJJIL(LJIIIIZZ);
            } else {
                C0IAY c0iay = C466420IAr.LIZ().LIZLLL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("did为空,did=");
                sb.append(LJIIIIZZ);
                sb.append("本地SP是否有did_key=");
                sb.append(this.LJFF.contains("device_id"));
                c0iay.LJFF = StringBuilderCache.release(sb);
            }
            return LJIIIIZZ;
        }
    }

    public final void LIZ(String str) {
        if (TextUtils.equals(str, "device_id")) {
            LJIIIIZZ = null;
            C21657319ia.LIZ.LJIILJJIL("");
        }
        if (TextUtils.equals(str, "openudid")) {
            LJI = null;
        }
        if (TextUtils.equals(str, "clientudid")) {
            LJII = null;
        }
        this.LIZJ.LIZIZ(str);
    }

    public final void LIZLLL(final Account account) {
        final C445740HTd c445740HTd = this.LIZLLL;
        if (account != null) {
            synchronized (c445740HTd) {
                c445740HTd.LIZJ = account;
                if (c445740HTd.LIZLLL.size() <= 0) {
                    return;
                }
                if (c445740HTd.LJ != null) {
                    Iterator<String> it = c445740HTd.LJ.iterator();
                    while (it.hasNext()) {
                        try {
                            c445740HTd.LIZIZ.setUserData(c445740HTd.LIZJ, it.next(), null);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.dev4.co.ca.in.AccountCacheHelper", "setAccount", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                }
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HTe
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            ConcurrentHashMap<String, String> concurrentHashMap = c445740HTd.LIZLLL;
                            if (concurrentHashMap != null && concurrentHashMap.size() > 0) {
                                C445740HTd c445740HTd2 = c445740HTd;
                                if (c445740HTd2.LIZIZ != null) {
                                    for (Map.Entry<String, String> entry : c445740HTd2.LIZLLL.entrySet()) {
                                        if (entry != null) {
                                            c445740HTd.LIZIZ.setUserData(account, entry.getKey(), entry.getValue());
                                        }
                                    }
                                    c445740HTd.LIZLLL.clear();
                                }
                            }
                        } catch (Exception e2) {
                            CatcherTrace.reportThrowable(e2, "c.s.a.dev4.co.ca.in.AccountCacheHelper$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        }
                    }
                });
                return;
            }
        }
        c445740HTd.getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v62, types: [X.0HLa, X.0HLg] */
    /* JADX WARN: Type inference failed for: r1v21, types: [X.0HLa, X.0HLg] */
    public C0I8V(Context context, boolean z) {
        String str;
        String strLIZLLL;
        if (z) {
            str = "_local";
        } else {
            str = "";
        }
        this.LJ = str;
        this.LIZIZ = z;
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext;
        final C0I8U c0i8u = new C0I8U(context, C0I8S.LIZJ);
        C443680HLf c443680HLf = new C443680HLf(applicationContext);
        this.LIZJ = c443680HLf;
        C445740HTd c445740HTd = new C445740HTd(applicationContext);
        this.LIZLLL = c445740HTd;
        c443680HLf.LIZ = c445740HTd;
        int i = Build.VERSION.SDK_INT;
        if (((i < 30 && (i != 29 || Build.VERSION.PREVIEW_SDK_INT <= 0)) || context.getApplicationInfo().targetSdkVersion < 30) && DeviceRegisterManager.isNeedSharedStorage()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("device_parameters");
            sb.append("");
            String strRelease = StringBuilderCache.release(sb);
            if (this.LIZIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("_local");
                strRelease = StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append(".dat");
            String strRelease2 = StringBuilderCache.release(sb3);
            Context context2 = this.LIZ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(context2.getString(R.string.__res_0x7f114f99));
            sb4.append(C0I8R.LIZLLL());
            String strRelease3 = StringBuilderCache.release(sb4);
            String strSubstring = new String(new char[]{strRelease3.charAt(1), strRelease3.charAt(3), strRelease3.charAt(1), strRelease3.charAt(11), strRelease3.charAt(15), strRelease3.charAt(10), strRelease3.charAt(8), strRelease3.charAt(17), strRelease3.charAt(9), strRelease3.charAt(9), strRelease3.charAt(12), strRelease3.charAt(13), strRelease3.charAt(13), strRelease3.charAt(5), strRelease3.charAt(18), strRelease3.charAt(13), strRelease3.charAt(14), strRelease3.charAt(11), strRelease3.charAt(4), strRelease3.charAt(19), strRelease3.charAt(7)}).substring(2, 18);
            try {
                if (C0I8S.LIZJ) {
                    strLIZLLL = "device_id";
                } else {
                    strLIZLLL = C0I8R.LIZLLL();
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(this.LIZ).getParent());
                sb5.append("/");
                sb5.append(strLIZLLL);
                ?? c443630HLa = new C443630HLa(StringBuilderCache.release(sb5), strRelease2, strSubstring, true);
                c445740HTd.LIZ = c443630HLa;
                c445740HTd = c443630HLa;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dev4.DeviceParamsProvider", "buildFileCacher", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            boolean z2 = true ^ C0I8S.LIZJ;
            try {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb6.append(C0I8R.LIZ("L0FuZHJvaWQvZGF0YS9jb20uc25zc2RrLmFwaS9ieXRlZGFuY2U="));
                ?? c443630HLa2 = new C443630HLa(StringBuilderCache.release(sb6), strRelease2, strSubstring, z2);
                c445740HTd.LIZ = c443630HLa2;
                c445740HTd = c443630HLa2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.dev4.DeviceParamsProvider", "buildFileCacher", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            try {
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath());
                sb7.append("/");
                sb7.append(C0I8R.LIZLLL());
                c445740HTd.LIZ = new C443630HLa(StringBuilderCache.release(sb7), strRelease2, strSubstring, z2);
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.dev4.DeviceParamsProvider", "buildFileCacher", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
            }
        }
        if (DeviceRegisterManager.isDeleteSharedStorage() && !DeviceRegisterManager.isNeedSharedStorage()) {
            TTExecutors.getIOThreadPool().submit(new Runnable() { // from class: X.0I8T
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strLIZLLL2;
                    ArrayList arrayList = new ArrayList();
                    try {
                        if (c0i8u.LIZIZ) {
                            strLIZLLL2 = "device_id";
                        } else {
                            strLIZLLL2 = C0I8R.LIZLLL();
                        }
                        new StringBuilder();
                        arrayList.add(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(c0i8u.LIZ).getParent(), "/", strLIZLLL2));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.dev4.DeprecatedFileCleaner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                    if (!c0i8u.LIZIZ) {
                        try {
                            new StringBuilder();
                            arrayList.add(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath(), C0I8R.LIZ("L0FuZHJvaWQvZGF0YS9jb20uc25zc2RrLmFwaS9ieXRlZGFuY2U=")));
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.dev4.DeprecatedFileCleaner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                        }
                        try {
                            new StringBuilder();
                            arrayList.add(O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageDirectory().getPath(), "/", C0I8R.LIZLLL()));
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.s.a.dev4.DeprecatedFileCleaner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        try {
                            IOUtils.deletePath((String) it.next());
                        } catch (Throwable th4) {
                            CatcherTrace.reportThrowable(th4, "c.s.a.dev4.DeprecatedFileCleaner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th4);
                        }
                    }
                }
            });
        }
        this.LJFF = C0I8S.LIZ(this.LIZ);
    }
}
