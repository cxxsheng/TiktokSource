package X;

import com.ss.android.ugc.aweme.ml.feature.producer.Incentive.IncentiveTypeFeatureProducer;
import com.ss.android.ugc.aweme.ml.infra.SmartSceneConfig;
import com.ss.ugc.clientai.core.api.SmartInputData;
import com.ss.ugc.clientai.core.api.SmartServiceConfig;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.12tu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19943912tu extends C19948612uf {
    public static final C19943912tu b = new C19943912tu();
    public static boolean c;

    @Override // X.C19948612uf
    public final void LIZJ(SmartServiceConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C134Q.b.getClass();
        C19960512wa.b.getClass();
        C19939412tB.b.LIZJ(config);
        C19940912tQ.b.LIZJ(config);
        C19940612tN.b.LIZJ(config);
        C19941412tV.b.LIZJ(config);
        C19941012tR.b.LIZJ(config);
        C19954112vY.b.getClass();
        C19951212v5.b.LIZJ(config);
        C19945512uA.b.LIZJ(config);
        C19953612vT.b.getClass();
        C1277500jEv.b.LIZJ(config);
        C199928134h.b.LIZJ(config);
        C134R.b.LIZJ(config);
        C19940312tK.b.LIZJ(config);
        C19952612vJ.b.LIZJ(config);
        C19942812tj.b.LIZJ(config);
        C19943112tm.b.LIZJ(config);
        C19943012tl.b.LIZJ(config);
        C19941212tT.b.LIZJ(config);
        C19947712uW.b.LIZJ(config);
        C19948112ua.b.LIZJ(config);
        C19952312vG.b.LIZJ(config);
        IncentiveTypeFeatureProducer.b.LIZJ(config);
        C19946412uJ.b.getClass();
        C19949012uj.b.LIZJ(config);
        C1277470jEs.b.LIZJ(config);
        AnonymousClass1354.b.LIZJ(config);
    }

    @Override // X.C19948612uf
    public final void LIZLLL(SmartServiceConfig config, SmartInputData inputData) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(inputData, "inputData");
        SmartSceneConfig smartSceneConfigLJIIJJI = C199875132g.LJIIJJI(config);
        if (smartSceneConfigLJIIJJI != null && smartSceneConfigLJIIJJI.getFeatures() != null) {
            C134Q.b.LIZLLL(config, inputData);
            C19960512wa.b.LIZLLL(config, inputData);
            C19939412tB.b.LIZLLL(config, inputData);
            C19940912tQ.b.LIZLLL(config, inputData);
            C19940612tN.b.LIZLLL(config, inputData);
            C19941412tV.b.LIZLLL(config, inputData);
            C19941012tR.b.LIZLLL(config, inputData);
            C19954112vY.b.LIZLLL(config, inputData);
            C19951212v5.b.LIZLLL(config, inputData);
            C19945512uA.b.LIZLLL(config, inputData);
            C19952612vJ.b.LIZLLL(config, inputData);
            C19953612vT.b.LIZLLL(config, inputData);
            C1277500jEv.b.LIZLLL(config, inputData);
            C199928134h.b.LIZLLL(config, inputData);
            C134R.b.LIZLLL(config, inputData);
            C19940312tK.b.LIZLLL(config, inputData);
            C19947712uW.b.LIZLLL(config, inputData);
            C19942812tj.b.LIZLLL(config, inputData);
            C19943112tm.b.LIZLLL(config, inputData);
            C19943012tl.b.LIZLLL(config, inputData);
            C19941212tT.b.LIZLLL(config, inputData);
            C19948112ua.b.LIZLLL(config, inputData);
            C19952312vG.b.LIZLLL(config, inputData);
            IncentiveTypeFeatureProducer.b.LIZLLL(config, inputData);
            C19946412uJ.b.LIZLLL(config, inputData);
            C19943812tt.b.LIZLLL(config, inputData);
            C1277470jEs.b.LIZLLL(config, inputData);
            AnonymousClass1354.b.LIZLLL(config, inputData);
        }
    }

    @Override // X.C19948612uf
    public final Object LJFF(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Object objLJFF = C134Q.b.LJFF(featureName, jSONObject);
        if (objLJFF != null) {
            return objLJFF;
        }
        Object objLJFF2 = C19960512wa.b.LJFF(featureName, jSONObject);
        if (objLJFF2 != null) {
            return objLJFF2;
        }
        C19940912tQ.b.getClass();
        C19940612tN.b.getClass();
        C19941412tV.b.getClass();
        C19941012tR.b.getClass();
        C19954112vY.b.getClass();
        C19951212v5.b.getClass();
        C19945512uA.b.getClass();
        C19952612vJ.b.getClass();
        Object objLJFF3 = C19953612vT.b.LJFF(featureName, jSONObject);
        if (objLJFF3 != null) {
            return objLJFF3;
        }
        C1277500jEv.b.getClass();
        C199928134h.b.getClass();
        C134R.b.getClass();
        C19940312tK.b.getClass();
        Object objLJFF4 = C19947712uW.b.LJFF(featureName, jSONObject);
        if (objLJFF4 != null) {
            return objLJFF4;
        }
        C19942812tj.b.getClass();
        C19943112tm.b.getClass();
        C19943012tl.b.getClass();
        C19941212tT.b.getClass();
        Object objLJFF5 = C19948112ua.b.LJFF(featureName, jSONObject);
        if (objLJFF5 != null) {
            return objLJFF5;
        }
        Object objLJFF6 = C19952312vG.b.LJFF(featureName, jSONObject);
        if (objLJFF6 != null) {
            return objLJFF6;
        }
        IncentiveTypeFeatureProducer.b.getClass();
        Object objLJFF7 = C19946412uJ.b.LJFF(featureName, jSONObject);
        if (objLJFF7 != null) {
            return objLJFF7;
        }
        Object objLJFF8 = C19943812tt.b.LJFF(featureName, jSONObject);
        if (objLJFF8 != null) {
            return objLJFF8;
        }
        Object objLJFF9 = C19949012uj.b.LJFF(featureName, jSONObject);
        if (objLJFF9 != null) {
            return objLJFF9;
        }
        C1277470jEs.b.getClass();
        Object objLJFF10 = AnonymousClass1354.b.LJFF(featureName, jSONObject);
        if (objLJFF10 != null) {
            return objLJFF10;
        }
        return null;
    }
}
