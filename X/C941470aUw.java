package X;

/* renamed from: X.0aUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C941470aUw {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C941480aUx LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r6) {
        /*
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0aUx r4 = new X.0aUx
            java.lang.String r0 = r6.getAid()
            if (r0 != 0) goto Lf
            java.lang.String r0 = ""
        Lf:
            r4.<init>(r0)
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.getLiveRoom()
            r5 = 0
            if (r0 == 0) goto L69
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(r0)
        L1d:
            r4.LIZJ = r0
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.getLiveRoom()
            r3 = 0
            r1 = 1
            if (r0 == 0) goto L67
            boolean r0 = r0.isMergeVSRoom()
            if (r0 != r1) goto L67
            r0 = 1
        L2e:
            r2 = 2
            if (r0 == 0) goto L54
            java.lang.Class<com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService> r0 = com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService.class
            java.lang.Object r1 = com.ss.android.ugc.MonsterSingleTon.getServiceFromMap(r0, r3)
            if (r1 == 0) goto L4f
            com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService r1 = (com.ss.android.ugc.aweme.o.oplayer.client.live.OILivePlayHelperService) r1
        L3b:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.getLiveRoom()
            if (r0 == 0) goto L45
            com.bytedance.android.livesdkapi.depend.model.live.Room r5 = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(r0)
        L45:
            int r0 = r1.LIZJ(r5)
            if (r0 != r2) goto L4c
        L4b:
            r3 = 1
        L4c:
            r4.LJ = r3
            return r4
        L4f:
            com.ss.android.ugc.aweme.live.OLivePlayHelperServiceImpl r1 = com.ss.android.ugc.aweme.live.OLivePlayHelperServiceImpl.LIZLLL()
            goto L3b
        L54:
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r6.getLiveRoom()
            if (r0 == 0) goto L4b
            com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl r0 = r0.getStreamUrl()
            if (r0 == 0) goto L4b
            int r0 = r0.getStreamOrientation()
            if (r0 != r2) goto L4b
            goto L4c
        L67:
            r0 = 0
            goto L2e
        L69:
            r0 = r5
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C941470aUw.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):X.0aUx");
    }
}
