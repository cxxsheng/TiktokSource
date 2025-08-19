package X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDS {
    public static final C439090H3o LIZ = new C439090H3o();
    public static final List<InterfaceC439100H3p> LIZIZ = new ArrayList();
    public static final String[] LIZJ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap"};

    public static void LIZIZ(Context context) {
        ContentResolver contentResolver;
        Intrinsics.checkNotNullParameter(context, "context");
        List<InterfaceC439100H3p> list = LIZIZ;
        CollectionsKt__MutableCollectionsKt.removeLastOrNull(list);
        if (((ArrayList) list).size() <= 0) {
            C439090H3o c439090H3o = LIZ;
            c439090H3o.getClass();
            c439090H3o.LIZ = new WeakReference<>(null);
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
                    Object[] objArr = {c439090H3o};
                    if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                        extraInfo.setHashTokenValue(2145518095);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                contentResolver.unregisterContentObserver(c439090H3o);
            }
        }
    }

    public static void LIZ(Context context, InterfaceC439100H3p listener) {
        ContentResolver contentResolver;
        boolean z;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = (ArrayList) LIZIZ;
        arrayList.add(listener);
        if (arrayList.size() >= 2) {
            return;
        }
        C439090H3o c439090H3o = LIZ;
        c439090H3o.getClass();
        c439090H3o.LIZ = new WeakReference<>(context);
        Context applicationContext = context.getApplicationContext();
        if (applicationContext != null && (contentResolver = applicationContext.getContentResolver()) != null) {
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            if (Build.VERSION.SDK_INT > 28) {
                z = true;
            } else {
                z = false;
            }
            CallbackContextCarrier.captureAndSet(c439090H3o);
            if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
                Object[] objArr = {uri, Boolean.valueOf(z), c439090H3o};
                if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                    extraInfo.setHashTokenValue(253200010);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                }
            }
            contentResolver.registerContentObserver(uri, z, c439090H3o);
        }
    }
}
