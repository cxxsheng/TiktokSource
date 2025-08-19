package Y;

import X.C2212041Bb5;
import X.C2219021BmL;
import X.C2219051BmO;
import X.C2219071BmQ;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.Logger;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.auth.IPullRemoteConfigListener;
import com.byted.cast.common.auth.IRemoteConfig;
import com.byted.cast.common.bean.BytecastBrowseType;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.ConfigManager;
import com.byted.cast.common.source.IClient;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.cast.source.ByteCastSourceImpl;
import com.ss.cast.source.Experiment;
import com.ss.cast.source.api.ByteCastSource;
import com.ss.cast.sourcecommon.monitor.SourceMonitor;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentSkipListSet;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ARunnableS178S0200000_47 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
            case 7:
                run$7(this);
                break;
            case 8:
                run$8(this);
                break;
            case 9:
                run$9(this);
                break;
            case 10:
                run$10(this);
                break;
            case 11:
                run$11(this);
                break;
            case 12:
                run$12(this);
                break;
            case 13:
                run$13(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$10(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onFailure(5, (ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$11(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onSuccess((ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$12(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onFailure(2, (ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$13(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onFailure(5, (ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$4(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onSuccess((ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$5(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onSuccess((ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$6(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onFailure(4, (ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$7(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onFailure(1, (ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$8(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onSuccess((ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$9(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        ((Experiment.DetectListener) aRunnableS178S0200000_47.l0).onSuccess((ServiceInfo) aRunnableS178S0200000_47.l1);
    }

    public static final void run$1(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        C2212041Bb5 c2212041Bb5 = (C2212041Bb5) aRunnableS178S0200000_47.l0;
        Config config = (Config) aRunnableS178S0200000_47.l1;
        c2212041Bb5.getClass();
        try {
            IRemoteConfig iRemoteConfig = (IRemoteConfig) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.byted.remoteconfig.RemoteConfig").newInstance();
            iRemoteConfig.init(c2212041Bb5.LJJIL, config);
            ConfigManager configManager = ConfigManager.getInstance();
            configManager.init(config);
            iRemoteConfig.pullConfig(configManager, new IPullRemoteConfigListener() { // from class: X.1Bba
                @Override // com.byted.cast.common.auth.IPullRemoteConfigListener
                public final void onSuccess() {
                    Logger.i("ByteCastSinkImpl", "RemoteConfig onSuccess ");
                }

                @Override // com.byted.cast.common.auth.IPullRemoteConfigListener
                public final void onError(String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("RemoteConfig onError: ");
                    sb.append(str);
                    Logger.w("ByteCastSinkImpl", StringBuilderCache.release(sb));
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.cas.sin1.byt5", "lam97rem1con67", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("RemoteConfig exception ");
            sb.append(e);
            Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static final void run$0(ARunnableS178S0200000_47 aRunnableS178S0200000_47) {
        byte[] bArrDecode;
        C2219021BmL c2219021BmL = (C2219021BmL) aRunnableS178S0200000_47.l0;
        C2219071BmQ c2219071BmQ = (C2219071BmQ) aRunnableS178S0200000_47.l1;
        c2219021BmL.getClass();
        if (c2219071BmQ.LIZ.startsWith("data:image")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onImageLoaded - onImageLoaded - embedded image:");
            sb.append(c2219071BmQ.LIZ);
            c2219021BmL.LIZLLL(StringBuilderCache.release(sb), c2219071BmQ.LIZ);
            String str = c2219071BmQ.LIZ;
            int iIndexOf = str.indexOf("base64,");
            byte[] bArr = null;
            if (iIndexOf < 0) {
                c2219021BmL.LIZLLL("onImageLoaded - onImageLoaded - cannot find base64 in data url for the embedded image", str);
            } else {
                try {
                    bArrDecode = Base64.decode(str.substring(iIndexOf + 7), 0);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bul.saf1.por2", "gimbyt1fdur", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    c2219021BmL.LIZLLL("getImageBytesFromDataUrl base64Index failed：" + e, str);
                }
                if (bArrDecode != null && bArrDecode.length != 0) {
                    bArr = bArrDecode;
                } else {
                    c2219021BmL.LIZLLL("onImageLoaded - onImageLoaded - failed to decode base64 in data url for the embedded image", str);
                }
            }
            c2219021BmL.LIZIZ(c2219071BmQ, bArr);
            return;
        }
        TTWebSdk.requestDiskCache(c2219071BmQ.LIZ, c2219071BmQ.LIZIZ, new C2219051BmO(c2219021BmL, c2219071BmQ));
    }

    public static final void run$2(ARunnableS178S0200000_47 aRunnableS178S0200000_47) throws JSONException {
        IClient iClient;
        ICastSource iCastSource;
        ICastSource iCastSource2;
        ICastSource iCastSource3;
        ByteCastSource byteCastSource = (ByteCastSource) aRunnableS178S0200000_47.l0;
        List list = (List) aRunnableS178S0200000_47.l1;
        ByteCastSourceImpl byteCastSourceImpl = byteCastSource.LIZ;
        if (!byteCastSourceImpl.LJJII) {
            if (ByteCastSourceImpl.LJJJLL && list.contains("LeLink") && (iCastSource3 = byteCastSourceImpl.LJIIZILJ.get("LeLink")) != null) {
                iCastSource3.stopBrowse();
                ((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).add("LeLink");
                byteCastSourceImpl.LIZLLL.LJIJI("LeLink");
                byteCastSourceImpl.LJJJJI = false;
                byteCastSourceImpl.LIZLLL.LJIILL(BytecastBrowseType.SELECTED);
            }
        } else if (list != null && list.size() >= 1) {
            CastLogger castLogger = byteCastSourceImpl.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopBrowse list for ");
            sb.append(list.toString());
            castLogger.d("ByteCastSourceImpl", StringBuilderCache.release(sb));
            byteCastSourceImpl.LJJJJI = false;
            byteCastSourceImpl.LIZJ.sendSourceEvent("ByteCast_Stop_Browse_Protocol", list.toString());
            byteCastSourceImpl.LIZLLL.LJIILL(BytecastBrowseType.SELECTED);
            if ((list.contains("BDLink") || list.contains("ByteLink")) && (iClient = byteCastSourceImpl.LJIILL) != null) {
                iClient.stopBrowse();
                byteCastSourceImpl.LJJIZ = true;
                byteCastSourceImpl.LJJJ = true;
            }
            synchronized (byteCastSourceImpl.LJIIZILJ) {
                for (String str : byteCastSourceImpl.LJIIZILJ.keySet()) {
                    if (list.contains(str) && (iCastSource2 = byteCastSourceImpl.LJIIZILJ.get(str)) != null) {
                        iCastSource2.stopBrowse();
                        ((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).add(str);
                        byteCastSourceImpl.LIZLLL.LJIJI(str);
                    }
                }
            }
            synchronized (byteCastSourceImpl.LJIJ) {
                for (String str2 : byteCastSourceImpl.LJIJ.keySet()) {
                    if (list.contains(str2) && !((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).contains(str2) && (iCastSource = byteCastSourceImpl.LJIJ.get(str2)) != null) {
                        iCastSource.stopBrowse();
                        ((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).add(str2);
                        byteCastSourceImpl.LIZLLL.LJIJI(str2);
                    }
                }
            }
        }
        byteCastSource.LIZ.setShouldRestartBrowse(false);
    }

    public static final void run$3(ARunnableS178S0200000_47 aRunnableS178S0200000_47) throws JSONException {
        ByteCastSource byteCastSource = (ByteCastSource) aRunnableS178S0200000_47.l0;
        List list = (List) aRunnableS178S0200000_47.l1;
        ByteCastSourceImpl byteCastSourceImpl = byteCastSource.LIZ;
        CastLogger castLogger = byteCastSourceImpl.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_SEARCH startBrowse protocols : ");
        sb.append(list);
        castLogger.i("ByteCastSourceImpl", StringBuilderCache.release(sb));
        byteCastSourceImpl.LJJJJLL = Long.valueOf(System.currentTimeMillis());
        if (list != null && list.size() >= 1) {
            if (!byteCastSourceImpl.LJJII) {
                ICastSource iCastSource = byteCastSourceImpl.LJIIZILJ.get("LeLink");
                if (ByteCastSourceImpl.LJJJLL && list.contains("LeLink") && iCastSource != null) {
                    byteCastSourceImpl.LIZJ.sendSourceEvent("ByteCast_Start_Browse_Protocol", list.toString());
                    ((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).remove("LeLink");
                    iCastSource.startBrowse();
                    byteCastSourceImpl.LJJJJI = true;
                    byteCastSourceImpl.LIZLLL.LJIILJJIL(BytecastBrowseType.SELECTED);
                    byteCastSourceImpl.LIZLLL.LJIJ("LeLink");
                } else if (byteCastSourceImpl.LJJJJZ != null) {
                    SourceMonitor sourceMonitor = byteCastSourceImpl.LIZLLL;
                    sourceMonitor.LIZIZ.sendCustomEvent("ByteCast", "bytecast_browse_failed_auth_invalid", "", null, sourceMonitor.LIZLLL);
                    byteCastSourceImpl.LJJJJZ.onBrowse(-1, null);
                }
                byteCastSourceImpl.LIZIZ.w("ByteCastSourceImpl", "_SEARCH startBrowse protocols authVerify is false ");
            } else {
                Set<String> set = byteCastSourceImpl.LJJIFFI;
                if (set != null && ((ConcurrentSkipListSet) set).size() >= 1 && byteCastSourceImpl.LJIJJLI != null) {
                    Iterator it = ((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).iterator();
                    while (it.hasNext()) {
                        byteCastSourceImpl.LJIJJLI.LIZIZ(-3, (String) it.next());
                    }
                }
                byteCastSourceImpl.LIZJ.sendSourceEvent("ByteCast_Start_Browse_Protocol", list.toString());
                byteCastSourceImpl.LJJJJI = true;
                byteCastSourceImpl.LIZLLL.LJIILJJIL(BytecastBrowseType.SELECTED);
                synchronized (byteCastSourceImpl.LJIIZILJ) {
                    for (String str : byteCastSourceImpl.LJIIZILJ.keySet()) {
                        if (list.contains(str)) {
                            ((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).remove(str);
                            ICastSource iCastSource2 = byteCastSourceImpl.LJIIZILJ.get(str);
                            if (iCastSource2 != null) {
                                if ("BDDLNA".equals(str)) {
                                    iCastSource2.setOption(100039, byteCastSourceImpl.LJJJJIZL);
                                }
                                iCastSource2.startBrowse();
                                byteCastSourceImpl.LIZLLL.LJIJ(str);
                                if ("BDLink".equals(str)) {
                                    byteCastSourceImpl.LJJIIJ = true;
                                    IClient iClient = byteCastSourceImpl.LJIILL;
                                    if (iClient != null) {
                                        iClient.startBrowse();
                                    }
                                } else {
                                    byteCastSourceImpl.LJJIIJ = false;
                                }
                            }
                        }
                    }
                }
                synchronized (byteCastSourceImpl.LJIJ) {
                    for (String str2 : byteCastSourceImpl.LJIJ.keySet()) {
                        if (list.contains(str2)) {
                            ((ConcurrentSkipListSet) byteCastSourceImpl.LJJIFFI).remove(str2);
                            ICastSource iCastSource3 = byteCastSourceImpl.LJIJ.get(str2);
                            if (iCastSource3 != null) {
                                if ("ByteLink".equals(str2)) {
                                    byteCastSourceImpl.LIZLLL.LJIJ("ByteLink_v2_deprecated");
                                }
                                iCastSource3.startBrowse();
                                if ("ByteLink".equals(str2)) {
                                    byteCastSourceImpl.LJJIIJ = true;
                                    IClient iClient2 = byteCastSourceImpl.LJIILL;
                                    if (iClient2 != null) {
                                        iClient2.startBrowse();
                                    }
                                } else {
                                    byteCastSourceImpl.LJJIIJ = false;
                                }
                                byteCastSourceImpl.LIZLLL.LJIJ(str2);
                            }
                        }
                    }
                }
            }
        }
        byteCastSource.LIZ.setShouldRestartBrowse(true);
    }

    public ARunnableS178S0200000_47(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
