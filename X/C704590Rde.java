package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.creativex.camerakit.camera.bytebench.impl.DefaultBTCSessionServiceImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.EnableCameraKitByteBenchOptimize;
import com.ss.android.ugc.aweme.property.EnableVideoQualityMigrateByteBench;
import com.ss.android.ugc.aweme.property.RecordVideoSizeManager;
import com.ss.android.ugc.aweme.property.VideoQualitySetting;
import com.ss.android.ugc.aweme.property.bytebench.DowngradeForEffectPresetResource;
import com.ss.android.ugc.aweme.property.bytebench.RecordVideoOutputSizeHelper;
import com.ss.android.ugc.aweme.property.bytebench.VideoQualityStrategy;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0Rde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704590Rde {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;

    public static boolean LIZ() {
        if (SettingsManager.getInstance().getIntValue("use_cutsame_hardcode", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZJ() {
        if (SettingsManager.getInstance().getIntValue("use_synthetic_hardcode", 0) != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ() {
        if (SettingsManager.getInstance().getIntValue("use_hardcode", 0) != 1 || LIZIZ) {
            return false;
        }
        return true;
    }

    public static boolean LIZLLL() {
        if (!C2268221DjV.LIZ().LJIJJLI().getWatermarkHardcode(false)) {
            return false;
        }
        return true;
    }

    public static int LJFF() {
        int intValue;
        if (SettingsManager.getInstance().getIntValue("record_open_high_profile", 1) != 1) {
            intValue = SettingsManager.getInstance().getIntValue("record_open_high_profile", 1);
        } else if (ABManager.getInstance().getIntValue(true, "record_hardware_profile", 31744, 1) != 1) {
            intValue = ABManager.getInstance().getIntValue(true, "record_hardware_profile", 31744, 1);
        } else {
            return 1;
        }
        if (intValue != 1 && intValue != 2 && intValue != 8) {
            return 1;
        }
        return intValue;
    }

    public static String LJI() {
        int[] iArrLJII = LJII();
        if (iArrLJII != null && iArrLJII.length >= 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLJII[0]);
            sb.append("*");
            sb.append(iArrLJII[1]);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public static float LJIIIIZZ() {
        float fLIZ = C705050ReO.LIZ();
        int iLIZ = C704610Rdg.LIZ();
        List<Float> listLIZ = C418301dC.LIZ();
        if (Lists.notEmpty(listLIZ) && iLIZ < listLIZ.size()) {
            float fFloatValue = listLIZ.get(iLIZ).floatValue();
            if (fFloatValue != 0.0f) {
                return fFloatValue;
            }
        }
        return fLIZ;
    }

    public static int LJIIIZ() {
        int iIntValue;
        int i = 18;
        int intValue = SettingsManager.getInstance().getIntValue("video_quality", 18);
        if (intValue >= 1 && intValue <= 51) {
            i = intValue;
        }
        int intValue2 = ABManager.getInstance().getIntValue(true, "video_quality_category_index", 31744, 0);
        List<Integer> listLIZ = C017M.LIZ();
        if (Lists.notEmpty(listLIZ) && intValue2 < listLIZ.size() && (iIntValue = listLIZ.get(intValue2).intValue()) != 0) {
            return iIntValue;
        }
        return i;
    }

    public static String LJIIJ() {
        int[] iArrLJIIJJI = LJIIJJI();
        if (iArrLJIIJJI != null && iArrLJIIJJI.length >= 2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(iArrLJIIJJI[0]);
            sb.append("*");
            sb.append(iArrLJIIJJI[1]);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.Integer] */
    public static int[] LJII() {
        int[] iArrLJIIL;
        Integer num;
        String strLIZ = C699880RQp.LIZ();
        int[] iArrLJIIL2 = LJIIL(strLIZ);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        Integer numValueOf = null;
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            Lazy lazy = VideoQualitySetting.LIZ;
            Integer numValueOf2 = Integer.valueOf(ABManager.getInstance().getIntValue(true, "upload_video_size_index", 31744, 0));
            VideoQualityStrategy videoQualityStrategyLIZ = VideoQualitySetting.LIZ();
            if (videoQualityStrategyLIZ != null) {
                numValueOf = Integer.valueOf(videoQualityStrategyLIZ.uploadVideoSizeIndex());
            }
            boolean zLIZ = EnableVideoQualityMigrateByteBench.LIZ();
            if (zLIZ && numValueOf != null) {
                num = numValueOf;
            } else {
                num = numValueOf2;
            }
            C0GHI c0ghi = C0GHI.LIZIZ;
            StringBuilder sb = new StringBuilder(" \nbyteBench enable: ");
            sb.append(zLIZ);
            sb.append(" \n key: upload_video_size_index \n libraValue: ");
            sb.append(numValueOf2);
            sb.append(" \n byteBenchValue: ");
            Comparable comparable = numValueOf;
            if (numValueOf == null) {
                comparable = "null";
            }
            sb.append(comparable);
            sb.append(" \n FinalValue: ");
            sb.append(num);
            sb.append(' ');
            C1G59.LJIILIIL(c0ghi, sb.toString());
            callResult.value = Integer.valueOf(num.intValue());
        }
        int iIntValue = ((Number) callScope.getCallResult().value).intValue();
        List<String> listLIZ = C017K.LIZ();
        if (!Lists.notEmpty(listLIZ) || iIntValue >= listLIZ.size() || (iArrLJIIL = LJIIL(listLIZ.get(iIntValue))) == null) {
            iArrLJIIL = iArrLJIIL2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[AVSettingsWrapper:getImportVideoSize] result: ");
        sb2.append(Arrays.toString(iArrLJIIL));
        sb2.append(", abtestIndex: ");
        sb2.append(iIntValue);
        sb2.append(", abtestSizes: ");
        sb2.append(ListUtils.listToString(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP));
        sb2.append(", fallbackSize: ");
        sb2.append(strLIZ);
        sb2.append(", fallbackSizeArray: ");
        sb2.append(Arrays.toString(iArrLJIIL2));
        C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
        return iArrLJIIL;
    }

    public static int[] LJIIJJI() {
        int[] iArrLJIIL;
        boolean z;
        boolean z2;
        String str;
        if (EnableCameraKitByteBenchOptimize.LIZ()) {
            DefaultBTCSessionServiceImpl defaultBTCSessionServiceImpl = C704480RdT.LIZIZ.LIZ;
            if (!defaultBTCSessionServiceImpl.LIZ.LJFF()) {
                CukaieManifest.LJFF().e("CameraKit_DefaultBTCSessionServiceImpl. #getRenderSizeByLazy, btc info has not initialized");
                str = "720x1280";
            } else {
                defaultBTCSessionServiceImpl.LIZJ = "camera_kit_record_video";
                InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CameraKit_DefaultBTCSessionServiceImpl. #getRenderSizeByLazy, render size is ");
                sb.append((String) defaultBTCSessionServiceImpl.LJFF.getValue());
                interfaceC699930RQuLJFF.e(StringBuilderCache.release(sb));
                str = (String) defaultBTCSessionServiceImpl.LJFF.getValue();
            }
            iArrLJIIL = LJIIL(str);
        } else {
            String strLIZ = C699880RQp.LIZ();
            int[] iArrLJIIL2 = LJIIL(strLIZ);
            String str2 = (String) RecordVideoOutputSizeHelper.LIZ.getValue();
            if (str2 != null) {
                iArrLJIIL = LJIIL(str2);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[AVSettingsWrapper:getRecordVideoSizeInternal] bytebenchSize: ");
                sb2.append(str2);
                sb2.append(", bytebenchSizeArray: ");
                sb2.append(Arrays.toString(iArrLJIIL));
                C756600TfL.LIZLLL(StringBuilderCache.release(sb2));
            } else {
                int iLIZ = C704600Rdf.LIZ();
                List<String> listLIZ = C017L.LIZ();
                if (Lists.notEmpty(listLIZ) && iLIZ < listLIZ.size()) {
                    iArrLJIIL = LJIIL(listLIZ.get(iLIZ));
                } else {
                    iArrLJIIL = null;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("[AVSettingsWrapper:getRecordVideoSizeInternal] abtestIndex: ");
                sb3.append(iLIZ);
                sb3.append(", abtestSizes: ");
                sb3.append(ListUtils.listToString(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP));
                sb3.append("abtestSizeArray: ");
                sb3.append(Arrays.toString(iArrLJIIL));
                C756600TfL.LIZLLL(StringBuilderCache.release(sb3));
            }
            C756600TfL.LIZLLL("[AVSettingsWrapper:getRecordVideoSizeInternal] result: " + Arrays.toString(iArrLJIIL) + "fallbackSize: " + strLIZ + ", fallbackSizeArray: " + Arrays.toString(iArrLJIIL2));
            if (iArrLJIIL == null) {
                iArrLJIIL = iArrLJIIL2;
            }
        }
        if (iArrLJIIL != null && iArrLJIIL.length >= 2 && iArrLJIIL[0] != 576) {
            if (C2317371Fga.LJIJI.isTeenModeOn()) {
                RecordVideoSizeManager.LIZLLL = false;
            } else {
                boolean z3 = true;
                if (DowngradeForEffectPresetResource.LIZ() && RecordVideoSizeManager.LIZIZ) {
                    z = true;
                } else {
                    z = false;
                }
                if (RecordVideoSizeManager.LJ() && ((Boolean) RecordVideoOutputSizeHelper.LIZJ.getValue()).booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    RecordVideoSizeManager.LJ = new C704790Rdy();
                } else if (z2) {
                    RecordVideoSizeManager.LJ = new C704830Re2();
                } else {
                    z3 = false;
                }
                RecordVideoSizeManager.LIZLLL = z3;
                if (z3) {
                    int i = iArrLJIIL[0];
                    if (i != 576 && i != 720) {
                        if (i == 1080) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("[AVSettingsWrapper:duetDowngradeRecordSize] DuetResolution: duet record video size from ");
                            sb4.append(iArrLJIIL[0]);
                            sb4.append(" to ");
                            sb4.append(OpenOptimizeTakePhotoMaxW.OPTION_W);
                            C756600TfL.LIZLLL(StringBuilderCache.release(sb4));
                            return new int[]{OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H};
                        }
                    } else {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("[AVSettingsWrapper:duetDowngradeRecordSize] DuetResolution: duet record video size from ");
                        sb5.append(iArrLJIIL[0]);
                        sb5.append(" to ");
                        sb5.append(576);
                        C756600TfL.LIZLLL(StringBuilderCache.release(sb5));
                        return new int[]{576, 1024};
                    }
                }
            }
            return iArrLJIIL;
        }
        RecordVideoSizeManager.LIZLLL = false;
        return iArrLJIIL;
    }

    public static int[] LJIIL(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        int[] iArr = new int[0];
        try {
            String[] strArrSplit = str.split("x");
            int[] iArr2 = new int[strArrSplit.length];
            for (int i = 0; i < strArrSplit.length; i++) {
                iArr2[i] = Integer.parseInt(strArrSplit[i]);
            }
            iArr = iArr2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro.avs10", "gvisi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (iArr.length != 2) {
            return null;
        }
        return iArr;
    }

    public static int[] LJ(int i) {
        int[] iArrLJIIL;
        List<String> listLIZ = C017L.LIZ();
        if (Lists.notEmpty(listLIZ) && i < listLIZ.size()) {
            iArrLJIIL = LJIIL(listLIZ.get(i));
        } else {
            iArrLJIIL = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[AVSettingsWrapper:getCompileVideoSize] result: ");
        sb.append(Arrays.toString(iArrLJIIL));
        sb.append(", abtestIndex: ");
        sb.append(i);
        sb.append(", abtestSizes: ");
        sb.append(ListUtils.listToString(listLIZ, Constants.ACCEPT_TIME_SEPARATOR_SP));
        C756600TfL.LIZLLL(StringBuilderCache.release(sb));
        return iArrLJIIL;
    }
}
