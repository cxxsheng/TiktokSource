package X;

import androidx.core.util.Consumer;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.challenge.ChallengeCenter;
import com.ss.android.ugc.aweme.challenge.IChallengeCenter;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.ugc.aweme.creation.publish.Challenge;
import com.ss.ugc.aweme.creation.publish.PublishComposer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0The, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C758030The {
    public final CreationData LIZ;
    public final Map<String, AVChallenge> LIZIZ;
    public final List<String> LIZJ;
    public CKGenericTemplateModel LIZLLL;

    public final void LIZJ() {
        this.LIZLLL = null;
        ChallengeCenter challengeCenter = this.LIZ.getEditChallengeModel().getChallengeCenter();
        if (challengeCenter != null) {
            challengeCenter.removeChallenge(IChallengeCenter.Type.GENERIC_TEMPLATE);
        }
    }

    public C758030The(CreationData creationData) {
        PublishComposer publish;
        Challenge challenge;
        String challengeId;
        PublishComposer publish2;
        Challenge challenge2;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.LIZ = creationData;
        this.LIZIZ = new LinkedHashMap();
        if (creationData.getEditChallengeModel().getChallengeCenter() == null) {
            creationData.getEditChallengeModel().setChallengeCenter(new ChallengeCenter(new ArrayList(), new HashMap()));
        }
        Creation creation = creationData.getCreation();
        List<String> listEmptyList = (creation == null || (publish2 = creation.getPublish()) == null || (challenge2 = publish2.getChallenge()) == null || (listEmptyList = challenge2.getChallengeIdList()) == null) ? CollectionsKt__CollectionsKt.emptyList() : listEmptyList;
        Creation creation2 = creationData.getCreation();
        this.LIZJ = CollectionsKt___CollectionsKt.plus((Collection) listEmptyList, (Iterable) CollectionsKt__CollectionsJVMKt.listOf((creation2 == null || (publish = creation2.getPublish()) == null || (challenge = publish.getChallenge()) == null || (challengeId = challenge.getChallengeId()) == null) ? "" : challengeId));
    }

    public final void LIZ(final CKGenericTemplateModel model) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(model, "model");
        LIZJ();
        this.LIZLLL = model;
        Map<String, Object> business_data = model.getBusiness_data();
        Object obj = null;
        if (business_data != null) {
            obj = business_data.get("challenge_list");
        }
        if ((obj instanceof ArrayList) && (arrayList = (ArrayList) obj) != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (next instanceof String) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next2 = it2.next();
                String str = (String) next2;
                if (str.length() > 0 && !this.LIZJ.contains(str)) {
                    arrayList3.add(next2);
                }
            }
            if (!arrayList3.isEmpty()) {
                Iterator it3 = arrayList3.iterator();
                while (it3.hasNext()) {
                    final String str2 = (String) it3.next();
                    AVChallenge aVChallenge = (AVChallenge) ((LinkedHashMap) this.LIZIZ).get(str2);
                    if (aVChallenge == null) {
                        C2317371Fga.LIZLLL.LJFF(str2, new Consumer() { // from class: X.0Thf
                            @Override // androidx.core.util.Consumer
                            public final void accept(Object obj2) {
                                AVChallenge aVChallenge2 = (AVChallenge) obj2;
                                this.LIZ.LIZIZ.put(str2, aVChallenge2);
                                C758030The c758030The = this.LIZ;
                                CKGenericTemplateModel cKGenericTemplateModel = model;
                                Intrinsics.checkNotNull(aVChallenge2);
                                C758030The.LIZIZ(c758030The, cKGenericTemplateModel, aVChallenge2);
                            }
                        });
                    } else {
                        LIZIZ(this, model, aVChallenge);
                    }
                }
            }
        }
    }

    public static final void LIZIZ(C758030The c758030The, CKGenericTemplateModel cKGenericTemplateModel, AVChallenge aVChallenge) {
        if (Intrinsics.areEqual(c758030The.LIZLLL, cKGenericTemplateModel)) {
            ChallengeCenter challengeCenter = c758030The.LIZ.getEditChallengeModel().getChallengeCenter();
            if (challengeCenter != null && challengeCenter.hasChallenge(aVChallenge)) {
                return;
            }
            Iterator<T> it = c758030The.LIZ.getPublishModel().getTextExtra().iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                TextExtraStruct textExtraStruct = (TextExtraStruct) next;
                if (StringExtKt.isNotNullOrEmpty(textExtraStruct.getHashTagName()) && Intrinsics.areEqual(aVChallenge.challengeName, textExtraStruct.getHashTagName())) {
                    if (next != null) {
                        return;
                    }
                }
            }
            ChallengeCenter challengeCenter2 = c758030The.LIZ.getEditChallengeModel().getChallengeCenter();
            if (challengeCenter2 == null) {
                return;
            }
            challengeCenter2.offerChallenge(IChallengeCenter.Type.GENERIC_TEMPLATE, IChallengeCenter.Status.EDIT, aVChallenge);
        }
    }
}
