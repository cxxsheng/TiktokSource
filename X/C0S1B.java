package X;

import android.text.TextUtils;
import android.text.format.DateUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.dsp.musicforwarding.StylePart;
import com.ss.android.ugc.aweme.editSticker.model.InfoStickerModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniImageSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniInfoSticker;
import com.ss.android.ugc.aweme.shortvideo.infini.sticker.InfiniStickerUIConfig;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.tools.sticker.info.InfoStickerBizModel;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0S1B, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S1B implements InterfaceC680210QfQ, InterfaceC732810Si4 {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680160QfL c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final C0SM6 LJIJ() {
        return (C0SM6) this.c.getValue(this, d[1]);
    }

    public final InfiniWindowsPreviewApi LJIJI() {
        return (InfiniWindowsPreviewApi) this.b.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0S1B.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(C0S1B.class, "musicApi", "getMusicApi()Lcom/ss/android/ugc/aweme/tools/infini/music/beat/InfiniMusicBeatLogicApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        d = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final PackEditorRuntime LJIILL(String str) {
        return LJIIZILJ(str).getEditor();
    }

    public final INLEStickerEditorRuntime LJIILLIIL(String str) {
        return LJIILL(str).LJIILJJIL();
    }

    public C0S1B(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.c = C680170QfM.LIZIZ(diContainer, C0SM6.class);
    }

    @Override // X.InterfaceC732810Si4
    public final void LJIIJJI(StickerItemModel model) {
        C0S1P c0s1p;
        Intrinsics.checkNotNullParameter(model, "model");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILLIIL = LJIILLIIL(null);
        String uuid = model.uuid;
        Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
        BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILLIIL.LJIJI(uuid);
        if ((baseStickerParamsLJIJI instanceof C0S1P) && (c0s1p = (C0S1P) baseStickerParamsLJIJI) != null) {
            c0s1p.a = model.extra;
            c0s1p.LIZ(model.mLyricColor);
            c0s1p.setAlpha(1.0f);
            iNLEStickerEditorRuntimeLJIILLIIL.j5(c0s1p);
        }
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIIIIZZ(StickerItemModel model) {
        C0S1P c0s1p;
        Intrinsics.checkNotNullParameter(model, "model");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = LJIJI().r5().getEditor().LJIILJJIL();
        if (TextUtils.isEmpty(model.uuid)) {
            C0S1P c0s1p2 = new C0S1P(null);
            String str = model.extra;
            if (str == null) {
                str = "";
            }
            c0s1p2.a = str;
            c0s1p2.LIZ(model.mLyricColor);
            c0s1p2.setAlpha(0.0f);
            model.uuid = iNLEStickerEditorRuntimeLJIILJJIL.R4(c0s1p2);
        } else {
            String uuid = model.uuid;
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(uuid);
            if ((baseStickerParamsLJIJI instanceof C0S1P) && (c0s1p = (C0S1P) baseStickerParamsLJIJI) != null) {
                c0s1p.a = model.extra;
                c0s1p.LIZ(model.mLyricColor);
                c0s1p.setAlpha(0.0f);
                iNLEStickerEditorRuntimeLJIILJJIL.j5(c0s1p);
            }
        }
        return model.uuid;
    }

    public final InterfaceC741680SwN LJIIZILJ(String str) {
        Object next;
        if (str != null && str.length() != 0) {
            Iterator<T> it = LJIJI().Ae().LJJIJLIJ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    String uuid = ((InterfaceC741680SwN) next).getData().getUuid();
                    Intrinsics.checkNotNull(str);
                    if (Intrinsics.areEqual(uuid, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC741680SwN interfaceC741680SwN = (InterfaceC741680SwN) next;
            if (interfaceC741680SwN == null) {
                return LJIJI().r5();
            }
            return interfaceC741680SwN;
        }
        return LJIJI().r5();
    }

    @Override // X.InterfaceC732810Si4
    public final int LIZ(String str, String str2) {
        BaseStickerParams baseStickerParamsLJIJI;
        if (str == null || (baseStickerParamsLJIJI = LJIILLIIL(str2).LJIJI(str)) == null) {
            return 0;
        }
        return baseStickerParamsLJIJI.getSubLayer();
    }

    @Override // X.InterfaceC732810Si4
    public final String LJI(C0S1A lyricInfo, String str) {
        String[] strArr;
        Intrinsics.checkNotNullParameter(lyricInfo, "lyricInfo");
        PackEditorRuntime packEditorRuntimeLJIILL = LJIILL(str);
        String str2 = lyricInfo.LIZIZ;
        if (TextUtils.isEmpty(lyricInfo.LIZJ)) {
            strArr = null;
        } else {
            String str3 = lyricInfo.LIZJ;
            Intrinsics.checkNotNull(str3);
            strArr = new String[]{str3};
        }
        C713830RsY c713830RsY = new C713830RsY(str2, strArr);
        c713830RsY.d = lyricInfo.LJFF;
        c713830RsY.e = Integer.valueOf(lyricInfo.LJI);
        c713830RsY.c = lyricInfo.LIZ;
        if (!TextUtils.isEmpty(lyricInfo.LIZLLL)) {
            c713830RsY.f = lyricInfo.LIZLLL;
        }
        MusicParams music = packEditorRuntimeLJIILL.LJIIJJI().getMusic();
        if (music != null) {
            c713830RsY.h = music.LJ;
        }
        return packEditorRuntimeLJIILL.LJIILJJIL().Q4(c713830RsY);
    }

    @Override // X.InterfaceC732810Si4
    public final String Ee(StickerItemModel model, String str) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(model, "model");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILLIIL = LJIILLIIL(str);
        InfoStickerParams infoStickerParams = new InfoStickerParams(BaseStickerParams.Type.AUTO_SUBTITLE);
        infoStickerParams.setSingleTrack(true);
        infoStickerParams.setX(model.currentOffsetX);
        infoStickerParams.setY(model.currentOffsetY);
        infoStickerParams.setScale(model.scale);
        infoStickerParams.setRotation(-model.rotateAngle);
        infoStickerParams.setStartTime(model.startTime);
        infoStickerParams.setEndTime(model.endTime);
        infoStickerParams.setLayer(50000);
        InfoStickerModel infoStickerModel = LJIIZILJ(str).getData().getStickerData().getInfoStickerModel();
        Integer numValueOf2 = null;
        Integer numValueOf3 = null;
        String str2 = null;
        String str3 = null;
        String str4 = null;
        C713850Rsa c713850Rsa = new C713850Rsa(null, null, null, null, null, null, null, null, 1023);
        if (infoStickerModel != null) {
            str3 = infoStickerModel.mFontType;
            str2 = infoStickerModel.mFontId;
            str4 = infoStickerModel.mFontPath;
            numValueOf = Integer.valueOf(infoStickerModel.mColor);
            numValueOf2 = Integer.valueOf(infoStickerModel.mBgMode);
            numValueOf3 = Integer.valueOf(infoStickerModel.mAlign);
        } else {
            numValueOf = null;
        }
        infoStickerParams.setSubtitleStyle(C713850Rsa.LIZ(c713850Rsa, numValueOf, numValueOf2, numValueOf3, str2, str3, str4, model.getText(), Float.valueOf(model.initWidth), Float.valueOf(model.initHeight), 1));
        return iNLEStickerEditorRuntimeLJIILLIIL.t5(infoStickerParams);
    }

    @Override // X.InterfaceC732810Si4
    public final String LIZIZ(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILLIIL = LJIILLIIL(packUuid);
        if (TextUtils.isEmpty(model.uuid)) {
            ImageStickerParams imageStickerParams = new ImageStickerParams(0);
            imageStickerParams.setUseNewEffectProtocol(C0S4U.LIZ(LJIIZILJ(packUuid).getCreationData()));
            imageStickerParams.a = model.path;
            imageStickerParams.setX(model.x);
            imageStickerParams.setY(model.y);
            imageStickerParams.b = model.w;
            imageStickerParams.c = model.h;
            if (model.isPin() && FileUtils.LIZJ(model.pinAlgorithmFile)) {
                imageStickerParams.d = model.pinAlgorithmFile;
            } else {
                imageStickerParams.setRotation(-model.rotateAngle);
                imageStickerParams.setScale(model.scale);
                imageStickerParams.setX(model.currentOffsetX);
                imageStickerParams.setY(model.currentOffsetY);
            }
            imageStickerParams.setStartTime(model.startTime);
            imageStickerParams.setEndTime(model.endTime);
            imageStickerParams.setLayer(model.layerWeight);
            model.uuid = iNLEStickerEditorRuntimeLJIILLIIL.w5(imageStickerParams);
        }
        return model.uuid;
    }

    @Override // X.InterfaceC732810Si4
    public final List LIZJ(String str, List sentenceList) {
        long endTime;
        Intrinsics.checkNotNullParameter(sentenceList, "sentenceList");
        long duration = LJIILL(str).LJIIJ().getDuration();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sentenceList, 10));
        Iterator it = sentenceList.iterator();
        while (it.hasNext()) {
            UtteranceWithWords utteranceWithWords = (UtteranceWithWords) it.next();
            InfoStickerParams infoStickerParams = new InfoStickerParams(BaseStickerParams.Type.AUTO_SUBTITLE);
            infoStickerParams.setSingleTrack(true);
            infoStickerParams.setStickerId(null);
            infoStickerParams.setStartTime(utteranceWithWords.getStartTime());
            if (utteranceWithWords.getEndTime() > duration) {
                endTime = duration;
            } else {
                endTime = utteranceWithWords.getEndTime();
            }
            infoStickerParams.setEndTime(endTime);
            infoStickerParams.setSubtitleStyle(C713850Rsa.LIZ(new C713850Rsa(null, null, null, null, null, null, null, null, 1023), null, null, null, null, null, null, utteranceWithWords.getText(), Float.valueOf(utteranceWithWords.getInitWidth()), Float.valueOf(utteranceWithWords.getInitHeight()), NitaOptAB.OPEN_ALL));
            arrayList.add(infoStickerParams);
        }
        return LJIILLIIL(str).LJIILJJIL(arrayList);
    }

    @Override // X.InterfaceC732810Si4
    public final Pair<C733290Siq, InfoStickerBizModel> LJFF(InfiniInfoSticker sticker, String packUuid) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILLIIL = LJIILLIIL(packUuid);
        String stickerUuid = sticker.getStickerUuid();
        if (stickerUuid != null && stickerUuid.length() != 0) {
            Intrinsics.checkNotNull(stickerUuid);
            BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILLIIL.LJIJI(stickerUuid);
            if (baseStickerParamsLJIJI instanceof InfoStickerParams) {
                sticker.setParams((InfoStickerParams) baseStickerParamsLJIJI);
            }
        }
        float x = sticker.getX();
        float y = sticker.getY();
        float scale = sticker.getScale();
        float f = -sticker.getRotation();
        float x2 = sticker.getParams().getX();
        float y2 = sticker.getParams().getY();
        int layer = sticker.getLayer();
        int subLayer = sticker.getSubLayer();
        InfiniStickerUIConfig config = sticker.getConfig();
        if (config != null) {
            strLIZ = config.LIZ();
        } else {
            strLIZ = null;
        }
        C733290Siq c733290Siq = new C733290Siq(x, y, x2, y2, 0.0f, 0.0f, 0.0f, f, scale, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, layer, subLayer, false, false, false, false, false, false, false, false, false, false, false, false, strLIZ, null, false, 0L, false, false, false, false, 0, 2147090032, 2047);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        if (stickerUuid != null) {
            infoStickerBizModel.setStickerUuid(stickerUuid);
        }
        infoStickerBizModel.setDynamicSticker(sticker.isDynamicSticker());
        String path = sticker.getParams().getPath();
        String str = "";
        if (path == null) {
            path = "";
        }
        infoStickerBizModel.setPath(path);
        String stickerId = sticker.getStickerId();
        if (stickerId != null) {
            str = stickerId;
        }
        infoStickerBizModel.setStickerId(str);
        infoStickerBizModel.setInfoStickerType(0);
        infoStickerBizModel.setSubLayer(sticker.getSubLayer());
        return TuplesKt.to(c733290Siq, infoStickerBizModel);
    }

    @Override // X.InterfaceC732810Si4
    public final void LJII(String str, List stickers) {
        Intrinsics.checkNotNullParameter(stickers, "stickers");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILLIIL = LJIILLIIL(str);
        InfoStickerModel infoStickerModel = LJIIZILJ(str).getData().getStickerData().getInfoStickerModel();
        ArrayList arrayList = new ArrayList();
        Iterator it = stickers.iterator();
        while (it.hasNext()) {
            StickerItemModel stickerItemModel = (StickerItemModel) it.next();
            String uuid = stickerItemModel.uuid;
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILLIIL.LJIJI(uuid);
            boolean z = baseStickerParamsLJIJI instanceof InfoStickerParams;
            if (z) {
                InfoStickerParams infoStickerParams = (InfoStickerParams) baseStickerParamsLJIJI;
                if (infoStickerParams != null) {
                    infoStickerParams.setX(stickerItemModel.currentOffsetX);
                    infoStickerParams.setY(stickerItemModel.currentOffsetY);
                    infoStickerParams.setLayer(stickerItemModel.layerWeight + 50000);
                    infoStickerParams.setScale(infoStickerParams.getScale() * stickerItemModel.scale);
                    infoStickerParams.setRotation(-stickerItemModel.rotateAngle);
                    infoStickerParams.setStartTime(stickerItemModel.startTime);
                    infoStickerParams.setEndTime(stickerItemModel.endTime);
                    Integer numValueOf = null;
                    Integer numValueOf2 = null;
                    Integer numValueOf3 = null;
                    String str2 = null;
                    String str3 = null;
                    String str4 = null;
                    C713850Rsa c713850Rsa = new C713850Rsa(null, null, null, null, null, null, null, null, 1023);
                    if (infoStickerModel != null) {
                        str3 = infoStickerModel.mFontType;
                        str2 = infoStickerModel.mFontId;
                        str4 = infoStickerModel.mFontPath;
                        numValueOf = Integer.valueOf(infoStickerModel.mColor);
                        numValueOf2 = Integer.valueOf(infoStickerModel.mBgMode);
                        numValueOf3 = Integer.valueOf(infoStickerModel.mAlign);
                    }
                    String str5 = str3;
                    String str6 = str2;
                    infoStickerParams.setSubtitleStyle(C713850Rsa.LIZ(c713850Rsa, numValueOf, numValueOf2, numValueOf3, str6, str5, str4, stickerItemModel.getText(), Float.valueOf(stickerItemModel.initWidth), Float.valueOf(stickerItemModel.initHeight), 1));
                }
                if (z && baseStickerParamsLJIJI != null) {
                    arrayList.add(baseStickerParamsLJIJI);
                }
            }
        }
        iNLEStickerEditorRuntimeLJIILLIIL.updateList(arrayList);
    }

    @Override // X.InterfaceC732810Si4
    public final Pair<C733290Siq, InfoStickerBizModel> LJIIJ(InfiniImageSticker sticker, String packUuid) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILLIIL = LJIILLIIL(packUuid);
        String stickerUuid = sticker.getStickerUuid();
        if (stickerUuid != null && stickerUuid.length() != 0) {
            Intrinsics.checkNotNull(stickerUuid);
            BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILLIIL.LJIJI(stickerUuid);
            if (baseStickerParamsLJIJI instanceof ImageStickerParams) {
                sticker.setParams((ImageStickerParams) baseStickerParamsLJIJI);
            }
        }
        float x = sticker.getX();
        float y = sticker.getY();
        float scale = sticker.getScale();
        C733290Siq c733290Siq = new C733290Siq(x, y, 0.0f, 0.0f, sticker.getParams().b, sticker.getParams().c, 0.0f, -sticker.getRotation(), scale, 0.0f, 0.0f, 0.0f, 0, 0, 0, 0, 0, sticker.getLayer(), sticker.getSubLayer(), false, false, false, false, false, false, false, false, false, false, false, false, null, null, false, 0L, false, false, false, false, 0, -393652, 2047);
        InfoStickerBizModel infoStickerBizModel = new InfoStickerBizModel();
        if (stickerUuid != null) {
            infoStickerBizModel.setStickerUuid(stickerUuid);
        }
        infoStickerBizModel.setDynamicSticker(sticker.isDynamicSticker());
        String filePath = sticker.getFilePath();
        String str = "";
        if (filePath == null) {
            filePath = "";
        }
        infoStickerBizModel.setPath(filePath);
        String stickerId = sticker.getStickerId();
        if (stickerId != null) {
            str = stickerId;
        }
        infoStickerBizModel.setStickerId(str);
        infoStickerBizModel.setInfoStickerType(11);
        infoStickerBizModel.setSubLayer(sticker.getSubLayer());
        return TuplesKt.to(c733290Siq, infoStickerBizModel);
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIILJJIL(StickerItemModel model, String packUuid) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        String[] strArr = new String[5];
        String str = model.extra;
        if (str == null) {
            str = "";
        }
        strArr[0] = str;
        String str2 = model.extra2;
        if (str2 == null) {
            str2 = "";
        }
        strArr[1] = str2;
        String str3 = model.extra3;
        if (str3 == null) {
            str3 = "";
        }
        strArr[2] = str3;
        strArr[3] = "";
        strArr[4] = C0S1S.LIZ(model);
        if (TextUtils.isEmpty(model.uuid)) {
            InfoStickerParams infoStickerParams = new InfoStickerParams(BaseStickerParams.Type.INFO);
            infoStickerParams.setPath(model.path);
            infoStickerParams.setStickerId(model.stickerId);
            infoStickerParams.setParams(strArr);
            if (model.isPin() && FileUtils.LIZJ(model.pinAlgorithmFile)) {
                infoStickerParams.setPinFile(model.pinAlgorithmFile);
            } else {
                infoStickerParams.setRotation(-model.rotateAngle);
                infoStickerParams.setScale(model.scale);
                infoStickerParams.setX(model.currentOffsetX);
                infoStickerParams.setY(model.currentOffsetY);
            }
            infoStickerParams.setStartTime(model.startTime);
            infoStickerParams.setEndTime(model.endTime);
            infoStickerParams.setLayer(model.layerWeight);
            infoStickerParams.setUseNewEffectProtocol(C0S4U.LIZ(LJIIZILJ(packUuid).getCreationData()));
            model.uuid = LJIILLIIL(packUuid).n5(infoStickerParams);
        }
        return model.uuid;
    }

    @Override // X.InterfaceC732810Si4
    public final String X5(StickerItemModel sticker, String packUuid) {
        boolean zIsToday;
        String str = ProfileManager.VERSION;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILLIIL = LJIILLIIL(packUuid);
        String strLIZ = C0S1S.LIZ(sticker);
        InfoStickerParams infoStickerParams = new InfoStickerParams(BaseStickerParams.Type.INFO);
        infoStickerParams.setPath(sticker.path);
        infoStickerParams.setStickerId(sticker.stickerId);
        String str2 = "";
        if (sticker.type == 14 && !TextUtils.isEmpty(sticker.extra)) {
            try {
                String str3 = sticker.extra;
                Intrinsics.checkNotNull(str3);
                zIsToday = DateUtils.isToday(Long.parseLong(str3) * 1000);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.del.inf29", "aani1sti", "java/lang/Exception", ProfileManager.VERSION);
                zIsToday = false;
            }
            String[] strArr = new String[5];
            String str4 = sticker.extra;
            Intrinsics.checkNotNull(str4);
            strArr[0] = str4;
            if (!zIsToday) {
                str = "0";
            }
            strArr[1] = str;
            String str5 = sticker.extra3;
            if (str5 == null) {
                str5 = "";
            }
            strArr[2] = str5;
            strArr[3] = "";
            strArr[4] = strLIZ;
            infoStickerParams.setParams(strArr);
        } else {
            String[] strArr2 = new String[5];
            String str6 = sticker.extra;
            if (str6 == null) {
                str6 = "";
            }
            strArr2[0] = str6;
            String str7 = sticker.extra2;
            if (str7 == null) {
                str7 = "";
            }
            strArr2[1] = str7;
            String str8 = sticker.extra3;
            if (str8 == null) {
                str8 = "";
            }
            strArr2[2] = str8;
            strArr2[3] = "";
            strArr2[4] = strLIZ;
            infoStickerParams.setParams(strArr2);
        }
        String str9 = sticker.inPath;
        if (str9 != null) {
            C713800RsV c713800RsV = new C713800RsV();
            c713800RsV.LIZ = sticker.isAnimationLoop;
            c713800RsV.LIZIZ = str9;
            c713800RsV.LIZJ = Integer.valueOf(sticker.inDuration);
            String str10 = sticker.outPath;
            if (str10 != null) {
                str2 = str10;
            }
            c713800RsV.LIZLLL = str2;
            c713800RsV.LJ = Integer.valueOf(sticker.outDuration);
            infoStickerParams.setAnimation(c713800RsV);
        }
        infoStickerParams.setUseNewEffectProtocol(C0S4U.LIZ(LJIIZILJ(packUuid).getCreationData()));
        if (TextUtils.isEmpty(sticker.uuid)) {
            return iNLEStickerEditorRuntimeLJIILLIIL.n5(infoStickerParams);
        }
        infoStickerParams.setUuid(sticker.uuid);
        iNLEStickerEditorRuntimeLJIILLIIL.j5(infoStickerParams);
        return sticker.uuid;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0041 A[PHI: r9
      0x0041: PHI (r9v1 java.util.List) = (r9v9 java.util.List), (r9v10 java.util.List) binds: [B:3:0x001f, B:12:0x0047] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.InterfaceC732810Si4
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(long r15, java.lang.String r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0S1B.LIZLLL(long, java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIILIIL(StickerItemModel model, String str, boolean z) {
        String[] strArrLIZJ;
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(model, "model");
        InterfaceC741680SwN interfaceC741680SwNLJIIZILJ = LJIIZILJ(str);
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = interfaceC741680SwNLJIIZILJ.getEditor().LJIILJJIL();
        if (TextUtils.isEmpty(model.uuid)) {
            String str2 = model.extra;
            int i = 1;
            String[] strArr = null;
            if (str2 != null && StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) "MusicForwardingProtocol", false, 2, (Object) null) && (strArrLIZJ = DspBaseHelper.LJIIJ().getMusicForwardingProtocolHelper().LIZJ(str2)) != null) {
                int i2 = 3;
                if (strArrLIZJ.length >= 3) {
                    try {
                        StylePart stylePart = (StylePart) GsonUtil.fromJson(strArrLIZJ[2], StylePart.class);
                        String str3 = model.mLyricInfo;
                        if (str3 != null && StringsKt__StringsKt.contains$default((CharSequence) str3, (CharSequence) "krcContent", false, 2, (Object) null)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        if (!z2) {
                            String str4 = model.mLyricInfo;
                            if (str4 != null && StringsKt__StringsKt.contains$default((CharSequence) str4, (CharSequence) MiPushMessage.KEY_CONTENT, false, 2, (Object) null)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                            if (z3) {
                                i2 = 2;
                            } else {
                                i2 = 1;
                            }
                        }
                        stylePart.setLyricsType(i2);
                        String json = GsonUtil.toJson(stylePart);
                        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
                        strArrLIZJ[2] = json;
                        model.extra = GsonUtil.toJson(strArrLIZJ);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.inf.st.del.inf29", "res7lyrstitnle", "java/lang/Exception", ProfileManager.VERSION);
                        String string = e.toString();
                        CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                        EnsureManager.ensureNotReachHere(e, string);
                    }
                }
                strArr = strArrLIZJ;
            }
            C713830RsY c713830RsY = new C713830RsY(strArr, i);
            c713830RsY.a = model.path;
            model.uuid = iNLEStickerEditorRuntimeLJIILJJIL.Q4(c713830RsY);
            c713830RsY.setRotation(-model.rotateAngle);
            c713830RsY.setScale(model.scale);
            String uuid = model.uuid;
            Intrinsics.checkNotNullExpressionValue(uuid, "uuid");
            float[] fArrLIZ = C0S4L.LIZ(interfaceC741680SwNLJIIZILJ, uuid);
            float f = (fArrLIZ[0] + fArrLIZ[2]) / 2;
            model.currentOffsetX = f;
            c713830RsY.setX(f);
            c713830RsY.setY(model.currentOffsetY);
            c713830RsY.setStartTime(model.startTime);
            if (!z) {
                c713830RsY.setEndTime(model.endTime);
            }
            c713830RsY.setLayer(model.layerWeight);
            c713830RsY.e = Integer.valueOf(model.mLyricStartTime);
            c713830RsY.d = model.mLyricInfo;
            long j = model.mLyricStartTime;
            c713830RsY.j = j;
            c713830RsY.k = j + LJIILL(str).LJIIJ().getDuration();
            c713830RsY.i = model.mLyricMusicLoop;
            c713830RsY.setStartTime(model.mLyricInPoint);
            MusicParams music = LJIILL(str).LJIIJJI().getMusic();
            if (music != null) {
                c713830RsY.h = music.LJ;
            }
            if (!TextUtils.isEmpty(model.mLyricFontPath)) {
                c713830RsY.f = model.mLyricFontPath;
            }
            c713830RsY.g = Integer.valueOf(model.mLyricColor);
            iNLEStickerEditorRuntimeLJIILJJIL.j5(c713830RsY);
        } else {
            String uuid2 = model.uuid;
            Intrinsics.checkNotNullExpressionValue(uuid2, "uuid");
            boolean z4 = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(uuid2) instanceof C713830RsY;
        }
        return model.uuid;
    }

    @Override // X.InterfaceC732810Si4
    public final void LJIIL(int i, long j, TextStickerModel data, String str) {
        Intrinsics.checkNotNullParameter(data, "data");
        PackEditorRuntime packEditorRuntimeLJIILL = LJIILL(str);
        AudioParams audioParams = packEditorRuntimeLJIILL.LJIIJJI().get(data.getNleAudioTrackUuid());
        if (audioParams != null) {
            packEditorRuntimeLJIILL.LJIIJJI().LJJJLZIJ(audioParams);
            audioParams.LJFF = 0L;
            audioParams.LJI = data.getAudioTrackDuration();
            audioParams.LJII = i;
            audioParams.LJIIIIZZ = Math.min(i + data.getAudioTrackDuration(), j);
            packEditorRuntimeLJIILL.LJIIJJI().LLILLJJLI(audioParams, true, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Old uuid: ");
            sb.append(data.getNleAudioTrackUuid());
            sb.append(" new uuid: ");
            sb.append(audioParams.LJ);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            String str2 = audioParams.LJ;
            if (str2 != null) {
                data.setNleAudioTrackUuid(str2);
            }
        }
    }

    @Override // X.InterfaceC732810Si4
    public final void LJ(int i, int i2, long j, boolean z, TextTemplateStickerModel data, String str) {
        AudioParams audioParams;
        Intrinsics.checkNotNullParameter(data, "data");
        PackEditorRuntime packEditorRuntimeLJIILL = LJIILL(str);
        BaseStickerParams baseStickerParamsLJIJI = packEditorRuntimeLJIILL.LJIILJJIL().LJIJI(data.getUuid());
        if (baseStickerParamsLJIJI != null) {
            baseStickerParamsLJIJI.setStartTime(i);
            baseStickerParamsLJIJI.setEndTime(i2);
            packEditorRuntimeLJIILL.LJIILJJIL().j5(baseStickerParamsLJIJI);
        }
        if (z && (audioParams = packEditorRuntimeLJIILL.LJIIJJI().get(data.getNleAudioTrackUuid())) != null) {
            packEditorRuntimeLJIILL.LJIIJJI().LJJJLZIJ(audioParams);
            audioParams.LJFF = 0L;
            audioParams.LJI = data.getAudioTrackDuration();
            audioParams.LJII = i;
            audioParams.LJIIIIZZ = Math.min(i + data.getAudioTrackDuration(), j);
            packEditorRuntimeLJIILL.LJIIJJI().LLILLJJLI(audioParams, true, false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Old uuid: ");
            sb.append(data.getNleAudioTrackUuid());
            sb.append(" new uuid: ");
            sb.append(audioParams.LJ);
            C737430SpW.LIZ(StringBuilderCache.release(sb));
            String str2 = audioParams.LJ;
            if (str2 != null) {
                data.setNleAudioTrackUuid(str2);
            }
        }
    }

    @Override // X.InterfaceC732810Si4
    public final String LJIIIZ(String voicePath, long j, long j2, long j3, float f, String str, String str2) {
        Intrinsics.checkNotNullParameter(voicePath, "voicePath");
        AudioParams audioParams = new AudioParams(AudioParams.Type.TEXT_SPEAK);
        audioParams.LIZJ = voicePath;
        audioParams.LJFF = 0L;
        audioParams.LJI = j;
        audioParams.LJII = j2;
        audioParams.LJIIIIZZ = j3;
        audioParams.LJIIIZ = f;
        audioParams.LJIIL = str2;
        LJIILL(str).LJIIJJI().LLILLJJLI(audioParams, true, false);
        return audioParams.LJ;
    }
}
