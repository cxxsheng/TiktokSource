package X;

import android.app.Application;
import dmt.av.video.loader.TELibraryLoaderManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1766590vxm {
    @JvmStatic
    public final TELibraryLoaderManager LIZ(Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        TELibraryLoaderManager tELibraryLoaderManager = TELibraryLoaderManager.LJI;
        if (tELibraryLoaderManager == null) {
            synchronized (this) {
                tELibraryLoaderManager = TELibraryLoaderManager.LJI;
                if (tELibraryLoaderManager == null) {
                    tELibraryLoaderManager = new TELibraryLoaderManager(application);
                    TELibraryLoaderManager.LJI = tELibraryLoaderManager;
                }
            }
        }
        return tELibraryLoaderManager;
    }
}
