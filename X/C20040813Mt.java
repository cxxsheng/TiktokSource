package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.aweme.simkit.impl.superresolution.SuperResolutionStrategyV2;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.MetaInfo;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import com.ss.android.ugc.playerkit.simapicommon.model.SimQualityEnhancement;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13Mt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20040813Mt {
    public static final C20040713Ms LIZ = new InterfaceC20040613Mr() { // from class: X.13Ms
        public InterfaceC20040613Mr LIZ;

        {
            LJ();
        }

        @Override // X.InterfaceC20040613Mr
        public final boolean LIZLLL() {
            if (this.LIZ != null) {
                return true;
            }
            return false;
        }

        @Override // X.InterfaceC20040613Mr
        public final void releaseTextureRender() {
            InterfaceC20040613Mr interfaceC20040613Mr = this.LIZ;
            if (interfaceC20040613Mr == null) {
                return;
            }
            interfaceC20040613Mr.releaseTextureRender();
        }

        public final void LJ() {
            C20041013Mv superResolutionStrategyConfigV2 = C01VX.LIZ().getConfig().getCommonConfig().getSuperResolutionStrategyConfigV2();
            if (superResolutionStrategyConfigV2 != null) {
                if (PlayerSettingCenter.getSrRefactor()) {
                    this.LIZ = new InterfaceC20040613Mr() { // from class: X.13Ml
                        public final C640170Ox2 LIZ = new C640170Ox2();

                        @Override // X.InterfaceC20040613Mr
                        public final /* synthetic */ boolean LIZLLL() {
                            return false;
                        }

                        @Override // X.InterfaceC20040613Mr
                        public final void releaseTextureRender() {
                            ISimPlayerService.Companion.get().releaseTextureRender();
                            System.currentTimeMillis();
                        }

                        @Override // X.InterfaceC20040613Mr
                        public final void LIZIZ(SimVideoUrlModel simVideoUrlModel, C13O1 c13o1, boolean z) {
                            String sourceId;
                            SimBitRate simBitRate;
                            boolean z2;
                            boolean z3;
                            boolean z4;
                            boolean z5;
                            SimQualityEnhancement videoQualityEnhancement;
                            int srScale;
                            int srSharpness;
                            int srCheckResult;
                            int sharpenCheckResult;
                            SimQualityEnhancement videoQualityEnhancement2;
                            boolean z6;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("ensureEnhancement sourceId = ");
                            C13O1 c13o12 = null;
                            if (simVideoUrlModel != null) {
                                sourceId = simVideoUrlModel.getSourceId();
                            } else {
                                sourceId = null;
                            }
                            sb.append(sourceId);
                            sb.append(", isDash = ");
                            sb.append(z);
                            sb.append(", bitrate = ");
                            sb.append(c13o1);
                            StringBuilderCache.release(sb);
                            if (simVideoUrlModel == null || c13o1 == null || c13o1.a == null || TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
                                return;
                            }
                            int iLIZ = C13NU.LIZ(c13o1.a.getQualityType(), c13o1.a.getVideoWidth(), c13o1.a.getVideoHeight(), c13o1.a.getGearName());
                            C13NO c13no = c13o1.a;
                            if (c13no instanceof SimBitRate) {
                                Intrinsics.checkNotNull(c13no, "null cannot be cast to non-null type com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate");
                                simBitRate = (SimBitRate) c13no;
                            } else {
                                simBitRate = new SimBitRate();
                                simBitRate.setBitRate(c13o1.getBitRate());
                                simBitRate.setGearName(c13o1.getGearName());
                                simBitRate.setQualityType(c13o1.getQualityType());
                                simBitRate.setCodecType(c13o1.isBytevc1());
                                simBitRate.setFps(c13o1.getFps());
                                simBitRate.setHdrType(c13o1.getHdrType());
                                simBitRate.setHdrBit(c13o1.getHdrBit());
                            }
                            boolean z7 = true;
                            List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(simBitRate);
                            if (PlayerSettingCenter.getNativeSuperResolutionCheck()) {
                                int superResolutionCacheExpireDur = PlayerSettingCenter.getSuperResolutionCacheExpireDur();
                                if (superResolutionCacheExpireDur > 0 && !TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
                                    C640170Ox2 c640170Ox2 = this.LIZ;
                                    String sourceId2 = simVideoUrlModel.getSourceId();
                                    Intrinsics.checkNotNullExpressionValue(sourceId2, "getSourceId(...)");
                                    int bitRate = c13o1.getBitRate();
                                    c640170Ox2.getClass();
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append(sourceId2);
                                    sb2.append(',');
                                    sb2.append(bitRate);
                                    C20040113Mm c20040113Mm = c640170Ox2.LIZ.get(StringBuilderCache.release(sb2));
                                    if (c20040113Mm != null) {
                                        if (System.currentTimeMillis() - c20040113Mm.LJI < superResolutionCacheExpireDur) {
                                            c13o1.g = c20040113Mm.LIZ;
                                            c13o1.j = c20040113Mm.LIZIZ;
                                            c13o1.i = c20040113Mm.LIZJ;
                                            c13o1.f4087m = c20040113Mm.LIZLLL;
                                            c13o1.o = c20040113Mm.LJ;
                                            c13o1.h = c20040113Mm.LJFF;
                                            return;
                                        }
                                        simVideoUrlModel.getSourceId();
                                        c20040113Mm.toString();
                                    }
                                }
                                C0IOH c0iohLIZ = C20050513Qm.LIZ(simVideoUrlModel, listMutableListOf, null);
                                if (c0iohLIZ == null) {
                                    return;
                                }
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.put("selected_bitrate", Integer.valueOf(simBitRate.getBitRate()));
                                C0IKX c0ikx = C0IKW.LIZ;
                                C0IOS c0ios = C0IOV.LIZ;
                                c0ios.getClass();
                                TTVideoEngineLog.i("VCStrategy", "[GearStrategy]GearStrategy called ensureQualityEnhancement");
                                String strEnsureQualityEnhancement = c0ios.LJIIIZ().ensureQualityEnhancement(c0iohLIZ.LIZIZ(), C0IOS.LIZJ(linkedHashMap));
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("[GearStrategy]ensureQualityEnhancement result = ");
                                sb3.append(strEnsureQualityEnhancement);
                                TTVideoEngineLog.i("VCStrategy", StringBuilderCache.release(sb3));
                                if (!TextUtils.isEmpty(strEnsureQualityEnhancement)) {
                                    c13o12 = c13o1;
                                }
                                if (c13o12 != null) {
                                    JSONObject jSONObject = new JSONObject(strEnsureQualityEnhancement);
                                    int iOptInt = jSONObject.optInt("gear_sharpen", 30);
                                    int iOptInt2 = jSONObject.optInt("gear_sr", 30);
                                    int iOptInt3 = jSONObject.optInt("general_sharpen", 100);
                                    int iOptInt4 = jSONObject.optInt("general_sr", 100);
                                    int iOptInt5 = jSONObject.optInt("srScale", -1);
                                    int iOptInt6 = jSONObject.optInt("srSharpeness", -1);
                                    int iOptInt7 = jSONObject.optInt("type", -1);
                                    if (iOptInt7 == 1 && iOptInt2 == 100) {
                                        z6 = true;
                                    } else {
                                        z6 = false;
                                    }
                                    c13o12.g = z6;
                                    if (iOptInt7 != 2 || iOptInt != 100) {
                                        z7 = false;
                                    }
                                    c13o12.j = z7;
                                    if (iOptInt4 != 100) {
                                        iOptInt2 = iOptInt4;
                                    }
                                    c13o12.i = iOptInt2;
                                    if (iOptInt3 != 100) {
                                        iOptInt = iOptInt3;
                                    }
                                    c13o12.f4087m = iOptInt;
                                    c13o12.o = iOptInt5;
                                    c13o12.h = iOptInt6;
                                    if (PlayerSettingCenter.getSuperResolutionCacheExpireDur() > 0 && !TextUtils.isEmpty(simVideoUrlModel.getSourceId())) {
                                        C20040113Mm c20040113Mm2 = new C20040113Mm(System.currentTimeMillis(), c13o12.i, c13o12.f4087m, c13o12.o, c13o12.h, c13o12.g, c13o12.j);
                                        C640170Ox2 c640170Ox22 = this.LIZ;
                                        String sourceId3 = simVideoUrlModel.getSourceId();
                                        Intrinsics.checkNotNullExpressionValue(sourceId3, "getSourceId(...)");
                                        c640170Ox22.LIZ(sourceId3, c13o12.getBitRate(), c20040113Mm2);
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("native ensureEnhancement sourceId = ");
                                        sb4.append(simVideoUrlModel.getSourceId());
                                        sb4.append(", bitrate:,");
                                        sb4.append(c13o12.getBitRate());
                                        sb4.append("put cached result: ");
                                        sb4.append(c20040113Mm2);
                                        StringBuilderCache.release(sb4);
                                    }
                                }
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("native ensureEnhancement sourceId = ");
                                sb5.append(simVideoUrlModel.getSourceId());
                                sb5.append(", result = ");
                                sb5.append(strEnsureQualityEnhancement);
                                sb5.append(", selectedBitrate = ");
                                sb5.append(c13o1);
                                StringBuilderCache.release(sb5);
                                return;
                            }
                            String sourceId4 = simVideoUrlModel.getSourceId();
                            Intrinsics.checkNotNullExpressionValue(sourceId4, "getSourceId(...)");
                            C20038913Ma c20038913Ma = new C20038913Ma(sourceId4, listMutableListOf, simVideoUrlModel, null, z);
                            C20039213Md c20039213Md = new C20039213Md();
                            boolean z8 = c13o1.g;
                            if (iLIZ < 1080) {
                                z2 = true;
                            } else {
                                z2 = false;
                            }
                            if (z2 & z8) {
                                c20039213Md.LIZ(new C13MQ());
                                c20039213Md.LIZ(new C13MN());
                            } else {
                                if (iLIZ >= 1080) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                if (z8 & z3) {
                                    c20039213Md.LIZ(new C13MQ());
                                    c20039213Md.LIZ(new C13MN());
                                    c20039213Md.LIZ(new C13MP());
                                    c20039213Md.LIZ(new C13MX(1));
                                } else {
                                    boolean z9 = c13o1.j;
                                    if (iLIZ < 1080) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z4 & z9) {
                                        c20039213Md.LIZ(new C13MO());
                                    } else {
                                        if (iLIZ >= 1080) {
                                            z5 = true;
                                        } else {
                                            z5 = false;
                                        }
                                        if (z9 & z5) {
                                            c20039213Md.LIZ(new C13MO());
                                            c20039213Md.LIZ(new C13MX(2));
                                        } else if (c13o1.i != 100) {
                                            c20039213Md.LIZ(new C13MQ());
                                            c20039213Md.LIZ(new C13MN());
                                            c20039213Md.LIZ(new C13MW(1));
                                            c20039213Md.LIZ(new C13MP());
                                            c20039213Md.LIZ(new C13MX(1));
                                            c20039213Md.LIZ(new C13MO());
                                            c20039213Md.LIZ(new C13MW(2));
                                            c20039213Md.LIZ(new C13MX(2));
                                        }
                                    }
                                }
                            }
                            C13MZ c13mz = (C13MZ) c20039213Md.LIZIZ(c20038913Ma);
                            Iterator<T> it = c13mz.LIZIZ.iterator();
                            while (it.hasNext()) {
                                it.next();
                            }
                            if (c13mz.LIZIZ.isEmpty()) {
                                return;
                            }
                            SimBitRate simBitRate2 = c13mz.LIZIZ.get(0);
                            if (c13mz.LIZJ == 100 && (videoQualityEnhancement2 = simBitRate2.getVideoQualityEnhancement()) != null && videoQualityEnhancement2.getType() == 1) {
                                c13o1.g = true;
                            } else if (c13mz.LIZLLL == 100 && (videoQualityEnhancement = simBitRate2.getVideoQualityEnhancement()) != null && videoQualityEnhancement.getType() == 2) {
                                c13o1.j = true;
                            }
                            SimBitRate simBitRate3 = simBitRate2;
                            SimQualityEnhancement videoQualityEnhancement3 = simBitRate3.getVideoQualityEnhancement();
                            if (videoQualityEnhancement3 != null) {
                                srScale = videoQualityEnhancement3.getSrScale();
                            } else {
                                srScale = -1;
                            }
                            c13o1.o = srScale;
                            SimQualityEnhancement videoQualityEnhancement4 = simBitRate3.getVideoQualityEnhancement();
                            if (videoQualityEnhancement4 != null) {
                                srSharpness = videoQualityEnhancement4.getSrSharpness();
                            } else {
                                srSharpness = -1;
                            }
                            c13o1.h = srSharpness;
                            SimQualityEnhancement videoQualityEnhancement5 = simBitRate3.getVideoQualityEnhancement();
                            if (videoQualityEnhancement5 != null) {
                                srCheckResult = videoQualityEnhancement5.getSrCheckResult();
                            } else {
                                srCheckResult = c13mz.LIZJ;
                            }
                            c13o1.i = srCheckResult;
                            SimQualityEnhancement videoQualityEnhancement6 = simBitRate3.getVideoQualityEnhancement();
                            if (videoQualityEnhancement6 != null) {
                                sharpenCheckResult = videoQualityEnhancement6.getSharpenCheckResult();
                            } else {
                                sharpenCheckResult = c13mz.LIZLLL;
                            }
                            c13o1.f4087m = sharpenCheckResult;
                        }

                        @Override // X.InterfaceC20040613Mr
                        public final C13O1 LIZ(SimVideoUrlModel vm, List<? extends SimBitRate> brList, C13OM c13om, int i, boolean z, InterfaceC20040213Mn bitrateSelectorListener) {
                            Float f;
                            C13O1 c13o1LIZIZ;
                            InterfaceC20039513Mg interfaceC20039513Mg;
                            SimQualityEnhancement videoQualityEnhancement;
                            int srCheckResult;
                            int sharpenCheckResult;
                            int srScale;
                            SimQualityEnhancement videoQualityEnhancement2;
                            Intrinsics.checkNotNullParameter(vm, "vm");
                            Intrinsics.checkNotNullParameter(brList, "brList");
                            Intrinsics.checkNotNullParameter(bitrateSelectorListener, "bitrateSelectorListener");
                            if (TextUtils.isEmpty(vm.getSourceId())) {
                                return null;
                            }
                            if (PlayerSettingCenter.getNativeSuperResolutionCheck() && PlayerSettingCenter.getNativeUseEnhancement()) {
                                c13o1LIZIZ = ((C13OB) bitrateSelectorListener).LIZIZ(vm, brList, c13om, null, i, z, true);
                                if (c13o1LIZIZ == null || c13o1LIZIZ.a == null) {
                                    return null;
                                }
                                if (PlayerSettingCenter.getSuperResolutionCacheExpireDur() > 0 && !TextUtils.isEmpty(vm.getSourceId())) {
                                    C20040113Mm c20040113Mm = new C20040113Mm(System.currentTimeMillis(), c13o1LIZIZ.i, c13o1LIZIZ.f4087m, c13o1LIZIZ.o, c13o1LIZIZ.h, c13o1LIZIZ.g, c13o1LIZIZ.j);
                                    C640170Ox2 c640170Ox2 = this.LIZ;
                                    String sourceId = vm.getSourceId();
                                    Intrinsics.checkNotNullExpressionValue(sourceId, "getSourceId(...)");
                                    c640170Ox2.LIZ(sourceId, c13o1LIZIZ.getBitRate(), c20040113Mm);
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("native checkSrWithBrSelect sourceId = ");
                                    sb.append(vm.getSourceId());
                                    sb.append(", bitrate: ");
                                    sb.append(c13o1LIZIZ.getBitRate());
                                    sb.append(" put cached result: ");
                                    sb.append(c20040113Mm);
                                    StringBuilderCache.release(sb);
                                }
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("native checkSrWithBrSelect(all) sourceId = ");
                                sb2.append(vm.getSourceId());
                                sb2.append(", selectedBitrate = ");
                                sb2.append(c13o1LIZIZ);
                                StringBuilderCache.release(sb2);
                            } else {
                                float fOptDouble = 0.0f;
                                if (PlayerSettingCenter.getReduceBitrateConfig().LJIIIIZZ()) {
                                    double dLJII = PlayerKitUtils.LJII(vm);
                                    if (dLJII > PlayerSettingCenter.getReduceBitrateConfig().LIZ()) {
                                        fOptDouble = 2.0f;
                                    } else if (dLJII > PlayerSettingCenter.getReduceBitrateConfig().LIZIZ()) {
                                        fOptDouble = 1.0f;
                                    }
                                } else {
                                    String sourceId2 = vm.getSourceId();
                                    if (!TextUtils.isEmpty(sourceId2) && (f = PlayerKitUtils.LIZIZ.get(sourceId2)) != null) {
                                        fOptDouble = f.floatValue();
                                    } else {
                                        if (!TextUtils.isEmpty(vm.getMeta())) {
                                            try {
                                                JSONObject json = MetaInfo.from(vm.getMeta()).getJson();
                                                if (json != null) {
                                                    fOptDouble = (float) json.optDouble("sr_score", 0.0d);
                                                }
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.a.u.pla3.pla54", "pavisrcat", "java/lang/Exception", ProfileManager.VERSION);
                                            }
                                        }
                                        if (!TextUtils.isEmpty(sourceId2)) {
                                            PlayerKitUtils.LIZIZ.put(sourceId2, Float.valueOf(fOptDouble));
                                        }
                                    }
                                }
                                if (fOptDouble <= PlayerSettingCenter.getReduceBitrateConfig().LIZJ()) {
                                    return null;
                                }
                                C20039213Md c20039213Md = new C20039213Md();
                                c20039213Md.LIZ(new C13MQ());
                                c20039213Md.LIZ(new C13MN());
                                c20039213Md.LIZ(new C13MW(1));
                                c20039213Md.LIZ(new C13MP());
                                c20039213Md.LIZ(new C13MX(1));
                                c20039213Md.LIZ(new C13MO());
                                c20039213Md.LIZ(new C13MW(2));
                                c20039213Md.LIZ(new C13MX(2));
                                String sourceId3 = vm.getSourceId();
                                Intrinsics.checkNotNullExpressionValue(sourceId3, "getSourceId(...)");
                                C13MZ c13mz = (C13MZ) c20039213Md.LIZIZ(new C20038913Ma(sourceId3, brList, vm, c13om, z));
                                Iterator<T> it = c13mz.LIZIZ.iterator();
                                while (it.hasNext()) {
                                    it.next();
                                }
                                if (PlayerSettingCenter.getNativeUseEnhancement()) {
                                    c13o1LIZIZ = ((C13OB) bitrateSelectorListener).LIZIZ(vm, brList, c13om, null, i, z, false);
                                    if (c13o1LIZIZ == null || c13o1LIZIZ.a == null) {
                                        return null;
                                    }
                                } else {
                                    c13o1LIZIZ = ((C13OB) bitrateSelectorListener).LIZIZ(vm, brList, c13om, null, i, z, false);
                                    if (c13o1LIZIZ == null || c13o1LIZIZ.a == null) {
                                        return null;
                                    }
                                    SessionManager.LJJIIZ.LJJII(vm.getSourceId(), (SimBitRate) c13o1LIZIZ.a);
                                    C13NO bitRate = c13o1LIZIZ.a;
                                    Intrinsics.checkNotNullExpressionValue(bitRate, "bitRate");
                                    int iLIZ = C13NU.LIZ(bitRate.getQualityType(), bitRate.getVideoWidth(), bitRate.getVideoHeight(), bitRate.getGearName());
                                    if (PlayerSettingCenter.getReduceBitrateConfig().LJI() && iLIZ == 1080) {
                                        interfaceC20039513Mg = new AbstractC20039813Mj() { // from class: X.13Mh
                                            @Override // X.AbstractC20039813Mj
                                            public final List<Integer> LIZIZ() {
                                                return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1080, 540, Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W)});
                                            }

                                            @Override // X.AbstractC20039813Mj
                                            public final C13NO LIZJ(C13NO originBitrate, float f2, List<? extends SimBitRate> bitrateLists) {
                                                SimQualityEnhancement videoQualityEnhancement3;
                                                Intrinsics.checkNotNullParameter(originBitrate, "originBitrate");
                                                Intrinsics.checkNotNullParameter(bitrateLists, "bitrateLists");
                                                SimBitRate simBitRate = null;
                                                for (SimBitRate simBitRate2 : bitrateLists) {
                                                    if (simBitRate == null && C20039313Me.LIZ(originBitrate, simBitRate2)) {
                                                        simBitRate = simBitRate2;
                                                    }
                                                    int iLIZ2 = C13NU.LIZ(simBitRate2.getQualityType(), simBitRate2.getVideoWidth(), simBitRate2.getVideoHeight(), simBitRate2.getGearName());
                                                    if (iLIZ2 != 540) {
                                                        if (iLIZ2 == 720 || iLIZ2 == 1080) {
                                                            SimQualityEnhancement videoQualityEnhancement4 = simBitRate2.getVideoQualityEnhancement();
                                                            if (videoQualityEnhancement4 != null && Integer.valueOf(videoQualityEnhancement4.getType()).equals(1)) {
                                                                StringBuilder sb3 = StringBuilderCache.get();
                                                                sb3.append("Origin1080Reducer reduceBitrate = { gearName = ");
                                                                sb3.append(simBitRate2.getGearName());
                                                                sb3.append(",urlKey = ");
                                                                sb3.append(simBitRate2.getUrlKey());
                                                                sb3.append('}');
                                                                StringBuilderCache.release(sb3);
                                                                return simBitRate2;
                                                            }
                                                        }
                                                    } else if (PlayerSettingCenter.getReduceBitrateConfig().LJFF() && Float.valueOf(f2).equals(2) && (videoQualityEnhancement3 = simBitRate2.getVideoQualityEnhancement()) != null && Integer.valueOf(videoQualityEnhancement3.getType()).equals(1)) {
                                                        StringBuilder sb32 = StringBuilderCache.get();
                                                        sb32.append("Origin1080Reducer reduceBitrate = { gearName = ");
                                                        sb32.append(simBitRate2.getGearName());
                                                        sb32.append(",urlKey = ");
                                                        sb32.append(simBitRate2.getUrlKey());
                                                        sb32.append('}');
                                                        StringBuilderCache.release(sb32);
                                                        return simBitRate2;
                                                    }
                                                }
                                                if (simBitRate != null) {
                                                    return simBitRate;
                                                }
                                                return originBitrate;
                                            }
                                        };
                                    } else if (PlayerSettingCenter.getReduceBitrateConfig().LJI() && iLIZ == 720) {
                                        interfaceC20039513Mg = new AbstractC20039813Mj() { // from class: X.13Mi
                                            @Override // X.AbstractC20039813Mj
                                            public final List<Integer> LIZIZ() {
                                                return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(OpenOptimizeTakePhotoMaxW.OPTION_W), 540});
                                            }

                                            /* JADX WARN: Removed duplicated region for block: B:52:0x0114  */
                                            /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
                                            /* JADX WARN: Removed duplicated region for block: B:61:0x0152  */
                                            @Override // X.AbstractC20039813Mj
                                            /*
                                                Code decompiled incorrectly, please refer to instructions dump.
                                                To view partially-correct add '--show-bad-code' argument
                                            */
                                            public final X.C13NO LIZJ(X.C13NO r11, float r12, java.util.List<? extends com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate> r13) {
                                                /*
                                                    Method dump skipped, instructions count: 382
                                                    To view this dump add '--comments-level debug' option
                                                */
                                                throw new UnsupportedOperationException("Method not decompiled: X.C20039713Mi.LIZJ(X.13NO, float, java.util.List):X.13NO");
                                            }
                                        };
                                    } else {
                                        interfaceC20039513Mg = new InterfaceC20039513Mg() { // from class: X.13Mf
                                            @Override // X.InterfaceC20039513Mg
                                            public final C13NO LIZ(C13NO originBitrate, float f2, List<? extends SimBitRate> brList2) {
                                                Intrinsics.checkNotNullParameter(originBitrate, "originBitrate");
                                                Intrinsics.checkNotNullParameter(brList2, "brList");
                                                for (SimBitRate simBitRate : brList2) {
                                                    if (simBitRate != null && C20039313Me.LIZ(originBitrate, simBitRate)) {
                                                        return simBitRate;
                                                    }
                                                }
                                                return originBitrate;
                                            }
                                        };
                                    }
                                    c13o1LIZIZ.a = interfaceC20039513Mg.LIZ(bitRate, fOptDouble, brList);
                                }
                                C13NO c13no = c13o1LIZIZ.a;
                                if (c13no instanceof SimBitRate) {
                                    if (c13mz.LIZJ == 100 && (videoQualityEnhancement2 = ((SimBitRate) c13no).getVideoQualityEnhancement()) != null && videoQualityEnhancement2.getType() == 1) {
                                        c13o1LIZIZ.g = true;
                                    } else if (c13mz.LIZLLL == 100 && (videoQualityEnhancement = ((SimBitRate) c13no).getVideoQualityEnhancement()) != null && videoQualityEnhancement.getType() == 2) {
                                        c13o1LIZIZ.j = true;
                                    }
                                    SimBitRate simBitRate = (SimBitRate) c13no;
                                    SimQualityEnhancement videoQualityEnhancement3 = simBitRate.getVideoQualityEnhancement();
                                    if (videoQualityEnhancement3 != null) {
                                        srCheckResult = videoQualityEnhancement3.getSrCheckResult();
                                    } else {
                                        srCheckResult = c13mz.LIZJ;
                                    }
                                    c13o1LIZIZ.i = srCheckResult;
                                    SimQualityEnhancement videoQualityEnhancement4 = simBitRate.getVideoQualityEnhancement();
                                    if (videoQualityEnhancement4 != null) {
                                        sharpenCheckResult = videoQualityEnhancement4.getSharpenCheckResult();
                                    } else {
                                        sharpenCheckResult = c13mz.LIZLLL;
                                    }
                                    c13o1LIZIZ.f4087m = sharpenCheckResult;
                                    SimQualityEnhancement videoQualityEnhancement5 = simBitRate.getVideoQualityEnhancement();
                                    int srSharpness = -1;
                                    if (videoQualityEnhancement5 != null) {
                                        srScale = videoQualityEnhancement5.getSrScale();
                                    } else {
                                        srScale = -1;
                                    }
                                    c13o1LIZIZ.o = srScale;
                                    SimQualityEnhancement videoQualityEnhancement6 = simBitRate.getVideoQualityEnhancement();
                                    if (videoQualityEnhancement6 != null) {
                                        srSharpness = videoQualityEnhancement6.getSrSharpness();
                                    }
                                    c13o1LIZIZ.h = srSharpness;
                                    return c13o1LIZIZ;
                                }
                            }
                            return c13o1LIZIZ;
                        }

                        @Override // X.InterfaceC20040613Mr
                        public final C20041113Mw LIZJ(String str, SimVideoUrlModel simVideoUrlModel, boolean z, long j, int i, String str2, float f, int i2, int i3, int i4, int i5) {
                            return new C20041113Mw();
                        }
                    };
                    return;
                }
                if (superResolutionStrategyConfigV2.LIZ < 0.0f) {
                    superResolutionStrategyConfigV2.LIZ = PlayerSettingCenter.INSTANCE.getSrBatteryPercentThresh();
                }
                if (superResolutionStrategyConfigV2.LIZ > 1.0f) {
                    return;
                }
                this.LIZ = new SuperResolutionStrategyV2();
            }
        }

        @Override // X.InterfaceC20040613Mr
        public final void LIZIZ(SimVideoUrlModel simVideoUrlModel, C13O1 c13o1, boolean z) {
            Integer numValueOf;
            InterfaceC20040613Mr interfaceC20040613Mr = this.LIZ;
            if (interfaceC20040613Mr == null) {
                return;
            }
            interfaceC20040613Mr.LIZIZ(simVideoUrlModel, c13o1, z);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ensureQualityEnhancement, preResolution = ");
            String sourceId = null;
            if (c13o1 != null) {
                numValueOf = Integer.valueOf(c13o1.i);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", sourceid = ");
            if (simVideoUrlModel != null) {
                sourceId = simVideoUrlModel.getSourceId();
            }
            sb.append(sourceId);
            StringBuilderCache.release(sb);
        }

        @Override // X.InterfaceC20040613Mr
        public final C13O1 LIZ(SimVideoUrlModel simVideoUrlModel, List<SimBitRate> list, C13OM c13om, int i, boolean z, InterfaceC20040213Mn interfaceC20040213Mn) {
            Integer numValueOf;
            InterfaceC20040613Mr interfaceC20040613Mr = this.LIZ;
            String sourceId = null;
            if (interfaceC20040613Mr == null) {
                return null;
            }
            C13O1 c13o1LIZ = interfaceC20040613Mr.LIZ(simVideoUrlModel, list, c13om, i, z, interfaceC20040213Mn);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkSrWithBrSelect, preResolution = ");
            if (c13o1LIZ != null) {
                numValueOf = Integer.valueOf(c13o1LIZ.i);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", sourceid = ");
            if (simVideoUrlModel != null) {
                sourceId = simVideoUrlModel.getSourceId();
            }
            sb.append(sourceId);
            StringBuilderCache.release(sb);
            return c13o1LIZ;
        }

        @Override // X.InterfaceC20040613Mr
        public final C20041113Mw LIZJ(String str, SimVideoUrlModel simVideoUrlModel, boolean z, long j, int i, String str2, float f, int i2, int i3, int i4, int i5) {
            Integer numValueOf;
            if (this.LIZ == null) {
                if (C01VX.LIZ().getConfig().getCommonConfig().isFirstColdBoot().booleanValue()) {
                    LJ();
                }
                if (this.LIZ == null) {
                    return new C20041113Mw();
                }
            }
            C20041113Mw c20041113MwLIZJ = this.LIZ.LIZJ(str, simVideoUrlModel, z, j, i, str2, f, i2, i3, i4, i5);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("calculateCanUseSuperResolution, preresolution = ");
            String sourceId = null;
            if (c20041113MwLIZJ != null) {
                numValueOf = Integer.valueOf(c20041113MwLIZJ.LIZ);
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            sb.append(", sourceid = ");
            if (simVideoUrlModel != null) {
                sourceId = simVideoUrlModel.getSourceId();
            }
            sb.append(sourceId);
            StringBuilderCache.release(sb);
            return c20041113MwLIZJ;
        }
    };
}
