package X;

import com.facebook.common.util.UriUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.port.in.publish.IMetadataCacheManager$TemplateInfo;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.shortvideo.AVUploadMiscInfoStruct;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniProjectDataBackup;
import com.ss.android.ugc.aweme.shortvideo.infini.PackDataList;
import com.ss.ugc.aweme.creative.CreationModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C749180TKf {
    public static final UrlModel LIZ() {
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(UriUtil.getUriForResourceId(R.drawable.__res_0x7f08260b).toString());
        urlModel.setUrlList(arrayList);
        Integer numValueOf = Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W);
        urlModel.setWidth(numValueOf);
        urlModel.setHeight(numValueOf);
        return urlModel;
    }

    public static final IMetadataCacheManager$TemplateInfo LIZJ(String str) {
        C749630TLy c749630TLyLIZIZ = C2268221DjV.LIZ().LJLLILLLL().LIZIZ(str);
        if (c749630TLyLIZIZ == null || c749630TLyLIZIZ.LJFF() == null) {
            return null;
        }
        return c749630TLyLIZIZ.LJFF();
    }

    public static final String LIZLLL(String str) {
        Object next;
        Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                String str2 = (String) next;
                if (str2.length() > 0 && !Intrinsics.areEqual(str2, "0")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (String) next;
    }

    public static final IMetadataCacheManager$TemplateInfo LIZIZ(InterfaceC744940T3x interfaceC744940T3x, CreationData creationData) {
        boolean z;
        PackDataList packData;
        SlideGenericTemplateModel slideGenericTemplateModelCj;
        SlideGenericTemplateModel slideGenericTemplateModelCj2;
        Long type;
        SlideGenericTemplateModel slideGenericTemplateModelCj3;
        String templateId;
        AVUploadMiscInfoStruct aVUploadMiscInfoStructOl;
        String str;
        String passthoughEffectId;
        CreationModel creationModel = interfaceC744940T3x.getEditReportModel().getCreationModel();
        if (creationModel != null && (passthoughEffectId = creationModel.getPassthoughEffectId()) != null && passthoughEffectId.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            return null;
        }
        String strLJIIJJI = interfaceC744940T3x.LJIIJJI();
        if ((strLJIIJJI != null && !StringsKt__StringsKt.isBlank(strLJIIJJI)) || interfaceC744940T3x.dj() || (interfaceC744940T3x.ol() != null && (aVUploadMiscInfoStructOl = interfaceC744940T3x.ol()) != null && (str = aVUploadMiscInfoStructOl.mvThemeId) != null && !StringsKt__StringsKt.isBlank(str))) {
            return null;
        }
        if ((interfaceC744940T3x.cj() != null && (slideGenericTemplateModelCj = interfaceC744940T3x.cj()) != null && slideGenericTemplateModelCj.getUseGenericTemplate() && (slideGenericTemplateModelCj2 = interfaceC744940T3x.cj()) != null && (type = slideGenericTemplateModelCj2.getType()) != null && C0TM0.LIZIZ((int) type.longValue()) && (slideGenericTemplateModelCj3 = interfaceC744940T3x.cj()) != null && (templateId = slideGenericTemplateModelCj3.getTemplateId()) != null && !StringsKt__StringsKt.isBlank(templateId)) || interfaceC744940T3x.Jm()) {
            return null;
        }
        String duetOrigin = interfaceC744940T3x.Pq().getDuetOrigin();
        if (duetOrigin != null && !StringsKt__StringsKt.isBlank(duetOrigin)) {
            return null;
        }
        Iterator<T> it = creationData.getEditorData().getPackData().iterator();
        while (it.hasNext()) {
            Iterator<T> it2 = ((InfiniPackData) it.next()).getOriginDataList().iterator();
            while (it2.hasNext()) {
                IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfoLIZJ = LIZJ(((InfiniClipOriginalData) it2.next()).getOriginResourcePath());
                if (iMetadataCacheManager$TemplateInfoLIZJ != null) {
                    return iMetadataCacheManager$TemplateInfoLIZJ;
                }
            }
        }
        InfiniProjectDataBackup projectDataBackup = creationData.getEditorData().getProjectDataBackup();
        if (projectDataBackup != null && (packData = projectDataBackup.getPackData()) != null) {
            Iterator<InfiniPackData> it3 = packData.iterator();
            while (it3.hasNext()) {
                Iterator<T> it4 = it3.next().getOriginDataList().iterator();
                while (it4.hasNext()) {
                    IMetadataCacheManager$TemplateInfo iMetadataCacheManager$TemplateInfoLIZJ2 = LIZJ(((InfiniClipOriginalData) it4.next()).getOriginResourcePath());
                    if (iMetadataCacheManager$TemplateInfoLIZJ2 != null) {
                        return iMetadataCacheManager$TemplateInfoLIZJ2;
                    }
                }
            }
        }
        return null;
    }
}
