package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.0LDH, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LDH implements C0LFS {

    @SerializedName("text")
    public String LIZ;

    @Override // X.C0LFS
    public final int type() {
        return 1;
    }

    @Override // X.C0LFS
    public final boolean checkArgs() {
        return !TextUtils.isEmpty(this.LIZ);
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putString("_aweme_open_sdk_params_share_content_text", GsonProtectorUtils.toJson(GsonUtil.getGson(), this));
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        String string;
        C0LDH c0ldh;
        if (bundle != null && (string = bundle.getString("_aweme_open_sdk_params_share_content_text")) != null && (c0ldh = (C0LDH) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, C0LDH.class)) != null) {
            this.LIZ = c0ldh.LIZ;
        }
    }
}
