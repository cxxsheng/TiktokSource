package X;

import com.bytedance.android.ad.sdk.utils.StringToJsonAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.model.SdkAbTestParams;

/* renamed from: X.18ts, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21472518ts implements InterfaceC891803Tt {

    @SerializedName("web_config")
    @JsonAdapter(StringToJsonAdapterFactory.class)
    public final C21472718tu a;

    @SerializedName("sdk_abtest_params")
    @JsonAdapter(StringToJsonAdapterFactory.class)
    public SdkAbTestParams b;

    @SerializedName("inspire_ad_info")
    public final C21486918wC c;

    public final C21486918wC LIZ() {
        return this.c;
    }

    public final SdkAbTestParams LIZIZ() {
        return this.b;
    }

    public final C21472718tu LIZJ() {
        return this.a;
    }
}
