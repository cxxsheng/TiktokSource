package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.abtest.IMOnlySeeOnceExperiment;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.CommunicationScene;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.AIChatAgreementStatusResponse;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.CommunicationResponse;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.SceneHelloCommunicationRequest;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.SeeOnceCommunicationResponse;
import com.ss.android.ugc.aweme.im.sdk.hello.RecHelloResponse;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867280yaB {
    public static final List<ICommunicationRequest> LIZJ;
    public static final Map<CommunicationScene, Long> LIZLLL;
    public static final Map<CommunicationScene, Long> LJ;
    public final CommunicationScene LIZ;
    public C1867300yaD LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SceneHelloCommunicationRequest());
        arrayList.add(new C1867290yaC());
        arrayList.add(new ICommunicationRequest() { // from class: X.0yaA
            @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
            public final C1867330yaG LIZJ() {
                C1867330yaG c1867330yaG = new C1867330yaG();
                c1867330yaG.LIZ.add(CommunicationScene.ColdLaunch);
                return c1867330yaG;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
            public final boolean LIZIZ(C1867300yaD communicationRequest) {
                Intrinsics.checkNotNullParameter(communicationRequest, "communicationRequest");
                communicationRequest.LIZJ();
                return true;
            }

            @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
            public final boolean LIZ(C1867300yaD communicationRequest) {
                long jLongValue;
                Intrinsics.checkNotNullParameter(communicationRequest, "communicationRequest");
                boolean z = C779700UbV.LIZ;
                IMKevaConfig.Companion.getClass();
                Long seeOnceProxyRequestTime = C1750190vXK.LIZ().getSeeOnceProxyRequestTime();
                if (seeOnceProxyRequestTime != null) {
                    jLongValue = seeOnceProxyRequestTime.longValue();
                } else {
                    jLongValue = 0;
                }
                if (C779700UbV.LIZ && !Intrinsics.areEqual(C1750190vXK.LIZ().getSeeOnceProxyExp(), Boolean.TRUE) && IMOnlySeeOnceExperiment.LIZ() == 0 && jLongValue + 86400000 < System.currentTimeMillis()) {
                    return true;
                }
                return false;
            }
        });
        LIZJ = arrayList;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(CommunicationScene.HotLaunch, 120000L);
        LIZLLL = linkedHashMap;
        LJ = new LinkedHashMap();
    }

    public C1867280yaB(CommunicationScene communicationScene) {
        Intrinsics.checkNotNullParameter(communicationScene, "communicationScene");
        this.LIZ = communicationScene;
    }

    public final void LIZ(boolean z, CommunicationResponse communicationResponse) {
        Object next;
        SeeOnceCommunicationResponse seeOnceCommunicationResponseLJJLIIJ;
        Map<String, Integer> mapLJJLIIIJLJLI;
        InterfaceC1867340yaH interfaceC1867340yaH;
        if (communicationResponse != null) {
            String strLIZ = null;
            Object obj = null;
            if (z) {
                RecHelloResponse recHelloResponseLJJLIIIJLLLLLLLZ = communicationResponse.LJJLIIIJLLLLLLLZ();
                if (recHelloResponseLJJLIIIJLLLLLLLZ != null) {
                    recHelloResponseLJJLIIIJLLLLLLLZ.LJJLIIIJLJLI();
                }
                Iterator it = ((ArrayList) LIZJ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof C1867290yaC) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ICommunicationRequest iCommunicationRequest = (ICommunicationRequest) next;
                if (iCommunicationRequest != null) {
                    C1867290yaC c1867290yaC = (C1867290yaC) iCommunicationRequest;
                    AIChatAgreementStatusResponse aIChatAgreementStatusResponseLJJLIIIJLJLI = communicationResponse.LJJLIIIJLJLI();
                    if (aIChatAgreementStatusResponseLJJLIIIJLJLI != null && (mapLJJLIIIJLJLI = aIChatAgreementStatusResponseLJJLIIIJLJLI.LJJLIIIJLJLI()) != null) {
                        for (Map.Entry<String, Integer> entry : mapLJJLIIIJLJLI.entrySet()) {
                            String key = entry.getKey();
                            Integer value = entry.getValue();
                            if (key != null && value != null && ((LinkedHashMap) c1867290yaC.LIZIZ).get(key) != null && (interfaceC1867340yaH = (InterfaceC1867340yaH) ((LinkedHashMap) c1867290yaC.LIZIZ).get(key)) != null) {
                                interfaceC1867340yaH.LIZ(value.intValue(), key);
                            }
                        }
                    }
                }
                Iterator it2 = ((ArrayList) LIZJ).iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        break;
                    }
                    Object next2 = it2.next();
                    if (next2 instanceof C1867270yaA) {
                        obj = next2;
                        break;
                    }
                }
                if (((ICommunicationRequest) obj) != null && (seeOnceCommunicationResponseLJJLIIJ = communicationResponse.LJJLIIJ()) != null) {
                    boolean z2 = C779700UbV.LIZ;
                    if (seeOnceCommunicationResponseLJJLIIJ.LJJLIIIJLJLI() == 1) {
                        IMKevaConfig.Companion.getClass();
                        C1750190vXK.LIZ().setSeeOnceProxyExp(Boolean.TRUE);
                    }
                    IMKevaConfig.Companion.getClass();
                    C1750190vXK.LIZ().setSeeOnceProxyRequestTime(Long.valueOf(System.currentTimeMillis()));
                    return;
                }
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("handleCommunicationResponse fail ");
            C1867300yaD c1867300yaD = this.LIZIZ;
            if (c1867300yaD != null) {
                strLIZ = c1867300yaD.LIZ();
            }
            sb.append(strLIZ);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }
}
