package X;

import android.content.Context;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.locallife.aweme.groupon.guesslike.perf.GuessLikePerfManager;
import com.bytedance.locallife.aweme.groupon.guesslike.tempo.JatoConfig;
import com.bytedance.locallife.tempo2.TempoView;
import com.bytedance.locallife.tempo2.ViewLoadStatus;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0bvo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C996570bvo {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final C1870200yet LIZ;
    public Function2<? super String, ? super JSONObject, Unit> LIZIZ;
    public InterfaceC996620bvt LIZJ;
    public final Map<String, List<C639130OvM>> LIZLLL;
    public final Map<String, Function1<C639130OvM, Unit>> LJ;
    public TempoView LJFF;
    public final JatoConfig LJI;
    public final C996540bvl LJII;

    static {
        C996050buy c996050buyLIZ;
        GuessLikePerfManager guessLikePerfManager = GuessLikePerfManager.LIZ;
        String strLIZIZ = GuessLikePerfManager.LIZIZ();
        if (strLIZIZ != null && (c996050buyLIZ = new JatoConfig(strLIZIZ).LIZ()) != null && c996050buyLIZ.LJFF() == 1) {
            JatoXL.disableClassVerify();
        }
    }

    public final void LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.LJFF == null) {
            TempoView tempoViewLIZIZ = this.LIZ.LIZIZ(context);
            this.LJFF = tempoViewLIZIZ;
            InterfaceC639120OvL interfaceC639120OvL = new InterfaceC639120OvL() { // from class: X.0bvq
                @Override // X.InterfaceC639120OvL
                public void onEvent(C639130OvM event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    C996570bvo c996570bvo = this.LIZ;
                    int i = C996570bvo.LJIIIIZZ;
                    c996570bvo.LIZ("lifemall_lynx_dispatch_action", event);
                }
            };
            ViewLoadStatus viewLoadStatus = tempoViewLIZIZ.C;
            ViewLoadStatus viewLoadStatus2 = ViewLoadStatus.DESTROYED;
            if (viewLoadStatus != viewLoadStatus2) {
                tempoViewLIZIZ.getEventCenter().LIZ("lifemall_lynx_dispatch_action", interfaceC639120OvL);
            }
            TempoView tempoView = this.LJFF;
            TempoView tempoView2 = null;
            if (tempoView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tempoView");
                tempoView = null;
            }
            InterfaceC639120OvL interfaceC639120OvL2 = new InterfaceC639120OvL() { // from class: X.0bvr
                @Override // X.InterfaceC639120OvL
                public void onEvent(C639130OvM event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    C996570bvo c996570bvo = this.LIZ;
                    int i = C996570bvo.LJIIIIZZ;
                    c996570bvo.LIZ("lifemall_lynx_subscribe_action", event);
                }
            };
            tempoView.getClass();
            if (tempoView.C != viewLoadStatus2) {
                tempoView.getEventCenter().LIZ("lifemall_lynx_subscribe_action", interfaceC639120OvL2);
            }
            TempoView tempoView3 = this.LJFF;
            if (tempoView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("tempoView");
            } else {
                tempoView2 = tempoView3;
            }
            tempoView2.LJII(new InterfaceC996620bvt() { // from class: X.0bvp
                @Override // X.InterfaceC996620bvt
                public final void LIZIZ(C0CVD loadResult) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    this.LIZ.getClass();
                    InterfaceC996620bvt interfaceC996620bvt = this.LIZ.LIZJ;
                    if (interfaceC996620bvt != null) {
                        interfaceC996620bvt.LIZIZ(loadResult);
                    }
                }

                @Override // X.InterfaceC996620bvt
                public final void LIZ(String str, C0CVD loadResult, JSONObject metricsInfo) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                    InterfaceC996620bvt interfaceC996620bvt = this.LIZ.LIZJ;
                    if (interfaceC996620bvt != null) {
                        interfaceC996620bvt.LIZ(str, loadResult, metricsInfo);
                    }
                }

                @Override // X.InterfaceC996620bvt
                public final void LIZJ(String str, C0CVD loadResult, JSONObject metricsInfo) {
                    Intrinsics.checkNotNullParameter(loadResult, "loadResult");
                    Intrinsics.checkNotNullParameter(metricsInfo, "metricsInfo");
                    this.LIZ.getClass();
                    InterfaceC996620bvt interfaceC996620bvt = this.LIZ.LIZJ;
                    if (interfaceC996620bvt != null) {
                        interfaceC996620bvt.LIZJ(str, loadResult, metricsInfo);
                    }
                }
            });
        }
        if (this.LJFF == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tempoView");
        }
    }

    public C996570bvo(C1870200yet engine, String scene) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = engine;
        this.LIZLLL = new LinkedHashMap();
        this.LJ = Collections.synchronizedMap(new LinkedHashMap());
        this.LJI = new JatoConfig(scene);
        this.LJII = new C996540bvl(new InterfaceC996560bvn() { // from class: X.0bvw
            @Override // X.InterfaceC996560bvn
            public final void sendEvent(String eventName, JSONObject msg) {
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Function2<? super String, ? super JSONObject, Unit> function2 = this.LIZ.LIZIZ;
                if (function2 != null) {
                    function2.invoke(eventName, msg);
                }
                TempoView tempoView = this.LIZ.LJFF;
                if (tempoView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("tempoView");
                    tempoView = null;
                }
                tempoView.LJIJI(new C639130OvM(ConvertUtils.INSTANCE.jsonToMap(msg), eventName, false, false));
            }
        });
    }

    public final void LIZJ(String eventName, Function1<? super C639130OvM, Unit> callback) {
        List<C639130OvM> listRemove;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(callback, "callback");
        synchronized (this.LIZLLL) {
            if (this.LIZLLL.containsKey(eventName) && (listRemove = this.LIZLLL.remove(eventName)) != null) {
                Iterator<T> it = listRemove.iterator();
                while (it.hasNext()) {
                    callback.invoke((C639130OvM) it.next());
                }
            }
        }
        this.LJ.put(eventName, callback);
    }

    public final void LIZ(String str, C639130OvM c639130OvM) {
        List<C639130OvM> arrayList;
        if (this.LJ.containsKey(str)) {
            Function1<C639130OvM, Unit> function1 = this.LJ.get(str);
            if (function1 != null) {
                function1.invoke(c639130OvM);
                return;
            }
            return;
        }
        synchronized (this.LIZLLL) {
            if (this.LIZLLL.containsKey(str)) {
                arrayList = (List) ((LinkedHashMap) this.LIZLLL).get(str);
                if (arrayList != null) {
                }
            } else {
                arrayList = new ArrayList<>();
                this.LIZLLL.put(str, arrayList);
            }
            arrayList.add(c639130OvM);
        }
    }
}
