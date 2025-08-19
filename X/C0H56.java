package X;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0H56, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0H56 extends ContentObserver {
    public final Context LIZ;
    public final C0H57 LIZIZ;
    public final TransmitHandler LIZJ;
    public final String LIZLLL;
    public AsyncContext _async_context;

    public C0H56(Context context, Function1<? super Uri, Unit> onChange) {
        Intrinsics.checkNotNullParameter(onChange, "onChange");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "ImCameraFragment$ImageContentObserver_<init>");
        super(transmitHandler);
        this.LIZ = context;
        this.LIZIZ = new C0H57(onChange);
        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler2, "ImCameraFragment$ImageContentObserver_<init>_handler");
        this.LIZJ = transmitHandler2;
        this.LIZLLL = "content://media/";
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z, Uri uri) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            this.LIZIZ.b = uri;
            if (StringsKt__StringsKt.contains$default((CharSequence) String.valueOf(uri), (CharSequence) this.LIZLLL, false, 2, (Object) null)) {
                TransmitHandler transmitHandler = this.LIZJ;
                QmiHandler.removeCallbacks2(transmitHandler, this.LIZIZ);
                transmitHandler.postDelayed(this.LIZIZ, 300L);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, C0H56 c0h56) {
        CallbackContextCarrier.captureAndSet(c0h56);
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.TRUE, c0h56};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-232560065);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, true, c0h56);
    }
}
