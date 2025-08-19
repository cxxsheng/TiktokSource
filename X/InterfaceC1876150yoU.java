package X;

import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.creationkit.domainservice.model.MaterialFeatureBean;
import com.bytedance.creationkit.jni.NPApplyTarget;
import com.bytedance.creationkit.jni.NPFollowShootParam;
import com.bytedance.creationkit.jni.NPGenericTemplateApplyCallback;
import com.bytedance.creationkit.jni.NPGenericTemplatePreprocessMaterialCallback;
import com.bytedance.creationkit.jni.NPGenericTemplatePresetProcessCallback;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.creationkit.jni.NPPreset;
import com.bytedance.creationkit.jni.ResourcePriorityStrategy;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import java.util.ArrayList;

/* renamed from: X.0yoU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public interface InterfaceC1876150yoU {
    void LIZ(GenericTemplate genericTemplate, NPApplyTarget nPApplyTarget, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, ArrayList arrayList);

    String LIZIZ(GenericTemplate genericTemplate);

    long LIZJ(GenericTemplate genericTemplate, ArrayList arrayList, ArrayList arrayList2, NPGenericTemplatePreprocessMaterialCallback nPGenericTemplatePreprocessMaterialCallback);

    MaterialFeatureBean LIZLLL(Asset asset);

    void LJ(GenericTemplate genericTemplate);

    void LJFF(long j, GenericTemplate genericTemplate, boolean z);

    float LJI(GenericTemplate genericTemplate);

    Long LJII(NPApplyTarget nPApplyTarget, CKGenericTemplateModel cKGenericTemplateModel, ArrayList arrayList, NPPreprocessParams nPPreprocessParams, boolean z, boolean z2);

    void LJIIIIZZ(GenericTemplate genericTemplate, ResourcePriorityStrategy resourcePriorityStrategy, NPGenericTemplatePresetProcessCallback nPGenericTemplatePresetProcessCallback);

    MaterialFeatureBean LJIIIZ(CKGenericTemplateModel cKGenericTemplateModel, Asset asset);

    ArrayList<TrackChangeInfo> LJIIJ(GenericTemplate genericTemplate, GenericTemplate genericTemplate2, NPApplyTarget nPApplyTarget);

    void LJIIJJI(String str, NPPreset nPPreset);

    long LJIIL(CKGenericTemplateModel cKGenericTemplateModel);

    long LJIILIIL(GenericTemplate genericTemplate, NPApplyTarget nPApplyTarget, NPGenericTemplateApplyCallback nPGenericTemplateApplyCallback, NPPreprocessParams nPPreprocessParams, ArrayList<NPFollowShootParam> arrayList);

    boolean isGenericTemplateReady(GenericTemplate genericTemplate);
}
