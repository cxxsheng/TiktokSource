package com.bytedance.android.ec.core.utils;

import android.content.Context;
import android.graphics.Typeface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECTypefaceUtils {
    public static final ECTypefaceUtils INSTANCE = new ECTypefaceUtils();

    public final Typeface createFromAsset(Context context, String path) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            return Typeface.createFromAsset(context.getAssets(), path);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect2", "cfass1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final Typeface createFromAsset(Context context, String path, String defaultPath) {
        Typeface typefaceCreateFromAsset;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(defaultPath, "defaultPath");
        Typeface typefaceCreateFromAsset2 = null;
        try {
            typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), path);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect2", "cfass1", "java/lang/Exception", ProfileManager.VERSION);
            typefaceCreateFromAsset = null;
        }
        if (typefaceCreateFromAsset == null) {
            try {
                typefaceCreateFromAsset2 = Typeface.createFromAsset(context.getAssets(), defaultPath);
                return typefaceCreateFromAsset2;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.e.co.ut.ect2", "cfass1", "java/lang/Exception", ProfileManager.VERSION);
                return typefaceCreateFromAsset2;
            }
        }
        return typefaceCreateFromAsset;
    }

    public final Typeface tryCreateFromAssert(Context context, String path, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(path, "path");
        try {
            Typeface typefaceCreateFromAsset = Typeface.createFromAsset(context.getAssets(), path);
            if (z) {
                return Typeface.create(typefaceCreateFromAsset, 2);
            }
            return typefaceCreateFromAsset;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ect2", "trcfass3", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
