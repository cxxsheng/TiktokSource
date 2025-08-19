package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.annie.card.AnnieCard$getBaseLifecycle$1;
import com.bytedance.android.annie.lynx.LynxComponent;
import com.bytedance.android.annie.scheme.vo.refactor.CardParamVoNew;
import com.bytedance.android.annie.service.latch.ILatchService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.AttachUserData;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.Npth;
import com.bytedance.ies.web.jsbridge2.IMethodInvocationListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.lynx.tasm.LynxView;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ofg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486290ofg implements InterfaceC1483140oab {
    public final /* synthetic */ Function1<C1482710oZu, Unit> LIZ;

    @Override // X.InterfaceC1483140oab
    public final void LIZ() {
        Function1<C1482710oZu, Unit> function1 = this.LIZ;
        C1482710oZu lynxConfig = C1483090oaW.LIZ;
        function1.invoke(lynxConfig);
        C1482840oa7.LIZ.put("host", lynxConfig);
        Intrinsics.checkNotNullParameter(lynxConfig, "lynxConfig");
        if (!C1486310ofi.LIZIZ) {
            C1486310ofi.LIZ = lynxConfig;
            C1486280off c1486280off = C1482800oa3.LJ;
            IHybridComponent.HybridType hybridType = IHybridComponent.HybridType.LYNX;
            C1486260ofd c1486260ofd = new InterfaceC1486300ofh() { // from class: X.0ofd
                @Override // X.InterfaceC1486300ofh
                public final IHybridComponent LIZ(Context context, CardParamVoNew cardParamVoNew, AnnieCard$getBaseLifecycle$1 baseLifecycle, final C1538380q1h annieContext) {
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    Intrinsics.checkNotNullExpressionValue(baseLifecycle, "baseLifecycle");
                    InterfaceC1483590obK interfaceC1483590obK = new InterfaceC1483590obK() { // from class: X.0oay
                        @Override // X.InterfaceC1483590obK
                        public final List<InterfaceC1538090q1E> LIZJ() {
                            return ((InterfaceC1483380oaz) Annie.LJIIIZ(InterfaceC1483380oaz.class, "host")).LIZJ();
                        }

                        @Override // X.InterfaceC1483590obK
                        public final List<IMethodInvocationListener> LIZIZ(View view) {
                            Intrinsics.checkNotNullParameter(view, "view");
                            ArrayList arrayList = new ArrayList();
                            arrayList.addAll(C1426720n7b.LIZ(annieContext.getBizKey()));
                            arrayList.addAll(((InterfaceC1483380oaz) Annie.LJIIIZ(InterfaceC1483380oaz.class, "host")).LIZIZ(view));
                            return arrayList;
                        }
                    };
                    Intrinsics.checkNotNullExpressionValue(annieContext, "annieContext");
                    return new LynxComponent(context, cardParamVoNew, baseLifecycle, interfaceC1483590obK, annieContext);
                }
            };
            if (!((HashMap) c1486280off.LIZ).containsKey(hybridType)) {
                ((HashMap) c1486280off.LIZ).put(hybridType, c1486260ofd);
            }
            C1536690pyy c1536690pyy = new C1536690pyy(0);
            Annie.LJIIL(ILatchService.class, c1536690pyy, "host");
            Annie.LJIIL(InterfaceC1536810pzA.class, c1536690pyy, "host");
            Annie.LJIIL(InterfaceC1429160nBX.class, new InterfaceC1429160nBX() { // from class: X.0ofc
                @Override // X.InterfaceC1429160nBX
                public final String LJIILJJIL(String url) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    LynxComponent.Companion.getClass();
                    return C1486240ofb.LIZ(url);
                }

                @Override // X.InterfaceC1429160nBX
                public final String LJJIIJ(View view) {
                    LynxView lynxView;
                    if (!(view instanceof LynxView) || (lynxView = (LynxView) view) == null) {
                        return null;
                    }
                    return lynxView.getTemplateUrl();
                }

                @Override // X.InterfaceC1429160nBX
                public final boolean LJI(View view) {
                    try {
                        return view instanceof LynxView;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.AnnieLynxEnv$init$2", "islyv", "java/lang/Throwable", ProfileManager.VERSION);
                        return false;
                    }
                }

                @Override // X.InterfaceC1429160nBX
                public final C2399231IpK LJJIZ(Context context, String str, String url, C1538380q1h annieContext) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    Intrinsics.checkNotNullParameter(annieContext, "annieContext");
                    LynxComponent.Companion.getClass();
                    return C1486240ofb.LIZIZ(context, str, url, "", annieContext, false);
                }

                @Override // X.InterfaceC1429160nBX
                public final C2399231IpK LJLILLLLZI(Context context, String str, String url, Long l) {
                    Intrinsics.checkNotNullParameter(url, "url");
                    LynxComponent.Companion.getClass();
                    return C1486240ofb.LIZJ(context, str, url, "", l, false, "host");
                }
            }, "host");
            try {
                Npth.addAttachUserData(new AttachUserData() { // from class: X.0ofj
                    @Override // com.bytedance.crash.AttachUserData
                    public final Map<? extends String, ? extends String> getUserData(CrashType crashType) {
                        HashMap map = new HashMap();
                        map.put("last_lynx_url", C1486310ofi.LIZJ);
                        map.put("lynx_sdk_version", C1486310ofi.LIZJ);
                        return map;
                    }
                }, CrashType.ALL);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.ly.ann68", "in", "java/lang/Throwable", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere("Npth addAttachUserData exception");
            }
            C1486310ofi.LIZIZ = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1486290ofg(Function1<? super C1482710oZu, Unit> function1) {
        this.LIZ = function1;
    }
}
