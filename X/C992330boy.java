package X;

import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0boy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992330boy implements InterfaceC992870bpq {
    public final InterfaceC992870bpq LIZ;
    public final NearbyPageType LIZIZ;

    @Override // X.InterfaceC992870bpq
    public final String getName() {
        return this.LIZ.getName();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    @Override // X.InterfaceC992870bpq
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEvent(X.InterfaceC978770bT6 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r1 = r6.getParams()
            r4 = 0
            r2 = -1
            if (r1 == 0) goto L4f
            boolean r0 = r1 instanceof org.json.JSONObject
            if (r0 != 0) goto L12
            r1 = r4
        L12:
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            if (r1 == 0) goto L4f
            java.lang.String r0 = "nearby_request_mode"
            int r3 = r1.optInt(r0, r2)
        L1c:
            java.lang.Object r1 = r6.getParams()
            if (r1 == 0) goto L35
            boolean r0 = r1 instanceof org.json.JSONObject
            if (r0 != 0) goto L27
            r1 = r4
        L27:
            org.json.JSONObject r1 = (org.json.JSONObject) r1
            if (r1 == 0) goto L35
            java.lang.String r0 = "page_type"
            int r0 = r1.optInt(r0, r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L35:
            int r2 = X.C547560LSt.LIZIZ(r2, r4)
            com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r1 = X.C992510bpG.LIZ(r3)
            com.ss.android.ugc.aweme.nearby.NearbyFeedStyle r0 = com.ss.android.ugc.aweme.nearby.NearbyFeedStyle.DUAL
            if (r1 != r0) goto L4e
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = r5.LIZIZ
            int r0 = X.C979750bUg.LJI(r0)
            if (r2 != r0) goto L4e
            X.0bpq r0 = r5.LIZ
            r0.onEvent(r6)
        L4e:
            return
        L4f:
            r3 = -1
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C992330boy.onEvent(X.0bT6):void");
    }

    public C992330boy(InterfaceC992870bpq subscriber, NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = subscriber;
        this.LIZIZ = pageType;
    }
}
