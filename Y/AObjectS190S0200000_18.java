package Y;

import X.C0TAY;
import X.C0TH7;
import X.C0THC;
import X.C0TID;
import X.C0TTS;
import X.C2268221DjV;
import X.C420420GTt;
import X.C430240GnD;
import X.C746240T8x;
import X.C747690TEm;
import X.C749650TMa;
import X.InterfaceC765020Tsv;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adaptation.singlecreation.util.SingleCreativeCallScope;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.privacy.permissionpanel.PermissionPanelResult;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.publish.PoiPublishModel;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishPermissionUtilsKt;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.CreativeLoginDSLKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class AObjectS190S0200000_18 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            case 6:
                return invoke$6(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$3(AObjectS190S0200000_18 aObjectS190S0200000_18, Object obj) {
        CallScope callScope = (CallScope) obj;
        callScope.on(2, new ARunnableS153S0200000_16((Intent) aObjectS190S0200000_18.l0, (VideoPublishEditModel) aObjectS190S0200000_18.l1, 4));
        return callScope.onDefault(new ARunnableS147S0000000_10(11));
    }

    public static final Object invoke$4(AObjectS190S0200000_18 aObjectS190S0200000_18, Object obj) {
        C0TH7 c0th7 = (C0TH7) aObjectS190S0200000_18.l0;
        Bundle bundle = (Bundle) aObjectS190S0200000_18.l1;
        c0th7.getClass();
        CreativeLoginDSLKt.LIZJ(CreativeLoginDSLKt.LJ((C420420GTt) obj, new C430240GnD(c0th7.getActivity(), "video_post_page", "click_shoot", bundle)), new AObjectS27S0000000_18(6));
        return Unit.INSTANCE;
    }

    public static final Object invoke$5(AObjectS190S0200000_18 aObjectS190S0200000_18, Object obj) {
        C746240T8x c746240T8x = (C746240T8x) aObjectS190S0200000_18.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) aObjectS190S0200000_18.l1;
        PoiPublishModel poiPublishModel = (PoiPublishModel) obj;
        c746240T8x.getClass();
        eventMapBuilder.appendParam(new HashMap<>(poiPublishModel.getMobParams()));
        c746240T8x.LIZ.F.poiServerMobParam = poiPublishModel.getServerMobParams();
        return Unit.INSTANCE;
    }

    public static final Object invoke$0(AObjectS190S0200000_18 aObjectS190S0200000_18, Object obj) {
        Activity activity = (Activity) aObjectS190S0200000_18.l0;
        InterfaceC765020Tsv interfaceC765020Tsv = (InterfaceC765020Tsv) aObjectS190S0200000_18.l1;
        SingleCreativeCallScope singleCreativeCallScope = (SingleCreativeCallScope) obj;
        AObjectS330S0200000_18 aObjectS330S0200000_18 = new AObjectS330S0200000_18(activity, interfaceC765020Tsv, 0);
        Intrinsics.checkNotNullParameter(singleCreativeCallScope, "<this>");
        if (singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(aObjectS330S0200000_18.invoke());
        }
        AObjectS330S0200000_18 aObjectS330S0200000_182 = new AObjectS330S0200000_18(activity, interfaceC765020Tsv, 1);
        if (!singleCreativeCallScope.getEnable()) {
            singleCreativeCallScope.getCallResult().setValue(aObjectS330S0200000_182.invoke());
        }
        return singleCreativeCallScope.getCallResult();
    }

    public static final Object invoke$1(AObjectS190S0200000_18 aObjectS190S0200000_18, Object obj) {
        ArrayList arrayList;
        C0THC c0thc = (C0THC) aObjectS190S0200000_18.l0;
        C0TAY c0tay = (C0TAY) aObjectS190S0200000_18.l1;
        PermissionPanelResult permissionPanelResult = (PermissionPanelResult) obj;
        c0thc.getClass();
        PublishPermissionUtilsKt.LJI(permissionPanelResult.LIZ, c0tay, c0thc.LIZLLL, c0thc.LJI);
        if (permissionPanelResult.LIZ == 4) {
            arrayList = new ArrayList();
            List<? extends User> list = permissionPanelResult.LJ;
            if (list != null) {
                arrayList.addAll(list);
            }
        } else {
            arrayList = new ArrayList();
            List<? extends User> list2 = permissionPanelResult.LIZJ;
            if (list2 != null) {
                arrayList.addAll(list2);
            }
        }
        c0thc.LIZJ.LJIIIZ(permissionPanelResult.LIZ, arrayList, 0);
        c0thc.LIZJ.setAllowRecommend(0);
        C0TID c0tid = c0thc.LJ;
        if (c0tid != null) {
            c0tid.LIZ(new C747690TEm(permissionPanelResult.LIZ, permissionPanelResult.LIZJ, 0, permissionPanelResult.LJFF.getValue(), permissionPanelResult.LIZIZ, permissionPanelResult.LJI.getValue(), permissionPanelResult.LJ, true, permissionPanelResult.LJII, 0, false, permissionPanelResult.LIZLLL, permissionPanelResult.LJIIIIZZ));
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS190S0200000_18 aObjectS190S0200000_18, Object obj) {
        ArrayList arrayList;
        C0THC c0thc = (C0THC) aObjectS190S0200000_18.l0;
        C0TAY c0tay = (C0TAY) aObjectS190S0200000_18.l1;
        C747690TEm c747690TEm = (C747690TEm) obj;
        c0thc.getClass();
        PublishPermissionUtilsKt.LJI(c747690TEm.LIZ, c0tay, c0thc.LIZLLL, c0thc.LJI);
        if (c747690TEm.LIZ == 4) {
            arrayList = new ArrayList(c747690TEm.LJI);
        } else {
            arrayList = new ArrayList(c747690TEm.LIZIZ);
        }
        c0thc.LIZJ.LJIIIZ(c747690TEm.LIZ, arrayList, c747690TEm.LIZJ);
        c0thc.LIZJ.setAllowRecommend(c747690TEm.LIZJ);
        C0TID c0tid = c0thc.LJ;
        if (c0tid != null) {
            c0tid.LIZ(c747690TEm);
            return null;
        }
        return null;
    }

    public static final Object invoke$6(AObjectS190S0200000_18 aObjectS190S0200000_18, Object obj) {
        C746240T8x c746240T8x = (C746240T8x) aObjectS190S0200000_18.l0;
        C0TTS c0tts = (C0TTS) aObjectS190S0200000_18.l1;
        AwemeDraft awemeDraft = (AwemeDraft) obj;
        c746240T8x.getClass();
        awemeDraft.LLLLLLZ(1);
        c0tts.LIZIZ.setDraft(awemeDraft);
        c746240T8x.setDraft(awemeDraft);
        c746240T8x.transformDraftIfNeed();
        C749650TMa c749650TMa = C749650TMa.LIZ;
        String strLJJIJIIJI = awemeDraft.LJJIJIIJI();
        c749650TMa.getClass();
        C749650TMa.LJIIJ(strLJJIJIIJI);
        C2268221DjV.LIZ().LJJIIZ();
        DraftServiceOld.LIZ.getDataWatcher().notifyDraftSave(awemeDraft);
        c746240T8x.LIZ.KV(c746240T8x.getContext().getString(R.string.__res_0x7f116b9a), true);
        return null;
    }

    public AObjectS190S0200000_18(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
