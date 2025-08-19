package X;

import O.O;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19nv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21690419nv {
    public final Context LIZ;
    public final InterfaceC21690219nt LIZIZ;
    public final String LIZJ;

    public C21690419nv(Context context, C21690119ns c21690119ns) {
        String str;
        this.LIZ = context;
        this.LIZIZ = c21690119ns;
        int i = C21690619nx.LIZ[C21690519nw.LIZLLL.ordinal()];
        if (i != 1) {
            if (i != 2 && i == 3) {
                str = "https://baichuan-sdk.taobao.com/%s/%s/lt_rule.htm?";
            } else {
                str = "";
            }
        } else {
            str = "https://pre-baichuan-sdk.taobao.com/%s/%s/lt_rule.htm?";
        }
        String str2 = String.format(str, C21690519nw.LJFF, "android");
        new StringBuilder();
        this.LIZJ = O.C(str2, "k=", Uri.encode(C21690519nw.LIZ, "UTF-8"), "&v=", Uri.encode(C21690519nw.LIZJ, "UTF-8"), "&t=", Uri.encode(C21690519nw.LIZIZ, "UTF-8"), "&o=", Uri.encode(Build.VERSION.RELEASE, "UTF-8"), "&m=", Uri.encode(Build.MODEL, "UTF-8"));
    }

    public static void LIZ(StringBuilder sb, Object obj) throws JSONException {
        if (obj == null) {
            return;
        }
        if (obj instanceof JSONObject) {
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String next = itKeys.next();
                    if (!next.equals("sign")) {
                        Object obj2 = jSONObject.get(next);
                        if (obj2 != null) {
                            sb.append(next);
                        }
                        LIZ(sb, obj2);
                    }
                } catch (JSONException e) {
                    e.getMessage();
                }
            }
            return;
        }
        if (obj instanceof JSONArray) {
            JSONArray jSONArray = (JSONArray) obj;
            for (int i = 0; i < jSONArray.length(); i++) {
                try {
                    LIZ(sb, jSONArray.get(i));
                } catch (JSONException e2) {
                    e2.getMessage();
                }
            }
            return;
        }
        sb.append(obj);
        return;
        int i2 = C1278940jHF.LIZ;
    }

    public static boolean LIZIZ(String str, String str2) {
        String strLIZ;
        StringBuilder sb = new StringBuilder();
        try {
            LIZ(sb, new JSONObject(str2));
            try {
                sb.append("ALITRADE20160628");
                char[] charArray = sb.toString().toCharArray();
                Arrays.sort(charArray);
                strLIZ = C440210H7w.LIZ(new String(charArray).getBytes("UTF-8"));
            } catch (UnsupportedEncodingException e) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("生成摘要错误");
                sb2.append(e.getMessage());
                StringBuilderCache.release(sb2);
                int i = C1278940jHF.LIZ;
                strLIZ = null;
            }
        } catch (JSONException e2) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("json解析异常: msg=");
            sb3.append(e2.getMessage());
            StringBuilderCache.release(sb3);
            int i2 = C1278940jHF.LIZ;
            strLIZ = "";
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            return strLIZ.equals(str);
        }
        return false;
    }
}
