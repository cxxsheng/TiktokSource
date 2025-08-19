package X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;

/* renamed from: X.0HDb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C441560HDb {
    public static final C439070H3m LIZ = new C439070H3m();
    public static final List<InterfaceC439080H3n> LIZIZ = new ArrayList();
    public static final String[] LIZJ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};

    public static void LIZIZ(ContentResolver contentResolver, C439070H3m c439070H3m) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c439070H3m);
            return;
        }
        Object[] objArr = {c439070H3m};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c439070H3m);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(2005524832);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c439070H3m);
    }

    public static void LIZLLL(Context context) {
        ContentResolver contentResolver;
        List<InterfaceC439080H3n> list = LIZIZ;
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(list);
        if (((ArrayList) list).size() <= 0) {
            C439070H3m c439070H3m = LIZ;
            c439070H3m.getClass();
            c439070H3m.LIZ = new WeakReference<>(null);
            try {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                    LIZIZ(contentResolver, c439070H3m);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.uti.sea191", "rea1unreg", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZJ(Context context, InterfaceC439080H3n interfaceC439080H3n) {
        int iCheckExternalStoragePermission;
        ContentResolver contentResolver;
        boolean z;
        if (ComplianceServiceProvider.businessService().isGuestMode()) {
            return;
        }
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            iCheckExternalStoragePermission = ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES");
        } else {
            iCheckExternalStoragePermission = PermissionUtils.checkExternalStoragePermission(context);
        }
        if (iCheckExternalStoragePermission != 0) {
            return;
        }
        ArrayList arrayList = (ArrayList) LIZIZ;
        arrayList.add(interfaceC439080H3n);
        if (arrayList.size() >= 2) {
            return;
        }
        C439070H3m c439070H3m = LIZ;
        c439070H3m.getClass();
        c439070H3m.LIZ = new WeakReference<>(context);
        try {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                if (Build.VERSION.SDK_INT > 28) {
                    z = true;
                } else {
                    z = false;
                }
                LIZ(contentResolver, uri, z, c439070H3m);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.uti.sea191", "rea1reg", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C439070H3m c439070H3m) {
        if (c439070H3m != null) {
            CallbackContextCarrier.captureAndSet(c439070H3m);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c439070H3m};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-2124810123);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c439070H3m);
    }
}
