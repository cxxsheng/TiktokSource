package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMAbAIChatFoundationSetting;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.CommunicationScene;
import com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1867290yaC extends ICommunicationRequest {
    public final Map<String, InterfaceC1867340yaH> LIZIZ;

    @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
    public final boolean LIZ(C1867300yaD communicationRequest) {
        Intrinsics.checkNotNullParameter(communicationRequest, "communicationRequest");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
    public final C1867330yaG LIZJ() {
        C1867330yaG c1867330yaG = new C1867330yaG();
        c1867330yaG.LIZ.add(CommunicationScene.ColdLaunch);
        return c1867330yaG;
    }

    public C1867290yaC() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("emotion", new InterfaceC1867340yaH() { // from class: X.0uTA
            @Override // X.InterfaceC1867340yaH
            public final String LIZJ() {
                return "emotion";
            }

            @Override // X.InterfaceC1867340yaH
            public final int LIZIZ() {
                if (IMAbAIChatFoundationSetting.LIZJ().LJIIJ()) {
                    return 0;
                }
                IMKevaConfig.Companion.getClass();
                if (C1750190vXK.LIZ().getEmotionAiChatAuth() == 0) {
                    return 0;
                }
                return 1;
            }

            @Override // X.InterfaceC1867340yaH
            public final void LIZ(int i, String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setEmotionAiChatAuth(i);
            }
        });
        linkedHashMap.put("common", new InterfaceC1867340yaH() { // from class: X.0uTB
            @Override // X.InterfaceC1867340yaH
            public final String LIZJ() {
                return "common";
            }

            @Override // X.InterfaceC1867340yaH
            public final int LIZIZ() {
                IMKevaConfig.Companion.getClass();
                if (C1750190vXK.LIZ().getAiChatAuth() == 0) {
                    return 0;
                }
                return 1;
            }

            @Override // X.InterfaceC1867340yaH
            public final void LIZ(int i, String tag) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                IMKevaConfig.Companion.getClass();
                C1750190vXK.LIZ().setAiChatAuth(i);
            }
        });
        this.LIZIZ = linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0yaF] */
    @Override // com.ss.android.ugc.aweme.im.sdk.communicationmisc.request.ICommunicationRequest
    public final boolean LIZIZ(C1867300yaD communicationRequest) {
        Intrinsics.checkNotNullParameter(communicationRequest, "communicationRequest");
        Collection collectionValues = ((LinkedHashMap) this.LIZIZ).values();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (((InterfaceC1867340yaH) obj).LIZIZ() == 0) {
                arrayList.add(obj);
            }
        }
        Collection collectionValues2 = ((LinkedHashMap) this.LIZIZ).values();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues2, 10));
        Iterator it = collectionValues2.iterator();
        while (it.hasNext()) {
            arrayList2.add(Integer.valueOf(((InterfaceC1867340yaH) it.next()).LIZIZ()));
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayList3.add(((InterfaceC1867340yaH) it2.next()).LIZJ());
        }
        if (arrayList3.isEmpty()) {
            return false;
        }
        ?? r0 = new Object() { // from class: X.0yaF

            @SerializedName("ai_targets")
            public List<String> LIZ;

            public final void LIZ(List<String> list) {
                this.LIZ = list;
            }
        };
        r0.LIZ(arrayList3);
        communicationRequest.LIZIZ(r0);
        return true;
    }
}
