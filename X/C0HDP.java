package X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDP {
    public static C439310H4k LIZ;
    public static C0HE1 LIZIZ;
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final CopyOnWriteArrayList<WeakReference<C0HE3>> LIZLLL = new CopyOnWriteArrayList<>();
    public static final AtomicBoolean LJ = new AtomicBoolean(true);

    public static void LIZIZ(ContentResolver contentResolver, C0HE1 c0he1) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c0he1);
            return;
        }
        Object[] objArr = {c0he1};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c0he1);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(981015592);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c0he1);
    }

    public static void LIZJ(Context appContext, C0HE3 c0he3) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (c0he3 == null) {
            return;
        }
        Iterator<WeakReference<C0HE3>> it = LIZLLL.iterator();
        while (it.hasNext()) {
            WeakReference<C0HE3> next = it.next();
            if (Intrinsics.areEqual(next.get(), c0he3) || next.get() == null) {
                LIZLLL.remove(next);
            }
        }
        if (LIZLLL.size() == 0 && LIZJ.get()) {
            try {
                ContentResolver contentResolver = appContext.getContentResolver();
                C439310H4k c439310H4k = LIZ;
                C0HE1 c0he1 = null;
                if (c439310H4k == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("internalObserver");
                    c439310H4k = null;
                }
                LIZIZ(contentResolver, c439310H4k);
                ContentResolver contentResolver2 = appContext.getContentResolver();
                C0HE1 c0he12 = LIZIZ;
                if (c0he12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("externalObserver");
                } else {
                    c0he1 = c0he12;
                }
                LIZIZ(contentResolver2, c0he1);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.bul.ui.com.ut.scr18", "unregscrcapobs1", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            LIZJ.set(false);
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C0HE1 c0he1) {
        if (c0he1 != null) {
            CallbackContextCarrier.captureAndSet(c0he1);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c0he1};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-911302493);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c0he1);
    }
}
