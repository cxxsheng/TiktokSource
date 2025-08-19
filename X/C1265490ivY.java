package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0ivY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1265490ivY {
    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        int i;
        String str;
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("history_message");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("current_message");
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("history_details");
        JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("block_stack");
        if (jSONObjectOptJSONObject2 == null) {
            JSONObject jSONObject2 = new JSONObject();
            C1265410ivQ.LJIIIZ(jSONObject2, "longestMsgType", "no_details");
            C1265410ivQ.LJIIIZ(jSONObject2, "longestMsg", "no_details");
            C1265410ivQ.LJIIIZ(jSONObject, "history_details", jSONObject2);
            return;
        }
        if (jSONArrayOptJSONArray != null && jSONArrayOptJSONArray.length() != 0) {
            long jOptLong = jSONObject.optLong("crash_time");
            long jOptLong2 = jSONObjectOptJSONObject2.optLong("last_wall_time");
            long jOptLong3 = jSONObjectOptJSONObject2.optLong("last_cpu_time");
            long jOptLong4 = 0;
            if (jOptLong != 0 && jOptLong2 != 0 && jOptLong3 != 0) {
                C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgType", "not_found");
                C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsg", "not_found");
                if (jOptLong > jOptLong2 && jSONObjectOptJSONObject != null) {
                    jOptLong4 = jSONObjectOptJSONObject.optLong("currentMessageCost");
                    long j = jOptLong - jOptLong2;
                    if (j < jOptLong4) {
                        jOptLong4 = j;
                    }
                    LIZ(jSONArrayOptJSONArray2, jSONObjectOptJSONObject, jOptLong2, true);
                }
                if (jOptLong4 < 5000) {
                    long j2 = jOptLong - jOptLong2;
                    long j3 = jOptLong4;
                    i = -1;
                    for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0 && j2 < ImSdkSlowDbOpCostLimitSettings.DEFAULT; length--) {
                        JSONObject jSONObjectOptJSONObject3 = jSONArrayOptJSONArray.optJSONObject(length);
                        if (jSONObjectOptJSONObject3 != null) {
                            long jOptLong5 = jSONObjectOptJSONObject3.optLong("duration");
                            j2 += jOptLong5;
                            LIZ(jSONArrayOptJSONArray2, jSONObjectOptJSONObject3, jOptLong - j2, false);
                            if (j2 > 2500 && jOptLong5 > j3) {
                                i = length;
                                j3 = jOptLong5;
                            }
                        }
                    }
                } else {
                    i = -1;
                }
                if (i >= 0) {
                    for (int length2 = jSONArrayOptJSONArray.length() - 1; length2 >= i; length2--) {
                        JSONObject jSONObjectOptJSONObject4 = jSONArrayOptJSONArray.optJSONObject(length2);
                        if (jSONObjectOptJSONObject4 != null) {
                            jOptLong2 -= jSONObjectOptJSONObject4.optLong("duration");
                            jOptLong3 -= jSONObjectOptJSONObject4.optLong("cpuDuration");
                        }
                    }
                    JSONObject jSONObjectOptJSONObject5 = jSONArrayOptJSONArray.optJSONObject(i);
                    if (jSONObjectOptJSONObject5 != null) {
                        long jOptLong6 = jSONObjectOptJSONObject5.optLong("duration");
                        long jOptLong7 = jSONObjectOptJSONObject5.optLong("cpuDuration");
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgWallDuration", Long.valueOf(jOptLong6));
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMessageCpuDuration", Long.valueOf(jOptLong7));
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgStartCpuTime", Long.valueOf(jOptLong3));
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgEndCpuTime", Long.valueOf(jOptLong3 + jOptLong7));
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgStartWallTime", Long.valueOf(jOptLong2));
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgEndWallTime", Long.valueOf(jOptLong2 + jOptLong6));
                        int iOptInt = jSONObjectOptJSONObject5.optInt("type");
                        if (iOptInt == 1) {
                            if (jOptLong7 <= 1) {
                                str = "idle";
                            } else if (2 * jOptLong7 > jOptLong6) {
                                str = "native_busy";
                            } else if (jOptLong7 * 10 < jOptLong6) {
                                str = "native_lock";
                            } else {
                                str = "native_unknown";
                            }
                        } else if (iOptInt == 8) {
                            if (2 * jOptLong7 > jOptLong6) {
                                str = "java_busy";
                            } else if (jOptLong7 * 10 < jOptLong6) {
                                str = "java_lock";
                            } else {
                                str = "java_unknown";
                            }
                        } else {
                            str = LiveAudienceAvatarConfig.DEFAULT;
                        }
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgType", str);
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsg", jSONObjectOptJSONObject5.optString("message"));
                        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgBlockStack", jSONObjectOptJSONObject5.optString("block_stack"));
                        return;
                    }
                    return;
                }
                if (jSONObjectOptJSONObject != null) {
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgWallDuration", Long.valueOf(jOptLong4));
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMessageCpuDuration", -1);
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgStartCpuTime", Long.valueOf(jOptLong3));
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgEndCpuTime", -1);
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgStartWallTime", Long.valueOf(jOptLong2));
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgEndWallTime", Long.valueOf(jOptLong2 + jOptLong4));
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgType", "current");
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsg", jSONObjectOptJSONObject.optString("message"));
                    C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgBlockStack", jSONObjectOptJSONObject.optString("block_stack"));
                    return;
                }
                return;
            }
            C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgType", "no_last_times");
            C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsg", "no_last_times");
            return;
        }
        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsgType", "no_history");
        C1265410ivQ.LJIIIZ(jSONObjectOptJSONObject2, "longestMsg", "no_history");
    }

    public static void LIZ(JSONArray jSONArray, JSONObject jSONObject, long j, boolean z) {
        long jOptLong;
        try {
            if (z) {
                jOptLong = jSONObject.optLong("currentMessageCost");
            } else {
                jOptLong = jSONObject.optLong("duration");
            }
            if (jSONArray != null) {
                long j2 = jOptLong + j;
                for (int i = 0; i < jSONArray.length(); i++) {
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i);
                    long jOptLong2 = jSONObjectOptJSONObject.optLong("time");
                    if (jOptLong2 >= j && jOptLong2 <= j2) {
                        String strOptString = jSONObjectOptJSONObject.optString("trace");
                        if (strOptString != null) {
                            C1265410ivQ.LJIIIZ(jSONObject, "block_stack", strOptString);
                            return;
                        }
                        return;
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.loo5.LooperMessageParser", "addBlockStack", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }
}
