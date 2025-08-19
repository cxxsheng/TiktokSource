package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Fk1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319501Fk1 {
    public final String LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public final int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoConfigV2(packageName='");
        sb.append(this.LIZ);
        sb.append("', needPreDownload=");
        sb.append(this.LIZIZ);
        sb.append(", needPreLoad=");
        sb.append(this.LIZJ);
        sb.append(", autoDownloadDevice=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C2319501Fk1(com.bytedance.mira.plugin.Plugin r5) {
        /*
            r4 = this;
            java.lang.String r0 = "plugin"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r4.<init>()
            java.lang.String r1 = r5.a
            java.lang.String r0 = "mPackageName"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            r4.LIZ = r1
            r3 = 0
            r4.LIZJ = r3
            java.lang.String r0 = "autoDownloadDevice"
            java.lang.Object r0 = r5.LJJIFFI(r0)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L65
            int r2 = r0.intValue()
        L22:
            r4.LIZLLL = r2
            java.lang.String r0 = "autoDownload"
            java.lang.Object r0 = r5.LJJIFFI(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            if (r0 == 0) goto L53
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct r0 = X.C3197015s.LIZ()
            if (r0 != 0) goto L60
            boolean r0 = X.C3197015s.LIZIZ
        L3c:
            if (r0 == 0) goto L4c
            com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct r0 = X.C3197015s.LIZ()
            if (r0 != 0) goto L56
            com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct$DeviceType r1 = com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct.DeviceType.ALL
        L46:
            boolean r0 = r1.match(r2)
            if (r0 == 0) goto L53
        L4c:
            boolean r0 = X.C2319651FkG.LIZJ()
            if (r0 != 0) goto L53
            r3 = 1
        L53:
            r4.LIZIZ = r3
            return
        L56:
            com.ss.android.ugc.aweme.plugin.autodownload.model.DownloadOnDemandStruct$DeviceType r1 = r0.LIZ()
            java.lang.String r0 = "getDeviceType(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            goto L46
        L60:
            boolean r0 = r0.LIZJ()
            goto L3c
        L65:
            r2 = 2
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319501Fk1.<init>(com.bytedance.mira.plugin.Plugin):void");
    }
}
