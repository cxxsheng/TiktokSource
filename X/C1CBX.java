package X;

import com.minigame.merge.miniapp.ad.model.AdType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1CBX, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CBX extends C1CBU {
    public final boolean LIZIZ;

    @Override // X.C1CBU
    public JSONObject LIZ(JSONObject jsonObject) throws JSONException {
        AdType adType;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        if (this.LIZIZ) {
            adType = AdType.APP_VIDEO_PATCH_AD_PRE;
        } else {
            adType = AdType.APP_VIDEO_PATCH_AD_POST;
        }
        jsonObject.put("adType", adType.getStrType());
        return jsonObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1CBX(String name, boolean z) {
        super(name);
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZIZ = z;
    }
}
