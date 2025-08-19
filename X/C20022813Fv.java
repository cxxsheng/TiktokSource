package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20022813Fv<ORIGIN_MODEL> {
    public C13FQ LIZ;
    public C20023013Fx LIZIZ;
    public boolean LIZJ;
    public C13GK<ORIGIN_MODEL> LIZLLL;
    public C13EO LJ;
    public boolean LJFF;
    public C13G6<ORIGIN_MODEL> LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final int LJIIJ;
    public final int LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;

    public C20022813Fv(int i, String appId, String businessName, String functionName, String prepareFunctionName, int i2, String clientVersion, String str, int i3) {
        String rankEventName;
        functionName = (i3 & 4) != 0 ? "adjust_aweme_list" : functionName;
        prepareFunctionName = (i3 & 8) != 0 ? "prepareData" : prepareFunctionName;
        i = (i3 & 16) != 0 ? -1 : i;
        i2 = (i3 & 32) != 0 ? 1 : i2;
        clientVersion = (i3 & 64) != 0 ? "" : clientVersion;
        String idlVersion = (i3 & 128) == 0 ? str : "";
        if ((i3 & 256) != 0) {
            rankEventName = "ad_client_ai_rerank_trace";
        } else {
            rankEventName = null;
        }
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(businessName, "businessName");
        Intrinsics.checkNotNullParameter(functionName, "functionName");
        Intrinsics.checkNotNullParameter(prepareFunctionName, "prepareFunctionName");
        Intrinsics.checkNotNullParameter(clientVersion, "clientVersion");
        Intrinsics.checkNotNullParameter(idlVersion, "idlVersion");
        Intrinsics.checkNotNullParameter(rankEventName, "rankEventName");
        this.LJII = appId;
        this.LJIIIIZZ = businessName;
        this.LJIIIZ = functionName;
        this.LJIIJ = i;
        this.LJIIJJI = i2;
        this.LJIIL = clientVersion;
        this.LJIILIIL = idlVersion;
        this.LJIILJJIL = rankEventName;
        this.LIZ = new C13FQ(false);
        this.LIZIZ = new C20023013Fx("dolphin_id", "feed_status", "feed_data", "feed_action_data", "feed_candidate_data", "recent_feed_list", "async_get_feed");
    }
}
