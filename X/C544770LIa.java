package X;

import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.GsonUtil;

/* renamed from: X.0LIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C544770LIa implements C0LFS {

    @SerializedName("music_id")
    public String LIZ;

    @SerializedName("music_name")
    public String LIZIZ;

    @SerializedName("music_author_name")
    public String LIZJ;

    @SerializedName("thumb_url")
    public String LIZLLL;

    @SerializedName("music_msg_type")
    public int LJ;

    @Override // X.C0LFS
    public final int type() {
        return 10;
    }

    @Override // X.C0LFS
    public final boolean checkArgs() {
        if (!TextUtils.isEmpty(this.LIZ) && !TextUtils.isEmpty(this.LIZIZ) && !TextUtils.isEmpty(this.LIZJ)) {
            return true;
        }
        return false;
    }

    @Override // X.C0LFS
    public final void serialize(Bundle bundle) {
        bundle.putString("_aweme_open_sdk_params_dsp_music_object", GsonProtectorUtils.toJson(GsonUtil.getGson(), this));
    }

    @Override // X.C0LFS
    public final void unserialize(Bundle bundle) {
        String string;
        C544770LIa c544770LIa;
        if (bundle != null && (string = bundle.getString("_aweme_open_sdk_params_dsp_music_object")) != null && (c544770LIa = (C544770LIa) GsonProtectorUtils.fromJson(GsonUtil.getGson(), string, C544770LIa.class)) != null) {
            this.LIZ = c544770LIa.LIZ;
            this.LIZIZ = c544770LIa.LIZIZ;
            this.LIZJ = c544770LIa.LIZJ;
            this.LJ = c544770LIa.LJ;
            this.LIZLLL = c544770LIa.LIZLLL;
        }
    }
}
