package X;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.database.ContentObserver;
import android.database.Cursor;
import android.os.Build;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.bytedance.android.logsdk.collect.NewScreenCaptureHelper;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0HDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441640HDj extends ContentObserver {
    public final String LIZ;
    public WeakReference<Context> LIZIZ;
    public final C04OF LIZJ;
    public final C04NM LIZLLL;
    public InterfaceC441650HDk LJ;
    public AsyncContext _async_context;

    public static int LIZIZ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1995183360);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZJ(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.04NM] */
    public C441640HDj() {
        super(null);
        this.LIZ = "dump";
        C04OF c04of = new C04OF();
        this.LIZJ = c04of;
        this.LIZLLL = new InterfaceC441650HDk() { // from class: X.04NM
            public String LIZ;
            public long LIZIZ;

            @Override // X.InterfaceC441650HDk
            public final void LIZ() {
            }

            @Override // X.InterfaceC441650HDk
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC441650HDk
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC441650HDk
            public final boolean onContentChanged() {
                return false;
            }

            @Override // X.InterfaceC441650HDk
            public final void onFinally() {
            }

            @Override // X.InterfaceC441650HDk
            public final boolean LIZJ(long j, String filePath) {
                Intrinsics.checkNotNullParameter(filePath, "filePath");
                if (TextUtils.equals(this.LIZ, filePath) && this.LIZIZ == j) {
                    return true;
                }
                this.LIZ = filePath;
                this.LIZIZ = j;
                return false;
            }
        };
        this.LJ = c04of;
    }

    public static boolean LIZLLL(String str) {
        Locale ROOT = Locale.ROOT;
        Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
        String lowerCase = str.toLowerCase(ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        NewScreenCaptureHelper.INSTANCE.getClass();
        for (String str2 : NewScreenCaptureHelper.LIZIZ) {
            if (StringsKt__StringsKt.contains$default((CharSequence) lowerCase, (CharSequence) str2, false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    public static int LIZ(Context context) {
        Context applicationContext;
        ApplicationInfo applicationInfo;
        Context applicationContext2;
        ApplicationInfo applicationInfo2;
        int i = Build.VERSION.SDK_INT;
        if (i >= 34 && (applicationContext2 = context.getApplicationContext()) != null && (applicationInfo2 = applicationContext2.getApplicationInfo()) != null && applicationInfo2.targetSdkVersion >= 34) {
            return ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        }
        if (i >= 33 && (applicationContext = context.getApplicationContext()) != null && (applicationInfo = applicationContext.getApplicationInfo()) != null && applicationInfo.targetSdkVersion >= 33) {
            return ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") & ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_AUDIO") & ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_VIDEO");
        }
        return ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x020f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01d4 A[PHI: r2 r15
      0x01d4: PHI (r2v6 com.bytedance.android.logsdk.format.Spm) = (r2v9 com.bytedance.android.logsdk.format.Spm), (r2v13 com.bytedance.android.logsdk.format.Spm) binds: [B:77:0x01b9, B:81:0x01d2] A[DONT_GENERATE, DONT_INLINE]
      0x01d4: PHI (r15v5 java.lang.String) = (r15v6 java.lang.String), (r15v0 java.lang.String) binds: [B:77:0x01b9, B:81:0x01d2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0204 A[PHI: r0 r2
      0x0204: PHI (r0v45 java.lang.String) = (r0v28 java.lang.String), (r0v48 java.lang.String) binds: [B:37:0x0105, B:86:0x01f3] A[DONT_GENERATE, DONT_INLINE]
      0x0204: PHI (r2v14 com.bytedance.android.logsdk.format.Spm) = (r2v23 com.bytedance.android.logsdk.format.Spm), (r2v24 com.bytedance.android.logsdk.format.Spm) binds: [B:37:0x0105, B:86:0x01f3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v15, types: [com.bytedance.android.logsdk.format.Spm] */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v8, types: [java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(boolean r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 572
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441640HDj.LIZJ(boolean):void");
    }
}
