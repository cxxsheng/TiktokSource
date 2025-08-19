package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.camera.ImShootBaseData;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.ComposerPassData;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.PassDataType;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.feature.edit.PageEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditor;
import com.ss.android.ugc.aweme.services.composer.feature.edit.features.FeatureEditorToolbar;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.ThirdMetaData;
import com.ss.ugc.aweme.creation.BizData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0TMK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TMK {
    public static final InfiniIMShareModel LIZ(CreationData creationData) {
        BizData bizData;
        ComposerPassData composerPassData;
        BizDataCompat bizDataCompat;
        Map<PassDataType, ComposerPassData> composerPassData2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        Creation creation = creationData.getCreation();
        if (creation != null) {
            bizData = creation.getBizData();
        } else {
            bizData = null;
        }
        if ((bizData instanceof BizDataCompat) && (bizDataCompat = (BizDataCompat) bizData) != null && (composerPassData2 = bizDataCompat.getComposerPassData()) != null) {
            composerPassData = composerPassData2.get(PassDataType.IM_SHARE);
        } else {
            composerPassData = null;
        }
        if (!(composerPassData instanceof InfiniIMShareModel)) {
            return null;
        }
        return (InfiniIMShareModel) composerPassData;
    }

    public static final String LIZIZ(CreationData creationData) {
        IMStartEditPageParam startEditPageParam;
        ImShootBaseData baseData;
        BizData bizData;
        String shootWay;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String shootWay2 = creationData.getEditReportModel().getShootWay();
        if (shootWay2 == null) {
            Creation creation = creationData.getCreation();
            if (creation == null || (bizData = creation.getBizData()) == null || (shootWay = bizData.getShootWay()) == null) {
                InfiniIMShareModel infiniIMShareModelLIZ = LIZ(creationData);
                if (infiniIMShareModelLIZ == null || (startEditPageParam = infiniIMShareModelLIZ.getStartEditPageParam()) == null || (baseData = startEditPageParam.getBaseData()) == null) {
                    return null;
                }
                return baseData.getShootWay();
            }
            return shootWay;
        }
        return shootWay2;
    }

    public static final boolean LIZJ(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        String strLIZIZ = LIZIZ(creationData);
        if (!C701330RWe.LJJIJLIJ(strLIZIZ) && !C701330RWe.LJJIJ(strLIZIZ)) {
            if (C701330RWe.LJJIJIL(strLIZIZ) && !Intrinsics.areEqual("chat_group_photo", strLIZIZ)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static final boolean LJ(CreationData creationData) {
        PageEditor pageEditor;
        FeatureEditor feature;
        FeatureEditorToolbar toolBar;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        FeatureConfig featureConfig = creationData.getFeatureConfig();
        if (featureConfig != null && (pageEditor = featureConfig.getPageEditor()) != null && (feature = pageEditor.getFeature()) != null && (toolBar = feature.getToolBar()) != null) {
            return Intrinsics.areEqual(toolBar.getNoteStyleMode(), Boolean.TRUE);
        }
        return false;
    }

    public static final String LIZLLL(CreationData creationData) {
        String description;
        String sourceInfo;
        String strOptString;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        ThirdMetaData metadata = creationData.getThirdPartyShare().getMetadata();
        if (metadata != null) {
            description = metadata.getDescription();
        } else {
            description = null;
        }
        if (!TextUtils.isEmpty(description)) {
            ThirdMetaData metadata2 = creationData.getThirdPartyShare().getMetadata();
            if (metadata2 != null) {
                sourceInfo = metadata2.getDescription();
            } else {
                sourceInfo = null;
            }
        } else {
            sourceInfo = creationData.getShareModel().getSourceInfo();
        }
        JSONObject jSONObjectLIZJ = C0TQV.LIZJ(sourceInfo);
        if (jSONObjectLIZJ == null || (strOptString = jSONObjectLIZJ.optString("looksId")) == null || StringsKt__StringsKt.isBlank(strOptString)) {
            return null;
        }
        return strOptString;
    }
}
