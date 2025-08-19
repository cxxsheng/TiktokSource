package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.monitor.cloudmessage.entity.ConsumerResult;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HRo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445330HRo extends AbstractC445230HRe {
    public C0HS9 LIZIZ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "abtest";
    }

    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) throws JSONException {
        JSONObject jSONObject = new JSONObject(c445400HRv.LIZ);
        if (this.LIZIZ == null) {
            return false;
        }
        if (AbstractC445230HRe.LJ(jSONObject, c445400HRv)) {
            return true;
        }
        if (TextUtils.isEmpty(jSONObject.optString("field"))) {
            return false;
        }
        Object obj = jSONObject.get("value");
        this.LIZIZ.getClass();
        this.LIZIZ.getClass();
        String strOptString = jSONObject.optString("spKey");
        C0HS4 c0hs4 = (C0HS4) this.LIZIZ;
        c0hs4.getClass();
        if (obj != null) {
            if (C445420HRx.LIZIZ == null) {
                synchronized (C445420HRx.class) {
                    if (C445420HRx.LIZIZ == null) {
                        C445420HRx.LIZIZ = new C445420HRx();
                    }
                }
            }
            C445420HRx.LIZIZ.getClass();
            SharedPreferences.Editor editorEdit = C445420HRx.LIZ.edit();
            if (obj instanceof String) {
                editorEdit.putString(strOptString, (String) obj);
            } else if (obj instanceof Integer) {
                editorEdit.putInt(strOptString, ((Integer) obj).intValue());
            } else if (obj instanceof Float) {
                editorEdit.putFloat(strOptString, ((Float) obj).floatValue());
            } else if (obj instanceof Long) {
                editorEdit.putLong(strOptString, ((Long) obj).longValue());
            } else if (obj instanceof Boolean) {
                editorEdit.putBoolean(strOptString, ((Boolean) obj).booleanValue());
            }
            editorEdit.apply();
        }
        c0hs4.LIZ = ConsumerResult.build(true, null, null);
        ConsumerResult consumerResult = ((C0HS4) this.LIZIZ).LIZ;
        if (consumerResult.isSuccess()) {
            AbstractC445230HRe.LJIIIZ(c445400HRv);
            return true;
        }
        AbstractC445230HRe.LJII(consumerResult.getErrMsg(), consumerResult.getSpecificParams(), c445400HRv);
        return true;
    }
}
