package X;

import android.util.Pair;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.VEARCoreParam;
import com.ss.android.vesdk.VEEffectFilterTime;
import com.ss.android.vesdk.VEPreloadContext;
import com.ss.android.vesdk.VEPreloadNodeParam;
import com.ss.android.vesdk.VEPreloadNodesResult;
import com.ss.android.vesdk.VESize;
import com.ss.android.vesdk.algorithm.VEAlgorithmRuntimeParamKey;
import com.ss.android.vesdk.entities.VEEffectBGMStatus;
import com.ss.android.vesdk.entities.VESensorEvent;
import com.ss.android.vesdk.entities.VESlamAction;
import com.ss.android.vesdk.entities.VETouchEvent;
import com.ss.android.vesdk.filterparam.VEEffectFilterParam;
import com.ss.android.vesdk.internal.jni.TERecEffectControlJNI;
import com.ss.android.vesdk.listener.VEOnARTextCallback;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vqV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1762080vqV extends AbstractC1762710vrW implements InterfaceC1762160vqd, MessageCenter.Listener {
    public MessageCenter.Listener b;

    @Override // X.InterfaceC1762160vqd
    public final void LJIILIIL() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecEffectControlJNI.nativeResetETData(j, 0);
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJJIIZI() {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.slamGetTextLimitCount(j);
    }

    @Override // X.InterfaceC1762160vqd
    public final long getEffectHandler() {
        long j = this.a;
        if (j == 0) {
            return -112L;
        }
        return TERecEffectControlJNI.nativeGetEffectHandler(j);
    }

    @Override // X.InterfaceC1762160vqd
    public final void resetFrameCostStatistics() {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecEffectControlJNI.nativeResetFrameCostStatistics(j);
    }

    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        MessageCenter.removeListener(this);
        if (this.a != 0) {
            synchronized (this) {
                TERecEffectControlJNI.nativeDestroy(this.a);
                this.a = 0L;
            }
        }
    }

    @Override // X.InterfaceC1762160vqd
    public final C697890RIy LJIILLIIL() {
        int[] iArrNativeGetStickerLagInfo;
        long j = this.a;
        if (j == 0 || (iArrNativeGetStickerLagInfo = TERecEffectControlJNI.nativeGetStickerLagInfo(j)) == null || iArrNativeGetStickerLagInfo.length < 3) {
            return null;
        }
        C697890RIy c697890RIy = new C697890RIy();
        c697890RIy.LIZ = iArrNativeGetStickerLagInfo[0];
        c697890RIy.LIZIZ = iArrNativeGetStickerLagInfo[1];
        c697890RIy.LIZJ = iArrNativeGetStickerLagInfo[2];
        return c697890RIy;
    }

    @Override // X.InterfaceC1762160vqd
    public final C702790Rak getFrameCostStatistics() {
        float[] fArrNativeGetFrameCostStatistics;
        long j = this.a;
        if (j == 0 || (fArrNativeGetFrameCostStatistics = TERecEffectControlJNI.nativeGetFrameCostStatistics(j)) == null || fArrNativeGetFrameCostStatistics.length < 4) {
            return null;
        }
        C702790Rak c702790Rak = new C702790Rak();
        c702790Rak.LIZ = fArrNativeGetFrameCostStatistics[0];
        c702790Rak.LIZIZ = fArrNativeGetFrameCostStatistics[1];
        c702790Rak.LIZJ = fArrNativeGetFrameCostStatistics[2];
        c702790Rak.LIZLLL = fArrNativeGetFrameCostStatistics[3];
        return c702790Rak;
    }

    @Override // X.InterfaceC1762160vqd
    public final VEPreloadNodesResult getPreloadNodesResult() {
        if (this.a == 0) {
            return null;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        VEPreloadNodesResult vEPreloadNodesResult = new VEPreloadNodesResult();
        if (TERecEffectControlJNI.nativeGetPreloadNodesResult(this.a, tEBundleObtain.getHandle()) == 0) {
            tEBundleObtain.getLong("nodeNum");
            vEPreloadNodesResult.LIZ = tEBundleObtain.getIntArray("effectIds");
            vEPreloadNodesResult.LIZIZ = tEBundleObtain.getStringArray("paths");
        }
        tEBundleObtain.recycle();
        return vEPreloadNodesResult;
    }

    @Override // X.InterfaceC1762160vqd
    public final void LJJJJI(MessageCenter.Listener listener) {
        this.b = listener;
    }

    public C1762080vqV(long j) {
        MessageCenter.addListener(this);
    }

    @Override // X.InterfaceC1762160vqd
    public final String LIZLLL(String str) {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecEffectControlJNI.nativeGetResourceMultiViewTag(j, str);
    }

    @Override // X.InterfaceC1762160vqd
    public final String LJJIII(int i) {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecEffectControlJNI.nativeGetETData(j, i);
    }

    @Override // X.InterfaceC1762160vqd
    public final void LJJIJL(VEOnARTextCallback vEOnARTextCallback) {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecEffectControlJNI.slamTextParagraphCallback(j, vEOnARTextCallback);
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJJJ(boolean z) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.nativeEnable34To916Ratio(j, z);
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJJJJZ(C1762950vru c1762950vru) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.nativeSetStickerRequestCallback(j, c1762950vru);
    }

    @Override // X.InterfaceC1762160vqd
    public final int exportResource(String str) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.nativeExportResource(j, str);
    }

    @Override // X.InterfaceC1762160vqd
    public final float getFilterIntensity(String str) {
        long j = this.a;
        if (j == 0) {
            return -112.0f;
        }
        return TERecEffectControlJNI.nativeGetFilterIntensity(j, str);
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJIIJJI(VETouchEvent vETouchEvent) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleLIZIZ = vETouchEvent.LIZIZ();
        int iProcessTouchEvent = TERecEffectControlJNI.processTouchEvent(this.a, tEBundleLIZIZ.getHandle());
        tEBundleLIZIZ.recycle();
        return iProcessTouchEvent;
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJJLJ(VEEffectBGMStatus vEEffectBGMStatus) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.nativeSetBGMStatus(j, vEEffectBGMStatus.ordinal());
    }

    @Override // X.InterfaceC1762160vqd
    public final int LLIL(float f) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.nativeUpdateRotation(j, 0.0f, 0.0f, f);
    }

    @Override // X.InterfaceC1762160vqd
    public final void setARCoreParam(VEARCoreParam vEARCoreParam) {
        long j = this.a;
        if (j == 0) {
            return;
        }
        TERecEffectControlJNI.setARCoreParam(j, vEARCoreParam.isEnableARCore());
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJIILJJIL(VESensorEvent vESensorEvent) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("VESensorEventType", vESensorEvent.LIZ.ordinal());
        tEBundleObtain.setDouble("TimeStamp", vESensorEvent.LIZIZ);
        double[] dArr = vESensorEvent.LIZJ;
        if (dArr != null) {
            tEBundleObtain.setDoubleArray("SensorData", dArr);
        }
        int iNativeProcessSensorEvent = TERecEffectControlJNI.nativeProcessSensorEvent(this.a, tEBundleObtain.getHandle());
        tEBundleObtain.recycle();
        return iNativeProcessSensorEvent;
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJJIJLIJ(boolean z) {
        if (this.a != 0) {
            TEBundle tEBundleObtain = TEBundle.obtain();
            tEBundleObtain.setBool("isPause", z);
            tEBundleObtain.setLong("type", 3L);
            return TERecEffectControlJNI.handleEffectAudio(this.a, tEBundleObtain.getHandle());
        }
        return 0;
    }

    @Override // X.InterfaceC1762160vqd
    public final VEEffectFilterTime getEffectFilterTime(long j) {
        long[] jArrNativeGetEffectFilterTime;
        long j2 = this.a;
        if (j2 == 0 || (jArrNativeGetEffectFilterTime = TERecEffectControlJNI.nativeGetEffectFilterTime(j2, j)) == null || jArrNativeGetEffectFilterTime.length < 6) {
            return null;
        }
        VEEffectFilterTime vEEffectFilterTime = new VEEffectFilterTime();
        vEEffectFilterTime.LIZ = jArrNativeGetEffectFilterTime[0];
        vEEffectFilterTime.LIZIZ = jArrNativeGetEffectFilterTime[1];
        vEEffectFilterTime.LIZJ = jArrNativeGetEffectFilterTime[2];
        vEEffectFilterTime.LIZLLL = jArrNativeGetEffectFilterTime[3];
        vEEffectFilterTime.LJFF = jArrNativeGetEffectFilterTime[4];
        vEEffectFilterTime.LJ = jArrNativeGetEffectFilterTime[5];
        vEEffectFilterTime.LIZ();
        return vEEffectFilterTime;
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJIJJLI(VEEffectFilterParam vEEffectFilterParam) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("TrackIndex", 0);
        tEBundleObtain.setInt("TrackType", 0);
        tEBundleObtain.setString("FilterName", vEEffectFilterParam.filterName);
        tEBundleObtain.setInt("SequenceIn", -1);
        tEBundleObtain.setInt("SequenceOut", -1);
        tEBundleObtain.setInt("FilterType", vEEffectFilterParam.filterType);
        tEBundleObtain.setInt("FilterDurType", vEEffectFilterParam.filterDurationType);
        TEBundle tEBundleLJI = C1759740vmj.LJI(vEEffectFilterParam);
        if (tEBundleLJI != null) {
            tEBundleObtain.setHandle("FitlerParam", tEBundleLJI.getHandle());
        }
        int iSwitchEffect = TERecEffectControlJNI.switchEffect(this.a, tEBundleObtain.getHandle());
        if (tEBundleLJI != null) {
            tEBundleLJI.recycle();
        }
        return iSwitchEffect;
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJJLIIIJJIZ(VESlamAction vESlamAction) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        int[] iArr = vESlamAction.LIZLLL;
        if (iArr != null) {
            tEBundleObtain.setIntArray("VESlamActionIntData", iArr);
        }
        String[] strArr = vESlamAction.LIZIZ;
        if (strArr != null) {
            tEBundleObtain.setStringArray("VESlamActionStringData", strArr);
        }
        boolean[] zArr = vESlamAction.LIZ;
        if (zArr != null) {
            tEBundleObtain.setBooleanArray("VESlamActionBoolData", zArr);
        }
        tEBundleObtain.setInt("VESlamActionType", vESlamAction.LIZJ.ordinal());
        int iNativeProcessSlamAction = TERecEffectControlJNI.nativeProcessSlamAction(this.a, tEBundleObtain.getHandle());
        tEBundleObtain.recycle();
        return iNativeProcessSlamAction;
    }

    @Override // X.InterfaceC1762160vqd
    public final int cancelPreloadNodes(List<VEPreloadNodeParam> list) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("nodeSize", list.size());
        long[] jArr = new long[list.size()];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TEBundle tEBundleLIZ = list.get(i).LIZ();
            jArr[i] = tEBundleLIZ.getHandle();
            arrayList.add(tEBundleLIZ);
        }
        tEBundleObtain.setLongArray("nodesHandle", jArr);
        int iNativeCancelPreloadNodes = TERecEffectControlJNI.nativeCancelPreloadNodes(this.a, tEBundleObtain.getHandle());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((TEBundle) arrayList.get(i2)).recycle();
        }
        return iNativeCancelPreloadNodes;
    }

    @Override // X.InterfaceC1762160vqd
    public final void LJFF(C1762420vr3 c1762420vr3) {
        if (this.a == 0) {
            return;
        }
        c1762420vr3.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("ForceAlgorithmCount", c1762420vr3.LIZ);
        tEBundleObtain.setInt("ForceAlgoExecuteCount", c1762420vr3.LIZIZ);
        VESize vESize = c1762420vr3.LIZJ;
        if (vESize != null) {
            tEBundleObtain.setInt("Width", vESize.width);
            tEBundleObtain.setInt("Height", c1762420vr3.LIZJ.height);
        }
        tEBundleObtain.setBool("EnableEffect", c1762420vr3.LJ);
        tEBundleObtain.setBool("EnableEffectRT", c1762420vr3.LIZLLL);
        tEBundleObtain.setBool("EnableEffectAmazing", c1762420vr3.LJFF);
        Pair<VEAlgorithmRuntimeParamKey, Float> pair = c1762420vr3.LJI;
        if (pair != null) {
            tEBundleObtain.setInt("AlgorithmRuntimeParamKey", ((VEAlgorithmRuntimeParamKey) pair.first).getValue());
            tEBundleObtain.setFloat("AlgorithmRuntimeParamValue", ((Float) c1762420vr3.LJI.second).floatValue());
        }
        tEBundleObtain.setBool("EnableLargeMattingModel", c1762420vr3.LJII);
        tEBundleObtain.setBool("EnableHandDetectLowPower", c1762420vr3.LJIIIIZZ);
        TERecEffectControlJNI.nativeSetEffectSettings(this.a, tEBundleObtain.getHandle());
        tEBundleObtain.recycle();
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJIJJ(C1762490vrA c1762490vrA) throws JSONException {
        String string;
        String string2;
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("action", c1762490vrA.LIZ);
        tEBundleObtain.setInt("mode", c1762490vrA.LIZIZ);
        tEBundleObtain.setInt("orderType", c1762490vrA.LIZJ);
        tEBundleObtain.setStringArray("oldNodePathArray", c1762490vrA.LIZLLL);
        tEBundleObtain.setStringArray("nodePathArray", c1762490vrA.LJ);
        tEBundleObtain.setStringArray("tagArray", c1762490vrA.LJFF);
        tEBundleObtain.setStringArray("updateNodeKeyArray", c1762490vrA.LJI);
        tEBundleObtain.setFloatArray("updateNodeValueArray", c1762490vrA.LJII);
        String string3 = null;
        tEBundleObtain.setString("resPath", null);
        int composerAction = TERecEffectControlJNI.setComposerAction(this.a, tEBundleObtain.getHandle());
        tEBundleObtain.recycle();
        int i = c1762490vrA.LIZ;
        if (i == 1 || i == 8) {
            try {
                JSONObject jSONObject = new JSONObject();
                String[] strArr = c1762490vrA.LJ;
                if (strArr != null) {
                    string = Arrays.toString(strArr);
                } else {
                    string = null;
                }
                jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, string);
                String[] strArr2 = c1762490vrA.LJFF;
                if (strArr2 != null) {
                    string2 = Arrays.toString(strArr2);
                } else {
                    string2 = null;
                }
                jSONObject.put("nodeTag", string2);
                float[] fArr = c1762490vrA.LJII;
                if (fArr != null) {
                    string3 = Arrays.toString(fArr);
                }
                jSONObject.put("nodeValue", string3);
                jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, String.valueOf(composerAction));
                C1765520vw3.onEvent("vesdk_event_recorder_composer", jSONObject, "business", false, true);
                return composerAction;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.VERecEffectControl", "setComposerAction", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return composerAction;
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJII(String str, String str2) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.nativeSetRenderCacheTexture(j, str, str2);
    }

    @Override // X.InterfaceC1762160vqd
    public final int setRenderCacheString(String str, String str2) {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEffectControlJNI.nativeSetRenderCacheString(j, str, str2);
    }

    @Override // X.InterfaceC1762160vqd
    public final int[] LJJJJL(String str, String str2) {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecEffectControlJNI.nativeCheckComposerNodeExclusion(j, str, null, str2, false);
    }

    @Override // X.InterfaceC1762160vqd
    public final int[][] LJJL(String[] strArr, String[] strArr2) {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecEffectControlJNI.nativeCheckComposerNodesExclusion(j, strArr, null, strArr2, true);
    }

    @Override // X.InterfaceC1762160vqd
    public final int updatePreloadNodes(List<VEPreloadNodeParam> list, VEPreloadContext vEPreloadContext) {
        if (this.a == 0) {
            return -112;
        }
        vEPreloadContext.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("availableMemory", vEPreloadContext.LIZ);
        tEBundleObtain.setInt("memoryCapacity", vEPreloadContext.LIZIZ);
        tEBundleObtain.setInt("nodesType", vEPreloadContext.LIZJ);
        tEBundleObtain.setInt("nodeSize", list.size());
        long[] jArr = new long[list.size()];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            TEBundle tEBundleLIZ = list.get(i).LIZ();
            jArr[i] = tEBundleLIZ.getHandle();
            arrayList.add(tEBundleLIZ);
        }
        tEBundleObtain.setLongArray("nodesHandle", jArr);
        int iNativeUpdatePreloadNodes = TERecEffectControlJNI.nativeUpdatePreloadNodes(this.a, tEBundleObtain.getHandle());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            ((TEBundle) arrayList.get(i2)).recycle();
        }
        return iNativeUpdatePreloadNodes;
    }

    @Override // X.InterfaceC1762160vqd
    public final int LJIIZILJ(String[] strArr, VEFrame[] vEFrameArr, boolean z) {
        synchronized (this) {
            long j = this.a;
            if (j == 0) {
                return -112;
            }
            return TERecEffectControlJNI.nativeAnimateImagesToPreview(j, strArr, vEFrameArr, z);
        }
    }

    @Override // X.InterfaceC1762160vqd
    public final void LIZJ(int i, long j, long j2, String str) {
        long j3 = this.a;
        if (j3 != 0) {
            TERecEffectControlJNI.sendEffectMsg(j3, i, j, j2, str);
        }
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, int i2, int i3, String str) {
        if (i == 17) {
            long j = this.a;
            if (j != 0) {
                TERecEffectControlJNI.nativeProcessEffectMessage(j, i, i2, i3, str);
            }
        }
        MessageCenter.Listener listener = this.b;
        if (listener != null) {
            listener.onMessageReceived(i, i2, i3, str);
        }
        if (i == 58 || i == 72) {
            long j2 = this.a;
            if (j2 != 0) {
                TERecEffectControlJNI.nativeProcessEffectMessage(j2, i, i2, i3, str);
            }
        }
    }
}
