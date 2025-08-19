package Y;

import X.C0S1O;
import X.C0SVY;
import X.C0SXI;
import X.C409760FvH;
import X.C410370FwG;
import X.C712410RqG;
import X.C713820RsX;
import X.C715310Ruw;
import X.C718750S1e;
import X.C718760S1f;
import X.InterfaceC699930RQu;
import Y.AObjectS189S0200000_17;
import android.text.TextUtils;
import android.text.format.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.asve.editor.nlepro.operate.audio.MusicBgmParams;
import com.ss.android.ugc.asve.editor.nlepro.operate.sticker.BaseStickerParams;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.editSticker.interact.ext.StickerItemModelExtKt;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModelExtensionKt;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.aweme.shortvideo.edit.VEVideoPublishEditActivity;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.EditInfoStickerConfigure;
import com.ss.android.ugc.aweme.shortvideo.edit.infosticker.InfoStickerEditView;
import com.ss.android.ugc.aweme.utils.EditorMobHelper;
import com.ss.android.ugc.aweme.view.DuxMultiStylePrompt;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.mob.bus.MobClickBus;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public class AObjectS22S0210000_17 implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static final Object invoke$1(AObjectS22S0210000_17 aObjectS22S0210000_17, Object obj) {
        VEVideoPublishEditActivity vEVideoPublishEditActivity = (VEVideoPublishEditActivity) aObjectS22S0210000_17.l0;
        boolean z = aObjectS22S0210000_17.z2;
        List list = (List) aObjectS22S0210000_17.l1;
        EditorMobHelper.LJ(vEVideoPublishEditActivity.r, "continue_shoot", vEVideoPublishEditActivity.V4(), true);
        if (z) {
            VideoEditPageMobHelper.LLIIII(vEVideoPublishEditActivity.r, vEVideoPublishEditActivity.U4() ? 1 : 0, "continue_shoot");
        } else {
            VideoEditPageMobHelper.LLIIII(vEVideoPublishEditActivity.r, vEVideoPublishEditActivity.U4() ? 1 : 0, "shoot");
        }
        vEVideoPublishEditActivity.F4(false, z);
        ((DuxMultiStylePrompt) list.get(0)).LIZJ();
        return null;
    }

    public static final Object invoke$2(AObjectS22S0210000_17 aObjectS22S0210000_17, Object obj) {
        String str;
        C0SXI c0sxi = (C0SXI) aObjectS22S0210000_17.l0;
        FilterBean filterBean = (FilterBean) aObjectS22S0210000_17.l1;
        boolean z = aObjectS22S0210000_17.z2;
        EventMapBuilder eventMapBuilder = (EventMapBuilder) obj;
        EventMapBuilder eventMapBuilderLIZ = c0sxi.LIZ();
        eventMapBuilderLIZ.appendParam("filter_name", filterBean.getEnName());
        eventMapBuilderLIZ.appendParam("filter_id", filterBean.getId());
        if (z) {
            str = "click";
        } else {
            str = "slide";
        }
        eventMapBuilderLIZ.appendParam("enter_method", str);
        eventMapBuilderLIZ.appendParam("enter_from", "edit_post_page");
        eventMapBuilder.appendParam(eventMapBuilderLIZ.builder());
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v100, types: [T, java.lang.Boolean] */
    public static final Object invoke$0(AObjectS22S0210000_17 aObjectS22S0210000_17, Object obj) {
        float f;
        final C718760S1f c718760S1f = (C718760S1f) aObjectS22S0210000_17.l0;
        InfoStickerModel infoStickerModel = (InfoStickerModel) aObjectS22S0210000_17.l1;
        boolean z = aObjectS22S0210000_17.z2;
        C712410RqG c712410RqG = (C712410RqG) obj;
        c718760S1f.getClass();
        if (infoStickerModel != null && !C410370FwG.LIZ(infoStickerModel.stickers)) {
            ArrayList arrayList = new ArrayList();
            for (final StickerItemModel stickerItemModel : infoStickerModel.stickers) {
                if (!z || stickerItemModel.isLyric() || StickerItemModelExtKt.LJ(stickerItemModel)) {
                    C718750S1e.LIZ = Math.max(stickerItemModel.layerWeight, C718750S1e.LIZ);
                    Lazy lazy = StickerItemModelExtensionKt.LIZ;
                    if (StickerItemModelExtensionKt.LIZIZ(stickerItemModel)) {
                        if (TextUtils.isEmpty(stickerItemModel.uuid)) {
                            final String str = infoStickerModel.infoStickerDraftDir;
                            final boolean z2 = !z;
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            objectRef.element = Boolean.FALSE;
                            C715310Ruw.LIZLLL("infosep#veAddInfoSticker", c718760S1f.LJ, new Function1() { // from class: X.0S16
                                /* JADX WARN: Type inference failed for: r0v145, types: [T, java.lang.Boolean] */
                                /* JADX WARN: Type inference failed for: r0v153, types: [T, java.lang.Boolean] */
                                /* JADX WARN: Type inference failed for: r0v178, types: [T, java.lang.Boolean] */
                                /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Boolean] */
                                /* JADX WARN: Type inference failed for: r0v66, types: [T, java.lang.Boolean] */
                                /* JADX WARN: Type inference failed for: r0v89, types: [T, java.lang.Boolean] */
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj2) {
                                    boolean z3;
                                    BaseStickerParams baseStickerParamsLJIJI;
                                    String str2;
                                    String str3;
                                    String str4;
                                    String str5;
                                    String str6;
                                    String str7;
                                    boolean zIsToday;
                                    C718760S1f c718760S1f2 = c718760S1f;
                                    StickerItemModel stickerItemModel2 = stickerItemModel;
                                    Ref.ObjectRef objectRef2 = objectRef;
                                    String str8 = str;
                                    boolean z4 = z2;
                                    C712410RqG c712410RqG2 = (C712410RqG) obj2;
                                    c718760S1f2.getClass();
                                    String str9 = ProfileManager.VERSION;
                                    if (!stickerItemModel2.isSubtitle() && !stickerItemModel2.isSubtitleRule()) {
                                        if (stickerItemModel2.isImageSticker()) {
                                            C713840RsZ c713840RsZ = new C713840RsZ();
                                            c713840RsZ.LJIIJJI = stickerItemModel2.path;
                                            c713840RsZ.LJFF = stickerItemModel2.x;
                                            c713840RsZ.LJI = stickerItemModel2.y;
                                            c713840RsZ.LJIIL = stickerItemModel2.w;
                                            c713840RsZ.LJIILIIL = stickerItemModel2.h;
                                            if (stickerItemModel2.isPin() && FileUtils.LIZJ(stickerItemModel2.pinAlgorithmFile)) {
                                                c713840RsZ.LJIILJJIL = stickerItemModel2.pinAlgorithmFile;
                                            } else {
                                                c713840RsZ.LJII = -stickerItemModel2.rotateAngle;
                                                c713840RsZ.LJIIIZ = stickerItemModel2.scale;
                                                c713840RsZ.LJFF = stickerItemModel2.currentOffsetX;
                                                c713840RsZ.LJI = stickerItemModel2.currentOffsetY;
                                            }
                                            c713840RsZ.LIZLLL = stickerItemModel2.startTime;
                                            c713840RsZ.LJ = stickerItemModel2.endTime;
                                            c713840RsZ.LIZJ = stickerItemModel2.layerWeight;
                                            stickerItemModel2.uuid = c712410RqG2.LJII().LJJJIL(c713840RsZ);
                                            if (stickerItemModel2.initWidth == 0.0f || stickerItemModel2.initHeight == 0.0f) {
                                                C715310Ruw.LIZLLL("infosep#fillStickerItemModelRect", c718760S1f2.LJ, new AObjectS189S0200000_17(c718760S1f2, stickerItemModel2, 10));
                                            }
                                            objectRef2.element = Boolean.TRUE;
                                            return null;
                                        }
                                        String strRelease = stickerItemModel2.path;
                                        if (!FileUtils.LIZJ(strRelease)) {
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append(str8);
                                            sb.append(new File(strRelease).getName());
                                            strRelease = StringBuilderCache.release(sb);
                                        }
                                        if (!FileUtils.LIZJ(strRelease)) {
                                            CukaieManifest.LJFF().LIZ(new Exception("infoSticker not exist in edit"));
                                            objectRef2.element = Boolean.FALSE;
                                            return null;
                                        }
                                        if (stickerItemModel2.type == 1) {
                                            z3 = true;
                                        } else {
                                            z3 = false;
                                        }
                                        String str10 = "";
                                        if (!z3 && !StickerItemModelExtKt.LIZJ(stickerItemModel2)) {
                                            if (StickerItemModelExtKt.LJ(stickerItemModel2)) {
                                                String str11 = stickerItemModel2.extra;
                                                C0S1O c0s1o = new C0S1O();
                                                if (str11 != null) {
                                                    str10 = str11;
                                                }
                                                c0s1o.LJIIJJI = str10;
                                                c0s1o.LIZ(stickerItemModel2.mLyricColor);
                                                stickerItemModel2.uuid = c712410RqG2.LJII().LJJJJZ(c0s1o);
                                            } else if (stickerItemModel2.isAnimTimestampSticker()) {
                                                if (!FileUtils.LIZJ(stickerItemModel2.inPath)) {
                                                    CukaieManifest.LJFF().LIZ(new Exception("animation sticker not exist in edit"));
                                                    objectRef2.element = Boolean.FALSE;
                                                    return null;
                                                }
                                                C713810RsW c713810RsW = new C713810RsW();
                                                c713810RsW.LJIIJJI = strRelease;
                                                try {
                                                    zIsToday = DateUtils.isToday(Long.parseLong(stickerItemModel2.extra) * 1000);
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.edi.inf3.inf37", "lam116aisti4", "java/lang/Exception", ProfileManager.VERSION);
                                                    zIsToday = false;
                                                }
                                                String[] strArr = new String[5];
                                                strArr[0] = stickerItemModel2.extra;
                                                if (!zIsToday) {
                                                    str9 = "0";
                                                }
                                                strArr[1] = str9;
                                                strArr[2] = "";
                                                strArr[3] = "";
                                                strArr[4] = C0S1S.LIZIZ(stickerItemModel2);
                                                c713810RsW.LJIIL = strArr;
                                                C0S1S.LIZJ(stickerItemModel2, c713810RsW);
                                                C713770RsS c713770RsS = new C713770RsS();
                                                c713770RsS.LIZ = stickerItemModel2.isAnimationLoop;
                                                c713770RsS.LIZIZ = stickerItemModel2.inPath;
                                                c713770RsS.LIZJ = Integer.valueOf(stickerItemModel2.inDuration);
                                                c713770RsS.LIZLLL = "";
                                                c713770RsS.LJ = 0;
                                                c713810RsW.LJIIJ = c713770RsS;
                                                stickerItemModel2.uuid = c712410RqG2.LJII().LJJIJLIJ(c713810RsW);
                                            } else if (!TextUtils.isEmpty(stickerItemModel2.inPath)) {
                                                C713810RsW c713810RsW2 = new C713810RsW();
                                                c713810RsW2.LJIIJJI = strRelease;
                                                String[] strArr2 = new String[5];
                                                if (TextUtils.isEmpty(stickerItemModel2.extra)) {
                                                    str5 = "";
                                                } else {
                                                    str5 = stickerItemModel2.extra;
                                                }
                                                strArr2[0] = str5;
                                                if (TextUtils.isEmpty(stickerItemModel2.extra2)) {
                                                    str6 = "";
                                                } else {
                                                    str6 = stickerItemModel2.extra2;
                                                }
                                                strArr2[1] = str6;
                                                if (TextUtils.isEmpty(stickerItemModel2.extra3)) {
                                                    str7 = "";
                                                } else {
                                                    str7 = stickerItemModel2.extra3;
                                                }
                                                strArr2[2] = str7;
                                                strArr2[3] = "";
                                                strArr2[4] = C0S1S.LIZIZ(stickerItemModel2);
                                                c713810RsW2.LJIIL = strArr2;
                                                C0S1S.LIZJ(stickerItemModel2, c713810RsW2);
                                                C713770RsS c713770RsS2 = new C713770RsS();
                                                c713770RsS2.LIZ = stickerItemModel2.isAnimationLoop;
                                                c713770RsS2.LIZIZ = stickerItemModel2.inPath;
                                                c713770RsS2.LIZJ = Integer.valueOf(stickerItemModel2.inDuration);
                                                c713770RsS2.LIZLLL = "";
                                                c713770RsS2.LJ = 0;
                                                c713810RsW2.LJIIJ = c713770RsS2;
                                                stickerItemModel2.uuid = c712410RqG2.LJII().LJJIJLIJ(c713810RsW2);
                                            } else if (stickerItemModel2.isLyric()) {
                                                C713820RsX c713820RsX = new C713820RsX();
                                                c713820RsX.LJIIJJI = strRelease;
                                                stickerItemModel2.uuid = c712410RqG2.LJII().LJJIZ(c713820RsX);
                                            } else {
                                                C713810RsW c713810RsW3 = new C713810RsW();
                                                c713810RsW3.LJIIJJI = strRelease;
                                                String[] strArr3 = new String[5];
                                                if (TextUtils.isEmpty(stickerItemModel2.extra)) {
                                                    str2 = "";
                                                } else {
                                                    str2 = stickerItemModel2.extra;
                                                }
                                                strArr3[0] = str2;
                                                if (TextUtils.isEmpty(stickerItemModel2.extra2)) {
                                                    str3 = "";
                                                } else {
                                                    str3 = stickerItemModel2.extra2;
                                                }
                                                strArr3[1] = str3;
                                                if (TextUtils.isEmpty(stickerItemModel2.extra3)) {
                                                    str4 = "";
                                                } else {
                                                    str4 = stickerItemModel2.extra3;
                                                }
                                                strArr3[2] = str4;
                                                strArr3[3] = "";
                                                strArr3[4] = C0S1S.LIZIZ(stickerItemModel2);
                                                c713810RsW3.LJIIL = strArr3;
                                                C0S1S.LIZJ(stickerItemModel2, c713810RsW3);
                                                stickerItemModel2.uuid = c712410RqG2.LJII().LJJIJLIJ(c713810RsW3);
                                            }
                                        } else {
                                            String strLIZ = C409760FvH.LIZ(C409760FvH.LIZLLL(strRelease, stickerItemModel2.extra, "shapePath"));
                                            InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("restore effect poi param: ");
                                            sb2.append(strLIZ);
                                            interfaceC699930RQuLJFF.d(StringBuilderCache.release(sb2));
                                            String str12 = (String) C409760FvH.LIZIZ(strLIZ).getFirst();
                                            C0S1O c0s1o2 = new C0S1O();
                                            if (str12 != null) {
                                                str10 = str12;
                                            }
                                            c0s1o2.LJIIJJI = str10;
                                            stickerItemModel2.uuid = c712410RqG2.LJII().LJJJJZ(c0s1o2);
                                        }
                                        c718760S1f2.LJIIIIZZ.i("veAddInfoSticker id = " + stickerItemModel2.getId());
                                        if (TextUtils.isEmpty(stickerItemModel2.uuid)) {
                                            CukaieManifest.LJFF().d("restore infoSticker failed: " + stickerItemModel2.getId());
                                            MobClickBus.LIZ(new C0S8W(stickerItemModel2, strRelease));
                                            objectRef2.element = Boolean.FALSE;
                                            return null;
                                        }
                                        if (stickerItemModel2.isPin() && FileUtils.LIZJ(stickerItemModel2.pinAlgorithmFile)) {
                                            BaseStickerParams baseStickerParamsLJIJI2 = c712410RqG2.LJII().LJIJI(stickerItemModel2.uuid);
                                            if (baseStickerParamsLJIJI2 instanceof C713810RsW) {
                                                ((C713810RsW) baseStickerParamsLJIJI2).LJIILLIIL = stickerItemModel2.pinAlgorithmFile;
                                            } else if (baseStickerParamsLJIJI2 instanceof C713840RsZ) {
                                                ((C713840RsZ) baseStickerParamsLJIJI2).LJIILJJIL = stickerItemModel2.pinAlgorithmFile;
                                            }
                                        } else if (StickerItemModelExtKt.LIZLLL(stickerItemModel2)) {
                                            BaseStickerParams baseStickerParamsLJIJI3 = c712410RqG2.LJII().LJIJI(stickerItemModel2.uuid);
                                            if (baseStickerParamsLJIJI3 != null) {
                                                baseStickerParamsLJIJI3.LJII = -stickerItemModel2.rotateAngle;
                                                baseStickerParamsLJIJI3.LJIIIZ = stickerItemModel2.scale;
                                                baseStickerParamsLJIJI3.LJFF = stickerItemModel2.currentOffsetX;
                                                baseStickerParamsLJIJI3.LJI = stickerItemModel2.currentOffsetY;
                                            }
                                        } else if (stickerItemModel2.isLyric() && (baseStickerParamsLJIJI = c712410RqG2.LJII().LJIJI(stickerItemModel2.uuid)) != null) {
                                            baseStickerParamsLJIJI.LJII = -stickerItemModel2.rotateAngle;
                                            baseStickerParamsLJIJI.LJIIIZ = stickerItemModel2.scale;
                                            if (!z4) {
                                                float[] fArrLJIIJ = c712410RqG2.LJII().LIZ().LJIIJ(stickerItemModel2.uuid);
                                                stickerItemModel2.currentOffsetX = (fArrLJIIJ[0] + fArrLJIIJ[2]) / 2.0f;
                                            }
                                            baseStickerParamsLJIJI.LJFF = stickerItemModel2.currentOffsetX;
                                            baseStickerParamsLJIJI.LJI = stickerItemModel2.currentOffsetY;
                                        }
                                        BaseStickerParams baseStickerParamsLJIJI4 = c712410RqG2.LJII().LJIJI(stickerItemModel2.uuid);
                                        if (baseStickerParamsLJIJI4 != null) {
                                            baseStickerParamsLJIJI4.LIZLLL = stickerItemModel2.startTime;
                                            EditInfoStickerConfigure editInfoStickerConfigure = c718760S1f2.LJIIIZ;
                                            if (editInfoStickerConfigure != null && !editInfoStickerConfigure.LJIJJ) {
                                                baseStickerParamsLJIJI4.LJ = stickerItemModel2.endTime;
                                            }
                                            baseStickerParamsLJIJI4.LIZJ = stickerItemModel2.layerWeight;
                                            c712410RqG2.LJII().LJIJJLI(baseStickerParamsLJIJI4);
                                        }
                                        if (stickerItemModel2.initWidth == 0.0f || stickerItemModel2.initHeight == 0.0f) {
                                            C715310Ruw.LIZLLL("infosep#fillStickerItemModelRect", c718760S1f2.LJ, new AObjectS189S0200000_17(c718760S1f2, stickerItemModel2, 10));
                                        }
                                        objectRef2.element = Boolean.TRUE;
                                        return null;
                                    }
                                    C713810RsW c713810RsW4 = new C713810RsW(BaseStickerParams.Type.AUTO_SUBTITLE);
                                    c713810RsW4.LJIILL = true;
                                    c713810RsW4.LJFF = stickerItemModel2.currentOffsetX;
                                    c713810RsW4.LJI = stickerItemModel2.currentOffsetY;
                                    c713810RsW4.LJIIIZ = stickerItemModel2.scale;
                                    c713810RsW4.LJII = -stickerItemModel2.rotateAngle;
                                    c713810RsW4.LIZLLL = stickerItemModel2.startTime;
                                    c713810RsW4.LJ = stickerItemModel2.endTime;
                                    c713810RsW4.LIZJ = stickerItemModel2.layerWeight;
                                    stickerItemModel2.uuid = c712410RqG2.LJII().LJJIIJZLJL(c713810RsW4);
                                    InterfaceC699930RQu interfaceC699930RQu = c718760S1f2.LJIIIIZZ;
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("veAddInfoSticker subtitle id = ");
                                    sb3.append(stickerItemModel2.uuid);
                                    interfaceC699930RQu.i(StringBuilderCache.release(sb3));
                                    objectRef2.element = Boolean.TRUE;
                                    return null;
                                }
                            });
                            if (!((Boolean) objectRef.element).booleanValue()) {
                                arrayList.add(stickerItemModel);
                            }
                        }
                        if (StickerItemModelExtKt.LIZJ(stickerItemModel)) {
                            C0S1O c0s1o = (C0S1O) c712410RqG.LJII().LJIJI(stickerItemModel.uuid);
                            Float f2 = (Float) C409760FvH.LIZIZ(stickerItemModel.extra).getSecond();
                            String strLIZLLL = C409760FvH.LIZLLL(Double.valueOf(0.7d / f2.floatValue()), c0s1o.LJIIJJI, "lineMaxWidth");
                            c0s1o.LJIIIZ = stickerItemModel.scale * f2.floatValue();
                            c0s1o.LJIIJJI = strLIZLLL;
                            c712410RqG.LJII().LJIJJLI(c0s1o);
                            float[] fArrLJIIJ = c712410RqG.LJII().LIZ().LJIIJ(stickerItemModel.uuid);
                            float f3 = fArrLJIIJ[2] - fArrLJIIJ[0];
                            float f4 = stickerItemModel.scale;
                            InfoStickerEditView infoStickerEditView = c718760S1f.LIZLLL;
                            stickerItemModel.initWidth = (f3 / f4) * infoStickerEditView.c;
                            stickerItemModel.initHeight = ((fArrLJIIJ[1] - fArrLJIIJ[3]) / f4) * infoStickerEditView.d;
                        }
                        C0SVY c0svy = new C0SVY(c718760S1f.LIZLLL.getContext(), stickerItemModel, c718760S1f);
                        if (stickerItemModel.initWidth == 0.0f || stickerItemModel.initHeight == 0.0f) {
                            float[] fArrLJIIJ2 = c712410RqG.LJII().LIZ().LJIIJ(stickerItemModel.uuid);
                            float f5 = fArrLJIIJ2[2] - fArrLJIIJ2[0];
                            InfoStickerEditView infoStickerEditView2 = c718760S1f.LIZLLL;
                            stickerItemModel.initWidth = f5 * infoStickerEditView2.c;
                            stickerItemModel.initHeight = (fArrLJIIJ2[1] - fArrLJIIJ2[3]) * infoStickerEditView2.d;
                        }
                        if (!stickerItemModel.isSubtitle() && !stickerItemModel.isSubtitleRule()) {
                            InfoStickerEditView infoStickerEditView3 = c718760S1f.LIZLLL;
                            c0svy.LJIIJJI(0.5f, 0.5f, infoStickerEditView3.c, infoStickerEditView3.d, infoStickerEditView3.a, infoStickerEditView3.b);
                            if (StickerItemModelExtKt.LIZJ(stickerItemModel)) {
                                f = stickerItemModel.stickerDrawScale;
                            } else {
                                f = stickerItemModel.scale;
                            }
                            c0svy.LJIJJ(f);
                            float f6 = stickerItemModel.currentOffsetX - 0.5f;
                            InfoStickerEditView infoStickerEditView4 = c718760S1f.LIZLLL;
                            c0svy.LJIIZILJ(f6 * infoStickerEditView4.c, (stickerItemModel.currentOffsetY - 0.5f) * infoStickerEditView4.d);
                            ((ArrayList) c718760S1f.LIZ).add(c0svy);
                        } else {
                            c0svy.q = true;
                            InfoStickerEditView infoStickerEditView5 = c718760S1f.LIZLLL;
                            c0svy.LJIIJJI(0.5f, 0.75f, infoStickerEditView5.c, infoStickerEditView5.d, infoStickerEditView5.a, infoStickerEditView5.b);
                            c0svy.LJIJJ(stickerItemModel.scale);
                            float f7 = stickerItemModel.currentOffsetX - 0.5f;
                            InfoStickerEditView infoStickerEditView6 = c718760S1f.LIZLLL;
                            c0svy.LJIIZILJ(f7 * infoStickerEditView6.c, (stickerItemModel.currentOffsetY - 0.75f) * infoStickerEditView6.d);
                            ((ArrayList) c718760S1f.LIZ).add(c0svy);
                        }
                        if (stickerItemModel.isImageSticker()) {
                            c0svy.r = true;
                        }
                        if (stickerItemModel.isLyric()) {
                            BaseStickerParams baseStickerParamsLJIJI = c712410RqG.LJII().LJIJI(stickerItemModel.uuid);
                            if (baseStickerParamsLJIJI instanceof C713820RsX) {
                                C713820RsX c713820RsX = (C713820RsX) baseStickerParamsLJIJI;
                                c713820RsX.LJIILL = Integer.valueOf(stickerItemModel.mLyricStartTime);
                                c713820RsX.LJIILJJIL = stickerItemModel.mLyricInfo;
                                c713820RsX.LJIJJ = stickerItemModel.mLyricStartTime;
                                c713820RsX.LJIJJLI = stickerItemModel.mLyricOutPoint;
                                c713820RsX.LJIJI = stickerItemModel.mLyricMusicLoop;
                                c713820RsX.LIZLLL = stickerItemModel.mLyricInPoint;
                                MusicBgmParams musicBgmParamsLJJLI = c712410RqG.LJFF().LJJLI();
                                if (musicBgmParamsLJJLI != null) {
                                    c713820RsX.LJIJ = musicBgmParamsLJJLI.LIZJ;
                                }
                                if (!TextUtils.isEmpty(stickerItemModel.mLyricFontPath)) {
                                    c713820RsX.LJIILLIIL = stickerItemModel.mLyricFontPath;
                                }
                                c713820RsX.LJIIZILJ = Integer.valueOf(stickerItemModel.mLyricColor);
                                c712410RqG.LJII().LJIJJLI(c713820RsX);
                            }
                        }
                    }
                }
            }
            if (!C410370FwG.LIZ(arrayList)) {
                InterfaceC699930RQu interfaceC699930RQu = c718760S1f.LJIIIIZZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("restore info stickers error: ");
                sb.append(arrayList.size());
                interfaceC699930RQu.e(StringBuilderCache.release(sb));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    StickerItemModel stickerItemModel2 = (StickerItemModel) it.next();
                    InterfaceC699930RQu interfaceC699930RQu2 = c718760S1f.LJIIIIZZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("remove error sticker ");
                    sb2.append(stickerItemModel2.getId());
                    interfaceC699930RQu2.e(StringBuilderCache.release(sb2));
                    infoStickerModel.removeSticker(stickerItemModel2);
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public AObjectS22S0210000_17(C0SXI c0sxi, FilterBean filterBean, int i) {
        this.$t = i;
        this.l0 = c0sxi;
        this.l1 = filterBean;
        this.z2 = false;
    }

    public AObjectS22S0210000_17(VEVideoPublishEditActivity vEVideoPublishEditActivity, List list, int i) {
        this.$t = i;
        this.l0 = vEVideoPublishEditActivity;
        this.z2 = false;
        this.l1 = list;
    }

    public AObjectS22S0210000_17(C718760S1f c718760S1f, InfoStickerModel infoStickerModel, boolean z, int i) {
        this.$t = i;
        this.l0 = c718760S1f;
        this.l1 = infoStickerModel;
        this.z2 = z;
    }
}
