package X;

import O.O;
import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Process;
import android.util.Base64;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.apm.core.MonitorSharedPreferences;
import com.bytedance.apm.impl.ApmAgentServiceImpl;
import com.bytedance.apm.internal.ApmDelegate;
import com.bytedance.apm.thread.AsyncEventManager;
import com.bytedance.apm6.consumer.slardar.SlardarHandler;
import com.bytedance.apm6.consumer.slardar.SlardarResponseService;
import com.bytedance.apm6.consumer.slardar.config.SlardarHandlerConfigService;
import com.bytedance.apm6.consumer.slardar.weedout.WeedOutItem;
import com.bytedance.apm6.consumer.slardar.weedout.WeedOutListener;
import com.bytedance.apm6.consumer.slardar.weedout.WeedOutManager;
import com.bytedance.apm6.hub.config.internal.ConfigManager;
import com.bytedance.apm6.util.IOUtils;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.apm6.util.UrlUtils;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.core.encrypt.RequestEncryptUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.HttpResponse;
import com.bytedance.services.apm.api.IApmAgent;
import com.bytedance.services.apm.api.IDeviceInfoBridge;
import com.bytedance.services.apm.api.IEncrypt;
import com.bytedance.services.apm.api.IHttpService;
import com.bytedance.services.apm.api.IZstdCompress;
import com.bytedance.services.apm.api.IZstdDict;
import com.bytedance.services.slardar.config.IResponseConfigListener;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FileOutputStream;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0jPO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283990jPO {
    public static List<IResponseConfigListener> LIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0jOS] */
    public static RunnableC1283410jOS LIZ(Context context) {
        final C1284000jPP c1284000jPP = new C1284000jPP(context);
        synchronized (C1283980jPN.class) {
            if (C1283980jPN.LIZ) {
                return null;
            }
            C1283980jPN.LIZ = true;
            C1283980jPN.LIZ(c1284000jPP);
            return new Runnable() { // from class: X.0jOS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final AbstractC1284010jPQ abstractC1284010jPQ = c1284000jPP;
                    C1283360jON.LIZIZ(IHttpService.class, new InterfaceC1283350jOM<IHttpService>() { // from class: X.0jOV
                        @Override // X.InterfaceC1283350jOM
                        public final IHttpService create() {
                            getClass();
                            return ApmContext.getHttpService();
                        }
                    });
                    C1283360jON.LIZIZ(IApmAgent.class, new InterfaceC1283350jOM<IApmAgent>() { // from class: X.0jOc
                        @Override // X.InterfaceC1283350jOM
                        public final IApmAgent create() {
                            getClass();
                            return new ApmAgentServiceImpl();
                        }
                    });
                    C1283360jON.LIZIZ(SlardarHandlerConfigService.class, new InterfaceC1283350jOM<SlardarHandlerConfigService>() { // from class: X.0jOd
                        @Override // X.InterfaceC1283350jOM
                        public final SlardarHandlerConfigService create() {
                            getClass();
                            return new C1283530jOe();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1267570iyu.class, new InterfaceC1283350jOM<InterfaceC1267570iyu>() { // from class: X.0jNl
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1267570iyu create() {
                            getClass();
                            return new C1267560iyt();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1283210jO8.class, new InterfaceC1283350jOM<InterfaceC1283210jO8>() { // from class: X.0jNm
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1283210jO8 create() {
                            getClass();
                            return new C1282930jNg();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1283200jO7.class, new InterfaceC1283350jOM<InterfaceC1283200jO7>() { // from class: X.0jOf
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1283200jO7 create() {
                            getClass();
                            return new C1283550jOg();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1283850jPA.class, new InterfaceC1283350jOM<InterfaceC1283850jPA>() { // from class: X.0jOj
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1283850jPA create() {
                            getClass();
                            return new C1283570jOi();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1282620jNB.class, new InterfaceC1283350jOM<InterfaceC1282620jNB>() { // from class: X.0jOR
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1282620jNB create() {
                            return new C1283380jOP();
                        }
                    });
                    C1283360jON.LIZIZ(IEncrypt.class, new InterfaceC1283350jOM<IEncrypt>() { // from class: X.0jOT
                        @Override // X.InterfaceC1283350jOM
                        public final IEncrypt create() {
                            getClass();
                            return ApmDelegate.getInstance().getEncrypt();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1283640jOp.class, new InterfaceC1283350jOM<InterfaceC1283640jOp>() { // from class: X.0jOX
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1283640jOp create() {
                            getClass();
                            return new InterfaceC1283640jOp() { // from class: X.0jOY
                                @Override // X.InterfaceC1283640jOp
                                public final String LIZ(String str, List<Pair<String, String>> list) {
                                    return RequestEncryptUtils.tryEncryptRequest(str, list);
                                }
                            };
                        }
                    });
                    C1283360jON.LIZIZ(IDeviceInfoBridge.class, new InterfaceC1283350jOM<IDeviceInfoBridge>() { // from class: X.0jOU
                        @Override // X.InterfaceC1283350jOM
                        public final IDeviceInfoBridge create() {
                            getClass();
                            return ApmDelegate.getInstance().getDeviceInfoBridge();
                        }
                    });
                    C1283360jON.LIZIZ(C0HTB.class, new InterfaceC1283350jOM<C0HTB>() { // from class: X.0jOW
                        @Override // X.InterfaceC1283350jOM
                        public final C0HTB create() {
                            return C0HTA.LIZ();
                        }
                    });
                    C1283360jON.LIZIZ(IZstdCompress.class, new InterfaceC1283350jOM<IZstdCompress>() { // from class: X.0jOn
                        @Override // X.InterfaceC1283350jOM
                        public final IZstdCompress create() {
                            return new C1286970jUC();
                        }
                    });
                    C1283360jON.LIZIZ(IZstdDict.class, new InterfaceC1283350jOM<IZstdDict>() { // from class: X.0jOo
                        @Override // X.InterfaceC1283350jOM
                        public final IZstdDict create() {
                            return new IZstdDict() { // from class: X.0jPC
                                public String LIZ;
                                public volatile boolean LIZIZ;
                                public byte[] LIZJ;
                                public long LIZLLL;
                                public String LJ;

                                @Override // com.bytedance.services.apm.api.IZstdDict
                                public final Pair<byte[], String> getDictAndDictVersion() throws Throwable {
                                    if (!this.LIZIZ) {
                                        this.LIZJ = C444010HMm.LIZJ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1284350jPy.LIZIZ), "monitor_dict"));
                                        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "dict_interval", 0);
                                        this.LIZLLL = sharedPreferences.getLong("dict_interval", 0L);
                                        this.LJ = sharedPreferences.getString("dict_version", null);
                                        this.LIZIZ = true;
                                    }
                                    byte[] bArr = this.LIZJ;
                                    if (bArr == null || System.currentTimeMillis() - this.LIZLLL > 604800000) {
                                        HashMap map = new HashMap(com.bytedance.apm6.foundation.context.ApmContext.LJFF());
                                        map.put("slardar_zstd_dict_type", "monitor");
                                        map.put("zstd_client_code_version", "dynamic");
                                        map.put("Content-Type", "application/json; charset=utf-8");
                                        try {
                                            HttpResponse httpResponseDoPost = com.bytedance.apm6.foundation.context.ApmContext.doPost(UrlUtils.addParamsToURL(this.LIZ, map), map, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map)).getBytes());
                                            if (httpResponseDoPost != null && httpResponseDoPost.getResponseBytes() != null) {
                                                JSONObject jSONObject = new JSONObject(new String(httpResponseDoPost.getResponseBytes()));
                                                String string = JSONObjectProtectorUtils.getString(jSONObject, "dict_version");
                                                String string2 = JSONObjectProtectorUtils.getString(jSONObject, "dict");
                                                if (JSONObjectProtectorUtils.getInt(jSONObject, "code") == 200) {
                                                    byte[] bArrDecode = Base64.decode(string2, 0);
                                                    LIZ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C1284350jPy.LIZIZ), "monitor_dict"), bArrDecode);
                                                    this.LJ = string;
                                                    this.LIZJ = bArrDecode;
                                                    this.LIZLLL = System.currentTimeMillis();
                                                    KevaSpAopHook.getSharedPreferences(C1284350jPy.LIZIZ, "dict_interval", 0).edit().putLong("dict_interval", this.LIZLLL).putString("dict_version", string).commit();
                                                }
                                            }
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.b.apm.ZstdDictManager", "downloadDict", "java/lang/Exception", ProfileManager.VERSION);
                                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                                        }
                                        bArr = this.LIZJ;
                                    }
                                    return new Pair<>(bArr, this.LJ);
                                }

                                @Override // com.bytedance.services.apm.api.IZstdDict
                                public final void setDomain(String str) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("https://");
                                    sb.append(str);
                                    sb.append("/monitor/collect/zstd_dict/");
                                    this.LIZ = StringBuilderCache.release(sb);
                                }

                                public static void LIZ(File file, byte[] bArr) throws Throwable {
                                    FileOutputStream fileOutputStream;
                                    if (bArr != null && bArr.length != 0) {
                                        file.getParentFile().mkdirs();
                                        FileOutputStream fileOutputStream2 = null;
                                        try {
                                            if (file.exists()) {
                                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                                            }
                                            file.exists();
                                            fileOutputStream = new FileOutputStream(file);
                                        } catch (Exception e) {
                                            e = e;
                                        } catch (Throwable th) {
                                            th = th;
                                        }
                                        try {
                                            fileOutputStream.write(bArr);
                                            fileOutputStream.flush();
                                            IOUtils.LIZ(fileOutputStream);
                                        } catch (Exception e2) {
                                            e = e2;
                                            fileOutputStream2 = fileOutputStream;
                                            CatcherTrace.reportThrowable(e, "c.b.apm.ZstdDictManager", "wrfi", "java/lang/Exception", ProfileManager.VERSION);
                                            IOUtils.LIZ(fileOutputStream2);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            fileOutputStream2 = fileOutputStream;
                                            IOUtils.LIZ(fileOutputStream2);
                                            throw th;
                                        }
                                    }
                                }
                            };
                        }
                    });
                    new C1283380jOP();
                    C1283360jON.LIZIZ(InterfaceC1278710jGs.class, new InterfaceC1283350jOM<InterfaceC1278710jGs>() { // from class: X.0jNj
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1278710jGs create() {
                            getClass();
                            return new C1278700jGr() { // from class: X.0jGt
                                @Override // X.C1278700jGr, X.InterfaceC1278710jGs
                                public final C1278730jGu getConfig() {
                                    C1278730jGu c1278730jGu = this.LIZ;
                                    if (c1278730jGu != null) {
                                        c1278730jGu.LIZLLL = ApmContext.isDeviceInfoOnPerfDataEnabled();
                                        c1278730jGu.LIZJ = ApmContext.isStopWhenBackground();
                                    }
                                    return c1278730jGu;
                                }
                            };
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1267210iyK.class, new InterfaceC1283350jOM<InterfaceC1267210iyK>() { // from class: X.0jNk
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1267210iyK create() {
                            getClass();
                            return new C1267200iyJ();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1282660jNF.class, new InterfaceC1283350jOM<InterfaceC1282660jNF>() { // from class: X.0jOZ
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1282660jNF create() {
                            getClass();
                            return new InterfaceC1282660jNF() { // from class: X.0jOq
                                @Override // X.InterfaceC1282660jNF
                                public final void start() {
                                    if (!C1283790jP4.LIZJ && C1283790jP4.LIZIZ != null) {
                                        C1283790jP4.LIZJ = true;
                                    }
                                }
                            };
                        }
                    });
                    C1283360jON.LIZIZ(C0HTC.class, new InterfaceC1283350jOM<C0HTC>() { // from class: X.0jOa
                        @Override // X.InterfaceC1283350jOM
                        public final C0HTC create() {
                            getClass();
                            return new C0HTC() { // from class: X.0HT9
                                @Override // X.C0HTC
                                public final JSONObject getDeviceInfo() throws JSONException {
                                    JSONObject jSONObject = new JSONObject();
                                    C0HT5.LIZ.LIZ(jSONObject);
                                    return jSONObject;
                                }
                            };
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1283150jO2.class, new InterfaceC1283350jOM<InterfaceC1283150jO2>() { // from class: X.0jOk
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1283150jO2 create() {
                            return new C1283560jOh();
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1270210j3A.class, new InterfaceC1283350jOM<InterfaceC1270210j3A>() { // from class: X.0jNi
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1270210j3A create() {
                            return C1282570jN6.LIZ;
                        }
                    });
                    C1283360jON.LIZIZ(SlardarResponseService.class, new InterfaceC1283350jOM<SlardarResponseService>() { // from class: X.0jOb
                        @Override // X.InterfaceC1283350jOM
                        public final SlardarResponseService create() {
                            getClass();
                            return new SlardarResponseService() { // from class: X.0HSJ
                                @Override // com.bytedance.apm6.consumer.slardar.SlardarResponseService
                                public final void onResponse(final JSONObject jSONObject) {
                                    if (!ApmContext.isMainProcess()) {
                                        return;
                                    }
                                    AsyncEventManager.getInstance().post(new Runnable() { // from class: X.0HSI
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            JSONObject jSONObject2 = jSONObject;
                                            List<IResponseConfigListener> list = C1283990jPO.LIZ;
                                            if (list != null) {
                                                Iterator it = ((CopyOnWriteArrayList) list).iterator();
                                                while (it.hasNext()) {
                                                    ((IResponseConfigListener) it.next()).onResponse(jSONObject2);
                                                }
                                            }
                                        }
                                    });
                                }
                            };
                        }
                    });
                    C1283360jON.LIZIZ(InterfaceC1283160jO3.class, new InterfaceC1283350jOM<InterfaceC1283160jO3>() { // from class: X.0jO1
                        @Override // X.InterfaceC1283350jOM
                        public final InterfaceC1283160jO3 create() {
                            return new C1283090jNw();
                        }
                    });
                    ConfigManager.getInstance().init();
                    C1267510iyo c1267510iyoLIZ = C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT);
                    abstractC1284010jPQ.getClass();
                    c1267510iyoLIZ.LJ(new AbstractRunnableC1267520iyp() { // from class: X.0jNo
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Type inference failed for: r0v19, types: [X.0jNp] */
                        @Override // java.lang.Runnable
                        public final void run() {
                            long j;
                            C1262160iqB config;
                            SlardarHandler slardarHandler = SlardarHandler.getInstance();
                            CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) C1283930jPI.LIZ;
                            if (!copyOnWriteArrayList.contains(slardarHandler)) {
                                copyOnWriteArrayList.add(slardarHandler);
                            }
                            C1282600jN9 c1282600jN9 = C1270070j2w.LIZ;
                            synchronized (c1282600jN9) {
                                if (!c1282600jN9.LIZ) {
                                    c1282600jN9.LIZ = true;
                                    c1282600jN9.LIZJ(((InterfaceC1278710jGs) C1283360jON.LIZ(InterfaceC1278710jGs.class)).getConfig());
                                }
                            }
                            C1262180iqD c1262180iqD = C1261960ipr.LIZ;
                            if (!c1262180iqD.LIZJ) {
                                InterfaceC1267210iyK interfaceC1267210iyK = (InterfaceC1267210iyK) C1283360jON.LIZ(InterfaceC1267210iyK.class);
                                if (interfaceC1267210iyK != null && (config = interfaceC1267210iyK.getConfig()) != null) {
                                    c1262180iqD.LIZ = config;
                                }
                                c1262180iqD.LIZJ = true;
                            }
                            if (com.bytedance.apm6.foundation.context.ApmContext.LJIIIIZZ()) {
                                C1283060jNt c1283060jNt = C1283060jNt.LJ;
                                if (!c1283060jNt.LIZIZ) {
                                    c1283060jNt.LIZIZ = true;
                                    InterfaceC1283150jO2 interfaceC1283150jO2 = (InterfaceC1283150jO2) C1283360jON.LIZ(InterfaceC1283150jO2.class);
                                    if (interfaceC1283150jO2 != null) {
                                        c1283060jNt.LIZIZ(interfaceC1283150jO2.getConfig());
                                    }
                                }
                            }
                            final C1282840jNX c1282840jNX = C1282940jNh.LIZ;
                            if (c1282840jNX.LIZ.compareAndSet(false, true)) {
                                c1282840jNX.LJ = (InterfaceC1282620jNB) C1283360jON.LIZ(InterfaceC1282620jNB.class);
                                c1282840jNX.LIZLLL = MonitorSharedPreferences.getSharedPreferences(C1284350jPy.LIZIZ, "apm_cpu_front");
                                if (com.bytedance.apm6.foundation.context.ApmContext.LJIIIIZZ()) {
                                    c1282840jNX.LIZ();
                                    C1267510iyo.LIZ(AsyncTaskManagerType.CPU).LJ(new AbstractRunnableC1267520iyp() { // from class: X.0jNy
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            c1282840jNX.LIZ();
                                        }

                                        {
                                            super(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL, Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
                                        }
                                    });
                                }
                                SharedPreferences.Editor editorEdit = c1282840jNX.LIZLLL.edit();
                                String currentProcessName = com.bytedance.apm6.foundation.context.ApmContext.getCurrentProcessName();
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(Process.myPid());
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb.append(c1282840jNX.LJ.isForeground());
                                editorEdit.putString(currentProcessName, StringBuilderCache.release(sb)).apply();
                                c1282840jNX.LJ.LIZ(new InterfaceC1283390jOQ() { // from class: X.0jNn
                                    @Override // X.InterfaceC1283390jOQ
                                    public final void onActivityCreated(Activity activity) {
                                    }

                                    @Override // X.InterfaceC1283390jOQ
                                    public final void onActivityPause(Activity activity) {
                                    }

                                    @Override // X.InterfaceC1283390jOQ
                                    public final void onActivityResume(Activity activity) {
                                    }

                                    @Override // X.InterfaceC1283390jOQ
                                    public final void onActivityStarted(Activity activity) {
                                    }

                                    @Override // X.InterfaceC1283390jOQ
                                    public final void onBackground(Activity activity) {
                                        SharedPreferences sharedPreferences = c1282840jNX.LIZLLL;
                                        if (sharedPreferences != null) {
                                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                                            String currentProcessName2 = com.bytedance.apm6.foundation.context.ApmContext.getCurrentProcessName();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(Process.myPid());
                                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                            sb2.append(false);
                                            editorEdit2.putString(currentProcessName2, StringBuilderCache.release(sb2)).apply();
                                        }
                                    }

                                    @Override // X.InterfaceC1283390jOQ
                                    public final void onFront(Activity activity) {
                                        SharedPreferences sharedPreferences = c1282840jNX.LIZLLL;
                                        if (sharedPreferences != null) {
                                            SharedPreferences.Editor editorEdit2 = sharedPreferences.edit();
                                            String currentProcessName2 = com.bytedance.apm6.foundation.context.ApmContext.getCurrentProcessName();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append(Process.myPid());
                                            sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                            sb2.append(true);
                                            editorEdit2.putString(currentProcessName2, StringBuilderCache.release(sb2)).apply();
                                        }
                                    }
                                });
                                C1283360jON.LIZ(InterfaceC1283210jO8.class);
                            }
                            C1283130jO0.LIZ.getClass();
                            C1283360jON.LIZ(InterfaceC1283200jO7.class);
                            if (com.bytedance.apm6.foundation.context.ApmContext.LJIIIIZZ()) {
                                C1278300jGD.LIZ();
                                C1286050jSi c1286050jSi = C1284600jQN.LIZ;
                                if (c1286050jSi == null) {
                                    j = 0;
                                } else {
                                    j = c1286050jSi.LIZ;
                                }
                                ApmContext.setAppLaunchStartTimestamp(j);
                            }
                            if (com.bytedance.apm6.foundation.context.ApmContext.LJIIIIZZ()) {
                                C1283030jNq c1283030jNq = C1283030jNq.LJI;
                                if (!c1283030jNq.LIZIZ) {
                                    c1283030jNq.LIZIZ = true;
                                    InterfaceC1283160jO3 interfaceC1283160jO3 = (InterfaceC1283160jO3) C1283360jON.LIZ(InterfaceC1283160jO3.class);
                                    if (interfaceC1283160jO3 != null) {
                                        c1283030jNq.LIZIZ(interfaceC1283160jO3.getConfig());
                                    }
                                    c1283030jNq.LJ = new AbstractRunnableC1267520iyp() { // from class: X.0jNp
                                        public CallbackRunnable _d_p;
                                        public final /* synthetic */ C1283030jNq a = C1283030jNq.LJI;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LIZJ(this.a.LJ);
                                            C1283030jNq c1283030jNq2 = this.a;
                                            c1283030jNq2.LJ = null;
                                            c1283030jNq2.LIZLLL = true;
                                            this.a.LIZ();
                                        }
                                    };
                                    C1267510iyo.LIZ(AsyncTaskManagerType.LIGHT_WEIGHT).LJ(c1283030jNq.LJ);
                                }
                            }
                        }
                    });
                    WeedOutManager.getInstance().register(new WeedOutListener() { // from class: X.0jP9
                        @Override // com.bytedance.apm6.consumer.slardar.weedout.WeedOutListener
                        public final void onWeedOut(List<WeedOutItem> list) throws JSONException {
                            if (ListUtils.LIZIZ(list)) {
                                return;
                            }
                            JSONObject jSONObject = new JSONObject();
                            for (WeedOutItem weedOutItem : list) {
                                try {
                                    new StringBuilder();
                                    jSONObject.put(O.C("before_size_", weedOutItem.getName()), weedOutItem.getBeforeSize());
                                    new StringBuilder();
                                    jSONObject.put(O.C("after_size_", weedOutItem.getName()), weedOutItem.getAfterSize());
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.b.apm6.hub.Apm$25", "onWeedOut", "java/lang/Exception", ProfileManager.VERSION);
                                }
                            }
                            C1284060jPV.LJFF("apm_db_size", 0, null, jSONObject, null);
                        }
                    });
                }
            };
        }
    }
}
