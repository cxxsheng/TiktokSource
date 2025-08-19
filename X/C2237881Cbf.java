package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cbf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237881Cbf {

    @SerializedName("pre_download_type")
    public String LIZ;

    @SerializedName("plugin_list")
    public String[] LIZIZ;

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C2237881Cbf(String preDownloadType, String[] pluginList) {
        Intrinsics.checkNotNullParameter(preDownloadType, "preDownloadType");
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        this.LIZ = preDownloadType;
        this.LIZIZ = pluginList;
    }
}
