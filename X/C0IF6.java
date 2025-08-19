package X;

import Y.AConsumerS98S0100000_10;
import Y.AFunctionS444S0100000_10;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS363S0000000_10;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IF6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IF6 extends ContentObserver {
    public static final String[] LJ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screenshots", "Screencapture", "screen_capture", "screen-capture", "screen capture", "Screencap", "screen_cap", "screen-cap", "screen cap", "screenrecorder"};
    public final C0IF9 LIZ;
    public volatile int LIZIZ;
    public final PublishSubject LIZJ;
    public int LIZLLL;
    public AsyncContext _async_context;

    public static void LIZIZ(ContentResolver contentResolver, C0IF6 c0if6) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c0if6);
            return;
        }
        Object[] objArr = {c0if6};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c0if6);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1065584690);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c0if6);
    }

    public static int LIZJ(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(499337857);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public C0IF6() {
        this(null);
    }

    public final synchronized void LJ() {
        if (this.LIZIZ > 1) {
            this.LIZIZ--;
            return;
        }
        this.LIZIZ--;
        if (this.LIZIZ < 0) {
            this.LIZIZ = 0;
        }
        IMLog.i("ScreenshotManager ScreenshotObserver unregister");
        LIZIZ(C1740710vI2.LIZJ().getContentResolver(), this);
    }

    public final synchronized void LIZLLL() {
        boolean z = true;
        if (this.LIZIZ > 0) {
            this.LIZIZ++;
            return;
        }
        this.LIZIZ++;
        try {
            IMLog.i("ScreenshotManager ScreenshotObserver register success");
            ContentResolver contentResolver = C1740710vI2.LIZJ().getContentResolver();
            Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
            if (Build.VERSION.SDK_INT < 29) {
                z = false;
            }
            LIZ(contentResolver, uri, z, this);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.ut.scr1.scr9", "reg", "java/lang/Throwable", ProfileManager.VERSION);
            IMLog.i("ScreenshotManager ScreenshotObserver register fail");
            C559630LqQ.LJI(th, false, false, 14);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            super.onChange(z);
            if (this.LIZIZ >= 0) {
                this.LIZJ.onNext(1);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public C0IF6(C0IF9 c0if9) {
        super(null);
        this.LIZ = c0if9;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        Observable<T> observableDebounce = publishSubjectCreate.debounce(100L, TimeUnit.MILLISECONDS);
        final ALambdaS897S0100000_13 aLambdaS897S0100000_13 = new ALambdaS897S0100000_13(this, 549);
        Observable map = observableDebounce.filter(new Predicate(aLambdaS897S0100000_13) { // from class: X.0IF7
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS897S0100000_13, "function");
                this.a = aLambdaS897S0100000_13;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS444S0100000_10(new ALambdaS894S0100000_10(this, 21), 1));
        final AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(325);
        map.filter(new Predicate(aFLambdaS353S0000000_1) { // from class: X.0IF7
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "function");
                this.a = aFLambdaS353S0000000_1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS98S0100000_10((Function1) new ALambdaS894S0100000_10(this, 22), 8), new AConsumerS98S0100000_10((Function1) AFLambdaS363S0000000_10.get$arr$(39), 8));
        this.LIZJ = publishSubjectCreate;
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C0IF6 c0if6) {
        if (c0if6 != null) {
            CallbackContextCarrier.captureAndSet(c0if6);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c0if6};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-1634865729);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c0if6);
    }
}
