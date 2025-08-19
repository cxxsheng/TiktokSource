package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0H53, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H53 extends ContentObserver {
    public static boolean LIZIZ;
    public static Uri LIZLLL;
    public AsyncContext _async_context;
    public static final C0H53 LIZ = new C0H53();
    public static boolean LIZJ = true;

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri, int i) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(uri, i, z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C0H53() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "CommandGalleryObserver_<init>");
        super(transmitHandler);
    }

    public final void LIZJ(Context context) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C777002tx.LIZ() != 1 && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            try {
                LIZJ = true;
                LIZ(context.getContentResolver(), MediaStore.Images.Media.EXTERNAL_CONTENT_URI, this);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bac.com9.com295", "reg", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("register AlbumChangedStatus listener err = ");
                sb.append(e.getMessage());
                CrashlyticsWrapper.log(6, "UGClipboardUtils", StringBuilderCache.release(sb));
                LIZJ = false;
                return;
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("not listen change version");
        if (Build.VERSION.SDK_INT >= 33) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append(" , in_white_list = ");
        if (C777002tx.LIZ() == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb2.append(z2);
        sb2.append(", other = ");
        sb2.append(!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy());
        CrashlyticsWrapper.log(6, "UGClipboardUtils", StringBuilderCache.release(sb2));
        LIZJ = false;
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1902297526);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, contentObserver);
    }

    public final void LIZIZ(Uri uri, int i, boolean z) {
        Uri uri2;
        if (Build.VERSION.SDK_INT >= 33) {
            super.onChange(z, uri, i);
        } else {
            onChange(z, uri);
        }
        if (uri != null && (uri2 = LIZLLL) != null && uri2.equals(uri)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("uri not change ");
            sb.append(uri);
            CrashlyticsWrapper.log("CommandGalleryObserver", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onChange ");
        sb2.append(uri);
        CrashlyticsWrapper.log("CommandGalleryObserver", StringBuilderCache.release(sb2));
        if (uri != null) {
            String string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "content://media/", false, 2, (Object) null)) {
                LIZLLL = uri;
                CrashlyticsWrapper.log("CommandGalleryObserver", "handleChange");
                LIZIZ = true;
            }
        }
    }
}
