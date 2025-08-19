package X;

import O.O;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdturing.BdTuringConfig;
import com.bytedance.bdturing.EventReport;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HRB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRB implements InterfaceC825660WKj {
    public static volatile C0HRB LJII;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public final AtomicBoolean LJ = new AtomicBoolean(false);
    public final Object LJFF = new Object();
    public int LJI = -1;
    public final Map<Integer, Boolean> LIZ = new HashMap();

    public static C0HRB LJFF() {
        if (LJII == null) {
            synchronized (C0HRB.class) {
                if (LJII == null) {
                    LJII = new C0HRB();
                }
            }
        }
        return LJII;
    }

    public final String LJII() {
        BdTuringConfig bdTuringConfig;
        if (TextUtils.isEmpty(this.LIZIZ) && (bdTuringConfig = C0WBQ.LIZ.LIZ) != null && bdTuringConfig.getApplicationContext() != null) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(bdTuringConfig.getApplicationContext());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath());
            sb.append(File.separator);
            sb.append("turing_web_res");
            this.LIZIZ = StringBuilderCache.release(sb);
        }
        return this.LIZIZ;
    }

    public static String LJI(String str) {
        int iLastIndexOf;
        try {
            if (!TextUtils.isEmpty(str) && (iLastIndexOf = str.lastIndexOf(".")) > 0) {
                str = str.substring(0, iLastIndexOf);
                return str;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ca.res36", "getNameWithOutSuffix", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return str;
    }

    public final String LJ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            new StringBuilder();
            return O.C(LJII(), File.separator, LJI(str));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ca.res36", "getDecompressPath", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final void LIZIZ(C0HR9 c0hr9) {
        if (c0hr9 != null && !TextUtils.isEmpty(c0hr9.LIZ) && !TextUtils.isEmpty(LJII())) {
            File file = new File(LJII(), c0hr9.LIZ);
            if (file.exists()) {
                C0HPP.LIZLLL(file);
                synchronized (this.LJFF) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(LJII());
                    sb.append(File.separator);
                    sb.append(LJI(c0hr9.LIZ));
                    C0HPP.LIZLLL(new File(StringBuilderCache.release(sb)));
                }
            }
        }
    }

    public final void LIZJ(final C0HR9 c0hr9) {
        if (c0hr9 != null && !TextUtils.isEmpty(c0hr9.LIZ) && !TextUtils.isEmpty(c0hr9.LIZIZ) && !TextUtils.isEmpty(c0hr9.LIZJ)) {
            if (!TextUtils.isEmpty(LJII()) && !TextUtils.isEmpty(c0hr9.LIZ) && !TextUtils.isEmpty(c0hr9.LIZIZ) && !TextUtils.isEmpty(c0hr9.LIZJ)) {
                String strLJ = C0HPP.LJ(new File(LJII(), c0hr9.LIZ));
                if (!TextUtils.isEmpty(strLJ) && strLJ.equals(c0hr9.LIZJ)) {
                    return;
                }
            }
            LIZIZ(c0hr9);
            C436690Gxc.LIZIZ().LIZ(new Runnable() { // from class: X.0HR8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    try {
                        SsResponse<TypedInput> ssResponseExecute = C444390HNy.LIZ(c0hr9.LIZIZ).doGet(false, c0hr9.LIZIZ, null, null).execute();
                        if (ssResponseExecute != null && ssResponseExecute.code() == 200) {
                            InputStream inputStreamIn = ssResponseExecute.body().in();
                            long length = ssResponseExecute.body().length();
                            String strLJII = this.b.LJII();
                            if (TextUtils.isEmpty(strLJII)) {
                                inputStreamIn.close();
                                return;
                            }
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLJII);
                            sb.append(File.separator);
                            sb.append(c0hr9.LIZ);
                            String strRelease = StringBuilderCache.release(sb);
                            C0HPP.LIZLLL(new File(strRelease));
                            if (!TextUtils.isEmpty(strRelease) && inputStreamIn != null) {
                                File file = new File(strRelease);
                                C0HPP.LIZIZ(file, inputStreamIn);
                                if (file.exists() && file.length() == length) {
                                    String strLJ2 = C0HPP.LJ(file);
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("===>loadWebResource finish file:");
                                    sb2.append(c0hr9.LIZ);
                                    sb2.append(Constants.COLON_SEPARATOR);
                                    sb2.append(c0hr9.LIZJ);
                                    sb2.append(Constants.COLON_SEPARATOR);
                                    sb2.append(strLJ2);
                                    StringBuilderCache.release(sb2);
                                    if (!TextUtils.isEmpty(strLJ2) && strLJ2.equals(c0hr9.LIZJ)) {
                                        C0HPP.LIZJ(file.getAbsolutePath(), this.b.LJ(c0hr9.LIZ));
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("===>loadWebResource success:");
                                        sb3.append(c0hr9.LIZ);
                                        StringBuilderCache.release(sb3);
                                        return;
                                    }
                                    C0HPP.LIZLLL(file);
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("url=");
                                    sb4.append(c0hr9.LIZIZ);
                                    EventReport.LJIJJ(1, StringBuilderCache.release(sb4));
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("===>loadWebResource fail incomplete file:");
                                    sb5.append(c0hr9.LIZ);
                                    StringBuilderCache.release(sb5);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("===>loadWebResource fail:");
                        sb6.append(c0hr9.LIZ);
                        StringBuilderCache.release(sb6);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.bdt.ca.ResourceManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    public static File LJIIIIZZ(String str, String str2) {
        SsResponse<TypedInput> ssResponseExecute;
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && (ssResponseExecute = C444390HNy.LIZ(str).doGet(false, str, null, null).execute()) != null && ssResponseExecute.code() == 200 && ssResponseExecute.code() == 200) {
                InputStream inputStreamIn = ssResponseExecute.body().in();
                if (!TextUtils.isEmpty(str2) && inputStreamIn != null) {
                    File file = new File(str2);
                    C0HPP.LIZIZ(file, inputStreamIn);
                    return file;
                }
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.ca.res36", "lofi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public final InputStream LJIIIZ(int i, String str) {
        FileInputStream fileInputStream = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.LJFF) {
            try {
                File fileLIZLLL = LIZLLL(i, str);
                if (fileLIZLLL != null && fileLIZLLL.exists() && fileLIZLLL.isFile() && fileLIZLLL.length() > 0) {
                    fileInputStream = new FileInputStream(fileLIZLLL);
                }
                Objects.toString(fileInputStream);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdt.ca.res36", "lores2", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return fileInputStream;
    }

    public final File LIZLLL(int i, String str) throws IOException {
        String str2;
        C0HRB c0hrbLJFF = LJFF();
        if (i != 1) {
            if (i != 2) {
                c0hrbLJFF.getClass();
                str2 = "";
            } else {
                if (TextUtils.isEmpty(c0hrbLJFF.LIZLLL) && !TextUtils.isEmpty(c0hrbLJFF.LJII())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c0hrbLJFF.LJII());
                    sb.append(File.separator);
                    sb.append(LJI("authentication.zip"));
                    c0hrbLJFF.LIZLLL = StringBuilderCache.release(sb);
                }
                str2 = c0hrbLJFF.LIZLLL;
            }
        } else {
            if (TextUtils.isEmpty(c0hrbLJFF.LIZJ) && !TextUtils.isEmpty(c0hrbLJFF.LJII())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c0hrbLJFF.LJII());
                sb2.append(File.separator);
                sb2.append(LJI("captcha.zip"));
                c0hrbLJFF.LIZJ = StringBuilderCache.release(sb2);
            }
            str2 = c0hrbLJFF.LIZJ;
        }
        if (TextUtils.isEmpty(str2)) {
            this.LJI = 4;
            return null;
        }
        File file = new File(str2);
        if (file.exists() && file.listFiles() != null && file.listFiles().length != 0) {
            File canonicalFile = new File(str2 + File.separator + str).getCanonicalFile();
            if (canonicalFile.getPath().startsWith(file.getCanonicalPath())) {
                this.LJI = 0;
                return canonicalFile;
            }
            throw new IllegalArgumentException();
        }
        this.LJI = 4;
        return null;
    }

    @Override // X.InterfaceC825660WKj
    public final void LIZ(int i, long j, final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("=====>onResponse code=");
        sb.append(i);
        StringBuilderCache.release(sb);
        if (i == 200 && !TextUtils.isEmpty(str)) {
            this.LJI = 0;
            if (!TextUtils.isEmpty(str)) {
                C436690Gxc.LIZIZ().LIZ(new Runnable() { // from class: X.0HRA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        int i2;
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("common");
                            if (jSONObjectOptJSONObject != null) {
                                AtomicBoolean atomicBoolean = this.b.LJ;
                                boolean z = true;
                                if (jSONObjectOptJSONObject.optInt("use_cache", 0) != 1) {
                                    z = false;
                                }
                                atomicBoolean.set(z);
                            }
                            C0HRB c0hrb = this.b;
                            if (c0hrb.LJ.get()) {
                                i2 = 0;
                            } else {
                                i2 = 2;
                            }
                            c0hrb.LJI = i2;
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("h5_resources");
                            if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() > 0) {
                                ArrayList arrayList = new ArrayList();
                                for (int i3 = 0; i3 < jSONArrayOptJSONArray.length(); i3++) {
                                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i3);
                                    C0HR9 c0hr9 = new C0HR9();
                                    c0hr9.LIZ = jSONObject2.optString("name");
                                    c0hr9.LIZIZ = jSONObject2.optString("url");
                                    c0hr9.LIZJ = JSONObjectProtectorUtils.getString(jSONObject2, "md5");
                                    arrayList.add(c0hr9);
                                }
                                if (arrayList.size() > 0) {
                                    for (int i4 = 0; i4 < arrayList.size(); i4++) {
                                        this.b.LIZJ((C0HR9) arrayList.get(i4));
                                    }
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.bdt.ca.ResourceManager$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
                return;
            }
            return;
        }
        this.LJI = 1;
    }
}
