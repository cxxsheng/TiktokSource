package X;

import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Kr6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public class C534570Kr6 extends BaseRoomParamsProducer {
    public C534570Kr6(Object obj) {
        super(obj);
    }

    public static void LJIILIIL(Bundle bundle, Object obj, String str, String str2) throws JSONException {
        JSONObject jSONObject;
        if (bundle == null || obj == null) {
            return;
        }
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str2, new char[]{','}, false, 0, 6, (Object) null);
        if (listSplit$default != null) {
            String string = bundle.getString(str);
            if (string != null) {
                try {
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.l.com14.roo2.par16.bus17", "tjsonob", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                if (LoaderUtils.INSTANCE.isNotNullOrEmpty(string)) {
                    jSONObject = new JSONObject(string);
                } else {
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    jSONObject = new JSONObject();
                }
            } else {
                jSONObject = new JSONObject();
            }
            int size = listSplit$default.size();
            JSONObject jSONObjectOptJSONObject = jSONObject;
            for (int i = 0; i < size; i++) {
                Object obj2 = listSplit$default.get(i);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                String str3 = (String) obj2;
                if (jSONObjectOptJSONObject != null) {
                    if (i == listSplit$default.size() - 1) {
                        if (jSONObjectOptJSONObject.has(str3)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("key conflict: ");
                            sb.append(str3);
                            C1EWF.LIZIZ(4, "RoomParamsProducer", StringBuilderCache.release(sb));
                        }
                        jSONObjectOptJSONObject.put(str3, obj);
                    } else {
                        if (!jSONObjectOptJSONObject.has(str3)) {
                            jSONObjectOptJSONObject.put(str3, new JSONObject());
                        }
                        jSONObjectOptJSONObject = jSONObjectOptJSONObject.optJSONObject(str3);
                    }
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
                bundle.putString(str, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }
}
