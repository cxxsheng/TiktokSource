package X;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0H58, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H58 {
    public static boolean LIZ;
    public static C0H59 LIZIZ;
    public static final Uri LIZJ = Uri.parse("content://com.oplus.pantanal.ums.decision/log_switch_status");
    public static final C0H5A LIZLLL = new Object() { // from class: X.0H5A
    };

    @JvmStatic
    public static final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL.getClass();
    }

    @JvmStatic
    public static final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL.getClass();
    }

    @JvmStatic
    public static final void LIZLLL(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL.getClass();
    }

    @JvmStatic
    public static final void LJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        LIZLLL.getClass();
    }

    public static void LIZIZ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        CallbackContextCarrier.captureAndSet(contentObserver);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.FALSE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(25333109);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, false, contentObserver);
    }
}
