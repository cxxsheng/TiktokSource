package X;

import Y.ARunnableS43S0101000_35;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.vesdk.VEConfigCenter;
import com.ss.android.vesdk.VEVideoEncodeSettings;
import com.ss.android.vesdk.constants.VEDurationType;
import com.ss.android.vesdk.entities.VERecordStatus;
import com.ss.android.vesdk.entities.VERecorderDelClipType;
import com.ss.android.vesdk.internal.jni.TERecEncodeControlJNI;
import com.ss.android.vesdk.listener.VERetCallback;
import com.ss.android.vesdk.model.VERecPerformanceData;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vnq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760430vnq extends AbstractC1762710vrW implements InterfaceC1760440vnr {
    public final TransmitHandler b;

    @Override // X.InterfaceC1760440vnr
    public final String[] LIZIZ() {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecEncodeControlJNI.getRecordedVideoPaths(j);
    }

    @Override // X.InterfaceC1760440vnr
    public final VERecPerformanceData LJ() {
        long j = this.a;
        if (j == 0) {
            return null;
        }
        return TERecEncodeControlJNI.nativeGetLastPerformanceData(j);
    }

    @Override // X.InterfaceC1760440vnr
    public final int LJJIJ() {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        return TERecEncodeControlJNI.nativeGetRecordedClipCount(j);
    }

    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        long j = this.a;
        if (j != 0) {
            TERecEncodeControlJNI.nativeDestroy(j);
            this.a = 0L;
        }
    }

    @Override // X.InterfaceC1760440vnr
    public final VERecordStatus getRecordStatus() {
        if (this.a == 0) {
            return VERecordStatus.IDLE;
        }
        return VERecordStatus.values()[TERecEncodeControlJNI.nativeGetRecordStatus(this.a)];
    }

    @Override // X.InterfaceC1760440vnr
    public final C0R95 getRecordDraft() {
        if (this.a == 0) {
            return null;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        TERecEncodeControlJNI.nativeGetRecordDraft(this.a, tEBundleObtain.getHandle());
        C0R95 c0r95 = new C0R95();
        c0r95.LIZ = Arrays.asList(tEBundleObtain.getStringArray("VideoPaths"));
        c0r95.LIZIZ = Arrays.asList(tEBundleObtain.getStringArray("AudioPaths"));
        int[] intArray = tEBundleObtain.getIntArray("Durations");
        Integer[] numArr = new Integer[intArray.length];
        for (int i = 0; i < intArray.length; i++) {
            numArr[i] = Integer.valueOf(intArray[i]);
        }
        c0r95.LIZJ = Arrays.asList(numArr);
        tEBundleObtain.recycle();
        return c0r95;
    }

    public C1760430vnq(long j) {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "VERecEncodeControl_<init>_mMainHandler");
        this.b = transmitHandler;
    }

    @Override // X.InterfaceC1760440vnr
    public final long LJIIL(VEDurationType vEDurationType) {
        long j = this.a;
        if (j == 0) {
            return -112L;
        }
        return TERecEncodeControlJNI.nativeGetRecordedDurationInUS(j, vEDurationType.ordinal());
    }

    @Override // X.InterfaceC1760440vnr
    public final int LJJJIL(VEVideoEncodeSettings vEVideoEncodeSettings) {
        if (this.a == 0) {
            return -112;
        }
        return TERecEncodeControlJNI.nativeChangeVideoEncodeSettings(this.a, C1759740vmj.LJ(vEVideoEncodeSettings).getHandle());
    }

    @Override // X.InterfaceC1760440vnr
    public final int LJJIFFI(VERecorderDelClipType vERecorderDelClipType) {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("index", 0);
        tEBundleObtain.setInt("clipType", vERecorderDelClipType.LIZ.ordinal());
        TERecEncodeControlJNI.nativeDelRecordedClip(this.a, tEBundleObtain.getHandle());
        return 0;
    }

    @Override // X.InterfaceC1760440vnr
    public final int LJJIZ(C0R95 c0r95) {
        if (this.a == 0) {
            return -112;
        }
        if (!c0r95.LIZ()) {
            C1765120vvP.LJI("VERecEncodeControl", "invalid draft.");
            return -100;
        }
        C1765120vvP.LJI("VERecEncodeControl", "loadDraft...");
        TEBundle tEBundleObtain = TEBundle.obtain();
        String[] strArr = new String[c0r95.LIZ.size()];
        c0r95.LIZ.toArray(strArr);
        String[] strArr2 = new String[c0r95.LIZIZ.size()];
        c0r95.LIZIZ.toArray(strArr2);
        int[] iArr = new int[c0r95.LIZJ.size()];
        for (int i = 0; i < c0r95.LIZJ.size(); i++) {
            iArr[i] = c0r95.LIZJ.get(i).intValue();
        }
        tEBundleObtain.setStringArray("VideoPaths", strArr);
        tEBundleObtain.setStringArray("AudioPaths", strArr2);
        tEBundleObtain.setIntArray("Durations", iArr);
        return TERecEncodeControlJNI.nativeLoadDraft(this.a, tEBundleObtain.getHandle());
    }

    @Override // X.InterfaceC1760440vnr
    public final int LJJJJLI(final C774980ULl c774980ULl) throws JSONException {
        long j = this.a;
        if (j == 0) {
            return -112;
        }
        int iStopRecord = TERecEncodeControlJNI.stopRecord(j, new VERetCallback() { // from class: X.0vhk
            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                this.LIZ.b.post(new ARunnableS43S0101000_35(c774980ULl, i, 1));
            }
        });
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iStopRecord);
            if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business", false, true);
                return iStopRecord;
            }
            C1765520vw3.onEvent("vesdk_event_recorder_record_finish", jSONObject, "business");
            return iStopRecord;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.ver6", "storec", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iStopRecord;
        }
    }

    @Override // X.InterfaceC1760440vnr
    public final int LJJLIIIJJI(C1764500vuP c1764500vuP) {
        VERecordStatus recordStatus = getRecordStatus();
        if (recordStatus != VERecordStatus.IDLE && recordStatus != VERecordStatus.INTED) {
            C1765120vvP.LIZJ("VERecEncodeControl", "Invoking the wrong timing!");
            return -105;
        }
        String strLJ = c1764500vuP.LJ();
        String str = File.separator;
        if (!strLJ.endsWith(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c1764500vuP.LJ());
            sb.append(str);
            TERecEncodeControlJNI.nativeUpdateRecordWorkspace(this.a, StringBuilderCache.release(sb));
        }
        VERecorderDelClipType vERecorderDelClipType = new VERecorderDelClipType();
        vERecorderDelClipType.LIZ = VERecorderDelClipType.VEDelType.ALL_CLIP;
        return LJJIFFI(vERecorderDelClipType);
    }

    @Override // X.InterfaceC1760440vnr
    public final int LJJJJ(C1760450vns c1760450vns, final C774970ULk c774970ULk) throws JSONException {
        if (this.a == 0) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        TEBundle tEBundleLIZJ = C1759740vmj.LIZJ(c1760450vns.LJ);
        TEBundle tEBundleLJ = C1759740vmj.LJ(c1760450vns.LJFF);
        tEBundleObtain.setLong("audioEncodeSettings", tEBundleLIZJ.getHandle());
        tEBundleObtain.setLong("videoEncodeSettings", tEBundleLJ.getHandle());
        tEBundleObtain.setFloat("speed", c1760450vns.LIZIZ);
        tEBundleObtain.setString("AudioPath", null);
        tEBundleObtain.setString("VideoPath", c1760450vns.LIZJ);
        tEBundleObtain.setBool("EnableMuxOneFile", c1760450vns.LIZLLL);
        tEBundleObtain.setBool("BgmLoop", c1760450vns.LIZ);
        int iStartRecord = TERecEncodeControlJNI.startRecord(this.a, tEBundleObtain.getHandle(), new VERetCallback() { // from class: X.0vhl
            @Override // com.ss.android.vesdk.listener.RetCallback
            public final void onDone(int i) {
                this.LIZ.b.post(new ARunnableS43S0101000_35(c774970ULk, i, 0));
            }
        });
        tEBundleObtain.recycle();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("rate", c1760450vns.LIZIZ);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iStartRecord);
            if (VEConfigCenter.getInstance().getValue("ve_enable_report_business", false).booleanValue()) {
                C1765520vw3.onEvent("vesdk_event_recorder_start_record_async", jSONObject, "business", false, true);
                return iStartRecord;
            }
            C1765520vw3.onEvent("vesdk_event_recorder_start_record_async", jSONObject, "business");
            return iStartRecord;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.ver6", "strec", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return iStartRecord;
        }
    }
}
