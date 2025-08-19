package X;

import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.android.sdk.bdticketguard.TicketGuardManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.body.decrypt.decoder.BodyStructType;
import com.bytedance.timon.network.body.decrypt.zdp.ZdpSdkManager;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0iLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243330iLo {
    public static Object LIZJ(Object obj) {
        if (obj.toString().length() == 0) {
            return obj;
        }
        TicketGuardManager ticketGuardManager = C812780Vnl.LIZ;
        if (ticketGuardManager != null) {
            byte[] bArrDecode = Base64.decode(obj.toString(), 0);
            Intrinsics.checkExpressionValueIsNotNull(bArrDecode, "Base64.decode(this, Base64.DEFAULT)");
            byte[] bArrDecrypt = ticketGuardManager.decrypt(bArrDecode);
            if (bArrDecrypt != null) {
                return new String(bArrDecrypt, Charsets.UTF_8);
            }
        }
        throw new NullPointerException("TicketGuardFramework decrypt failed the result is null");
    }

    public static void LIZ(C1243340iLp c1243340iLp, Object obj) throws JSONException {
        Object obj2;
        Object objOpt;
        boolean z;
        if (c1243340iLp == null) {
            return;
        }
        BodyStructType bodyStructType = c1243340iLp.LIZ;
        if (bodyStructType == BodyStructType.MAP) {
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkExpressionValueIsNotNull(itKeys, "target.keys()");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt2 = jSONObject.opt(next);
                    if (objOpt2 != null) {
                        if (!(objOpt2 instanceof JSONObject) && !(objOpt2 instanceof JSONArray)) {
                            jSONObject.put(next, LIZJ(objOpt2));
                        } else {
                            LIZ(c1243340iLp.LIZJ, objOpt2);
                        }
                    }
                }
                return;
            }
            return;
        }
        if (bodyStructType == BodyStructType.ARRAY) {
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    Object element = jSONArray.opt(i);
                    if (!(element instanceof JSONObject) && !(element instanceof JSONArray)) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        C1243340iLp c1243340iLp2 = c1243340iLp.LIZJ;
                        Intrinsics.checkExpressionValueIsNotNull(element, "element");
                        LIZ(c1243340iLp2, element);
                    } else {
                        Intrinsics.checkExpressionValueIsNotNull(element, "element");
                        jSONArray.put(i, LIZJ(element));
                    }
                }
                return;
            }
            return;
        }
        boolean z2 = obj instanceof JSONObject;
        if (!z2) {
            obj2 = null;
        } else {
            obj2 = obj;
        }
        JSONObject jSONObject2 = (JSONObject) obj2;
        if (jSONObject2 != null && (objOpt = jSONObject2.opt(c1243340iLp.LIZIZ)) != null) {
            if (!(objOpt instanceof JSONObject) && !(objOpt instanceof JSONArray)) {
                if (!z2) {
                    obj = null;
                }
                JSONObject jSONObject3 = (JSONObject) obj;
                if (jSONObject3 != null) {
                    jSONObject3.put(c1243340iLp.LIZIZ, LIZJ(objOpt));
                    return;
                }
                return;
            }
            LIZ(c1243340iLp.LIZJ, objOpt);
        }
    }

    public static C1243290iLk LIZIZ(String str, String str2) {
        BodyStructType bodyStructType;
        if (str2.length() != 0 && 0 == 0) {
            JSONArray jSONArray = new JSONArray(str2);
            ArrayList arrayList = new ArrayList();
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                String string = JSONArrayProtectorUtils.getString(jSONArray, i);
                Intrinsics.checkExpressionValueIsNotNull(string, "origins.getString(i)");
                C1243340iLp c1243340iLp = null;
                while (true) {
                    C1243340iLp c1243340iLp2 = c1243340iLp;
                    for (String str3 : StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"::"}, false, 0, 6, (Object) null)) {
                        BodyStructType.Companion.getClass();
                        if (!Intrinsics.areEqual(str3, "<id>") && !Intrinsics.areEqual(str3, "<norm>") && !Intrinsics.areEqual(str3, "<form>") && !Intrinsics.areEqual(str3, "<cn_key>")) {
                            if (Intrinsics.areEqual(str3, "<idx>")) {
                                bodyStructType = BodyStructType.ARRAY;
                            } else {
                                bodyStructType = BodyStructType.OBJECT;
                            }
                        } else {
                            bodyStructType = BodyStructType.MAP;
                        }
                        if (c1243340iLp2 == null) {
                            break;
                        }
                        C1243340iLp c1243340iLp3 = new C1243340iLp(bodyStructType, str3, 4);
                        c1243340iLp2.LIZJ = c1243340iLp3;
                        c1243340iLp2 = c1243340iLp3;
                    }
                    c1243340iLp = new C1243340iLp(bodyStructType, str3, 4);
                }
                if (c1243340iLp != null) {
                    arrayList.add(c1243340iLp);
                }
            }
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    LIZ((C1243340iLp) it.next(), jSONObject);
                }
                ZdpSdkManager.LIZLLL = 0;
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkExpressionValueIsNotNull(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "obj.toString()");
                return new C1243290iLk("", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.tim.n.body.decrypt.dec.BodyStructDescribeDecoder", "dec1", "java/lang/Throwable", ProfileManager.VERSION);
                String message = th.getMessage();
                if (message == null) {
                    message = "decrypt failed,unknown reason";
                }
                ZdpSdkManager.LIZLLL++;
                return new C1243290iLk(message, str);
            }
        }
        return new C1243290iLk("config parse failed", str);
    }
}
