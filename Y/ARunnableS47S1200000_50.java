package Y;

import X.C0XUX;
import X.C0XUZ;
import X.C1FDX;
import X.C1FE2;
import X.C1GBK;
import X.C1GD5;
import X.C21759719z6;
import X.C2307541FDx;
import X.C2307561FDz;
import X.C2316561FfH;
import X.C2318031Fhe;
import X.C442620HHd;
import X.InterfaceC1508420pFN;
import X.InterfaceC2316841Ffj;
import X.InterfaceC2332971GDs;
import com.byted.mgl.merge.service.api.aweme.AwemeHomePageCaptionListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.effecteditor.swig.EEStdStringVector;
import com.bytedance.ies.effecteditor.swig.EffectEditorJni;
import com.bytedance.ies.effecteditor.swig.UIAnnotationErrorCode;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.api.bridge.PiaMethod;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.utils.GsonUtils;
import com.bytedance.pia.core.worker.Worker;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.homepage.caption.CaptionDismissReason;
import com.ss.android.ugc.aweme.homepage.caption.CaptionShowFailedReason;
import com.ss.android.ugc.aweme.minigame_impl.merge.bdp.service.aweme.BdpAwemeServiceImpl;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.UUID;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class ARunnableS47S1200000_50 implements Runnable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.lang.Runnable
    public final void run() {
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
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$0(ARunnableS47S1200000_50 aRunnableS47S1200000_50) {
        WeakReference weakReference = (WeakReference) aRunnableS47S1200000_50.l1;
        String str = aRunnableS47S1200000_50.s0;
        InterfaceC1508420pFN interfaceC1508420pFN = (InterfaceC1508420pFN) aRunnableS47S1200000_50.l2;
        InterfaceC2332971GDs interfaceC2332971GDs = (InterfaceC2332971GDs) weakReference.get();
        if (interfaceC2332971GDs != null) {
            Object obj = interfaceC2332971GDs.get(str);
            if (obj instanceof Worker) {
                Worker worker = (Worker) obj;
                if (worker.LIZ()) {
                    interfaceC1508420pFN.accept(new PiaMethod.Error(-10006));
                    worker.LJII(null);
                    interfaceC2332971GDs.remove(str);
                }
            }
        }
    }

    public static final void run$1(ARunnableS47S1200000_50 aRunnableS47S1200000_50) {
        BdpAwemeServiceImpl bdpAwemeServiceImpl = (BdpAwemeServiceImpl) aRunnableS47S1200000_50.l1;
        String str = aRunnableS47S1200000_50.s0;
        final AwemeHomePageCaptionListener awemeHomePageCaptionListener = (AwemeHomePageCaptionListener) aRunnableS47S1200000_50.l2;
        bdpAwemeServiceImpl.getClass();
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://land_tab?tabid=homepage_left_sidebar&enter_from=");
        sb.append("");
        sb.append("&business_id=small_game");
        homeSideBarServiceProxy.tryShowEntranceCaption("side_bar_micro_game_caption_bubble", new C0XUZ("small_game", str, null, null, null, false, StringBuilderCache.release(sb), false, "", ""), new C0XUX() { // from class: X.1FQq
            @Override // X.C0XUX
            public final void LIZIZ(CaptionDismissReason captionDismissReason, String str2) {
            }

            @Override // X.C0XUX
            public final void LIZJ(String str2) {
            }

            @Override // X.C0XUX
            public final void onClickClose() {
            }

            @Override // X.C0XUX
            public final void LIZ() {
                awemeHomePageCaptionListener.success();
            }

            @Override // X.C0XUX
            public final void LIZLLL(CaptionShowFailedReason captionShowFailedReason, String str2) {
                awemeHomePageCaptionListener.fail(Integer.valueOf(captionShowFailedReason.getCode()), captionShowFailedReason.name());
            }
        });
    }

    public static final void run$3(ARunnableS47S1200000_50 aRunnableS47S1200000_50) {
        WebViewPort webViewPort = (WebViewPort) aRunnableS47S1200000_50.l1;
        String str = aRunnableS47S1200000_50.s0;
        InterfaceC1508420pFN interfaceC1508420pFN = (InterfaceC1508420pFN) aRunnableS47S1200000_50.l2;
        webViewPort.getClass();
        if ("__port_init__".equals(str)) {
            webViewPort.LIZ.LIZJ(new C1GD5(webViewPort, Boolean.FALSE));
            return;
        }
        if ("__port_init_next__".equals(str)) {
            webViewPort.LIZ.LIZJ(new C1GD5(webViewPort, Boolean.TRUE));
            return;
        }
        try {
            JsonParser jsonParser = GsonUtils.LIZIZ;
            JsonObject jsonObject = (JsonObject) jsonParser.parse(str);
            if (jsonObject.has("data") && !jsonObject.get("data").isJsonObject()) {
                jsonObject.add("data", jsonParser.parse(jsonObject.get("data").getAsJsonPrimitive().getAsString()));
            }
            interfaceC1508420pFN.accept(jsonObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pi.co.br.cha1.web40", "lambda$setOnMessage$0", "java/lang/Throwable", ProfileManager.VERSION);
            C1GBK.LIZJ("[Bridge] onMessage error:", th);
        }
    }

    public static final void run$2(ARunnableS47S1200000_50 aRunnableS47S1200000_50) {
        long jLongValue;
        C2316561FfH this$0 = (C2316561FfH) aRunnableS47S1200000_50.l1;
        InterfaceC2316841Ffj task = (InterfaceC2316841Ffj) aRunnableS47S1200000_50.l2;
        String simpleName = aRunnableS47S1200000_50.s0;
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(task, "$task");
        Intrinsics.checkNotNullParameter(simpleName, "$simpleName");
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long l = (Long) ((LinkedHashMap) this$0.LJIIIZ).get(task.getId());
        if (l == null) {
            jLongValue = 0;
        } else {
            jLongValue = l.longValue();
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jLongValue;
        task.LIZIZ(jCurrentTimeMillis2);
        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TaskManager][旧接口][开始][");
        sb.append(task.getId());
        sb.append("][");
        sb.append(simpleName);
        sb.append("][等待: ");
        sb.append(jCurrentTimeMillis2);
        sb.append("][线程ID: ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        c2318031Fhe.getClass();
        C2318031Fhe.LIZJ("JKL", strRelease);
        this$0.LIZLLL.put(task.getId(), task);
        task.run();
        this$0.LIZLLL.remove(task.getId());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[TaskManager][旧接口][结束][");
        sb2.append(task.getId());
        sb2.append("][");
        sb2.append(simpleName);
        sb2.append("][耗时: ");
        sb2.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb2.append(']');
        C2318031Fhe.LIZJ("JKL", StringBuilderCache.release(sb2));
    }

    public static final void run$5(ARunnableS47S1200000_50 aRunnableS47S1200000_50) {
        C1FDX c1fdx = (C1FDX) aRunnableS47S1200000_50.l1;
        String str = aRunnableS47S1200000_50.s0;
        C1FE2 c1fe2 = (C1FE2) aRunnableS47S1200000_50.l2;
        c1fdx.getClass();
        String strSubstring = str.substring(str.lastIndexOf(".") + 1);
        String strLIZJ = C442620HHd.LIZJ(str);
        if (strLIZJ == null) {
            strLIZJ = UUID.randomUUID().toString();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append(".");
        sb.append(strSubstring);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(c1fdx.LIZJ);
        String str2 = C21759719z6.LIZ;
        sb2.append(str2);
        sb2.append(EffectEditorJni.kUIAnnotationCallbackTypeVlExtra());
        sb2.append(str2);
        sb2.append(strRelease);
        if (C21759719z6.LIZ(str, StringBuilderCache.release(sb2))) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str2);
            sb3.append(EffectEditorJni.kUIAnnotationCallbackTypeVlExtra());
            sb3.append(str2);
            sb3.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb3);
            U u = c1fdx.LIZIZ;
            if (u != 0) {
                u.updateValue(new EEStdStringVector(new String[]{strRelease2}));
            }
            C2307541FDx.LIZIZ(c1fe2);
            C2307561FDz.LIZIZ();
            return;
        }
        C2307541FDx.LIZ(c1fe2, UIAnnotationErrorCode.UIAnnotationErrorCode_AssetsSaveFailed);
        C2307561FDz.LIZIZ();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:32|90|33|34|(1:45)(2:37|(3:39|67|(3:69|13f|81)(4:99|72|(2:74|69)|13f))(3:40|(2:42|(1:44)(1:106))|105))|46|47|(4:49|(1:51)|67|(0)(0))|99|72|(0)|13f) */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x014d, code lost:
    
        r4 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x014e, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, "c.b.ie.effecteditor.ut.EEFileUtils", "remit", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4);
     */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x015d A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0141 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void run$4(Y.ARunnableS47S1200000_50 r15) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ARunnableS47S1200000_50.run$4(Y.ARunnableS47S1200000_50):void");
    }

    public ARunnableS47S1200000_50(Object obj, String str, Object obj2, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
    }
}
