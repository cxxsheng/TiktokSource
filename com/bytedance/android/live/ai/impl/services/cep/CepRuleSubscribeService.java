package com.bytedance.android.live.ai.impl.services.cep;

import X.C911510Zic;
import X.C938920aQp;
import X.InterfaceC938940aQr;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.config.ai.LiveAIConfig;
import com.bytedance.pitaya.api.PitayaCep;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* loaded from: classes16.dex */
public final class CepRuleSubscribeService extends CepCallbackProxy {
    public static PitayaCep cepCore;
    public static boolean isInitialized;
    public static final CepRuleSubscribeService INSTANCE = new CepRuleSubscribeService();
    public static final List<InterfaceC938940aQr> cepRuleObservers = new ArrayList();

    public final void initialize() {
        PitayaCep pitayaCep;
        PitayaCep cepCore2;
        if (!isInitialized) {
            LiveAIConfig value = C911510Zic.LIZ.getValue();
            C938920aQp value2 = new SSettingKey<C938920aQp>() { // from class: X.0aQq
                {
                    new C938920aQp();
                    new C938920aQp();
                }
            }.getValue();
            IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(value.getAid());
            if (featureCore != null && (cepCore2 = featureCore.getCepCore()) != null) {
                cepCore = cepCore2;
            }
            if (value2.LIZIZ() && (pitayaCep = cepCore) != null) {
                PitayaCep.DefaultImpls.registerCallback$default(pitayaCep, value2.LIZ(), this, null, 4, null);
            }
            isInitialized = true;
        }
    }

    public final void removeRuleObserver(InterfaceC938940aQr observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        cepRuleObservers.remove(observer);
    }

    public final void addRuleObserver(InterfaceC938940aQr observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (!isInitialized) {
            initialize();
        }
        List<InterfaceC938940aQr> list = cepRuleObservers;
        if (!list.contains(observer)) {
            list.add(observer);
        }
    }

    @Override // com.bytedance.android.live.ai.impl.services.cep.CepCallbackProxy
    public void onRuleMatchSuccess(String ruleName, List<? extends JSONArray> matchedEventsSequences) {
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        Intrinsics.checkNotNullParameter(matchedEventsSequences, "matchedEventsSequences");
        Iterator it = CollectionsKt___CollectionsKt.toList(cepRuleObservers).iterator();
        while (it.hasNext()) {
            ((InterfaceC938940aQr) it.next()).LIZ();
        }
    }
}
