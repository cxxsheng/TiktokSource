package X;

import com.ss.android.ad.lynx.api.ICallback;
import com.ss.android.ad.lynx.api.model.AdJs2NativeParams;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.18o9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public abstract class AbstractC21437018o9 {
    public final AdJs2NativeParams LIZ;
    public final int LIZIZ;

    public AbstractC21437018o9(int i, AdJs2NativeParams adJs2NativeParams) {
        this.LIZ = adJs2NativeParams;
        this.LIZIZ = i;
    }

    public static void LIZ(AbstractC21437018o9 abstractC21437018o9, ICallback iCallback, int i, String str) {
        abstractC21437018o9.getClass();
        Intrinsics.checkNotNullParameter(iCallback, "<this>");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", i);
        jSONObject.put("msg", str);
        iCallback.invoke(jSONObject);
    }
}
