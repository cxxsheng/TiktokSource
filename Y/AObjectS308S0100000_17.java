package Y;

import X.C0S4V;
import X.C0SBI;
import X.C0SBJ;
import X.C0SE6;
import X.C0SVY;
import X.C0SVZ;
import X.C0SW3;
import X.C0SWB;
import X.C0SWH;
import X.C0SXI;
import X.C1367150lZW;
import X.C1371380lgL;
import X.C2182341AMj;
import X.C2268221DjV;
import X.C2317371Fga;
import X.C711830RpK;
import X.C712410RqG;
import X.C713640RsF;
import X.C716340Rwb;
import X.C718650S0u;
import X.C718760S1f;
import X.C723120SHz;
import X.C726670SVq;
import X.C727110SXi;
import X.InterfaceC712560RqV;
import X.InterfaceC718640S0t;
import android.graphics.Bitmap;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.AudioParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.model.CoverPublishModel;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.bean.TextStickerData;
import com.ss.android.ugc.aweme.effect.EffectPointModel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.services.performance.IPerfStepMonitor;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleExtentionsKt;
import com.ss.android.ugc.aweme.shortvideo.ui.VEVideoPublishPreviewActivity;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.ChooseCoverActivity;
import com.ss.android.ugc.aweme.shortvideo.widget.VideoCoverDataSource;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import com.ss.ugc.aweme.LiveShareInfoStruct;
import dmt.av.video.editorfactory.NLECreativeExperiment;
import io.reactivex.subjects.ReplaySubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class AObjectS308S0100000_17 implements Function1 {
    public final int $t;
    public Object l0;

    public static final Object invoke$28(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        Boolean bool = (Boolean) obj;
        ChooseCoverActivity.W3((ChooseCoverActivity) aObjectS308S0100000_17.l0, bool);
        return bool;
    }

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
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            case 50:
                return invoke$50(this, obj);
            case 51:
                return invoke$51(this, obj);
            case 52:
                return invoke$52(this, obj);
            case 53:
                return invoke$53(this, obj);
            case 54:
                return invoke$54(this, obj);
            case 55:
                return invoke$55(this, obj);
            case 56:
                return invoke$56(this, obj);
            case 57:
                return invoke$57(this, obj);
            default:
                return null;
        }
    }

    public AObjectS308S0100000_17(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final Object invoke$21(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS308S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.H4(true, false);
        return null;
    }

    public static final Object invoke$22(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS308S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        vEVideoPublishEditActivity.H4(true, false);
        return null;
    }

    public static final Object invoke$27(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        ((CoverPublishModel) aObjectS308S0100000_17.l0).setRecTitleList((List) obj);
        return null;
    }

    public static final Object invoke$31(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        MobUtilsKt.LJIILLIIL((EventMapBuilder) obj, ((C0SXI) aObjectS308S0100000_17.l0).LIZLLL, true);
        return null;
    }

    public static final Object invoke$56(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        ((Runnable) aObjectS308S0100000_17.l0).run();
        return null;
    }

    public static final Object invoke$0(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS308S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        VideoEditPageMobHelper.LLIIII(vEVideoPublishEditActivity.r, vEVideoPublishEditActivity.U4() ? 1 : 0, "cancel");
        return null;
    }

    public static final Object invoke$15(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        ((C712410RqG) obj).LJII().LJI(((C0SVY) aObjectS308S0100000_17.l0).c.uuid);
        return null;
    }

    public static final Object invoke$18(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C713640RsF c713640RsF = (C713640RsF) aObjectS308S0100000_17.l0;
        c713640RsF.LIZJ.r.setSaveTypeNormal();
        CreativeStyleToastFactory.LIZJ(c713640RsF.LIZJ.getApplicationContext(), c713640RsF.LIZJ.getString(R.string.__res_0x7f117745));
        return null;
    }

    public static final Object invoke$19(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS308S0100000_17.l0;
        InfoStickerModel infoStickerModel = vEVideoPublishEditActivity.r.infoStickerModel;
        ConcurrentHashMap<String, StickerItemModel> concurrentHashMap = C716340Rwb.LIZIZ;
        C0S4V.LIZ(infoStickerModel, concurrentHashMap);
        SubtitleExtentionsKt.LJI((C712410RqG) obj, C2268221DjV.LIZIZ(), vEVideoPublishEditActivity.r, concurrentHashMap);
        return null;
    }

    public static final Object invoke$20(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        ((IPerfStepMonitor.IBuilder) obj).step("activity_on_create", Long.valueOf(((VEVideoPublishEditActivity) aObjectS308S0100000_17.l0).f12411t));
        return null;
    }

    public static final Object invoke$24(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS308S0100000_17.l0;
        boolean z = VEVideoPublishEditActivity.P0;
        if (obj != null) {
            ArrayList arrayList = new ArrayList(videoPublishEditModel.getChallenges());
            arrayList.add(obj);
            videoPublishEditModel.setChallenges(arrayList);
            return null;
        }
        return null;
    }

    public static final Object invoke$30(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        ((EventMapBuilder) obj).appendParam(((C727110SXi) aObjectS308S0100000_17.l0).LIZ.LIZ().builder());
        return null;
    }

    public static final Object invoke$36(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        ((C712410RqG) obj).LJII().LJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        return null;
    }

    public static final Object invoke$37(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        ((C712410RqG) obj).LJII().LJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        return null;
    }

    public static final Object invoke$47(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SWB c0swb = (C0SWB) aObjectS308S0100000_17.l0;
        c0swb.l.d.setValue(Boolean.TRUE);
        c0swb.LJII(true, (C0SVZ) obj, false);
        return null;
    }

    public static final Object invoke$10(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C726670SVq c726670SVq = (C726670SVq) aObjectS308S0100000_17.l0;
        c726670SVq.getClass();
        ((C712410RqG) obj).LJII().LIZ().LJIJ(c726670SVq.a.o.LIZ.c.uuid, true);
        return null;
    }

    public static final Object invoke$11(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SVY c0svy = (C0SVY) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svy.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZJ = c0svy.c.layerWeight;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$12(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C726670SVq c726670SVq = (C726670SVq) aObjectS308S0100000_17.l0;
        c726670SVq.getClass();
        ((C712410RqG) obj).LJII().LIZ().LJIJ(c726670SVq.a.o.LIZ.c.uuid, false);
        return null;
    }

    public static final Object invoke$16(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVY) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$17(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVY) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$2(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SWH c0swh = (C0SWH) aObjectS308S0100000_17.l0;
        C0SVY c0svy = (C0SVY) obj;
        if (!c0swh.LJ()) {
            c0swh.w.getClass();
            return null;
        }
        int i = c0swh.c.n;
        if (i == 1) {
            if (c0svy.q) {
                return null;
            }
        } else if (i != 2 || !c0svy.q) {
            return null;
        }
        c0swh.w.getClass();
        c0swh.LJIIIZ(c0svy, 0);
        return null;
    }

    public static final Object invoke$25(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        VEVideoPublishPreviewActivity vEVideoPublishPreviewActivity = (VEVideoPublishPreviewActivity) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        HashMap<String, StickerItemModel> map = vEVideoPublishPreviewActivity.h;
        if (map == null) {
            vEVideoPublishPreviewActivity.h = new HashMap<>();
        } else {
            map.clear();
        }
        C718650S0u c718650S0u = vEVideoPublishPreviewActivity.c;
        C718650S0u.LJIIJ(c718650S0u.LJIILL.getValue(), vEVideoPublishPreviewActivity.h);
        C2268221DjV.LIZ().LJIIZILJ().LJFF(c712410RqG, C2317371Fga.LIZ, vEVideoPublishPreviewActivity.b, vEVideoPublishPreviewActivity.h);
        return null;
    }

    public static final Object invoke$26(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SBJ c0sbj = (C0SBJ) aObjectS308S0100000_17.l0;
        Boolean bool = (Boolean) obj;
        c0sbj.getClass();
        if (bool == null) {
            return Unit.INSTANCE;
        }
        if (bool.booleanValue()) {
            c0sbj.g.setVisibility(4);
        } else {
            c0sbj.g.setVisibility(0);
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$29(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SBI c0sbi = (C0SBI) aObjectS308S0100000_17.l0;
        Boolean bool = (Boolean) obj;
        c0sbi.getClass();
        if (bool != null && bool.booleanValue()) {
            C0SBJ c0sbj = c0sbi.e;
            if (c0sbj.isAdded()) {
                c0sbj.w = true;
                FragmentTransaction fragmentTransactionBeginTransaction = c0sbj.requireFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.remove(c0sbj);
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object invoke$3(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVY) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$32(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        String str;
        C0SXI c0sxi = (C0SXI) aObjectS308S0100000_17.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        EventMapBuilder eventMapBuilderLIZ = c0sxi.LIZ();
        if (c0sxi.LIZ.e) {
            str = "on";
        } else {
            str = "off";
        }
        eventMapBuilderLIZ.appendParam("to_status", str);
        eventMapBuilderLIZ.appendParam("enter_from", "edit_post_page");
        eventMapBuilder.appendParam(eventMapBuilderLIZ.builder());
        return null;
    }

    public static final Object invoke$33(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SVZ c0svz = (C0SVZ) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svz.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJII = -c0svz.c.rotateAngle;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$34(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$35(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$38(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SVZ c0svz = (C0SVZ) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svz.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZJ = c0svz.c.layerWeight;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$39(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SE6 c0se6 = (C0SE6) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c0se6.getClass();
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0se6.LIZIZ.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZLLL = 0L;
            baseStickerParamsLJIJI.LJ = c0se6.LIZJ;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$4(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SVY c0svy = (C0SVY) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svy.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJII = -c0svy.c.rotateAngle;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$40(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SE6 c0se6 = (C0SE6) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c0se6.getClass();
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0se6.LIZIZ.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            StickerItemModel stickerItemModel = c0se6.LIZIZ.c;
            baseStickerParamsLJIJI.LIZLLL = stickerItemModel.startTime;
            baseStickerParamsLJIJI.LJ = stickerItemModel.endTime;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$41(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SW3 c0sw3 = (C0SW3) aObjectS308S0100000_17.l0;
        c0sw3.getClass();
        ((C712410RqG) obj).LJII().LIZ().LJIJ(c0sw3.a.p.LIZ.c.uuid, false);
        return null;
    }

    public static final Object invoke$42(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SW3 c0sw3 = (C0SW3) aObjectS308S0100000_17.l0;
        c0sw3.getClass();
        ((C712410RqG) obj).LJII().LIZ().LJIJ(c0sw3.a.p.LIZ.c.uuid, true);
        return null;
    }

    public static final Object invoke$43(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$44(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SVZ c0svz = (C0SVZ) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svz.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            StickerItemModel stickerItemModel = c0svz.c;
            baseStickerParamsLJIJI.LIZLLL = stickerItemModel.startTime;
            baseStickerParamsLJIJI.LJ = stickerItemModel.endTime;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$45(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$48(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SWB c0swb = (C0SWB) aObjectS308S0100000_17.l0;
        C0SVZ c0svz = (C0SVZ) obj;
        if (c0swb.LJ() || c0swb.LIZLLL()) {
            int i = c0swb.b.o;
            if (i == 1) {
                c0svz.getClass();
                if (c0swb.LIZLLL()) {
                    c0swb.LJIIIZ(c0svz, 1);
                    return null;
                }
                c0swb.LJIIIZ(c0svz, 0);
                return null;
            }
            if (i != 2) {
                return null;
            }
            c0svz.getClass();
            return null;
        }
        return null;
    }

    public static final Object invoke$49(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$5(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c718760S1f.LIZIZ.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZLLL = 0L;
            baseStickerParamsLJIJI.LJ = c718760S1f.LIZJ;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$50(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVZ) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$51(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SVZ c0svz = (C0SVZ) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c0svz.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LIZJ = c0svz.c.layerWeight;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$52(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        VideoPublishEditModel videoPublishEditModel = (VideoPublishEditModel) aObjectS308S0100000_17.l0;
        C2268221DjV.LIZ().LJIIZILJ().LJFF((C712410RqG) obj, C2317371Fga.LIZ, videoPublishEditModel, C2268221DjV.LIZ().LJIIZILJ().LJJIIJ());
        return null;
    }

    public static final Object invoke$55(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) throws JSONException {
        C1371380lgL c1371380lgL = (C1371380lgL) aObjectS308S0100000_17.l0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("font_title", c1371380lgL.LIZIZ);
            jSONObject.put("font_name", c1371380lgL.LJ);
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.fon.tex11", "lam5dowerdat6", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$57(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) throws JSONException {
        C1371380lgL c1371380lgL = (C1371380lgL) aObjectS308S0100000_17.l0;
        JSONObject jSONObject = (JSONObject) obj;
        try {
            jSONObject.put("font_title", c1371380lgL.LIZIZ);
            jSONObject.put("font_name", c1371380lgL.LJ);
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.new4.fea.fon.cov7", "lam5dowerdat11", "org/json/JSONException", ProfileManager.VERSION);
            return null;
        }
    }

    public static final Object invoke$6(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVY) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$8(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVY) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 0.3137255f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$9(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C712410RqG c712410RqG = (C712410RqG) obj;
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(((C0SVY) aObjectS308S0100000_17.l0).c.uuid);
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.LJIIIIZZ = 1.0f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$13(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        AudioParams audioParams;
        TextStickerData textStickerData = (TextStickerData) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        if (!TextUtils.isEmpty(textStickerData.getNleUuid()) && (audioParams = c712410RqG.LJFF().get(textStickerData.getNleUuid())) != null) {
            c712410RqG.LJFF().LJJLIIIIJ(audioParams);
            audioParams.LIZLLL = 0L;
            audioParams.LJ = textStickerData.getAudioTrackDuration();
            audioParams.LJFF = textStickerData.getStartTime();
            audioParams.LJI = textStickerData.getStartTime() + textStickerData.getAudioTrackDuration();
            c712410RqG.LJFF().LJJJJIZL(audioParams);
            String str = audioParams.LIZJ;
            if (str != null) {
                textStickerData.setNleUuid(str);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$14(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        AudioParams audioParams;
        TextStickerModel textStickerModel = (TextStickerModel) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        if (!TextUtils.isEmpty(textStickerModel.getNleAudioTrackUuid()) && (audioParams = c712410RqG.LJFF().get(textStickerModel.getNleAudioTrackUuid())) != null) {
            c712410RqG.LJFF().LJJLIIIIJ(audioParams);
            audioParams.LIZLLL = 0L;
            audioParams.LJ = textStickerModel.getAudioTrackDuration();
            audioParams.LJFF = textStickerModel.getStartTime();
            audioParams.LJI = textStickerModel.getStartTime() + textStickerModel.getAudioTrackDuration();
            c712410RqG.LJFF().LJJJJIZL(audioParams);
            String str = audioParams.LIZJ;
            if (str != null) {
                textStickerModel.setNleAudioTrackUuid(str);
                return null;
            }
            return null;
        }
        return null;
    }

    public static final Object invoke$46(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C0SWB c0swb = (C0SWB) aObjectS308S0100000_17.l0;
        c0swb.l.c.setValue(Boolean.TRUE);
        c0swb.LJIIIIZZ(true, (C0SVZ) obj);
        if (c0swb.f2196J && c0swb.f2198m.LJIIJJI.invoke().booleanValue()) {
            VideoCoverDataSource videoCoverDataSource = c0swb.Q;
            videoCoverDataSource.LIZ.reset();
            videoCoverDataSource.LIZJ = false;
            ReplaySubject<Pair<Integer, Bitmap>> replaySubjectCreate = ReplaySubject.create();
            Intrinsics.checkNotNullExpressionValue(replaySubjectCreate, "create(...)");
            videoCoverDataSource.LIZIZ = replaySubjectCreate;
            c0swb.e.getVideoEditView().setEndCoverColor(0);
            c0swb.LJI(new Pair<>(Integer.valueOf(c0swb.k.LJJJJI()), Integer.valueOf(c0swb.k.getDuration())));
            C2182341AMj.LIZIZ(c0swb.e.getVideoEditView());
            c0swb.e.getVideoEditView().LJJIL();
            c0swb.e.getVideoEditView().LJI();
            return null;
        }
        return null;
    }

    public static final Object invoke$53(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        InteractStickerStruct liveTagStruct;
        LiveShareInfoStruct liveShareInfoStruct;
        InterfaceC718640S0t interfaceC718640S0t = (InterfaceC718640S0t) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        if (interfaceC718640S0t.getPresenterMainBusinessContext() != null && interfaceC718640S0t.getPresenterMainBusinessContext().getInteractStickerContext() != null && (liveTagStruct = interfaceC718640S0t.getPresenterMainBusinessContext().getInteractStickerContext().getLiveTagStruct()) != null && (liveShareInfoStruct = liveTagStruct.liveShareInfo) != null && !TextUtils.isEmpty(liveShareInfoStruct.uuid)) {
            BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(liveTagStruct.liveShareInfo.uuid);
            baseStickerParamsLJIJI.LJIIIIZZ = 0.0f;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$54(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C1367150lZW c1367150lZW = (C1367150lZW) aObjectS308S0100000_17.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("creation_id", c1367150lZW.i.getCreationId());
        eventMapBuilder.appendParam("shoot_way", c1367150lZW.j.getShootWay());
        eventMapBuilder.appendParam("draft_id", c1367150lZW.j.getDraftId());
        eventMapBuilder.appendParam("filter_name", "empty");
        eventMapBuilder.appendParam("filter_id", "0");
        eventMapBuilder.appendParam("content_source", c1367150lZW.j.getContentSource());
        eventMapBuilder.appendParam("content_type", c1367150lZW.j.getContentType());
        eventMapBuilder.appendParam("enter_from", "video_shoot_page");
        return null;
    }

    public static final Object invoke$7(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        C718760S1f c718760S1f = (C718760S1f) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        if (NLECreativeExperiment.LIZ.LIZ()) {
            int duration = c718760S1f.LJ.getDuration();
            c718760S1f.LIZJ = duration;
            StickerItemModel stickerItemModel = c718760S1f.LIZIZ.c;
            if (stickerItemModel.endTime > duration) {
                stickerItemModel.endTime = duration;
            }
        }
        BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(c718760S1f.LIZIZ.c.uuid);
        if (baseStickerParamsLJIJI != null) {
            StickerItemModel stickerItemModel2 = c718760S1f.LIZIZ.c;
            baseStickerParamsLJIJI.LIZLLL = stickerItemModel2.startTime;
            baseStickerParamsLJIJI.LJ = stickerItemModel2.endTime;
            c712410RqG.LJII().LJIJJLI(baseStickerParamsLJIJI);
            return null;
        }
        return null;
    }

    public static final Object invoke$1(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        boolean z;
        C723120SHz c723120SHz = (C723120SHz) aObjectS308S0100000_17.l0;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        eventMapBuilder.appendParam("shoot_way", c723120SHz.LIZJ.r.getEditReportModel().getShootWay());
        eventMapBuilder.appendParam("creation_id", c723120SHz.LIZJ.r.getEditContextModel().getCreationId());
        eventMapBuilder.appendParam("shoot_enter_from", c723120SHz.LIZJ.r.getEditReportModel().getShootEnterFrom());
        eventMapBuilder.appendParam("from_group_id", c723120SHz.LIZJ.r.getEditReportModel().getFromGroupId());
        eventMapBuilder.appendParam("last_group_id", c723120SHz.LIZJ.r.getEditContextModel().getLastGroupId());
        eventMapBuilder.appendParam("content_type", VideoPublishEditModelExtKt.LJIL(c723120SHz.LIZJ.r));
        eventMapBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(c723120SHz.LIZJ.r));
        eventMapBuilder.appendParam("is_multi_content", Boolean.valueOf(c723120SHz.LIZJ.r.getEditImportModel().isMultiContent()));
        if (!c723120SHz.LIZJ.r.fromDraft() && !c723120SHz.LIZJ.r.isFromCrash()) {
            z = false;
        } else {
            z = true;
        }
        eventMapBuilder.appendParam("is_draft", Boolean.valueOf(z));
        eventMapBuilder.appendParam("pic_cnt", c723120SHz.LIZJ.r.getEditImportModel().getPhotoCount());
        eventMapBuilder.appendParam("video_cnt", c723120SHz.LIZJ.r.getEditImportModel().getVideoCount());
        eventMapBuilder.appendParam("preload_type", "pitaya");
        return null;
    }

    public static final Object invoke$23(AObjectS308S0100000_17 aObjectS308S0100000_17, Object obj) {
        String key;
        int startPoint;
        int endPoint;
        AObjectS155S0100000_17 aObjectS155S0100000_17 = (AObjectS155S0100000_17) aObjectS308S0100000_17.l0;
        C712410RqG c712410RqG = (C712410RqG) obj;
        aObjectS155S0100000_17.getClass();
        List<C711830RpK> effectList = c712410RqG.LIZLLL().getEffectList();
        EffectPointModel effectPointModel = ((VEVideoPublishEditActivity) aObjectS155S0100000_17.l0).r.mTimeEffect;
        if (effectPointModel != null) {
            key = effectPointModel.getKey();
        } else {
            key = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(key, ProfileManager.VERSION);
        VideoPublishEditModel videoPublishEditModel = ((VEVideoPublishEditActivity) aObjectS155S0100000_17.l0).r;
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        int duration = ((InterfaceC712560RqV) c712410RqG.LJII.getValue()).getDuration();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(effectList, 10));
        for (C711830RpK c711830RpK : effectList) {
            EffectPointModel effectPointModel2 = new EffectPointModel();
            effectPointModel2.setUuid(c711830RpK.LIZ);
            effectPointModel2.setStartPoint((int) c711830RpK.LIZIZ);
            effectPointModel2.setEndPoint((int) c711830RpK.LIZJ);
            if (zAreEqual) {
                startPoint = duration - effectPointModel2.getEndPoint();
            } else {
                startPoint = effectPointModel2.getStartPoint();
            }
            effectPointModel2.setUiStartPoint(startPoint);
            if (zAreEqual) {
                endPoint = duration - effectPointModel2.getStartPoint();
            } else {
                endPoint = effectPointModel2.getEndPoint();
            }
            effectPointModel2.setUiEndPoint(endPoint);
            effectPointModel2.setSelectedColor(c711830RpK.LJIIIIZZ);
            effectPointModel2.setKey(c711830RpK.LJFF);
            effectPointModel2.setType(c711830RpK.LJIIIZ);
            effectPointModel2.setFromEnd(false);
            effectPointModel2.setResDir(c711830RpK.LIZLLL);
            effectPointModel2.setName("");
            effectPointModel2.setDuration(0);
            effectPointModel2.setCategory(c711830RpK.LJIIJ);
            effectPointModel2.setExtra(c711830RpK.LJ);
            arrayList.add(effectPointModel2);
        }
        videoPublishEditModel.mEffectList = new ArrayList<>(arrayList);
        return null;
    }
}
