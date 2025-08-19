package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ttve.nativePort.TEBundle;
import com.ss.android.vesdk.constants.VETrackType;
import com.ss.android.vesdk.filterparam.VEBaseFilterParam;
import com.ss.android.vesdk.filterparam.VEColorFilterParam;
import com.ss.android.vesdk.internal.jni.TERecModelControlJNI;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0vnu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760470vnu extends AbstractC1762710vrW implements InterfaceC1761380vpN {
    public volatile boolean b = true;

    @Override // X.InterfaceC1761380vpN
    public final void LIZ() {
        this.b = false;
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJIJI() {
        if (!this.b) {
            return -1;
        }
        return TERecModelControlJNI.nativeRemoveTrack(this.a, "recorder_bgm");
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJJ() {
        if (!this.b) {
            return -1;
        }
        return TERecModelControlJNI.nativeHotUpdate(this.a);
    }

    @Override // X.AbstractC1762710vrW
    public final void LJJLJLI() {
        this.b = false;
        long j = this.a;
        if (j != 0) {
            TERecModelControlJNI.nativeDestroy(j);
            this.a = 0L;
        }
    }

    public C1760470vnu(long j) {
    }

    @Override // X.InterfaceC1761380vpN
    public final int removeTrackFilter(int i) {
        return TERecModelControlJNI.nativeRemoveTrackFilter(this.a, i);
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJIILL(String str) {
        if (!this.b) {
            return -1;
        }
        return TERecModelControlJNI.nativeRemoveClip(this.a, str);
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJJLIIIJLLLLLLLZ(C1766810vy8 c1766810vy8) {
        if (!this.b) {
            return -1;
        }
        return TERecModelControlJNI.nativeUpdateClip(this.a, c1766810vy8.LIZ().getHandle());
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJJJZ(C1760480vnv c1760480vnv) {
        if (!this.b) {
            return -1;
        }
        c1760480vnv.getClass();
        TEBundle tEBundleObtain = TEBundle.obtain();
        tEBundleObtain.setInt("TrackType", c1760480vnv.LIZ.ordinal());
        tEBundleObtain.setString("Id", c1760480vnv.LIZIZ);
        return TERecModelControlJNI.nativeInsertTrack(this.a, tEBundleObtain.getHandle(), 0);
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJJIIZ(List<C1760510vny> list) {
        if (!this.b) {
            return -112;
        }
        TEBundle tEBundleObtain = TEBundle.obtain();
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size();
        int[] iArr = new int[size];
        float[] fArr = new float[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = (int) ((C1760500vnx) arrayList.get(i)).LIZ;
            fArr[i] = (float) ((C1760500vnx) arrayList.get(i)).LIZIZ;
        }
        tEBundleObtain.setIntArray("DurationArray", iArr);
        tEBundleObtain.setFloatArray("SpeedArray", fArr);
        return TERecModelControlJNI.nativeRestore(this.a, tEBundleObtain.getHandle());
    }

    @Override // X.InterfaceC1761380vpN
    public final int updateTrackFilterParam(int i, VEBaseFilterParam vEBaseFilterParam) {
        if (!this.b) {
            C1765120vvP.LIZJ("VERecModelControl", "updateTrackFilterParam fail. Model control is disable.");
            return -1;
        }
        TEBundle tEBundleLJI = C1759740vmj.LJI(vEBaseFilterParam);
        if (tEBundleLJI == null && (tEBundleLJI = vEBaseFilterParam.getBundle()) == null) {
            C1765120vvP.LIZJ("VERecModelControl", "updateTrackFilterParam fail. toBundle return null.");
            return -1;
        }
        return TERecModelControlJNI.nativeUpdateTrackFilterParam(this.a, 0, tEBundleLJI.getHandle());
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJIJ(int i, int i2, VEBaseFilterParam vEBaseFilterParam) {
        return LJJIJIIJI("track_camera", VETrackType.VideoTrack, vEBaseFilterParam, i, i2);
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJJJLIIL(C1766810vy8 c1766810vy8, String str, long j) {
        if (!this.b) {
            return -1;
        }
        return TERecModelControlJNI.nativeInsertClip(this.a, c1766810vy8.LIZ().getHandle(), str, 0L, j);
    }

    @Override // X.InterfaceC1761380vpN
    public final int LJJIJIIJI(String str, VETrackType vETrackType, VEBaseFilterParam vEBaseFilterParam, int i, int i2) throws JSONException {
        if (!this.b) {
            C1765120vvP.LIZJ("VERecModelControl", "updateTrackFilterParam fail. Model control is disable.");
            return -1;
        }
        TEBundle tEBundleLJI = C1759740vmj.LJI(vEBaseFilterParam);
        if (tEBundleLJI == null && (tEBundleLJI = vEBaseFilterParam.getBundle()) == null) {
            C1765120vvP.LIZJ("VERecModelControl", "updateTrackFilterParam fail. toBundle return null.");
            return -1;
        }
        tEBundleLJI.setString("FilterName", vEBaseFilterParam.filterName);
        tEBundleLJI.setInt("FilterType", vEBaseFilterParam.filterType);
        tEBundleLJI.setInt("FilterDurType", vEBaseFilterParam.filterDurationType);
        int iNativeAddTrackFilter = TERecModelControlJNI.nativeAddTrackFilter(this.a, str, vETrackType.ordinal(), tEBundleLJI.getHandle(), i, i2);
        tEBundleLJI.recycle();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("filterType", vEBaseFilterParam.filterType);
            jSONObject.put("filterIndex", iNativeAddTrackFilter);
            jSONObject.put("seqIn", i);
            jSONObject.put("seqOut", i2);
            jSONObject.put(MiPushCommandMessage.KEY_RESULT_CODE, iNativeAddTrackFilter);
            C1765520vw3.onEvent("vesdk_event_recorder_switch_effect", jSONObject, "business");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.ve.in.api3.VERecModelControl", "addTrackFilter", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (vEBaseFilterParam instanceof VEColorFilterParam) {
            try {
                VEColorFilterParam vEColorFilterParam = (VEColorFilterParam) vEBaseFilterParam;
                String str2 = "";
                if (!TextUtils.isEmpty(vEColorFilterParam.leftFilterPath)) {
                    String[] strArrSplit = vEColorFilterParam.leftFilterPath.split(File.separator);
                    if (strArrSplit.length > 0) {
                        str2 = strArrSplit[strArrSplit.length - 1];
                    }
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("filterId", str2);
                jSONObject2.put("intensity", String.valueOf(vEColorFilterParam.intensity));
                jSONObject2.put("tag", "setFilterNew");
                jSONObject2.put(MiPushCommandMessage.KEY_RESULT_CODE, iNativeAddTrackFilter);
                C1765520vw3.onEvent("vesdk_event_recorder_single_filter", jSONObject2, "business");
                return iNativeAddTrackFilter;
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.ve.in.api3.VERecModelControl", "addTrackFilter", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return iNativeAddTrackFilter;
    }
}
