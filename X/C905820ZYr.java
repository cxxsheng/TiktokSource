package X;

import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ZYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905820ZYr extends C0ZY7 {
    public final LivePlayerClient a;
    public Integer b;

    public C905820ZYr(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onSei(String str) {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        JSONObject seiJsonCache;
        Integer numValueOf;
        if (str != null && (iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) != null && (seiJsonCache = iLivePlayerHostServiceHostService.readSeiJsonCache(str)) != null && (numValueOf = Integer.valueOf(seiJsonCache.optInt("cae_category", -1))) != null && numValueOf.intValue() != -1) {
            this.b = numValueOf;
        }
    }
}
