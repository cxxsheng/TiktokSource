package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.ai.impl.recognition.vision.task.DetectTaskException;
import com.bytedance.android.live.core.utils.FileUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.IOException;
import java.util.ArrayDeque;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0ZmO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913850ZmO extends C913540Zlt implements InterfaceC913700Zm9 {
    public final InterfaceC913870ZmQ d;

    @Override // X.InterfaceC913700Zm9
    public final void LJII(int i, Bitmap bitmap) {
    }

    public C913850ZmO(InterfaceC913870ZmQ interfaceC913870ZmQ) {
        this.d = interfaceC913870ZmQ;
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIIIIZZ(int i, Bitmap bitmap, C913570Zlw c913570Zlw) throws IOException {
        String string;
        InterfaceC913870ZmQ interfaceC913870ZmQ = this.d;
        JSONObject jSONObject = c913570Zlw.LIZ;
        C913860ZmP c913860ZmP = (C913860ZmP) interfaceC913870ZmQ;
        c913860ZmP.getClass();
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("results");
        if (jSONObjectOptJSONObject == null) {
            c913860ZmP.LIZIZ();
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("texts");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            string = "";
        } else {
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < jSONArrayOptJSONArray.length(); i2++) {
                String strOptString = jSONArrayOptJSONArray.optJSONObject(i2).optString("text", "");
                if (!TextUtils.isEmpty(strOptString)) {
                    sb.append(strOptString);
                }
            }
            string = sb.toString();
        }
        if (!TextUtils.isEmpty(string)) {
            C913860ZmP.LIZ("ocr_recognize_result", C913920ZmV.c, string);
        }
        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject2 == null) {
            c913860ZmP.LIZIZ();
            return;
        }
        String strOptString2 = jSONObjectOptJSONObject2.optString("box_to_text", "");
        if (!TextUtils.isEmpty(strOptString2)) {
            C913860ZmP.LIZ("ocr_detect_result", C913920ZmV.c, strOptString2);
        }
        c913860ZmP.LIZIZ();
        if (!((ArrayDeque) c913860ZmP.LIZJ).isEmpty()) {
            return;
        }
        FileUtils.writeFile(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(C442650HHg.LIZ()), "ocr_flag").getAbsolutePath(), "done");
    }

    @Override // X.InterfaceC913700Zm9
    public final void LJIILL(int i, Bitmap bitmap, C913570Zlw c913570Zlw, DetectTaskException detectTaskException) {
        ((C913860ZmP) this.d).LIZIZ();
    }
}
