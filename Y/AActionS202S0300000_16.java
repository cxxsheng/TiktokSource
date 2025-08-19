package Y;

import X.C701690RXo;
import X.C702680RaZ;
import X.C708040RjD;
import android.content.Context;
import android.content.Intent;
import com.ss.android.ugc.aweme.services.external.ui.EditConfig;
import com.ss.android.ugc.aweme.shortvideo.AVChallenge;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditContextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditOriginTextModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.ugc.aweme.commerce.Anchor;
import com.ss.ugc.aweme.creative.ContextModel;
import com.ss.ugc.aweme.creative.OriginTextModel;
import io.reactivex.functions.Action;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Ref;

/* loaded from: classes9.dex */
public class AActionS202S0300000_16 implements Action {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$1(AActionS202S0300000_16 aActionS202S0300000_16) {
        AVChallenge aVChallenge;
        String str;
        EditOriginTextModel editOriginTextModel;
        if (((AVMusic) aActionS202S0300000_16.l0) != null) {
            C701690RXo.LJ().LJI((AVMusic) aActionS202S0300000_16.l0, false);
        }
        Serializable serializableExtra = ((Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l1).element).getSerializableExtra("challenge");
        if ((serializableExtra instanceof AVChallenge) && (aVChallenge = (AVChallenge) serializableExtra) != null && (str = aVChallenge.challengeName) != null && str.length() != 0) {
            Serializable serializableExtra2 = ((Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l1).element).getSerializableExtra("extra_origin_text_model");
            if ((serializableExtra2 instanceof EditOriginTextModel) && (editOriginTextModel = (EditOriginTextModel) serializableExtra2) != null) {
                Intent intent = (Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l1).element;
                editOriginTextModel.getHashtagList().addAll(CollectionsKt__CollectionsJVMKt.listOf(aVChallenge.challengeName));
                intent.putExtra("extra_origin_text_model", editOriginTextModel);
            } else {
                Intent intent2 = (Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l1).element;
                EditOriginTextModel editOriginTextModel2 = new EditOriginTextModel();
                editOriginTextModel2.getHashtagList().addAll(CollectionsKt__CollectionsJVMKt.listOf(aVChallenge.challengeName));
                intent2.putExtra("extra_origin_text_model", editOriginTextModel2);
            }
        }
        C708040RjD.LIZ((Context) aActionS202S0300000_16.l2, (Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l1).element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$0(AActionS202S0300000_16 aActionS202S0300000_16) {
        EditOriginTextModel editOriginTextModel;
        OriginTextModel editOriginTextModel2;
        OriginTextModel editOriginTextModel3;
        EditReportModel editReportModel;
        EditReportModel editReportModel2;
        EditOriginTextModel editOriginTextModel4;
        ContextModel editContextModel;
        EditReportModel editReportModel3;
        EditReportModel editReportModel4;
        String shootway = ((EditConfig) aActionS202S0300000_16.l0).getShootway();
        if (shootway != null) {
            ((Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l2).element).putExtra("shoot_way", shootway);
        }
        String shootEnterFrom = ((EditConfig) aActionS202S0300000_16.l0).getShootEnterFrom();
        if (shootEnterFrom != null) {
            ((Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l2).element).putExtra("shoot_enter_from", shootEnterFrom);
        }
        ArrayList<String> textHashTagList = ((EditConfig) aActionS202S0300000_16.l0).getTextHashTagList();
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aActionS202S0300000_16.l2;
        Serializable serializableExtra = ((Intent) objectRef.element).getSerializableExtra("extra_origin_text_model");
        OriginTextModel editOriginTextModel5 = null;
        if (serializableExtra instanceof EditOriginTextModel) {
            editOriginTextModel = (EditOriginTextModel) serializableExtra;
        } else {
            editOriginTextModel = null;
        }
        Intent intent = (Intent) objectRef.element;
        if (editOriginTextModel == null) {
            editOriginTextModel = new EditOriginTextModel();
        }
        editOriginTextModel.getHashtagList().addAll(textHashTagList);
        intent.putExtra("extra_origin_text_model", editOriginTextModel);
        String enterFrom = ((EditConfig) aActionS202S0300000_16.l0).getEnterFrom();
        if (enterFrom != null) {
            Ref.ObjectRef objectRef2 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            Serializable serializableExtra2 = ((Intent) objectRef2.element).getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            if (serializableExtra2 instanceof EditReportModel) {
                editReportModel4 = (EditReportModel) serializableExtra2;
            } else {
                editReportModel4 = null;
            }
            Intent intent2 = (Intent) objectRef2.element;
            if (editReportModel4 == null) {
                editReportModel4 = new EditReportModel();
            }
            editReportModel4.setEnterFrom(enterFrom);
            C702680RaZ.LJIIIIZZ(intent2, editReportModel4);
        }
        String reactId = ((EditConfig) aActionS202S0300000_16.l0).getReactId();
        if (reactId != null) {
            Ref.ObjectRef objectRef3 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            Serializable serializableExtra3 = ((Intent) objectRef3.element).getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            if (serializableExtra3 instanceof EditReportModel) {
                editReportModel3 = (EditReportModel) serializableExtra3;
            } else {
                editReportModel3 = null;
            }
            Intent intent3 = (Intent) objectRef3.element;
            if (editReportModel3 == null) {
                editReportModel3 = new EditReportModel();
            }
            editReportModel3.setReactId(reactId);
            C702680RaZ.LJIIIIZZ(intent3, editReportModel3);
        }
        Integer activityVideoType = ((EditConfig) aActionS202S0300000_16.l0).getActivityVideoType();
        if (activityVideoType != null) {
            Ref.ObjectRef objectRef4 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            int iIntValue = activityVideoType.intValue();
            Serializable serializableExtra4 = ((Intent) objectRef4.element).getSerializableExtra("EXTRA_EDIT_CONTEXT_MODEL");
            if (serializableExtra4 instanceof EditContextModel) {
                editContextModel = (ContextModel) serializableExtra4;
            } else {
                editContextModel = null;
            }
            if (iIntValue > 0) {
                Intent intent4 = (Intent) objectRef4.element;
                if (editContextModel == null) {
                    editContextModel = new EditContextModel();
                }
                editContextModel.setActivityVideoType(iIntValue);
                intent4.putExtra("EXTRA_EDIT_CONTEXT_MODEL", editContextModel);
            }
        }
        String originTextEffectId = ((EditConfig) aActionS202S0300000_16.l0).getOriginTextEffectId();
        if (originTextEffectId != null) {
            Ref.ObjectRef objectRef5 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            Serializable serializableExtra5 = ((Intent) objectRef5.element).getSerializableExtra("extra_origin_text_model");
            if (serializableExtra5 instanceof EditOriginTextModel) {
                editOriginTextModel4 = (EditOriginTextModel) serializableExtra5;
            } else {
                editOriginTextModel4 = null;
            }
            Intent intent5 = (Intent) objectRef5.element;
            if (editOriginTextModel4 == null) {
                editOriginTextModel4 = new EditOriginTextModel();
            }
            editOriginTextModel4.setShowEffectId(originTextEffectId);
            intent5.putExtra("extra_origin_text_model", editOriginTextModel4);
        }
        Anchor nonCommerceAnchor = ((EditConfig) aActionS202S0300000_16.l0).getNonCommerceAnchor();
        if (nonCommerceAnchor != null) {
            Ref.ObjectRef objectRef6 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            Serializable serializableExtra6 = ((Intent) objectRef6.element).getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            if (serializableExtra6 instanceof EditReportModel) {
                editReportModel2 = (EditReportModel) serializableExtra6;
            } else {
                editReportModel2 = null;
            }
            Intent intent6 = (Intent) objectRef6.element;
            if (editReportModel2 == null) {
                editReportModel2 = new EditReportModel();
            }
            editReportModel2.setNonCommerceAnchor(nonCommerceAnchor);
            C702680RaZ.LJIIIIZZ(intent6, editReportModel2);
        }
        String activityExtraJson = ((EditConfig) aActionS202S0300000_16.l0).getActivityExtraJson();
        if (activityExtraJson != null) {
            Ref.ObjectRef objectRef7 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            Serializable serializableExtra7 = ((Intent) objectRef7.element).getSerializableExtra("EXTRA_EDIT_REPORT_MODEL");
            if (serializableExtra7 instanceof EditReportModel) {
                editReportModel = (EditReportModel) serializableExtra7;
            } else {
                editReportModel = null;
            }
            Intent intent7 = (Intent) objectRef7.element;
            if (editReportModel == null) {
                editReportModel = new EditReportModel();
            }
            editReportModel.setActivityExtraJson(activityExtraJson);
            C702680RaZ.LJIIIIZZ(intent7, editReportModel);
        }
        String hashTagForPlaceholder = ((EditConfig) aActionS202S0300000_16.l0).getHashTagForPlaceholder();
        if (hashTagForPlaceholder != null) {
            Ref.ObjectRef objectRef8 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            Serializable serializableExtra8 = ((Intent) objectRef8.element).getSerializableExtra("extra_origin_text_model");
            if (serializableExtra8 instanceof EditOriginTextModel) {
                editOriginTextModel3 = (OriginTextModel) serializableExtra8;
            } else {
                editOriginTextModel3 = null;
            }
            Intent intent8 = (Intent) objectRef8.element;
            if (editOriginTextModel3 == null) {
                editOriginTextModel3 = new EditOriginTextModel();
            }
            editOriginTextModel3.setHashtagText(hashTagForPlaceholder);
            intent8.putExtra("extra_origin_text_model", editOriginTextModel3);
        }
        String placeholder = ((EditConfig) aActionS202S0300000_16.l0).getPlaceholder();
        if (placeholder != null) {
            Ref.ObjectRef objectRef9 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
            Serializable serializableExtra9 = ((Intent) objectRef9.element).getSerializableExtra("extra_origin_text_model");
            if (serializableExtra9 instanceof EditOriginTextModel) {
                editOriginTextModel2 = (OriginTextModel) serializableExtra9;
            } else {
                editOriginTextModel2 = null;
            }
            Intent intent9 = (Intent) objectRef9.element;
            if (editOriginTextModel2 == null) {
                editOriginTextModel2 = new EditOriginTextModel();
            }
            editOriginTextModel2.setPlaceholderText(placeholder);
            intent9.putExtra("extra_origin_text_model", editOriginTextModel2);
        }
        int initType = ((EditConfig) aActionS202S0300000_16.l0).getInitType();
        Ref.ObjectRef objectRef10 = (Ref.ObjectRef) aActionS202S0300000_16.l2;
        Serializable serializableExtra10 = ((Intent) objectRef10.element).getSerializableExtra("extra_origin_text_model");
        if (serializableExtra10 instanceof EditOriginTextModel) {
            editOriginTextModel5 = (OriginTextModel) serializableExtra10;
        }
        Intent intent10 = (Intent) objectRef10.element;
        if (editOriginTextModel5 == null) {
            editOriginTextModel5 = new EditOriginTextModel();
        }
        editOriginTextModel5.setInitType(Integer.valueOf(initType));
        intent10.putExtra("extra_origin_text_model", editOriginTextModel5);
        C708040RjD.LIZ((Context) aActionS202S0300000_16.l1, (Intent) ((Ref.ObjectRef) aActionS202S0300000_16.l2).element);
    }

    public AActionS202S0300000_16(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj3;
        this.l2 = obj2;
    }
}
