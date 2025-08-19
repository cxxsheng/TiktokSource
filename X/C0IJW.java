package X;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import com.bytedance.android.annie.container.fragment.IInnerHybridFragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileInputStream;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IJW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IJW {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZIZ(Context context, String path, boolean z) {
        Object objCreateFailure;
        Uri uriLIZLLL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            File file = new File(path);
            if (z) {
                uriLIZLLL = C0IJV.LIZJ(context, file.getName());
            } else {
                uriLIZLLL = C0IJV.LIZLLL(context, file.getName());
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.med22", "copyFileToGalleryPermissionOpt", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (uriLIZLLL == null) {
            return null;
        }
        C0IJV.LIZIZ(new FileInputStream(path), context.getContentResolver().openOutputStream(uriLIZLLL));
        C0IJV.LJII(path);
        if (C0IJV.LJFF(context, uriLIZLLL)) {
            context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriLIZLLL));
        }
        objCreateFailure = new Pair(uriLIZLLL, null);
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return (Pair) objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            try {
                Result.m1866constructorimpl(Boolean.valueOf(C0IJV.LJII(path)));
                return null;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.ann.uti.med22", "copyFileToGalleryPermissionOpt", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th2));
            }
        }
        return null;
    }

    public static Pair LIZ(Context context, String path, boolean z, IInnerHybridFragment iInnerHybridFragment, InterfaceC1539310q3C interfaceC1539310q3C) {
        Object objCreateFailure;
        Uri uriLIZLLL;
        Object objCreateFailure2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        if (ContextCompat.checkSelfPermission(context, "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
            if (interfaceC1539310q3C == null) {
                try {
                    objCreateFailure2 = Boolean.valueOf(C0IJV.LJII(path));
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.uti.med22", "copyFileToGallery", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                Result.m1869exceptionOrNullimpl(objCreateFailure2);
                return null;
            }
            if (iInnerHybridFragment != null) {
                iInnerHybridFragment.registerOnRequestPermissionsCallBack(interfaceC1539310q3C);
                iInnerHybridFragment.requestPermissionsProxy(new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, 800);
            }
            return new Pair(null, -1);
        }
        try {
            File file = new File(path);
            if (z) {
                uriLIZLLL = C0IJV.LIZJ(context, file.getName());
            } else {
                uriLIZLLL = C0IJV.LIZLLL(context, file.getName());
            }
            if (uriLIZLLL == null) {
                uriLIZLLL = null;
            }
            ContentResolver contentResolver = context.getContentResolver();
            Intrinsics.checkNotNull(uriLIZLLL);
            C0IJV.LIZIZ(new FileInputStream(path), contentResolver.openOutputStream(uriLIZLLL));
            C0IJV.LJII(path);
            if (C0IJV.LJFF(context, uriLIZLLL)) {
                context.sendBroadcast(new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE", uriLIZLLL));
            }
            objCreateFailure = new Pair(uriLIZLLL, null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann.uti.med22", "copyFileToGallery", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1873isSuccessimpl(objCreateFailure)) {
            return (Pair) objCreateFailure;
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            try {
                Result.m1866constructorimpl(Boolean.valueOf(C0IJV.LJII(path)));
                return null;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.b.a.ann.uti.med22", "copyFileToGallery", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
        }
        return null;
    }
}
