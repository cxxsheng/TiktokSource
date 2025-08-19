package X;

import android.content.Context;
import android.util.DisplayMetrics;
import android.widget.FrameLayout;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.fold.service.IMglFoldScreenService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0J0Y, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0J0Y implements IMglFoldScreenService {
    public final String a = "MglFoldScreenServiceImpl";
    public boolean b;

    @Override // com.minigame.merge.miniapp.fold.service.IMglFoldScreenService
    public final boolean isFoldDevice() {
        return this.b;
    }

    @Override // com.minigame.merge.miniapp.fold.service.IMglFoldScreenService
    public final void setIsFoldDevice(boolean z) {
        if (this.b) {
            return;
        }
        this.b = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ac  */
    @Override // com.minigame.merge.miniapp.fold.service.IMglFoldScreenService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.widget.FrameLayout.LayoutParams getFoldScreenLayout(com.bytedance.bdp.appbase.context.BdpAppContext r10) {
        /*
            r9 = this;
            java.lang.String r0 = "miniAppContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            boolean r0 = r9.b
            r8 = 0
            if (r0 != 0) goto Lb
            return r8
        Lb:
            android.app.Application r0 = r10.getApplicationContext()
            android.content.res.Resources r0 = r0.getResources()
            android.content.res.Configuration r2 = r0.getConfiguration()
            r7 = 0
            r6 = 1
            r5 = -1
            if (r2 != 0) goto L20
            r0 = -1
        L1d:
            if (r0 == 0) goto L3b
            return r8
        L20:
            int r0 = r2.screenHeightDp
            float r1 = (float) r0
            r0 = 1065353216(0x3f800000, float:1.0)
            float r1 = r1 * r0
            int r0 = r2.screenWidthDp
            float r0 = (float) r0
            float r1 = r1 / r0
            r0 = 1060991140(0x3f3d70a4, float:0.74)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L39
            r0 = 1069547520(0x3fc00000, float:1.5)
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 > 0) goto L39
            r0 = 0
            goto L1d
        L39:
            r0 = 1
            goto L1d
        L3b:
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r10.getAppInfo()
            com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo r0 = r0.getMetaInfo()
            if (r0 != 0) goto Lae
            com.bytedance.bdp.appbase.core.IAppInfo r0 = r10.getAppInfo()
            com.bytedance.bdp.bdpbase.schema.SchemaInfo r1 = r0.getSchemeInfo()
            if (r1 == 0) goto Lac
            java.lang.String r0 = "meta"
            org.json.JSONObject r0 = r1.getJsonObjectCustomField(r0)
            java.lang.String r2 = "orientation"
            if (r0 == 0) goto L6b
            int r1 = r0.optInt(r2, r5)
        L5d:
            if (r1 != r5) goto Lb1
            java.lang.String r2 = r9.a
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "landscape=-1"
            r1[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r2, r1)
            return r8
        L6b:
            android.net.Uri r1 = r1.toUri()
            java.lang.String r0 = "url"
            java.lang.String r0 = r1.getQueryParameter(r0)
            if (r0 == 0) goto Lac
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: org.json.JSONException -> L86
            java.lang.String r0 = android.net.Uri.decode(r0)     // Catch: org.json.JSONException -> L86
            r1.<init>(r0)     // Catch: org.json.JSONException -> L86
            int r1 = r1.optInt(r2, r5)     // Catch: org.json.JSONException -> L86
            goto L5d
        L86:
            r4 = move-exception
            java.lang.String r3 = "c.mi.me.m.fol1.im.mgl6"
            java.lang.String r2 = "par5ori2"
            java.lang.String r1 = "org/json/JSONException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r3 = r9.a
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "url parser error"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2[r7] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r3, r2)
        Lac:
            r1 = -1
            goto L5d
        Lae:
            boolean r1 = r0.isLandScape
            goto L5d
        Lb1:
            android.app.Application r0 = r10.getApplicationContext()
            android.widget.FrameLayout$LayoutParams r0 = r9.getMeasureLayout(r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0J0Y.getFoldScreenLayout(com.bytedance.bdp.appbase.context.BdpAppContext):android.widget.FrameLayout$LayoutParams");
    }

    @Override // com.minigame.merge.miniapp.fold.service.IMglFoldScreenService
    public final FrameLayout.LayoutParams getMeasureLayout(Context activity, int i) {
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(activity, "activity");
        String str = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create SurfaceView:");
        sb.append(i);
        BdpLogger.d(str, StringBuilderCache.release(sb));
        DisplayMetrics displayMetrics = DevicesUtil.getDisplayMetrics(activity.getApplicationContext());
        String str2 = this.a;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("width:");
        sb2.append(displayMetrics.widthPixels);
        sb2.append(" height：");
        sb2.append(displayMetrics.heightPixels);
        BdpLogger.i(str2, StringBuilderCache.release(sb2));
        int iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        if (i == 1) {
            layoutParams = new FrameLayout.LayoutParams(-1, (int) ((iMax * 1.0f) / 1.7777778f));
        } else {
            layoutParams = new FrameLayout.LayoutParams((int) ((iMax * 1.0f) / 1.7777778f), -1);
        }
        layoutParams.gravity = 17;
        return layoutParams;
    }
}
