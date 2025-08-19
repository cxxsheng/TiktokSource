package X;

import android.app.Application;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import android.provider.MediaStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0M6a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C567130M6a extends ContentObserver {
    public static final C567130M6a LIZ;
    public static final String LIZIZ;
    public static final int LIZJ;
    public static long LIZLLL;
    public static final List<WeakReference<C0M1J>> LJ;
    public static final C0M1I LJFF;
    public AsyncContext _async_context;

    public C567130M6a() {
        TransmitHandler transmitHandler = new TransmitHandler(C558860LpB.LIZ());
        QmiHandler.setName2(transmitHandler, "AlbumObserver_<init>");
        super(transmitHandler);
    }

    static {
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        C567130M6a c567130M6a = new C567130M6a();
        LIZ = c567130M6a;
        LIZIZ = "content://media/";
        LIZJ = LivePhotoEditExperiments.DEFAULT;
        LJ = new ArrayList();
        LJFF = new C0M1I();
        Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Uri uri2 = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
        try {
            Application application = C440190H7u.LIZ;
            if (application != null && (contentResolver2 = application.getContentResolver()) != null) {
                LIZ(contentResolver2, uri, c567130M6a);
            }
            Application application2 = C440190H7u.LIZ;
            if (application2 != null && (contentResolver = application2.getContentResolver()) != null) {
                LIZ(contentResolver, uri2, c567130M6a);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.bu.mediaselectpage.cho1.h.AlbumObserver", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            C559630LqQ.LJI(th, false, false, 14);
        }
    }

    public static void LIZIZ(C0M1J observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator it = ((ArrayList) LJ).iterator();
        while (it.hasNext()) {
            Object obj = ((Reference) it.next()).get();
            if (Intrinsics.areEqual(obj, observer)) {
                return;
            }
            if (obj == null) {
                it.remove();
            }
        }
        ((ArrayList) LJ).add(new WeakReference(observer));
    }

    public static void LIZJ(C0M1J observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        Iterator it = ((ArrayList) LJ).iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(observer, ((Reference) it.next()).get())) {
                it.remove();
            }
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            super.onChange(z, uri);
            if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(uri), (CharSequence) LIZIZ, false, 2, (Object) null)) {
                C0M1I c0m1i = LJFF;
                c0m1i.a = uri;
                QmiHandler.removeCallbacks2(ThreadUtils.getMainThreadHandler(), c0m1i);
                ThreadUtils.LIZJ(300L, c0m1i);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, C567130M6a c567130M6a) {
        CallbackContextCarrier.captureAndSet(c567130M6a);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, c567130M6a};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-902544045);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, c567130M6a);
    }
}
