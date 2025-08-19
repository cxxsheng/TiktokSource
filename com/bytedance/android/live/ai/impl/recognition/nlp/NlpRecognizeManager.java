package com.bytedance.android.live.ai.impl.recognition.nlp;

import X.C0UVG;
import X.C912420Zk5;
import X.C913740ZmD;
import X.InterfaceC911670Zis;
import X.InterfaceC912490ZkC;
import X.InterfaceC913750ZmE;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.api.engine.AlgorithmPackageInfo;
import com.bytedance.android.live.ai.impl.recognition.nlp.NlpRecognizeManager;
import com.bytedance.android.live.ai.impl.recognition.nlp.task.NlpRecognizeException;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class NlpRecognizeManager {
    public final TransmitHandler LIZ;
    public final Deque<C913740ZmD> LIZIZ;
    public boolean LIZJ;
    public final CopyOnWriteArrayList<InterfaceC913750ZmE> LIZLLL;
    public final Lazy LJ;

    public NlpRecognizeManager() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NlpRecognizeManager_<init>_mainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new ArrayDeque();
        this.LIZLLL = new CopyOnWriteArrayList<>();
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(135));
    }

    public final void LIZ() throws JSONException {
        if (!this.LIZJ && !((ArrayDeque) this.LIZIZ).isEmpty()) {
            this.LIZJ = true;
            final C913740ZmD c913740ZmD = (C913740ZmD) ((ArrayDeque) this.LIZIZ).poll();
            if (c913740ZmD == null) {
                return;
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("text", c913740ZmD.LIZ);
            jSONObject.put("type", c913740ZmD.LIZIZ);
            final long jCurrentTimeMillis = System.currentTimeMillis();
            ((InterfaceC911670Zis) this.LJ.getValue()).LIZ("liveai_nlp", new C0UVG(jSONObject), new C912420Zk5(0), new InterfaceC912490ZkC() { // from class: X.0ZmB
                @Override // X.InterfaceC912490ZkC
                public final void LIZ(final boolean z, final C912200Zjj error, final C912190Zji outputData, AlgorithmPackageInfo packageInfo, boolean z2) {
                    Intrinsics.checkNotNullParameter(error, "error");
                    Intrinsics.checkNotNullParameter(outputData, "outputData");
                    Intrinsics.checkNotNullParameter(packageInfo, "packageInfo");
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    linkedHashMap.put("text", c913740ZmD.LIZ);
                    linkedHashMap.put("duration", String.valueOf(jCurrentTimeMillis2));
                    linkedHashMap.put("nlp_type", String.valueOf(c913740ZmD.LIZIZ));
                    String str = packageInfo.LIZIZ;
                    if (str == null) {
                        str = "unknown";
                    }
                    linkedHashMap.put("package_version", str);
                    final NlpRecognizeManager nlpRecognizeManager = this;
                    TransmitHandler transmitHandler = nlpRecognizeManager.LIZ;
                    final C913740ZmD c913740ZmD2 = c913740ZmD;
                    transmitHandler.post(new Runnable(z, nlpRecognizeManager, linkedHashMap, error, c913740ZmD2, outputData) { // from class: X.0ZmC
                        public CallbackRunnable _d_p;
                        public final /* synthetic */ boolean a;
                        public final /* synthetic */ NlpRecognizeManager b;
                        public final /* synthetic */ Map<String, String> c;
                        public final /* synthetic */ C912200Zjj d;
                        public final /* synthetic */ C912190Zji e;

                        {
                            this.e = outputData;
                        }

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            int iIntValue;
                            if (this.a) {
                                CopyOnWriteArrayList<InterfaceC913750ZmE> copyOnWriteArrayList = this.b.LIZLLL;
                                C912190Zji c912190Zji = this.e;
                                Iterator<InterfaceC913750ZmE> it = copyOnWriteArrayList.iterator();
                                while (it.hasNext()) {
                                    it.next().LJIJI(new C913760ZmF(c912190Zji.LIZ));
                                }
                                this.c.put("result", "success");
                            } else {
                                CopyOnWriteArrayList<InterfaceC913750ZmE> copyOnWriteArrayList2 = this.b.LIZLLL;
                                C912200Zjj c912200Zjj = this.d;
                                Iterator<InterfaceC913750ZmE> it2 = copyOnWriteArrayList2.iterator();
                                while (it2.hasNext()) {
                                    InterfaceC913750ZmE next = it2.next();
                                    Integer num = c912200Zjj.LIZ;
                                    if (num != null) {
                                        iIntValue = num.intValue();
                                    } else {
                                        iIntValue = 0;
                                    }
                                    next.LJIIIZ(new NlpRecognizeException(iIntValue, c912200Zjj.LIZJ));
                                }
                                this.c.put("result", "failed");
                                this.c.put("error_msg", String.valueOf(this.d.LIZJ));
                                this.c.put("error_code", String.valueOf(this.d.LIZ));
                            }
                            C2359291HGy.LIZLLL().sendLog("livesdk_nlp_recognize_result", this.c, Room.class);
                            NlpRecognizeManager nlpRecognizeManager2 = this.b;
                            nlpRecognizeManager2.LIZJ = false;
                            nlpRecognizeManager2.LIZ();
                        }
                    });
                }
            });
        }
    }
}
