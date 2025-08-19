package com.bytedance.android.anniex.scene.core;

import X.AnonymousClass0277;
import X.C789630UrW;
import X.C789640UrX;
import X.C789650UrY;
import X.C789660UrZ;
import X.HandlerC789670Ura;
import X.InterfaceC789700Urd;
import android.os.Build;
import android.os.Message;
import com.bytedance.android.anniex.scene.connect.SceneConnectCenter;
import com.bytedance.android.anniex.scene.core.UrlUsageTracker;
import com.bytedance.android.anniex.scene.data.SceneDbManager;
import com.bytedance.android.anniex.scene.settings.SwitchCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class UrlUsageTracker {
    public static UrlUsageTracker LJIIIIZZ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(14));
    public final ConcurrentHashMap<String, C789640UrX> LIZIZ = new ConcurrentHashMap<>();
    public volatile int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final Lazy LJFF;
    public boolean LJI;
    public boolean LJII;

    public static C789630UrW LIZIZ() {
        List list = (List) SwitchCenter.LJJIJLIJ.getValue();
        if (list != null && list.size() == 2) {
            return new C789630UrW(((Number) list.get(0)).floatValue(), ((Number) list.get(1)).floatValue());
        }
        return new C789630UrW(0);
    }

    public final void LIZJ() {
        if (((Boolean) SwitchCenter.LJIJJLI.getValue()).booleanValue() && Build.VERSION.SDK_INT >= 26 && !this.LJI) {
            C789650UrY c789650UrY = C789660UrZ.LJI;
            c789650UrY.LIZ().LIZ();
            c789650UrY.LIZ().LJ = new InterfaceC789700Urd() { // from class: X.0UrV
                @Override // X.InterfaceC789700Urd
                public final void LIZ(Message msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 5) {
                        try {
                            this.LIZ.LIZLLL();
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.co.UrlUsageTracker$initHandlerThread$1", "onUrlUsageQuery", "java/lang/Exception", ProfileManager.VERSION);
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("queryTopUrls 数据查询异常：");
                            sb.append(e.getMessage());
                            hybridLogger.e("UrlUsageTracker", StringBuilderCache.release(sb), null, null);
                        }
                    }
                }

                @Override // X.InterfaceC789700Urd
                public final void LIZIZ(Message msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    if (msg.what == 4) {
                        try {
                            C789610UrU c789610UrU = new C789610UrU(MapsKt__MapsKt.toMap(this.LIZ.LIZIZ));
                            SceneDbManager sceneDbManager = (SceneDbManager) this.LIZ.LIZ.getValue();
                            if (sceneDbManager != null) {
                                this.LIZ.getClass();
                                sceneDbManager.LIZLLL(UrlUsageTracker.LIZIZ(), c789610UrU.LIZ);
                            }
                            this.LIZ.LIZIZ.clear();
                            this.LIZ.LIZJ = 0;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.ann1.sce.co.UrlUsageTracker$initHandlerThread$1", "onUrlUsage", "java/lang/Exception", ProfileManager.VERSION);
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("flushBatch 数据入库异常：");
                            sb.append(e.getMessage());
                            hybridLogger.e("UrlUsageTracker", StringBuilderCache.release(sb), null, null);
                        }
                    }
                }
            };
            this.LJI = true;
        }
    }

    public UrlUsageTracker() {
        Lazy lazy = SwitchCenter.LIZ;
        this.LIZLLL = ((Number) SwitchCenter.LJJI.getValue()).intValue();
        this.LJ = ((Number) SwitchCenter.LJJIFFI.getValue()).intValue();
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(13));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0108  */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Iterable, java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r3v4, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 534
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.scene.core.UrlUsageTracker.LIZLLL():void");
    }

    public final String LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Map map = (Map) this.LJFF.getValue();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) entry.getValue(), false, 2, (Object) null)) {
                    return AnonymousClass0277.LIZ((String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
        return null;
    }

    public static void LJ(UrlUsageTracker urlUsageTracker, String str, Integer num) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        urlUsageTracker.getClass();
        if (str != null && num != null && ((Boolean) SwitchCenter.LJIJJLI.getValue()).booleanValue()) {
            C789640UrX c789640UrX = urlUsageTracker.LIZIZ.get(str);
            if (c789640UrX != null) {
                c789640UrX.LIZ++;
                if (jCurrentTimeMillis > c789640UrX.LIZIZ) {
                    c789640UrX.LIZIZ = jCurrentTimeMillis;
                    c789640UrX.LIZJ = num;
                }
            } else {
                urlUsageTracker.LIZIZ.put(str, new C789640UrX(str, jCurrentTimeMillis, num));
            }
            urlUsageTracker.LIZJ++;
            if (!urlUsageTracker.LJII && urlUsageTracker.LIZJ >= urlUsageTracker.LJ) {
                urlUsageTracker.LIZJ();
                if (urlUsageTracker.LJI) {
                    if (!urlUsageTracker.LJII) {
                        Lazy lazy = SceneConnectCenter.LIZ;
                        if (System.currentTimeMillis() - ((Number) SceneConnectCenter.LIZIZ.getValue()).longValue() > ((Number) SwitchCenter.LJJIJ.getValue()).longValue() * 60 * 1000) {
                            SceneConnectCenter.LIZ().storeLong("bdx_anniex_last_code_preload", System.currentTimeMillis());
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("recordUrlUsage query, internal:");
                            Lazy lazy2 = SwitchCenter.LJJIJIIJIL;
                            sb.append(((Number) lazy2.getValue()).longValue());
                            String strRelease = StringBuilderCache.release(sb);
                            hybridLogger.getClass();
                            HybridLogger.LIZIZ("UrlUsageTracker", strRelease, null, null);
                            C789650UrY c789650UrY = C789660UrZ.LJI;
                            HandlerC789670Ura handlerC789670Ura = c789650UrY.LIZ().LIZIZ;
                            if (handlerC789670Ura != null) {
                                QmiHandler.removeMessages2(handlerC789670Ura, 5);
                            }
                            Message messageObtain = Message.obtain();
                            messageObtain.what = 5;
                            HandlerC789670Ura handlerC789670Ura2 = c789650UrY.LIZ().LIZIZ;
                            if (handlerC789670Ura2 != null) {
                                handlerC789670Ura2.sendMessageDelayed(messageObtain, ((Number) lazy2.getValue()).longValue());
                            }
                        }
                    }
                    urlUsageTracker.LJII = true;
                }
            }
            if (urlUsageTracker.LIZJ % urlUsageTracker.LIZLLL == 0) {
                HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("recordUrlUsage 触发取余刷新，cacheCount:");
                sb2.append(urlUsageTracker.LIZJ);
                String strRelease2 = StringBuilderCache.release(sb2);
                hybridLogger2.getClass();
                HybridLogger.LIZIZ("UrlUsageTracker", strRelease2, null, null);
                urlUsageTracker.LIZJ();
                C789650UrY c789650UrY2 = C789660UrZ.LJI;
                HandlerC789670Ura handlerC789670Ura3 = c789650UrY2.LIZ().LIZIZ;
                if (handlerC789670Ura3 != null) {
                    QmiHandler.removeMessages2(handlerC789670Ura3, 4);
                }
                Message messageObtain2 = Message.obtain();
                messageObtain2.what = 4;
                HandlerC789670Ura handlerC789670Ura4 = c789650UrY2.LIZ().LIZIZ;
                if (handlerC789670Ura4 != null) {
                    handlerC789670Ura4.sendMessageDelayed(messageObtain2, ((Number) SwitchCenter.LJJII.getValue()).longValue());
                }
            }
        }
    }
}
