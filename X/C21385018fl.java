package X;

import android.content.Context;
import android.os.Build;
import android.os.VibrationEffect;
import android.os.Vibrator;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18fl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21385018fl {
    public final Context LIZ;
    public final WeakReference<InterfaceC21385618fr> LIZIZ;
    public final WeakReference<InterfaceC21383918fa> LIZJ;
    public final Map<String, InterfaceC21384418ff> LIZLLL;

    public final InterfaceC21385618fr LIZ() {
        WeakReference<InterfaceC21385618fr> weakReference = this.LIZIZ;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    public C21385018fl(Context context, InterfaceC21385618fr interfaceC21385618fr, InterfaceC21383918fa interfaceC21383918fa) {
        HashMap map = new HashMap();
        this.LIZLLL = map;
        this.LIZ = context;
        this.LIZIZ = new WeakReference<>(interfaceC21385618fr);
        this.LIZJ = new WeakReference<>(interfaceC21383918fa);
        map.put("innovation_sendAdLog", new InterfaceC21384418ff() { // from class: X.18fs
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21385618frLIZ != null && jSONObject != null) {
                    interfaceC21385618frLIZ.LIZLLL(jSONObject);
                }
                return jSONObject2;
            }
        });
        map.put("innovation_feed_visible_status", new InterfaceC21384418ff() { // from class: X.18fj
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) throws JSONException {
                InterfaceC21383918fa interfaceC21383918fa2;
                WeakReference<InterfaceC21383918fa> weakReference = this.LIZ.LIZJ;
                if (weakReference == null) {
                    interfaceC21383918fa2 = null;
                } else {
                    interfaceC21383918fa2 = weakReference.get();
                }
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21383918fa2 != null) {
                    jSONObject2.put("visible", interfaceC21383918fa2.LIZLLL());
                }
                return jSONObject2;
            }
        });
        map.put("innovation_setVisible", new InterfaceC21384418ff() { // from class: X.18fq
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21385618frLIZ != null && jSONObject != null) {
                    interfaceC21385618frLIZ.LIZ(jSONObject.optBoolean("visible"));
                }
                return jSONObject2;
            }
        });
        map.put("innovation_getSelfPosition", new InterfaceC21384418ff() { // from class: X.18ft
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21385618frLIZ != null) {
                    return interfaceC21385618frLIZ.getViewSize();
                }
                return jSONObject2;
            }
        });
        map.put("innovation_appInfo", new InterfaceC21384418ff() { // from class: X.18fu
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21385618frLIZ != null) {
                    return interfaceC21385618frLIZ.getAppInfo();
                }
                return jSONObject2;
            }
        });
        map.put("innovation_userConvert", new InterfaceC21384418ff() { // from class: X.18fk
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21383918fa interfaceC21383918fa2;
                WeakReference<InterfaceC21383918fa> weakReference = this.LIZ.LIZJ;
                if (weakReference == null) {
                    interfaceC21383918fa2 = null;
                } else {
                    interfaceC21383918fa2 = weakReference.get();
                }
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21383918fa2 != null) {
                    interfaceC21383918fa2.LJ(jSONObject);
                }
                return jSONObject2;
            }
        });
        map.put("innovation_close", new InterfaceC21384418ff() { // from class: X.18fv
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21385618frLIZ != null) {
                    interfaceC21385618frLIZ.LIZIZ();
                }
                return jSONObject2;
            }
        });
        map.put("innovation_playable_haptic_engine_play_inner", new InterfaceC21384418ff() { // from class: X.18fm
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                if (this.LIZ.LIZ != null && jSONObject != null) {
                    int iOptInt = jSONObject.optInt("type");
                    Context context2 = this.LIZ.LIZ;
                    if (iOptInt == 7) {
                        Vibrator vibratorLIZ = C21386118fw.LIZ(context2);
                        if (vibratorLIZ != null && vibratorLIZ.hasVibrator()) {
                            if (Build.VERSION.SDK_INT >= 29) {
                                vibratorLIZ.vibrate(VibrationEffect.createOneShot(50L, BuildConfig.VERSION_CODE));
                            } else {
                                vibratorLIZ.vibrate(50L);
                            }
                        }
                    } else {
                        Vibrator vibratorLIZ2 = C21386118fw.LIZ(context2);
                        if (vibratorLIZ2 != null && vibratorLIZ2.hasVibrator()) {
                            if (Build.VERSION.SDK_INT >= 29) {
                                vibratorLIZ2.vibrate(VibrationEffect.createPredefined(0));
                            } else {
                                vibratorLIZ2.vibrate(30L);
                            }
                        }
                    }
                }
                return new JSONObject();
            }
        });
        map.put("innovation_showNativeInfoArea", new InterfaceC21384418ff() { // from class: X.18fp
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                if (interfaceC21385618frLIZ != null) {
                    interfaceC21385618frLIZ.LJ();
                }
                return new JSONObject();
            }
        });
        map.put("innovation_hideNativeInfoArea", new InterfaceC21384418ff() { // from class: X.18fo
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                if (interfaceC21385618frLIZ != null) {
                    interfaceC21385618frLIZ.LJFF();
                }
                return new JSONObject();
            }
        });
        map.put("innovation_getViewPositionInfo", new InterfaceC21384418ff() { // from class: X.18fn
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21385618fr interfaceC21385618frLIZ = this.LIZ.LIZ();
                if (interfaceC21385618frLIZ != null && jSONObject != null) {
                    return interfaceC21385618frLIZ.LIZJ(jSONObject.optString("viewTagName"));
                }
                return new JSONObject();
            }
        });
        map.put("innovation_notification", new InterfaceC21384418ff() { // from class: X.18fi
            @Override // X.InterfaceC21384418ff
            public final JSONObject invoke(JSONObject jSONObject) {
                InterfaceC21383918fa interfaceC21383918fa2;
                WeakReference<InterfaceC21383918fa> weakReference = this.LIZ.LIZJ;
                if (weakReference == null) {
                    interfaceC21383918fa2 = null;
                } else {
                    interfaceC21383918fa2 = weakReference.get();
                }
                JSONObject jSONObject2 = new JSONObject();
                if (interfaceC21383918fa2 != null && jSONObject != null) {
                    interfaceC21383918fa2.LJFF(jSONObject.optString("name"), jSONObject.optJSONObject("params"));
                }
                return jSONObject2;
            }
        });
    }
}
