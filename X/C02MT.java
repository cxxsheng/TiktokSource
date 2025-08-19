package X;

import com.bytedance.android.ec.yata.common.protocol.data.DownLinkData;
import com.bytedance.android.shopping.abscontainer.arch.core.data.ResponseExtraFieldsDeserializer;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(ResponseExtraFieldsDeserializer.class)
/* renamed from: X.02MT, reason: invalid class name */
/* loaded from: classes.dex */
public class C02MT extends C02MU {

    @SerializedName("yata_data")
    public DownLinkData LIZJ;
    public final transient Map<String, Object> LIZLLL;

    public final DownLinkData LJ() {
        return this.LIZJ;
    }

    public C02MT() {
        this(null);
    }

    public final void LJFF(DownLinkData downLinkData) {
        this.LIZJ = downLinkData;
    }

    public C02MT(DownLinkData downLinkData) {
        this.LIZJ = downLinkData;
        this.LIZLLL = new LinkedHashMap();
    }
}
