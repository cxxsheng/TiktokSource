package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.text.DateFormat;
import java.util.Date;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0HXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C447000HXz implements C0HYZ {
    public final /* synthetic */ C446700HWv LIZ;

    public C447000HXz(C446700HWv c446700HWv) {
        this.LIZ = c446700HWv;
    }

    public final void LIZ(final C446690HWu c446690HWu) {
        final C446700HWv c446700HWv = this.LIZ;
        c446700HWv.getClass();
        if (c446690HWu != null && !TextUtils.isEmpty(c446690HWu.LIZ)) {
            C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HWx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    JSONObject jSONObject;
                    JSONArray jSONArrayOptJSONArray;
                    String str;
                    String strLLJILJIL = ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(c446700HWv.LIZLLL).LLJILJIL();
                    try {
                        if (!TextUtils.isEmpty(strLLJILJIL) && (jSONArrayOptJSONArray = (jSONObject = new JSONObject(strLLJILJIL)).optJSONArray("partners")) != null && jSONArrayOptJSONArray.length() > 0) {
                            int length = jSONArrayOptJSONArray.length();
                            int i = 0;
                            while (true) {
                                if (i >= length) {
                                    break;
                                }
                                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i);
                                if (jSONObjectOptJSONObject != null) {
                                    String strOptString = jSONObjectOptJSONObject.optString("package", "");
                                    if (!TextUtils.isEmpty(strOptString) && strOptString.equalsIgnoreCase(c446690HWu.LIZ)) {
                                        long jOptLong = jSONObjectOptJSONObject.optLong("last_wake_up_time_in_millisecond", 0L);
                                        long j = c446690HWu.LJFF;
                                        if (jOptLong < j) {
                                            jSONObjectOptJSONObject.put("last_wake_up_time_in_millisecond", j);
                                            StringBuilder sb = StringBuilderCache.get();
                                            if (1 == c446690HWu.LJI) {
                                                str = "RadicalStrategy";
                                            } else {
                                                str = "ConservativeStrategy";
                                            }
                                            sb.append(str);
                                            sb.append(" updatePartner update ");
                                            sb.append(c446690HWu.LIZLLL);
                                            sb.append("'s lastWakeupTime from= ");
                                            sb.append(DateFormat.getDateTimeInstance().format(new Date(jOptLong)));
                                            sb.append(" to= ");
                                            sb.append(DateFormat.getDateTimeInstance().format(new Date(c446690HWu.LJFF)));
                                            C0HTH.LIZ("BDAlliance", StringBuilderCache.release(sb));
                                            jSONArrayOptJSONArray.put(i, jSONObjectOptJSONObject);
                                        }
                                    }
                                }
                                i++;
                            }
                            jSONObject.put("partners", jSONArrayOptJSONArray);
                            ((C0HWM) C443700HLh.LIZ.LJIIJJI()).LIZJ(c446700HWv.LIZLLL).LLD(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.all.h.PartnerWakeUpHelper$4", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            });
        }
    }
}
