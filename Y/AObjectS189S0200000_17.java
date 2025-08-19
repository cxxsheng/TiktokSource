package Y;

import X.C0GHI;
import X.C0S1E;
import X.C0S1O;
import X.C0S7X;
import X.C0SBD;
import X.C0SBJ;
import X.C0SE6;
import X.C0SVY;
import X.C0SVZ;
import X.C1369560ldP;
import X.C1371380lgL;
import X.C1776250wDM;
import X.C1AQB;
import X.C1G59;
import X.C2182511ANa;
import X.C2268221DjV;
import X.C410370FwG;
import X.C709200Rl5;
import X.C709510Rla;
import X.C709700Rlt;
import X.C712410RqG;
import X.C713840RsZ;
import X.C714970RuO;
import X.C716340Rwb;
import X.C718650S0u;
import X.C718760S1f;
import X.C731170SfQ;
import X.C731250SfY;
import X.C733630SjO;
import X.InterfaceC679930Qey;
import X.InterfaceC718640S0t;
import X.InterfaceC731200SfT;
import Y.ACallableS404S0100000_17;
import Y.AObjectS308S0100000_17;
import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.RectF;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentTransaction;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Throwables;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.draft.base.DraftVisibility;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftSaveFrom;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.out.AVServiceImpl;
import com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.edit.cover.AICoverManager;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.shortvideo.edit.multiedit.data.MultiEditVideoStatusRecordData;
import com.ss.android.ugc.aweme.shortvideo.model.FrameItem;
import com.ss.android.ugc.aweme.shortvideo.mvtemplate.cover.MvChooseCoverBitmapCreator;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.tools.draft.service.DraftServiceOld;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.gamora.editor.EditRootScene;
import com.ss.android.ugc.gamora.editor.NextStepType;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import dmt.av.video.editorfactory.NLECreativeExperiment;
import dmt.av.video.editorfactory.VEVideoEditor;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class AObjectS189S0200000_17 implements Function1 {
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
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$0(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C2182511ANa c2182511ANa = (C2182511ANa) aObjectS189S0200000_17.l0;
        C714970RuO c714970RuO = (C714970RuO) aObjectS189S0200000_17.l1;
        EffectPointModel effectPointModel = c2182511ANa.LJJIL;
        if (effectPointModel != null) {
            effectPointModel.setUuid(c714970RuO.e);
        }
        c2182511ANa.LJJIJL.F81();
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$11(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(((StickerItemModel) aObjectS189S0200000_17.l1).uuid);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$12(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(((StickerItemModel) aObjectS189S0200000_17.l1).uuid);
        return null;
    }

    public static final Object invoke$13(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ArrayList arrayList = (ArrayList) aObjectS189S0200000_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS189S0200000_17.l1;
        arrayList.add(c0svy.c.uuid);
        C716340Rwb.LIZIZ.remove(c0svy.c.uuid);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, float[]] */
    public static final Object invoke$19(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(((C0SVZ) aObjectS189S0200000_17.l1).c.uuid);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, float[]] */
    public static final Object invoke$20(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJJIJIIJI(((C0SVZ) aObjectS189S0200000_17.l1).c.uuid);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$24(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(((StickerItemModel) aObjectS189S0200000_17.l1).uuid);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, float[]] */
    public static final Object invoke$25(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(((StickerItemModel) aObjectS189S0200000_17.l1).uuid);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, float[]] */
    public static final Object invoke$5(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJIIJ(((C0SVY) aObjectS189S0200000_17.l1).c.uuid);
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, float[]] */
    public static final Object invoke$6(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        ((Ref.ObjectRef) aObjectS189S0200000_17.l0).element = ((C712410RqG) obj).LJII().LIZ().LJJIJIIJI(((C0SVY) aObjectS189S0200000_17.l1).c.uuid);
        return null;
    }

    public static final Object invoke$1(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS189S0200000_17.l0;
        List list = (List) aObjectS189S0200000_17.l1;
        boolean z = VEVideoPublishEditActivity.P0;
        VideoEditPageMobHelper.LLIIII(vEVideoPublishEditActivity.r, vEVideoPublishEditActivity.U4() ? 1 : 0, "return");
        AVServiceImpl.LIZIZ().draftBoxService().LIZ();
        vEVideoPublishEditActivity.E4(true);
        ((DuxMultiStylePrompt) list.get(0)).LIZJ();
        return null;
    }

    public static final Object invoke$10(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS189S0200000_17.l0;
        StickerItemModel stickerItemModel = (StickerItemModel) aObjectS189S0200000_17.l1;
        c718760S1f.getClass();
        float[] fArrLJIIJ = ((C712410RqG) obj).LJII().LIZ().LJIIJ(stickerItemModel.uuid);
        float f = fArrLJIIJ[2] - fArrLJIIJ[0];
        InfoStickerEditView infoStickerEditView = c718760S1f.LIZLLL;
        stickerItemModel.initWidth = f * infoStickerEditView.c;
        stickerItemModel.initHeight = (fArrLJIIJ[1] - fArrLJIIJ[3]) * infoStickerEditView.d;
        return null;
    }

    public static final Object invoke$14(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        String str;
        C0SVY c0svy = (C0SVY) aObjectS189S0200000_17.l0;
        ArrayList arrayList = (ArrayList) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c712410RqG.LIZ();
        if (c0svy != null) {
            str = c0svy.c.uuid;
        } else {
            str = null;
        }
        c712410RqG.LJII().LJJJ(str, arrayList);
        c712410RqG.LIZIZ();
        return null;
    }

    public static final Object invoke$18(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((StickerItemModel) aObjectS189S0200000_17.l0).uuid);
        if (baseStickerParamsLJIJI instanceof C0S1O) {
            C0S1O c0s1o = (C0S1O) baseStickerParamsLJIJI;
            c0s1o.LJIIJJI = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) aObjectS189S0200000_17.l1);
            c0s1o.LIZ(((StickerItemModel) aObjectS189S0200000_17.l0).mLyricColor);
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$22(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C0SE6 c0se6 = (C0SE6) aObjectS189S0200000_17.l0;
        C0SVZ c0svz = (C0SVZ) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c0se6.getClass();
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svz.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZLLL = 0L;
            baseStickerParamsLJIJI.LJ = c0se6.LIZJ;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$23(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) aObjectS189S0200000_17.l0;
        C0SVZ c0svz = (C0SVZ) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(stickerItemModel.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZJ = c0svz.c.layerWeight;
            baseStickerParamsLJIJI.LJFF = stickerItemModel.currentOffsetX;
            baseStickerParamsLJIJI.LJI = stickerItemModel.currentOffsetY;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static final Object invoke$26(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        boolean z;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS189S0200000_17.l0;
        C0SVZ c0svz = (C0SVZ) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        if (c0svz.c.isPin() && !c712410RqG.LJII().LIZ().LJFF(c0svz.c.uuid)) {
            z = true;
        } else {
            z = false;
        }
        objectRef.element = Boolean.valueOf(z);
        return null;
    }

    public static final Object invoke$28(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        float fFloatValue;
        C0S1E c0s1e = (C0S1E) aObjectS189S0200000_17.l0;
        InterfaceC718640S0t interfaceC718640S0t = (InterfaceC718640S0t) aObjectS189S0200000_17.l1;
        FilterBean filterBean = (FilterBean) obj;
        c0s1e.getClass();
        if (filterBean != null && C1369560ldP.LJ(filterBean)) {
            VEVideoEditor vEVideoEditor = c0s1e.LJJIIZI;
            vEVideoEditor.LJJIII = filterBean;
            if (interfaceC718640S0t.getPresenterFilterModel().getFilterIntensity() == null) {
                fFloatValue = -1.0f;
            } else {
                fFloatValue = interfaceC718640S0t.getPresenterFilterModel().getFilterIntensity().floatValue();
            }
            vEVideoEditor.LJJIIJ = fFloatValue;
            return null;
        }
        return null;
    }

    public static final Object invoke$29(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) throws JSONException {
        String stackTraceAsString;
        C1371380lgL c1371380lgL = (C1371380lgL) aObjectS189S0200000_17.l0;
        Exception exc = (Exception) aObjectS189S0200000_17.l1;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("font_title", c1371380lgL.LIZIZ);
            jSONObject.put("font_name", c1371380lgL.LJ);
            if (exc == null) {
                stackTraceAsString = "";
            } else {
                stackTraceAsString = Throwables.getStackTraceAsString(exc);
            }
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fon.tex11", "lam5dowerdat8", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$30(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) throws JSONException {
        String stackTraceAsString;
        C1371380lgL c1371380lgL = (C1371380lgL) aObjectS189S0200000_17.l0;
        Exception exc = (Exception) aObjectS189S0200000_17.l1;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("font_title", c1371380lgL.LIZIZ);
            jSONObject.put("font_name", c1371380lgL.LJ);
            if (exc == null) {
                stackTraceAsString = "";
            } else {
                stackTraceAsString = Throwables.getStackTraceAsString(exc);
            }
            jSONObject.put(BgAudioManagerClient.API_CALLBACK_EXCEPTION, stackTraceAsString);
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.fon.cov7", "lam5dowerdat6", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Boolean] */
    public static final Object invoke$4(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        boolean z;
        Ref.ObjectRef objectRef = (Ref.ObjectRef) aObjectS189S0200000_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        if (c0svy.c.isPin() && !c712410RqG.LJII().LIZ().LJFF(c0svy.c.uuid)) {
            z = true;
        } else {
            z = false;
        }
        objectRef.element = Boolean.valueOf(z);
        return null;
    }

    public static final Object invoke$7(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS189S0200000_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svy.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            int duration = c718760S1f.LJ.getDuration();
            c718760S1f.LIZJ = duration;
            baseStickerParamsLJIJI.LIZLLL = 0L;
            baseStickerParamsLJIJI.LJ = duration;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$9(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        StickerItemModel stickerItemModel = (StickerItemModel) aObjectS189S0200000_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(stickerItemModel.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZJ = c0svy.c.layerWeight;
            baseStickerParamsLJIJI.LJFF = stickerItemModel.currentOffsetX;
            baseStickerParamsLJIJI.LJI = stickerItemModel.currentOffsetY;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$15(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        final VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS189S0200000_17.l0;
        C731250SfY c731250SfY = (C731250SfY) aObjectS189S0200000_17.l1;
        Integer num = (Integer) obj;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.getClass();
        ArrayList arrayList = new ArrayList();
        if (!C410370FwG.LIZ(c731250SfY.LIZLLL)) {
            for (C731170SfQ c731170SfQ : c731250SfY.LIZLLL) {
                FrameItem frameItem = new FrameItem(c731170SfQ.LIZ);
                frameItem.setTimeStamp(c731170SfQ.LIZIZ);
                arrayList.add(frameItem);
            }
            ArrayList<String> arrayList2 = AICoverManager.LIZ;
            AICoverManager.LIZ(new InterfaceC731200SfT() { // from class: X.0SfN
                @Override // X.InterfaceC731200SfT
                public final void LIZ(float f, int i) {
                    VEVideoPublishEditActivity vEVideoPublishEditActivity2 = vEVideoPublishEditActivity;
                    vEVideoPublishEditActivity2.r.setVideoCoverStartTimeInSeconds((int) f);
                    CoverPublishModel coverPublishModel = vEVideoPublishEditActivity2.r.getCoverPublishModel();
                    coverPublishModel.setAiCoverStartTime(f);
                    coverPublishModel.setAiCoverIndex(i);
                    coverPublishModel.setAiRecommendCover(true);
                }
            }, arrayList, num.intValue());
            return null;
        }
        return null;
    }

    public static final Object invoke$17(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C0SBJ c0sbj = (C0SBJ) aObjectS189S0200000_17.l0;
        Function1 function1 = (Function1) aObjectS189S0200000_17.l1;
        Boolean bool = (Boolean) obj;
        c0sbj.getClass();
        if (bool != null && bool.booleanValue()) {
            InterfaceC679930Qey interfaceC679930Qey = c0sbj.f2152t;
            if (interfaceC679930Qey != null) {
                interfaceC679930Qey.dismiss();
            }
            if (c0sbj.getFragmentManager() == null) {
                function1.invoke(Boolean.FALSE);
            } else {
                c0sbj.w = true;
                FragmentTransaction fragmentTransactionBeginTransaction = c0sbj.requireFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(c0sbj);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                function1.invoke(Boolean.TRUE);
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$2(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        final VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS189S0200000_17.l0;
        List list = (List) aObjectS189S0200000_17.l1;
        EditorMobHelper.LJ(vEVideoPublishEditActivity.r, "save_draft", vEVideoPublishEditActivity.V4(), true);
        VideoEditPageMobHelper.LLIIII(vEVideoPublishEditActivity.r, vEVideoPublishEditActivity.U4() ? 1 : 0, "save_and_return");
        EditRootScene editRootScene = vEVideoPublishEditActivity.N;
        C709200Rl5 c709200Rl5LIZ = C709700Rlt.LIZ(vEVideoPublishEditActivity);
        c709200Rl5LIZ.LIZJ(NextStepType.SAVE_AND_QUIT_FOR_DRAFT);
        c709200Rl5LIZ.LIZIZ(vEVideoPublishEditActivity.o, vEVideoPublishEditActivity.z);
        c709200Rl5LIZ.LIZLLL = true;
        c709200Rl5LIZ.LJ = new C709510Rla() { // from class: X.0RsG
            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final void LIZJ() {
                vEVideoPublishEditActivity.H = true;
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final Task<Void> LIZ() {
                VEVideoPublishEditActivity vEVideoPublishEditActivity2 = vEVideoPublishEditActivity;
                vEVideoPublishEditActivity2.getClass();
                return Task.callInBackground(new ACallableS404S0100000_17(vEVideoPublishEditActivity2, 3));
            }

            @Override // X.C709510Rla, X.InterfaceC709950RmI
            public final boolean LIZIZ(C709730Rlw c709730Rlw) {
                final VEVideoPublishEditActivity vEVideoPublishEditActivity2 = vEVideoPublishEditActivity;
                vEVideoPublishEditActivity2.getClass();
                if (C416000GCt.LIZ()) {
                    C415950GCo.LIZ(vEVideoPublishEditActivity2.r, DraftSaveFrom.QUIT_TASK, DraftVisibility.VISIBLE, new AObjectS308S0100000_17(vEVideoPublishEditActivity2, 21), new AObjectS308S0100000_17(vEVideoPublishEditActivity2, 22));
                } else {
                    AwemeDraft awemeDraftLIZLLL = C750130TNw.LIZLLL(vEVideoPublishEditActivity2.r);
                    awemeDraftLIZLLL.LJIIJ(System.currentTimeMillis());
                    C426320Ggt<VideoPublishEditModel> c426320Ggt = new C426320Ggt<>(DraftSaveFrom.QUIT_TASK, awemeDraftLIZLLL, vEVideoPublishEditActivity2.r, DraftVisibility.VISIBLE);
                    IDraftSaveCallback iDraftSaveCallback = new IDraftSaveCallback() { // from class: X.0RsH
                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveSuccess() {
                            vEVideoPublishEditActivity2.H4(true, false);
                        }

                        @Override // com.ss.android.ugc.aweme.services.draft.IDraftSaveCallback
                        public final void onDraftSaveFailed(String str) {
                            vEVideoPublishEditActivity2.H4(true, false);
                        }
                    };
                    C2268221DjV.LIZ().LJJIIZ();
                    DraftServiceOld.LIZ.LJIJJLI(true, c426320Ggt, iDraftSaveCallback);
                }
                vEVideoPublishEditActivity.f12409Y.LIZIZ("save_draft");
                return true;
            }
        };
        C709700Rlt config = c709200Rl5LIZ.LIZ();
        editRootScene.getClass();
        Intrinsics.checkNotNullParameter(config, "config");
        editRootScene.LLLLLZ(config);
        ((DuxMultiStylePrompt) list.get(0)).LIZJ();
        return null;
    }

    public static final Object invoke$3(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS189S0200000_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        if (NLECreativeExperiment.LIZ.LIZ()) {
            StickerItemModel stickerItemModel = c0svy.c;
            int i = stickerItemModel.endTime;
            int i2 = c718760S1f.LIZJ;
            if (i > i2) {
                stickerItemModel.endTime = i2;
            }
        }
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svy.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            StickerItemModel stickerItemModel2 = c0svy.c;
            baseStickerParamsLJIJI.LIZLLL = stickerItemModel2.startTime;
            baseStickerParamsLJIJI.LJ = stickerItemModel2.endTime;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$21(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView infoStickerEditView = (com.ss.android.ugc.aweme.teen.edit.sticker.infosticker.InfoStickerEditView) aObjectS189S0200000_17.l0;
        C0SVZ c0svz = (C0SVZ) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        infoStickerEditView.getClass();
        float[] fArrLJIIJ = c712410RqG.LJII().LIZ().LJIIJ(c0svz.c.uuid);
        float f = -c712410RqG.LJII().LIZ().LJ(c0svz.c.uuid);
        float fLJIIIIZZ = c712410RqG.LJII().LIZ().LJIIIIZZ(c0svz.c.uuid);
        if (fLJIIIIZZ > 0.0f) {
            c0svz.c.scale = fLJIIIIZZ;
            c0svz.LJIILL(fLJIIIIZZ / c0svz.p);
        }
        c0svz.c.rotateAngle = f;
        float f2 = f - f;
        if (f2 != 0.0f) {
            c0svz.n.postRotate(f2, c0svz.l.centerX(), c0svz.l.centerY());
            c0svz.j = false;
        }
        RectF rectF = c0svz.l;
        float f3 = fArrLJIIJ[2];
        float f4 = fArrLJIIJ[0];
        float f5 = ((((f3 - f4) / 2.0f) + f4) * infoStickerEditView.c) + infoStickerEditView.a;
        float f6 = fArrLJIIJ[1];
        float f7 = fArrLJIIJ[3];
        float fCenterX = f5 - rectF.centerX();
        float fCenterY = (((((f6 - f7) / 2.0f) + f7) * infoStickerEditView.d) + infoStickerEditView.b) - rectF.centerY();
        c0svz.LJIILIIL(fCenterX, fCenterY);
        StickerItemModel stickerItemModel = c0svz.c;
        stickerItemModel.currentOffsetX += fCenterX / infoStickerEditView.c;
        stickerItemModel.currentOffsetY += fCenterY / infoStickerEditView.d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0svz.c.uuid);
        c712410RqG.LJII().LJIIL(arrayList, Float.valueOf(c0svz.c.currentOffsetX), Float.valueOf(c0svz.c.currentOffsetY));
        return null;
    }

    public static final Object invoke$27(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        String strRelease;
        C718650S0u c718650S0u = (C718650S0u) aObjectS189S0200000_17.l0;
        InfoStickerModel infoStickerModel = (InfoStickerModel) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718650S0u.getClass();
        for (StickerItemModel stickerItemModel : infoStickerModel.stickers) {
            if (stickerItemModel.isImageStickerLayer) {
                if (FileUtils.LIZJ(stickerItemModel.path)) {
                    strRelease = stickerItemModel.path;
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(infoStickerModel.infoStickerDraftDir);
                    sb.append(File.separator);
                    sb.append(new File(stickerItemModel.path).getName());
                    strRelease = StringBuilderCache.release(sb);
                }
                if (!FileUtils.LIZJ(strRelease)) {
                    C1776250wDM c1776250wDM = C1776250wDM.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("infoSticker not exist ");
                    sb2.append(stickerItemModel);
                    C1G59.LJIIIZ(c1776250wDM, new Exception(StringBuilderCache.release(sb2)));
                } else {
                    BitmapFactory.Options options = new BitmapFactory.Options();
                    options.inJustDecodeBounds = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(strRelease, options);
                    float f = (options.outHeight * 1.0f) / options.outWidth;
                    C713840RsZ c713840RsZ = new C713840RsZ();
                    c713840RsZ.LJIIJJI = strRelease;
                    float f2 = stickerItemModel.w;
                    c713840RsZ.LJIIL = f2;
                    c713840RsZ.LJIILIIL = f2 * f * c712410RqG.LIZ.LJIIIZ().LJJJJLI();
                    c713840RsZ.LJFF = stickerItemModel.currentOffsetX;
                    c713840RsZ.LJI = stickerItemModel.currentOffsetY;
                    c713840RsZ.LJIIIZ = stickerItemModel.scale;
                    c713840RsZ.LJII = stickerItemModel.rotateAngle;
                    c713840RsZ.LIZLLL = stickerItemModel.startTime;
                    c713840RsZ.LJ = stickerItemModel.endTime;
                    c713840RsZ.LIZJ = C733630SjO.LIZ(stickerItemModel.type, stickerItemModel.layerWeight);
                    c712410RqG.LJII().LJJJIL(c713840RsZ);
                }
            }
            if (stickerItemModel.isPin()) {
                c718650S0u.LJI();
            }
        }
        return null;
    }

    public static final Object invoke$8(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        InfoStickerEditView infoStickerEditView = (InfoStickerEditView) aObjectS189S0200000_17.l0;
        C0SVY c0svy = (C0SVY) aObjectS189S0200000_17.l1;
        C712410RqG c712410RqG = (C712410RqG) obj;
        infoStickerEditView.getClass();
        float[] fArrLJIIJ = c712410RqG.LJII().LIZ().LJIIJ(c0svy.c.uuid);
        float f = -c712410RqG.LJII().LIZ().LJ(c0svy.c.uuid);
        float fLJIIIIZZ = c712410RqG.LJII().LIZ().LJIIIIZZ(c0svy.c.uuid);
        if (fLJIIIIZZ > 0.0f) {
            c0svy.c.scale = fLJIIIIZZ;
            c0svy.LJIJJ(fLJIIIIZZ / c0svy.p);
        }
        c0svy.c.rotateAngle = f;
        float f2 = f - f;
        if (f2 != 0.0f) {
            c0svy.n.postRotate(f2, c0svy.l.centerX(), c0svy.l.centerY());
            c0svy.j = false;
        }
        RectF rectF = c0svy.l;
        float f3 = fArrLJIIJ[2];
        float f4 = fArrLJIIJ[0];
        float f5 = ((((f3 - f4) / 2.0f) + f4) * infoStickerEditView.c) + infoStickerEditView.a;
        float f6 = fArrLJIIJ[1];
        float f7 = fArrLJIIJ[3];
        float fCenterX = f5 - rectF.centerX();
        float fCenterY = (((((f6 - f7) / 2.0f) + f7) * infoStickerEditView.d) + infoStickerEditView.b) - rectF.centerY();
        c0svy.LJIIZILJ(fCenterX, fCenterY);
        StickerItemModel stickerItemModel = c0svy.c;
        stickerItemModel.currentOffsetX += fCenterX / infoStickerEditView.c;
        stickerItemModel.currentOffsetY += fCenterY / infoStickerEditView.d;
        ArrayList arrayList = new ArrayList();
        arrayList.add(c0svy.c.uuid);
        c712410RqG.LJII().LJIIL(arrayList, Float.valueOf(c0svy.c.currentOffsetX), Float.valueOf(c0svy.c.currentOffsetY));
        return null;
    }

    public static final Object invoke$16(AObjectS189S0200000_17 aObjectS189S0200000_17, Object obj) {
        C0SBD c0sbd = (C0SBD) aObjectS189S0200000_17.l0;
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS189S0200000_17.l1;
        String str = (String) obj;
        c0sbd.getClass();
        if (TextUtils.isEmpty(str)) {
            videoPublishEditModel.getCoverPublishModel().setSaveTitleId("default");
        } else {
            videoPublishEditModel.getCoverPublishModel().setSaveTitleId(str);
        }
        videoPublishEditModel.getPublishModel().setCoverImageEdited(true);
        final C0SBJ c0sbj = c0sbd.d;
        videoPublishEditModel.setVideoCoverStartTimeInMilliseconds((int) c0sbj.r);
        videoPublishEditModel.setHasUserSelectCover(Boolean.TRUE);
        c0sbj.y = (int) videoPublishEditModel.getVideoCoverStartTimeInMilliseconds();
        if (videoPublishEditModel.isMvThemeVideoType()) {
            videoPublishEditModel.mvCreateVideoData.videoCoverImgPath = C2268221DjV.LIZ().LJLJL().LIZJ().LIZJ(videoPublishEditModel.getEditContextModel().getCreationId());
            c0sbj.x = videoPublishEditModel.mvCreateVideoData.videoCoverImgPath;
        } else if (videoPublishEditModel.isMultiVideoEditWithPhoto()) {
            MultiEditVideoStatusRecordData multiEditVideoStatusRecordData = videoPublishEditModel.multiEditVideoRecordData;
            String str2 = C0S7X.LIZ;
            videoPublishEditModel.getEditContextModel().getCreationId();
            multiEditVideoStatusRecordData.coverImagePath = C0S7X.LIZLLL();
            c0sbj.x = videoPublishEditModel.multiEditVideoRecordData.coverImagePath;
        } else if (videoPublishEditModel.isVideoImageMixFastImport()) {
            videoPublishEditModel.getVideoImageMixFastImportData().setCoverPath(C2268221DjV.LIZ().LJLJL().LIZJ().LIZJ(videoPublishEditModel.getEditContextModel().getCreationId()));
            c0sbj.x = videoPublishEditModel.getVideoImageMixFastImportData().getCoverPath();
        } else {
            videoPublishEditModel.setVideoCoverPath("");
            videoPublishEditModel.generateVideoCoverPath(videoPublishEditModel.getEditContextModel().getCreationId());
            c0sbj.x = videoPublishEditModel.getVideoCoverPath();
        }
        C0GHI c0ghi = C0GHI.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current timestamp position (ms): ");
        sb.append(c0sbj.r);
        sb.append(" targetCoverStartTime: ");
        sb.append(c0sbj.y);
        sb.append("model.getVideoCoverStartTimeInSeconds: ");
        sb.append(videoPublishEditModel.getVideoCoverStartTimeInSeconds());
        C1G59.LJIILJJIL(c0ghi, "CoverTimeStamp", StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(c0sbj.x)) {
            Context context = c0sbj.getContext();
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZJ = "正在合成...";
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1001, creativeStyleProgressBuilder);
            c0sbj.f2152t = interfaceC679930QeyLIZ;
            interfaceC679930QeyLIZ.show();
            new AObjectS497S0100000_17(c0sbj, 14);
            new MvChooseCoverBitmapCreator(c0sbj.q.getEditor(), c0sbj.x, c0sbj.y, new AFunctionS450S0100000_17(videoPublishEditModel, 2), new C1AQB() { // from class: X.0SBG
                @Override // X.C1AQB
                public final void onFinish() {
                    C0SBJ c0sbj2 = c0sbj;
                    InterfaceC679930Qey interfaceC679930Qey = c0sbj2.f2152t;
                    if (interfaceC679930Qey != null) {
                        interfaceC679930Qey.dismiss();
                    }
                    if (c0sbj2.getFragmentManager() != null && c0sbj2.isAdded()) {
                        c0sbj2.w = false;
                        FragmentTransaction fragmentTransactionBeginTransaction = c0sbj2.requireFragmentManager().beginTransaction();
                        fragmentTransactionBeginTransaction.remove(c0sbj2);
                        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                    }
                    EventBus.getDefault().post(new C318930CVk(c0sbj2.x));
                }
            });
        }
        return Unit.INSTANCE;
    }

    public AObjectS189S0200000_17(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }

    public AObjectS189S0200000_17(C0SVY c0svy, ArrayList arrayList, int i) {
        this.$t = i;
        if (13 - i != 0) {
            this.l0 = c0svy;
            this.l1 = arrayList;
        } else {
            this.l0 = arrayList;
            this.l1 = c0svy;
        }
    }
}
