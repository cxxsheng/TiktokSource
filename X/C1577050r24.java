package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.0r24, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577050r24 {

    @SerializedName("room_id")
    public long LIZ;

    @SerializedName("item_type")
    public String LIZIZ;

    @SerializedName("item_id")
    public String LIZJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LIZLLL;

    @SerializedName("schema")
    public String LJ;

    public final Map<String, String> LIZ() {
        HashMap map = new HashMap();
        map.put("room_id", String.valueOf(this.LIZ));
        map.put("item_type", this.LIZIZ);
        map.put("item_id", this.LIZJ);
        if (!TextUtils.isEmpty(this.LIZLLL)) {
            map.put(MiPushMessage.KEY_EXTRA, this.LIZLLL);
        }
        if (!TextUtils.isEmpty(this.LJ)) {
            map.put("schema", this.LJ);
        }
        return map;
    }
}
