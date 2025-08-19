package X;

import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0IJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C468660IJh {
    public C468630IJe LIZIZ;
    public C468640IJf LIZJ;
    public final AtomicBoolean LIZ = new AtomicBoolean(false);
    public final CopyOnWriteArrayList<InterfaceC468650IJg> LIZLLL = new CopyOnWriteArrayList<>();

    public static void LIZIZ(ContentResolver contentResolver, AbstractC441620HDh abstractC441620HDh) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(abstractC441620HDh);
            return;
        }
        Object[] objArr = {abstractC441620HDh};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(abstractC441620HDh);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1455411957);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(abstractC441620HDh);
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, AbstractC441620HDh abstractC441620HDh) {
        CallbackContextCarrier.captureAndSet(abstractC441620HDh);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), abstractC441620HDh};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-2024692996);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, abstractC441620HDh);
    }
}
