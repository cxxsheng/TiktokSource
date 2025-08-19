package X;

import android.content.Context;
import android.os.Bundle;
import android.view.Surface;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.forest.Forest;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.forest.model.RequestOperation;
import com.bytedance.forest.model.RequestParams;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1Ga4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338811Ga4 extends TTWebViewPlugin {
    public final Context LIZIZ;
    public InterfaceC21407218jL LIZJ;
    public final ViewGroup LIZLLL;
    public final SSWebView LJ;
    public final String LJFF;
    public final int LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final String LJIIIZ;
    public boolean LJIIJ;
    public final long LJIIJJI;
    public final C2338851Ga8 LJIIL;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final Object get(String str) {
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.1Ga8] */
    public C2338811Ga4(Object obj) {
        Context context;
        ViewGroup viewGroup;
        SSWebView sSWebView;
        super(obj);
        Object objQuery = query("context");
        if (objQuery != null) {
            context = (Context) objQuery;
        } else {
            context = null;
        }
        this.LIZIZ = context;
        Object objQuery2 = query("container");
        if (objQuery2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) objQuery2;
        } else {
            viewGroup = null;
        }
        this.LIZLLL = viewGroup;
        Object objQuery3 = query("containerView");
        if (objQuery3 instanceof SSWebView) {
            sSWebView = (SSWebView) objQuery3;
        } else {
            sSWebView = null;
        }
        this.LJ = sSWebView;
        Object objQuery4 = query("id");
        this.LJFF = objQuery4 instanceof String ? (String) objQuery4 : null;
        this.LJIIL = new InterfaceC21407118jK() { // from class: X.1Ga8
            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                this.LIZ.LIZLLL("onVideoEnd", null);
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(BuiltinFetcher.BUILTIN_DIR, this.LIZ.LJIIJ);
                jSONObject.put("first_frame", System.currentTimeMillis() - this.LIZ.LJIIJJI);
                this.LIZ.LIZLLL("onVideoStart", jSONObject);
            }
        };
        if (context != null) {
            String str = (String) query("attributes");
            if (str != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    this.LJI = jSONObject.optInt("videowidth", 0);
                    this.LJII = jSONObject.optInt("videoheight", 0);
                    this.LJIIIZ = jSONObject.optString("src");
                    this.LJIIIIZZ = jSONObject.optBoolean("loop");
                    this.LJFF = jSONObject.optString("tt-embed-id");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.abi.ext5.AlphaVideoPlugin", "<i", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            this.LJIIJJI = System.currentTimeMillis();
        }
    }

    public final void LIZLLL(String str, JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (jSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        SSWebView sSWebView = this.LJ;
        if (sSWebView != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("window._mix_render_core_._event_delegate_.dispatchEvent('");
            sb.append(this.LJFF);
            sb.append("', '");
            sb.append(str);
            sb.append("', ");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(')');
            sSWebView.evaluateJavascript(StringBuilderCache.release(sb), null);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
    public final boolean execute(String str, Bundle bundle) throws Throwable {
        String strRelease;
        Response responseExecute;
        InterfaceC21407218jL interfaceC21407218jL;
        if (str != null) {
            C1484260ocP.LIZLLL("AlphaVideoPlugin", str, false);
            Surface surface = null;
            switch (str.hashCode()) {
                case 3540994:
                    if (str.equals("stop")) {
                        InterfaceC21407218jL interfaceC21407218jL2 = this.LIZJ;
                        if (interfaceC21407218jL2 != null) {
                            interfaceC21407218jL2.stop();
                        }
                        return true;
                    }
                    break;
                case 233285250:
                    if (str.equals("reportExcpInfo")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reportExcpInfo");
                        if (bundle != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(", data: ");
                            sb2.append(bundle);
                            strRelease = StringBuilderCache.release(sb2);
                        } else {
                            strRelease = "";
                        }
                        sb.append(strRelease);
                        Logger.d("AlphaVideoPlugin", StringBuilderCache.release(sb));
                        return true;
                    }
                    break;
                case 422260814:
                    str.equals("needKeepPlugin");
                    return false;
                case 1120433643:
                    if (str.equals("setSurface")) {
                        InterfaceC21407218jL interfaceC21407218jL3 = this.LIZJ;
                        if (interfaceC21407218jL3 != null) {
                            interfaceC21407218jL3.release();
                        }
                        C2339031GaQ c2339031GaQ = new C2339031GaQ();
                        c2339031GaQ.LIZ = this.LIZIZ;
                        c2339031GaQ.LIZJ = 1;
                        C1FRC c1frc = new C1FRC();
                        c1frc.e = new InterfaceC657970Pke() { // from class: X.1Ga6
                            @Override // X.InterfaceC657970Pke
                            public final void LIZ(int i, int i2, String str2, C658060Pkn c658060Pkn) throws JSONException {
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("what=");
                                sb3.append(i);
                                sb3.append(" extra=");
                                sb3.append(i2);
                                sb3.append(" desc = ");
                                sb3.append(str2);
                                C1484260ocP.LIZIZ("AlphaVideoPlugin", StringBuilderCache.release(sb3), false);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put("what", i);
                                jSONObject.put(MiPushMessage.KEY_EXTRA, i2);
                                jSONObject.put("desc", str2);
                                this.LIZ.LIZLLL("onVideoError", jSONObject);
                            }
                        };
                        C2354571GzU c2354571GzU = new C2354571GzU(c2339031GaQ, c1frc);
                        this.LIZJ = c2354571GzU;
                        c2354571GzU.h = this.LJIIL;
                        if (bundle != null) {
                            surface = (Surface) bundle.getParcelable("surface");
                        }
                        if ((surface instanceof Surface) && surface != null && (interfaceC21407218jL = this.LIZJ) != null) {
                            interfaceC21407218jL.LIZ(this.LIZLLL);
                            interfaceC21407218jL.setSurface(surface);
                        }
                        String str2 = this.LJIIIZ;
                        if (str2 != null) {
                            int i = this.LJI;
                            int i2 = this.LJII;
                            boolean z = this.LJIIIIZZ;
                            Forest forest = ForestLoader.INSTANCE.getDefault();
                            if (forest != null) {
                                RequestParams requestParams = new RequestParams(Scene.WEB_CHILD_RESOURCE);
                                requestParams.setDisableCdn(true);
                                requestParams.LIZLLL = false;
                                RequestOperation requestOperationCreateSyncRequest = forest.createSyncRequest(str2, requestParams);
                                if (requestOperationCreateSyncRequest != null && (responseExecute = requestOperationCreateSyncRequest.execute()) != null) {
                                    if (responseExecute.isSucceed()) {
                                        this.LJIIJ = true;
                                    }
                                    String filePath = responseExecute.getFilePath();
                                    if (filePath != null) {
                                        str2 = filePath;
                                    }
                                }
                            }
                            DataSource dataSource = new DataSource();
                            dataSource.setLoop(z);
                            DataSource.DataInfo dataInfo = new DataSource.DataInfo(str2);
                            dataInfo.setScaleType(DataSource.ScaleType.ScaleToFill);
                            dataInfo.setVideoWidth(i * 2);
                            dataInfo.setVideoHeight(i2);
                            dataInfo.setActualWidth(i);
                            dataInfo.setActualHeight(i2);
                            dataInfo.setAlphaArea(new int[]{0, 0, i, i2});
                            dataInfo.setRgbArea(new int[]{i, 0, i, i2});
                            dataSource.setPortraitDataInfo(dataInfo);
                            dataSource.setLandscapeDataInfo(dataInfo);
                            InterfaceC21407218jL interfaceC21407218jL4 = this.LIZJ;
                            if (interfaceC21407218jL4 != null) {
                                interfaceC21407218jL4.LJII(dataSource, true);
                            }
                        }
                        return true;
                    }
                    break;
                case 1557372922:
                    if (str.equals("destroy")) {
                        this.LJIIJ = false;
                        InterfaceC21407218jL interfaceC21407218jL5 = this.LIZJ;
                        if (interfaceC21407218jL5 != null) {
                            interfaceC21407218jL5.LIZJ(this.LIZLLL);
                            interfaceC21407218jL5.release();
                        }
                        this.LIZJ = null;
                        return true;
                    }
                    break;
            }
        }
        return false;
    }
}
