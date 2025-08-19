package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.net.DefaultHttpServiceImpl;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm.util.FileUtils;
import com.bytedance.apm6.consumer.slardar.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.news.common.service.manager.ServiceManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.IFileUploadCallback;
import com.bytedance.services.apm.api.IFileUploadService;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IMultipartUploader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HSi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445530HSi implements IFileUploadService {
    public static String LIZ;
    public static String LIZIZ;
    public static String LIZJ;

    public static void LIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(str);
        sb.append("/monitor/collect/c/code_coverage");
        LIZIZ = StringBuilderCache.release(sb);
    }

    public static void LIZIZ(final String str, final String str2, final String str3, final String str4, final String str5, final String str6, final IFileUploadCallback iFileUploadCallback) {
        AsyncEventManager.getInstance().submitTask(new Runnable() { // from class: X.0HSk
            public CallbackRunnable _d_p;
            public final /* synthetic */ JSONObject f = null;

            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                C445530HSi.LIZJ(str, str2, str3, str4, str5, this.f, str6, iFileUploadCallback);
            }
        });
    }

    @Override // com.bytedance.services.apm.api.IFileUploadService
    public final void uploadFiles(final String str, final String str2, final String str3, final List<String> list, final String str4, final JSONObject jSONObject, final IFileUploadCallback iFileUploadCallback) {
        AsyncEventManager.getInstance().submitTask(new Runnable() { // from class: X.0HSh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                int iOptInt;
                C445530HSi c445530HSi = this.h;
                String str5 = str;
                String str6 = str2;
                String str7 = str3;
                List list2 = list;
                String str8 = str4;
                JSONObject jSONObject2 = jSONObject;
                IFileUploadCallback iFileUploadCallback2 = iFileUploadCallback;
                c445530HSi.getClass();
                try {
                    IHttpService defaultHttpServiceImpl = (IHttpService) ServiceManager.getService(IHttpService.class);
                    if (defaultHttpServiceImpl == null) {
                        defaultHttpServiceImpl = new DefaultHttpServiceImpl();
                    }
                    IMultipartUploader iMultipartUploaderBuildMultipartUpload = defaultHttpServiceImpl.buildMultipartUpload(C445530HSi.LIZ, "UTF-8", false);
                    iMultipartUploaderBuildMultipartUpload.addFormField("aid", str5);
                    iMultipartUploaderBuildMultipartUpload.addFormField("device_id", str6);
                    iMultipartUploaderBuildMultipartUpload.addFormField("os", "Android");
                    iMultipartUploaderBuildMultipartUpload.addFormField("process_name", "main");
                    Iterator it = list2.iterator();
                    while (true) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        if (!it.hasNext()) {
                            break;
                        }
                        File file = new File((String) it.next());
                        if (file.exists()) {
                            HashMap map = new HashMap();
                            map.put("logtype", str7);
                            map.put(Scene.SCENE_SERVICE, str8);
                            map.put("env", "params.txt");
                            iMultipartUploaderBuildMultipartUpload.addFilePart(file.getName(), file, (String) null, map);
                        }
                    }
                    HashMap map2 = new HashMap();
                    map2.put("filetype", "common_params");
                    map2.put("logtype", "env");
                    if (jSONObject2 != null) {
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    }
                    if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                        JSONObject jSONObject3 = new JSONObject();
                        try {
                            jSONObject3.put("defaultData", "none commonParams");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.apm.rep1.FileUploadServiceImpl", "uploadFilesInternal", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
                    }
                    iMultipartUploaderBuildMultipartUpload.addFilePart("params.txt", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "text/plain", map2);
                    String str9 = new String(iMultipartUploaderBuildMultipartUpload.finish().getResponseBytes());
                    try {
                        iOptInt = new JSONObject(str9).optInt("errno", -1);
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.apm.rep1.FileUploadServiceImpl", "uploadFilesInternal", "org/json/JSONException", ProfileManager.VERSION);
                        if (iFileUploadCallback2 != null) {
                            iFileUploadCallback2.onFail(e2.getMessage());
                        } else {
                            return;
                        }
                    }
                    if (iFileUploadCallback2 != null) {
                        if (iOptInt == 200) {
                            iFileUploadCallback2.onSuccess();
                            return;
                        }
                        iFileUploadCallback2.onFail(str9);
                    }
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.apm.rep1.FileUploadServiceImpl", "uploadFilesInternal", "java/lang/Exception", ProfileManager.VERSION);
                    if (iFileUploadCallback2 != null) {
                        iFileUploadCallback2.onFail(e3.getMessage());
                    }
                }
            }
        });
    }

    public static void LIZJ(String str, String str2, String str3, String str4, String str5, JSONObject jSONObject, String str6, IFileUploadCallback iFileUploadCallback) throws Throwable {
        File file;
        int iOptInt;
        File file2 = null;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        File file3 = null;
        File file4 = null;
        try {
            try {
                IHttpService defaultHttpServiceImpl = (IHttpService) ServiceManager.getService(IHttpService.class);
                if (defaultHttpServiceImpl == null) {
                    defaultHttpServiceImpl = new DefaultHttpServiceImpl();
                }
                IMultipartUploader iMultipartUploaderBuildMultipartUpload = defaultHttpServiceImpl.buildMultipartUpload(LIZIZ, "UTF-8", false);
                iMultipartUploaderBuildMultipartUpload.addFormField("aid", str);
                iMultipartUploaderBuildMultipartUpload.addFormField("os", "Android");
                iMultipartUploaderBuildMultipartUpload.addFormField("update_version_code", str2);
                iMultipartUploaderBuildMultipartUpload.addFormField("channel", str3);
                iMultipartUploaderBuildMultipartUpload.addFormField("release_build", str4);
                if (!TextUtils.isEmpty(str6)) {
                    iMultipartUploaderBuildMultipartUpload.addFormField("device_id", str6);
                }
                iMultipartUploaderBuildMultipartUpload.addFormField("monitor_version", BuildConfig.VERSION_NAME);
                File file5 = new File(str5);
                if (file5.exists()) {
                    String parent = file5.getParent();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(FileUtils.getFileNameWithoutSuffix(file5));
                    sb.append(".zip");
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(parent);
                    sb2.append("/");
                    sb2.append(strRelease);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    FileUtils.compress(strRelease2, str5);
                    file = new File(strRelease2);
                    try {
                        iMultipartUploaderBuildMultipartUpload.addFilePart(file.getName(), file, (String) null, new HashMap<>());
                    } catch (IOException e) {
                        e = e;
                        file4 = file;
                        CatcherTrace.reportThrowable(e, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "java/io/IOException", ProfileManager.VERSION);
                        if (iFileUploadCallback != null) {
                            iFileUploadCallback.onFail(e.getMessage());
                        }
                        if (file4 != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file4);
                                return;
                            } catch (Throwable th) {
                                th = th;
                                CatcherTrace.reportThrowable(th, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "java/lang/Throwable", ProfileManager.VERSION);
                                if (iFileUploadCallback == null) {
                                    return;
                                }
                                iFileUploadCallback.onFail(th.getMessage());
                            }
                        }
                        return;
                    } catch (Exception e2) {
                        e = e2;
                        file2 = file;
                        CatcherTrace.reportThrowable(e, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "java/lang/Exception", ProfileManager.VERSION);
                        if (iFileUploadCallback != null) {
                            iFileUploadCallback.onFail(e.getMessage());
                        }
                        if (file2 != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file2);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                CatcherTrace.reportThrowable(th, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "java/lang/Throwable", ProfileManager.VERSION);
                                if (iFileUploadCallback == null) {
                                    return;
                                }
                                iFileUploadCallback.onFail(th.getMessage());
                            }
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        file3 = file;
                        if (file3 != null) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file3);
                                throw th;
                            } catch (Throwable th4) {
                                CatcherTrace.reportThrowable(th4, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "java/lang/Throwable", ProfileManager.VERSION);
                                if (iFileUploadCallback != null) {
                                    iFileUploadCallback.onFail(th4.getMessage());
                                }
                                throw th;
                            }
                        }
                        throw th;
                    }
                } else {
                    file = null;
                }
                HashMap map = new HashMap();
                map.put("filetype", "common_params");
                map.put("logtype", "env");
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("defaultData", "none commonParams");
                    } catch (JSONException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "org/json/JSONException", ProfileManager.VERSION);
                    }
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                }
                iMultipartUploaderBuildMultipartUpload.addFilePart("params.txt", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "text/plain", map);
                String str7 = new String(iMultipartUploaderBuildMultipartUpload.finish().getResponseBytes());
                try {
                    iOptInt = new JSONObject(str7).optInt("errno", -1);
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "org/json/JSONException", ProfileManager.VERSION);
                    if (iFileUploadCallback != null) {
                        iFileUploadCallback.onFail(e4.getMessage());
                    }
                }
                if (iFileUploadCallback != null) {
                    if (iOptInt == 200) {
                        iFileUploadCallback.onSuccess();
                    } else {
                        iFileUploadCallback.onFail(str7);
                    }
                }
                if (file != null) {
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    } catch (Throwable th5) {
                        th = th5;
                        CatcherTrace.reportThrowable(th, "c.b.apm.rep1.FileUploadServiceImpl", "uploadMappingFilesInternal", "java/lang/Throwable", ProfileManager.VERSION);
                        if (iFileUploadCallback == null) {
                            return;
                        }
                        iFileUploadCallback.onFail(th.getMessage());
                    }
                }
            } catch (Throwable th6) {
                th = th6;
            }
        } catch (IOException e5) {
            e = e5;
        } catch (Exception e6) {
            e = e6;
        }
    }
}
