package X;

import android.app.Application;
import android.content.ClipData;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.deeplink.CallBackForAppLink;
import com.bytedance.ug.sdk.deeplink.IZlinkDepend;
import com.bytedance.ug.sdk.deeplink.ZlinkDependAbility;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: X.19t1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21722019t1 {
    public static String LIZ;
    public static long LIZIZ;
    public static long LIZJ;
    public static final Set<InterfaceC21729719uG> LIZLLL;

    static {
        Application applicationLIZ = C21722719t8.LIZ();
        List<WeakReference<InterfaceC21721119ss>> list = C21720919sq.LIZ;
        LIZJ = C20341814bt.LIZIZ(applicationLIZ).optLong("settings_app_link_interval", 1000L);
        LIZLLL = new CopyOnWriteArraySet();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(java.lang.String r7) {
        /*
            com.bytedance.ug.sdk.deeplink.ZlinkDependAbility r0 = X.C21721219st.LIZ
            if (r0 == 0) goto L77
            boolean r0 = r0.enableLaunchLogForAppLink()
            if (r0 == 0) goto L77
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r2 = ""
            r4 = 0
            if (r0 != 0) goto L2d
            android.net.Uri r3 = android.net.Uri.parse(r7)     // Catch: java.lang.Exception -> L2a
            boolean r0 = r3.isOpaque()     // Catch: java.lang.Exception -> L2f
            if (r0 != 0) goto L2d
            boolean r0 = r3.isOpaque()     // Catch: java.lang.Exception -> L2f
            if (r0 != 0) goto L3b
            java.lang.String r0 = "gd_label"
            java.lang.String r2 = r3.getQueryParameter(r0)     // Catch: java.lang.Exception -> L2f
            goto L3b
        L2a:
            r7 = move-exception
            r3 = r4
            goto L30
        L2d:
            r3 = r4
            goto L3b
        L2f:
            r7 = move-exception
        L30:
            java.lang.String r6 = "c.b.ug.sd.dee.cal1.CallbackManager"
            java.lang.String r5 = "sendLaunchLogForAppLink"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r6, r5, r1, r0)
        L3b:
            com.bytedance.ug.sdk.deeplink.ZlinkDependAbility r0 = X.C21721219st.LIZ
            if (r0 == 0) goto L43
            java.lang.String r4 = r0.entranceOfLaunchLogForAppLink()
        L43:
            X.19rY r1 = X.C21713019rZ.LIZ
            java.lang.String r0 = r1.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L6c
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 == 0) goto L75
            java.lang.String r0 = "unknown"
        L55:
            r1.LIZ = r0
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "set code launch mode : "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "LaunchLogManager"
            X.C462740HyX.LIZJ(r0, r1)
        L6c:
            X.19rX r0 = new X.19rX
            r0.<init>()
            X.C462750HyY.LIZ(r0)
            return
        L75:
            r0 = r2
            goto L55
        L77:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21722019t1.LJFF(java.lang.String):void");
    }

    public static void LIZIZ(final CallBackForAppLink callBackForAppLink, final String str) {
        if (callBackForAppLink == null) {
            return;
        }
        if (C462750HyY.LJ()) {
            LJ(callBackForAppLink, C21722419t5.LIZJ(str));
        } else {
            C462750HyY.LJFF(new Runnable() { // from class: X.19t2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C21722019t1.LJ(callBackForAppLink, C21722419t5.LIZJ(str));
                }
            });
        }
    }

    public static void LJ(CallBackForAppLink callBackForAppLink, String str) {
        String str2;
        if (LIZIZ != 0 && LIZJ != 0 && System.currentTimeMillis() - LIZIZ < LIZJ && (str2 = LIZ) != null && str2.equals(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("callback repeat, scheme = ");
            sb.append(str);
            C462740HyX.LIZJ("callbackForAppLink", StringBuilderCache.release(sb));
            return;
        }
        LIZ = str;
        LIZIZ = System.currentTimeMillis();
        if (TextUtils.isEmpty(str)) {
            callBackForAppLink.dealWithSchemaIsEmpty();
            LJFF(str);
        } else {
            callBackForAppLink.dealWithSchema(str);
            LJFF(str);
        }
    }

    public static void LIZJ(final InterfaceC21721819sz interfaceC21721819sz, final int i, final String str) {
        if (C462750HyY.LJ()) {
            interfaceC21721819sz.onFailed(str);
        } else {
            C462750HyY.LJFF(new Runnable(i, str) { // from class: X.19t0
                public CallbackRunnable _d_p;
                public final /* synthetic */ String b;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.onFailed(this.b);
                }

                {
                    this.b = str;
                }
            });
        }
    }

    public static void LIZ(final ClipData clipData, final String str, final String str2, final boolean z) {
        if (C462750HyY.LJ()) {
            LIZLLL(clipData, str, str2, z);
        } else {
            C462750HyY.LJFF(new Runnable() { // from class: X.19t3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C21722019t1.LIZLLL(clipData, str, str2, z);
                }
            });
        }
    }

    public static void LIZLLL(ClipData clipData, String str, String str2, boolean z) {
        boolean z2;
        ZlinkDependAbility zlinkDependAbility = C21721219st.LIZ;
        if (zlinkDependAbility != null && zlinkDependAbility.getEnableClipboardOutside()) {
            if (clipData == null) {
                z2 = true;
            } else {
                z2 = false;
            }
        } else {
            z2 = C21722319t4.LIZ;
        }
        IZlinkDepend iZlinkDependLIZ = C21721219st.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callback dealWithClipboard hasCheckedClipboard:");
        sb.append(z2);
        sb.append(",decodedText:");
        sb.append(str);
        sb.append(",fromDevicePrint:");
        sb.append(z);
        C462740HyX.LIZ("doCallBackForCheckClipboard", StringBuilderCache.release(sb));
        if (iZlinkDependLIZ != null && iZlinkDependLIZ.dealWithClipboard(z2, str, z) && !TextUtils.isEmpty(str2)) {
            C21725019tV.LIZ(C21722719t8.LIZ(), str2, clipData);
        }
    }
}
