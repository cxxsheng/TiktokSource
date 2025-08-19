package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.route_monitor.impl.route_out.components_config.SingleIntentComponentConfig;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.01Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C382501Tw {
    public static final C382501Tw LIZJ = new C382501Tw(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("com.tencent.mm.plugin.openapi.Intent.ACTION_HANDLE_APP_REGISTER", new SingleIntentComponentConfig("com.tencent.mm", ""))), MapsKt__MapsKt.emptyMap());

    @SerializedName("actionInfo")
    public final Map<String, SingleIntentComponentConfig> LIZ;

    @SerializedName("packageNameInfo")
    public final Map<String, List<String>> LIZIZ;

    public final Map<String, SingleIntentComponentConfig> LIZ() {
        return this.LIZ;
    }

    public final Map<String, List<String>> LIZIZ() {
        return this.LIZIZ;
    }

    public C382501Tw() {
        this(MapsKt__MapsKt.mutableMapOf(TuplesKt.to("com.tencent.mm.plugin.openapi.Intent.ACTION_HANDLE_APP_REGISTER", new SingleIntentComponentConfig("com.tencent.mm", ""))), MapsKt__MapsKt.emptyMap());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C382501Tw(Map<String, SingleIntentComponentConfig> map, Map<String, ? extends List<String>> map2) {
        this.LIZ = map;
        this.LIZIZ = map2;
    }
}
