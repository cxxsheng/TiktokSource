package com.bytedance.android.gamecp.base.gamedetail;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class UniversalBtnConfig implements IUniversalBtnConfig {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public int getBackground(Context context) {
        return this.LJI;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public String getMainText(Context context) {
        return this.LIZ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public int getMainTextColor(Context context) {
        return this.LIZJ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public String getSubText(Context context) {
        return this.LIZLLL;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public int getSubTextColor(Context context) {
        return this.LJFF;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig
    public final int getSubTextStyle(Context context) {
        return this.LIZIZ;
    }

    public final String getSubIcon(Context ctx) {
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        return this.LJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public UniversalBtnConfig(org.json.JSONObject r6, org.json.JSONObject r7) {
        /*
            r5 = this;
            r5.<init>()
            java.lang.String r0 = "#CC000000"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r5.LIZJ = r0
            r5.LJFF = r0
            r5.LJI = r0
            r3 = 0
            if (r6 == 0) goto L4e
            java.lang.String r0 = "text"
            java.lang.String r0 = r6.optString(r0)
        L18:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r5.LIZ = r0
            if (r6 == 0) goto L4c
            java.lang.String r0 = "sub_text"
            java.lang.String r0 = r6.optString(r0)
        L26:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r5.LIZLLL = r0
            if (r6 == 0) goto L4a
            java.lang.String r0 = "sub_icon"
            java.lang.String r0 = r6.optString(r0)
        L34:
            java.lang.String r0 = java.lang.String.valueOf(r0)
            r5.LJ = r0
            r2 = 0
            if (r7 == 0) goto L48
            java.lang.String r0 = "sub_text_rich_type"
            int r0 = r7.optInt(r0)
        L43:
            r5.LIZIZ = r0
            if (r7 == 0) goto L50
            goto L52
        L48:
            r0 = 0
            goto L43
        L4a:
            r0 = r3
            goto L34
        L4c:
            r0 = r3
            goto L26
        L4e:
            r0 = r3
            goto L18
        L50:
            r1 = r3
            goto L5e
        L52:
            java.lang.String r0 = "text_color"
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r0 == 0) goto L50
            java.lang.String r1 = X.C710602jF.LIZ(r0)     // Catch: java.lang.Throwable -> Lb1
        L5e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lb1
            if (r0 != 0) goto L6b
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.Throwable -> Lb1
            r5.LIZJ = r0     // Catch: java.lang.Throwable -> Lb1
            goto L6d
        L6b:
            r5.LIZJ = r2     // Catch: java.lang.Throwable -> Lb1
        L6d:
            if (r7 == 0) goto L70
            goto L72
        L70:
            r1 = r3
            goto L7e
        L72:
            java.lang.String r0 = "sub_text_color"
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r0 == 0) goto L70
            java.lang.String r1 = X.C710602jF.LIZ(r0)     // Catch: java.lang.Throwable -> Lb1
        L7e:
            boolean r0 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.Throwable -> Lb1
            if (r0 != 0) goto L8b
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r1)     // Catch: java.lang.Throwable -> Lb1
            r5.LJFF = r0     // Catch: java.lang.Throwable -> Lb1
            goto L8d
        L8b:
            r5.LJFF = r2     // Catch: java.lang.Throwable -> Lb1
        L8d:
            if (r7 == 0) goto L9b
            java.lang.String r0 = "background_color"
            java.lang.String r0 = r7.optString(r0)     // Catch: java.lang.Throwable -> Lb1
            if (r0 == 0) goto L9b
            java.lang.String r3 = X.C710602jF.LIZ(r0)     // Catch: java.lang.Throwable -> Lb1
        L9b:
            boolean r0 = android.text.TextUtils.isEmpty(r3)     // Catch: java.lang.Throwable -> Lb1
            if (r0 != 0) goto Lad
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r3)     // Catch: java.lang.Throwable -> Lb1
            r5.LJI = r0     // Catch: java.lang.Throwable -> Lb1
        La7:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lb1
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> Lb1
            goto Lb0
        Lad:
            r5.LJI = r2     // Catch: java.lang.Throwable -> Lb1
            goto La7
        Lb0:
            return
        Lb1:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.g.ba.gam2.uni25"
            java.lang.String r2 = "<i"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig.<init>(org.json.JSONObject, org.json.JSONObject):void");
    }
}
