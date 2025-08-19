package X;

import O.O;
import Y.ARunnableS181S0200000_50;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.mammon.audiosdk.SAMICore;
import com.mammon.audiosdk.enums.SAMICoreDataType;
import com.mammon.audiosdk.enums.SAMICorePropertyId;
import com.mammon.audiosdk.structures.SAMICoreAudioBuffer;
import com.mammon.audiosdk.structures.SAMICoreBlock;
import com.mammon.audiosdk.structures.SAMICoreProperty;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.avframework.utils.AVLog;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1G0W, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G0W {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public boolean LJII;
    public SAMICore LJIIIIZZ;
    public SAMICoreBlock LJIIIZ;
    public SAMICoreAudioBuffer LJIIJ;
    public String LJIIJJI;
    public volatile StringBuilder LJIIL;
    public long LJIILIIL;
    public final int LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final boolean LJIIZILJ;
    public final boolean LJIJ;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public final int LJIJJLI;
    public final int LJIL;
    public final int LJJ;
    public int LJJI;
    public final int LJJIFFI;
    public final SAMICoreProperty LJJII = new SAMICoreProperty();
    public volatile boolean LJJIII;
    public PthreadHandlerThreadV2 LJJIIJ;
    public TransmitHandler LJJIIJZLJL;
    public ARunnableS181S0200000_50 LJJIIZ;

    public final int LIZIZ() {
        SAMICoreProperty sAMICoreProperty = this.LJJII;
        SAMICorePropertyId sAMICorePropertyId = SAMICorePropertyId.SAMICorePropertyID_Common_SetParam;
        sAMICoreProperty.id = sAMICorePropertyId;
        SAMICoreDataType sAMICoreDataType = SAMICoreDataType.SAMICoreDataType_String;
        sAMICoreProperty.type = sAMICoreDataType;
        sAMICoreProperty.dataObjectArray = new Object[]{this.LJ};
        sAMICoreProperty.dataArrayLen = 1;
        int iSAMICoreSetProperty = this.LJIIIIZZ.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty);
        if (iSAMICoreSetProperty != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SAMICoreSetProperty failed, ret ");
            sb.append(iSAMICoreSetProperty);
            AVLog.e("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb));
            return iSAMICoreSetProperty;
        }
        SAMICoreProperty sAMICoreProperty2 = this.LJJII;
        sAMICoreProperty2.id = sAMICorePropertyId;
        sAMICoreProperty2.type = sAMICoreDataType;
        sAMICoreProperty2.dataObjectArray = new Object[]{this.LJFF};
        sAMICoreProperty2.dataArrayLen = 1;
        int iSAMICoreSetProperty2 = this.LJIIIIZZ.SAMICoreSetProperty(sAMICorePropertyId, sAMICoreProperty2);
        if (iSAMICoreSetProperty2 == 0) {
            return 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("SAMICoreSetProperty failed, ret");
        sb2.append(iSAMICoreSetProperty2);
        AVLog.e("SAMICoreCEAudioMetrics", StringBuilderCache.release(sb2));
        return iSAMICoreSetProperty2;
    }

    public final void LIZ(String str) {
        int iIndexOf = this.LJIIJJI.indexOf(str);
        if (iIndexOf != -1) {
            int iIndexOf2 = this.LJIIJJI.indexOf("}", iIndexOf) + 1;
            StringBuilder sb = this.LJIIL;
            sb.append((CharSequence) this.LJIIJJI, iIndexOf, iIndexOf2);
            sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
    }

    public C1G0W(String str, int i, int i2, String str2, boolean z) throws JSONException {
        this.LJIILJJIL = 10;
        this.LJIJJLI = 10;
        this.LJJ = -1;
        this.LJJIFFI = -1;
        this.LJIJJ = z;
        this.LJI = str;
        this.LIZIZ = i;
        this.LIZ = i / 100;
        this.LIZJ = i2;
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "SamiDiagnosisSwitch"));
            this.LJIILL = JSONObjectProtectorUtils.getBoolean(jSONObject2, "enable_score_report");
            this.LJIILLIIL = JSONObjectProtectorUtils.getBoolean(jSONObject2, "enable_cutoff_frequency_report");
            this.LJIIZILJ = JSONObjectProtectorUtils.getBoolean(jSONObject2, "enable_loudness_report");
            this.LJIJ = JSONObjectProtectorUtils.getBoolean(jSONObject2, "enable_rms_stats_report");
            this.LJIJJLI = JSONObjectProtectorUtils.getInt(jSONObject2, "diagnosis_process_duration");
            this.LJIL = JSONObjectProtectorUtils.getInt(jSONObject2, "diagnosis_process_interval");
            this.LJJ = JSONObjectProtectorUtils.getInt(jSONObject2, "diagnosis_process_max_count");
            this.LJJIFFI = JSONObjectProtectorUtils.getInt(jSONObject2, "diagnosis_process_start_time");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "SamiDiagnosisParameters");
            String string2 = JSONObjectProtectorUtils.getString(jSONObject, "SamiDiagnosisThresholds");
            this.LJIJI = JSONObjectProtectorUtils.getBoolean(jSONObject, "SamiEnableDiagnosis");
            JSONObject jSONObject3 = new JSONObject(string);
            jSONObject3.put("sample_rate", i);
            jSONObject3.put("num_channel", i2);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3);
            int i3 = JSONObjectProtectorUtils.getInt(jSONObject3, "duration");
            this.LJIILJJIL = i3;
            if (i3 < 10) {
                this.LJIILJJIL = 10;
            } else if (i3 > 100) {
                this.LJIILJJIL = 100;
            }
            int i4 = this.LJIILJJIL;
            this.LJIJJLI = (((r8 + i4) - 1) / i4) * i4;
            this.LJ = O.C("{\n            \"type\":\"alg_param\",\n            \"param\":", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "       }");
            this.LJFF = O.C("{\n           \"type\":\"business_param\",\n           \"param\":", string2, "       }");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.liv6.sam1.sam2", "<i", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.e("SAMICoreCEAudioMetrics", O.C("construct parse params error: ", e.getMessage()));
        }
        this.LIZLLL = "{\"utility\":\"CommonAudioMetricsUtility\",\n                             \"enable_stereo\":true,\n                             \"need_flush\":false,\n                             \"alg_sample_rate\":-1,\n                             \"alg_num_channel\":-1,\n                             \"alg_process_type\":1}";
    }
}
