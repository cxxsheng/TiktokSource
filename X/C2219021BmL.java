package X;

import Y.ARunnableS178S0200000_47;
import android.graphics.BitmapFactory;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.concurrent.TTExecutors;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1BmL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219021BmL implements Handler.Callback {
    public static int s;
    public long a;
    public long b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public final WeakReference<WebView> h;
    public TTWebViewExtension i;
    public TransmitHandler j;
    public final List<InterfaceC2219011BmK> p;
    public String r;
    public final Map<String, List<C2219001BmJ>> k = new HashMap(1);
    public final Map<String, Boolean> l = new HashMap(1);

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f4612m = false;
    public int n = 0;
    public final LinkedList<C2219071BmQ> o = new LinkedList<>();
    public Map<String, List<String>> q = new HashMap();

    public final void LJI(String str, String str2) {
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LIZ(message);
            StackCarrier.restore();
            return true;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LJ(String str) {
        C1181120gjT.LIZ("PClassify", str);
    }

    public static String LIZJ(String str) {
        if (!str.startsWith("data:image")) {
            return str;
        }
        int length = str.length();
        C470900IRx c470900IRx = C470890IRw.LIZ;
        if (length > c470900IRx.LJFF().intValue()) {
            return str.substring(0, c470900IRx.LJFF().intValue());
        }
        return str;
    }

    public final void LJII(final C2219061BmP c2219061BmP) throws JSONException {
        PTYCvMat pTYCvMat = new PTYCvMat(c2219061BmP.LIZ, null);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("image", pTYCvMat);
        LIZLLL("call pitaya for prohibited image classifier.", c2219061BmP.LIZIZ);
        PitayaCoreFactory.getCore(String.valueOf(AppLog.getAppId())).runTask("search_ad_image_filter_android", new PTYTaskData(jSONObject), new PTYTaskConfig(false, "run", -1.0f), new PTYTaskResultCallback() { // from class: X.1BmM
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public final void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                C2219021BmL c2219021BmL = this.a;
                C2219061BmP c2219061BmP2 = c2219061BmP;
                c2219021BmL.getClass();
                JSONObject params = pTYTaskData.getParams();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Prohibited image classifier result: ");
                sb.append(params);
                sb.append(" for ");
                c2219021BmL.LIZLLL(StringBuilderCache.release(sb), c2219061BmP2.LIZIZ);
                try {
                    try {
                        if (pTYError == null && params != null) {
                            float f = (float) params.getDouble("score");
                            C2219001BmJ c2219001BmJ = new C2219001BmJ();
                            c2219001BmJ.LIZ = c2219061BmP2.LIZIZ;
                            c2219001BmJ.LIZIZ = f;
                            c2219001BmJ.LIZJ = params.optString("model_name", "");
                            c2219021BmL.j.obtainMessage(102, c2219001BmJ).sendToTarget();
                        } else {
                            boolean z2 = false;
                            if (pTYError != null) {
                                C2218981BmH.LJ("pitaya_error", String.format("ptyError?%s", pTYError.toString()));
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("PTYErrorCode = ");
                                sb2.append(pTYError.toString());
                                c2219021BmL.LJFF(StringBuilderCache.release(sb2), c2219061BmP2.LIZIZ);
                            } else {
                                Object[] objArr = new Object[2];
                                objArr[0] = Boolean.FALSE;
                                if (params == null) {
                                    z2 = true;
                                }
                                objArr[1] = Boolean.valueOf(z2);
                                C2218981BmH.LJ("pitaya_error", String.format("ptyTaskData == null?%b, resultParams == null%b", objArr));
                                c2219021BmL.LJFF("ErrorCode is null, but no valid output", c2219061BmP2.LIZIZ);
                            }
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.por2", "lam68pro43imcla6andmayrupor3cla7", "org/json/JSONException", ProfileManager.VERSION);
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Error parsing result:");
                        sb3.append(e);
                        c2219021BmL.LJFF(StringBuilderCache.release(sb3), c2219061BmP2.LIZIZ);
                    }
                } finally {
                    c2219021BmL.j.sendEmptyMessage(202);
                }
            }
        });
    }

    public final void LJIIIZ(String str) {
        try {
            if (!TextUtils.equals(str, this.r)) {
                this.r = str;
                Iterator it = ((ArrayList) this.p).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2219011BmK) it.next()).LIZIZ();
                }
            }
            String strLIZ = C470880IRv.LIZ(str);
            if (strLIZ == null) {
                return;
            }
            this.f4612m = C470880IRv.LIZLLL(str);
            String.format("updateHostByUrl host=%s, white=%s, url=%s", strLIZ, Boolean.valueOf(this.f4612m), str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.por2", "uhosbur", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public final void LIZ(Message message) throws JSONException {
        C2219071BmQ c2219071BmQ;
        int i = message.what;
        boolean z = false;
        if (i != 102) {
            switch (i) {
                case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                    try {
                        Object obj = message.obj;
                        if (obj instanceof C2219071BmQ) {
                            c2219071BmQ = (C2219071BmQ) obj;
                        } else {
                            c2219071BmQ = null;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("MSG_ON_RES_LOADED mHasDestroy: ");
                        sb.append(this.f);
                        sb.append(" task == null: ");
                        if (c2219071BmQ == null) {
                            z = true;
                        }
                        sb.append(String.valueOf(z));
                        LJ(StringBuilderCache.release(sb));
                        if (c2219071BmQ != null && !this.f) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("MSG_ON_RES_LOADED enqueue, mRunningTaskCount: ");
                            sb2.append(this.n);
                            LIZLLL(StringBuilderCache.release(sb2), c2219071BmQ.LIZ);
                            this.o.add(c2219071BmQ);
                            if (this.n < this.e) {
                                this.j.sendEmptyMessage(201);
                                break;
                            } else {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("mRunningTaskCount ");
                                sb3.append(this.n);
                                sb3.append(" >= mMaxDecodeCount ");
                                sb3.append(this.e);
                                sb3.append(" break");
                                C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb3));
                                break;
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.por2", "com_ss_android_ugc_aweme_bullet_safely_PornClassifyHelper_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("handleMessageSub SUB_MSG_ON_RES_LOADED ex:");
                        sb4.append(e.getMessage());
                        C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb4));
                        return;
                    }
                    break;
                case 201:
                    try {
                        C2219071BmQ c2219071BmQPeekFirst = this.o.peekFirst();
                        if (c2219071BmQPeekFirst != null) {
                            LIZLLL("MSG_RUN_NEW_TASK: ", c2219071BmQPeekFirst.LIZ);
                        } else {
                            LJ("no more items");
                        }
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("mRunningTaskCount=");
                        sb5.append(this.n);
                        sb5.append(" mHasDestroy: ");
                        sb5.append(this.f);
                        LJ(StringBuilderCache.release(sb5));
                        int i2 = this.n;
                        int i3 = this.e;
                        if (i2 < i3 && !this.f) {
                            C2219071BmQ c2219071BmQPollFirst = this.o.pollFirst();
                            if (c2219071BmQPollFirst != null) {
                                this.n++;
                                LIZLLL("onImageLoaded：", c2219071BmQPollFirst.LIZ);
                                TTExecutors.getIOThreadPool().submit(new ARunnableS178S0200000_47(this, c2219071BmQPollFirst, 0));
                                break;
                            }
                        } else if (i2 < i3) {
                            C2218981BmH.LJ("image_process_pipeline_internal", String.format("MSG_RUN_NEW_TASK on %d running tasks and mHasDestroy=%b", Integer.valueOf(i2), Boolean.valueOf(this.f)));
                            break;
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.bul.saf1.por2", "com_ss_android_ugc_aweme_bullet_safely_PornClassifyHelper_fork_by_async_handleMessage", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("handleMessageSub SUB_MSG_RUN_NEW_TASK ex:");
                        sb6.append(e2.getMessage());
                        C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb6));
                        return;
                    }
                    break;
                case 202:
                    this.n--;
                    if (!this.f) {
                        this.j.sendEmptyMessage(201);
                        break;
                    }
                    break;
            }
            return;
        }
        boolean z2 = this.f;
        if (!z2 && (message.obj instanceof C2219001BmJ)) {
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("handleMessageSub MSG_ON_PROHIBITED_IMAGE_RESULT url:");
            sb7.append(((C2219001BmJ) message.obj).LIZ);
            sb7.append(" score:");
            sb7.append(((C2219001BmJ) message.obj).LIZIZ);
            C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb7));
            WebView webView = this.h.get();
            C2219001BmJ c2219001BmJ = (C2219001BmJ) message.obj;
            LIZLLL("handleMessageSub MSG_ON_PROHIBITED_IMAGE_RESULT notify listeners for: ", c2219001BmJ.LIZ);
            List<C2219001BmJ> listAsList = Arrays.asList(c2219001BmJ);
            Iterator it = ((ArrayList) this.p).iterator();
            while (it.hasNext()) {
                ((InterfaceC2219011BmK) it.next()).LIZ(webView, listAsList);
            }
            return;
        }
        C2218981BmH.LJ("image_process_pipeline_internal", String.format("MSG_ON_PROHIBITED_IMAGE_RESULT mHasDestroy?%b", Boolean.valueOf(z2)));
    }

    public final void LIZLLL(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb));
        LJI(str, str2);
    }

    public final void LJFF(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        C1181120gjT.LIZIZ("PClassify", StringBuilderCache.release(sb));
        LJI(str, str2);
    }

    public C2219021BmL(WebView webView, TTWebViewExtension tTWebViewExtension) {
        this.a = 20480L;
        this.b = 4194304L;
        this.c = 150;
        this.d = 1000;
        this.e = 2;
        new JSONArray();
        this.r = null;
        WeakReference<WebView> weakReference = new WeakReference<>(webView);
        this.h = weakReference;
        this.p = new ArrayList();
        this.i = tTWebViewExtension;
        s++;
        C470880IRv.LIZIZ();
        C470900IRx c470900IRx = C470890IRw.LIZ;
        if (!c470900IRx.LIZ().booleanValue()) {
            LJ("init: feature not enable");
            return;
        }
        if (weakReference.get() != null && this.i != null) {
            if (!TTWebSdk.isTTWebView()) {
                C280760Ash.LIZ(2, false);
                LJ("init not ttwebview");
            }
            this.a = c470900IRx.LJIIIZ().longValue();
            this.b = c470900IRx.LJII().longValue();
            this.c = c470900IRx.LJIIJ().intValue();
            this.d = c470900IRx.LJIIIIZZ().intValue();
            c470900IRx.LJIIJJI().floatValue();
            this.e = c470900IRx.LJI().intValue();
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
            QmiHandler.setName2(transmitHandler, "PornClassifyHelper_init_mHandler");
            this.j = transmitHandler;
            this.i.setResourceLoadListener(new IWebViewExtension.ResourceLoadListener() { // from class: X.1BmN
                @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.IResourceLoadListenerSdk113
                public void onNetworkEvent(String str, String str2, String str3) {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IWebViewExtensionsdk113.IResourceLoadListenerSdk113
                public final void onResourceLoaded(WebView webView2, String str, String str2, String str3, long j) throws JSONException {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResourceLoaded url = ");
                    sb.append(str);
                    C1181120gjT.LIZ("PClassify", StringBuilderCache.release(sb));
                    if (this.LIZ.f) {
                        return;
                    }
                    if (str.startsWith("data:image")) {
                        j = (j * 4) / 3;
                    }
                    if (!this.LIZ.f4612m && "image".equals(str3)) {
                        C2219021BmL c2219021BmL = this.LIZ;
                        long j2 = c2219021BmL.a;
                        if ((j >= j2 && j <= c2219021BmL.b) || (j >= j2 && j <= c2219021BmL.b)) {
                            c2219021BmL.LIZLLL("onResourceLoaded: ", str);
                            this.LIZ.j.obtainMessage(CameraPositionSearchWaitTime.DEFAULT, new C2219071BmQ(str, str2, j)).sendToTarget();
                            return;
                        }
                    }
                    if (this.LIZ.f4612m) {
                        return;
                    }
                    Object[] objArr = new Object[3];
                    objArr[0] = Boolean.valueOf(this.LIZ.f4612m);
                    if (str3 == null) {
                        str3 = "null";
                    }
                    objArr[1] = str3;
                    objArr[2] = Long.valueOf(j);
                    C2218981BmH.LJ("resource_load_error", String.format("onResourceLoaded early returned on mHostInWhiteList?%b - resourceType?%s - imageSize?%d", objArr));
                }
            });
            this.g = true;
            C280760Ash.LIZ(0, true);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("helper inited, inst=");
            sb.append(s);
            LJ(StringBuilderCache.release(sb));
            return;
        }
        LJ("init webview == null || extension == null");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0077 A[Catch: JSONException -> 0x00b7, all -> 0x00e7, TryCatch #0 {JSONException -> 0x00b7, blocks: (B:4:0x000f, B:6:0x0013, B:8:0x002a, B:9:0x003a, B:11:0x0045, B:13:0x0054, B:15:0x006d, B:17:0x0073, B:19:0x0077, B:23:0x009c), top: B:33:0x000f, outer: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C2219071BmQ r9, byte[] r10) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2219021BmL.LIZIZ(X.1BmQ, byte[]):void");
    }

    public final boolean LJIIIIZZ(BitmapFactory.Options options, C2219061BmP c2219061BmP) throws JSONException {
        boolean z;
        long j = c2219061BmP.LIZJ;
        if (j >= this.a && j <= this.b) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            LIZLLL(String.format("ProhibitedAd - file size - %d  not in range %d %d ", Long.valueOf(j), Long.valueOf(this.a), Long.valueOf(this.b)), c2219061BmP.LIZIZ);
        } else {
            int i = this.c;
            if (Math.min(options.outWidth, options.outHeight) >= i) {
                return true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ProhibitedAd");
            sb.append("  decodeImage size too small - %d  %d while min %d");
            LIZLLL(String.format(StringBuilderCache.release(sb), Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight), Integer.valueOf(i)), c2219061BmP.LIZIZ);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ProhibitedAd");
            sb2.append("  decodeImage on image too small width?%d height?%d ");
            C2218981BmH.LJ("image_too_small", String.format(StringBuilderCache.release(sb2), Integer.valueOf(options.outWidth), Integer.valueOf(options.outHeight)));
        }
        return false;
    }
}
