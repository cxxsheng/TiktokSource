package X;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0fwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1150740fwT {
    public static void LIZ(final Context context, final InterfaceC1150720fwR interfaceC1150720fwR, final String str, final boolean z) {
        if (context == null) {
            if (interfaceC1150720fwR != null) {
                interfaceC1150720fwR.onResult(false);
                return;
            }
            return;
        }
        RunnableC436420GxB.LIZ(new Runnable() { // from class: X.0IJL
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:26:0x00b0 A[Catch: Exception -> 0x00b4, TryCatch #8 {Exception -> 0x00b4, blocks: (B:5:0x0052, B:7:0x005c, B:9:0x0065, B:11:0x006f, B:24:0x00a7, B:23:0x009d, B:26:0x00b0), top: B:77:0x0052 }] */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0178 A[EXC_TOP_SPLITTER, PHI: r1 r2
              0x0178: PHI (r1v4 'th' java.lang.Throwable) = (r1v6 'th' java.lang.Throwable), (r1v8 'th' java.lang.Throwable) binds: [B:64:0x0176, B:45:0x0153] A[DONT_GENERATE, DONT_INLINE]
              0x0178: PHI (r2v5 java.io.FileOutputStream) = (r2v6 java.io.FileOutputStream), (r2v8 java.io.FileOutputStream) binds: [B:64:0x0176, B:45:0x0153] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 388
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0IJL.run():void");
            }
        });
    }

    public static void LIZIZ(final Activity activity, String str, final boolean z, final InterfaceC1150720fwR interfaceC1150720fwR) {
        if (activity != null && !TextUtils.isEmpty(str)) {
            final String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            if (strArrSplit.length == 2 && strArrSplit[0].startsWith("data") && strArrSplit[0].endsWith("base64")) {
                if (Build.VERSION.SDK_INT >= 29) {
                    LIZ(activity, interfaceC1150720fwR, strArrSplit[1], z);
                    return;
                }
                String[] strArr = {"android.permission.WRITE_EXTERNAL_STORAGE"};
                if (LuckyCatConfigManager.getInstance().hasPermissions(activity, strArr)) {
                    LIZ(activity, interfaceC1150720fwR, strArrSplit[1], z);
                    return;
                } else {
                    LuckyCatConfigManager.getInstance().requestPermissions(activity, strArr, new InterfaceC1550930qLw() { // from class: X.0fwS
                        @Override // X.InterfaceC1550930qLw
                        public final void onGranted() {
                            C1150740fwT.LIZ(activity, interfaceC1150720fwR, strArrSplit[1], z);
                        }

                        @Override // X.InterfaceC1550930qLw
                        public final void onDenied(String str2) {
                            InterfaceC1150720fwR interfaceC1150720fwR2 = interfaceC1150720fwR;
                            if (interfaceC1150720fwR2 != null) {
                                interfaceC1150720fwR2.onResult(false);
                            }
                        }
                    });
                    return;
                }
            }
            interfaceC1150720fwR.onResult(false);
            return;
        }
        interfaceC1150720fwR.onResult(false);
    }
}
