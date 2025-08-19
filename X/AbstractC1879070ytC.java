package X;

import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.creationkit.jni.TrackChangeInfo;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0ytC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public abstract class AbstractC1879070ytC {
    public abstract C1879060ytB LIZIZ();

    public NPPreprocessParams LIZJ() {
        return null;
    }

    public abstract void LIZLLL();

    public abstract ArrayList<TrackChangeInfo> LJ(GenericTemplate genericTemplate, GenericTemplate genericTemplate2);

    public final void LIZ() {
        String template_id;
        if (C0U83.LIZLLL(LIZIZ().LIZIZ)) {
            CKGenericTemplateModel genericTemplateModel = LIZIZ().LIZIZ.getGenericTemplateModel();
            if (genericTemplateModel != null) {
                template_id = genericTemplateModel.getTemplate_id();
            } else {
                template_id = null;
            }
            List listLIZJ = C425070Ges.LIZJ(template_id);
            if (listLIZJ != null) {
                C429900Gmf.LIZ(LIZIZ().LIZJ.getDraft(), listLIZJ);
                C545170LJo.LIZ("aigc_template beforeApply hit cache");
            }
        }
        LIZLLL();
    }
}
