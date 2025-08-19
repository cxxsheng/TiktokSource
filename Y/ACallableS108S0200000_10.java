package Y;

import X.C0HDP;
import X.C0HE3;
import X.C0I7G;
import X.C0I9K;
import X.C0I9L;
import X.C0I9O;
import X.C1255840ifz;
import X.C1746240vQx;
import X.C439310H4k;
import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import bytedance.io.BdMediaFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.ui.common.BulletCardView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.fakeicon.FakeIconEventReactorWorkStatus;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes3.dex */
public class ACallableS108S0200000_10 implements Callable {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS108S0200000_10 aCallableS108S0200000_10) {
        C439310H4k c439310H4k = C0HDP.LIZ;
        Context applicationContext = ((BulletCardView) aCallableS108S0200000_10.l0).getContext().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "context.applicationContext");
        C0HDP.LIZJ(applicationContext, (C0HE3) aCallableS108S0200000_10.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS108S0200000_10 aCallableS108S0200000_10) {
        ((C0I7G) ((FakeIconEventReactorWorkStatus) aCallableS108S0200000_10.l0).b.getValue()).LJ((Context) aCallableS108S0200000_10.l1);
        return Unit.INSTANCE;
    }

    public static final Object call$6(ACallableS108S0200000_10 aCallableS108S0200000_10) {
        C0I9L c0i9l = ((C0I9K) aCallableS108S0200000_10.l1).LIZ;
        if (c0i9l != null) {
            c0i9l.init((C0I9O) aCallableS108S0200000_10.l0);
            return null;
        }
        return null;
    }

    public static final Object call$5(ACallableS108S0200000_10 aCallableS108S0200000_10) throws ProtocolException, JSONException {
        C1255840ifz c1255840ifz = (C1255840ifz) aCallableS108S0200000_10.l0;
        Uri uri = (Uri) aCallableS108S0200000_10.l1;
        c1255840ifz.getClass();
        HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(uri.toString()));
        httpURLConnection.setRequestMethod("GET");
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "accept", "*/*");
        GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_setRequestProperty(httpURLConnection, "connection", "Keep-Alive");
        httpURLConnection.setInstanceFollowRedirects(false);
        String headerField = httpURLConnection.getHeaderField("Location");
        httpURLConnection.disconnect();
        return headerField;
    }

    public static final Object call$3(ACallableS108S0200000_10 aCallableS108S0200000_10) throws IOException {
        boolean z;
        C1746240vQx c1746240vQx = (C1746240vQx) aCallableS108S0200000_10.l0;
        Bitmap bitmap = (Bitmap) aCallableS108S0200000_10.l1;
        c1746240vQx.getClass();
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String str = c1746240vQx.LIZJ;
        Intrinsics.checkNotNull(str);
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(new File(str));
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            z = true;
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sto2.dow.pic13", "sabit", "java/io/FileNotFoundException", ProfileManager.VERSION);
            z = false;
            return Boolean.valueOf(z);
        } catch (IOException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.bu.cha.msgcell.vh.sto2.dow.pic13", "sabit", "java/io/IOException", ProfileManager.VERSION);
            z = false;
            return Boolean.valueOf(z);
        }
        return Boolean.valueOf(z);
    }

    public static final Object call$4(ACallableS108S0200000_10 aCallableS108S0200000_10) throws FileNotFoundException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(new SimpleDateFormat("yyyyMMdd_HHmmssSS", Locale.US).format(new Date()));
        sb.append(".png");
        Uri uriCreateImageUri = BdMediaFileSystem.createImageUri((Activity) aCallableS108S0200000_10.l0, StringBuilderCache.release(sb));
        Activity context = (Activity) aCallableS108S0200000_10.l0;
        Bitmap bitmap = (Bitmap) aCallableS108S0200000_10.l1;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        try {
            ContentResolver contentResolver = context.getContentResolver();
            Intrinsics.checkNotNull(uriCreateImageUri);
            OutputStream outputStreamOpenOutputStream = contentResolver.openOutputStream(uriCreateImageUri);
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            Intrinsics.checkNotNull(outputStreamOpenOutputStream);
            bitmap.compress(compressFormat, 100, outputStreamOpenOutputStream);
        } catch (FileNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pre2.poi88", "sabit", "java/io/FileNotFoundException", ProfileManager.VERSION);
        }
        ((Bitmap) aCallableS108S0200000_10.l1).recycle();
        Intent intent = new Intent("android.intent.action.MEDIA_SCANNER_SCAN_FILE");
        intent.setData(uriCreateImageUri);
        ((Activity) aCallableS108S0200000_10.l0).sendBroadcast(intent);
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0056 A[Catch: Exception -> 0x005c, TryCatch #0 {Exception -> 0x005c, blocks: (B:4:0x0008, B:6:0x000e, B:8:0x001e, B:9:0x0021, B:11:0x002c, B:12:0x002f, B:14:0x0033, B:16:0x003c, B:25:0x0056, B:19:0x0042, B:21:0x004c, B:22:0x004f, B:24:0x0053, B:26:0x0059), top: B:39:0x0008 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0059 A[Catch: Exception -> 0x005c, TRY_LEAVE, TryCatch #0 {Exception -> 0x005c, blocks: (B:4:0x0008, B:6:0x000e, B:8:0x001e, B:9:0x0021, B:11:0x002c, B:12:0x002f, B:14:0x0033, B:16:0x003c, B:25:0x0056, B:19:0x0042, B:21:0x004c, B:22:0x004f, B:24:0x0053, B:26:0x0059), top: B:39:0x0008 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$2(Y.ACallableS108S0200000_10 r7) {
        /*
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r0 = X.C0I7J.LIZ
            java.lang.Object r0 = r7.l0
            android.content.Intent r0 = (android.content.Intent) r0
            if (r0 == 0) goto L59
            android.graphics.Rect r2 = r0.getSourceBounds()     // Catch: java.lang.Exception -> L5c
            if (r2 == 0) goto L59
            android.app.Application r0 = com.bytedance.ies.ugc.appcontext.ApplicationHolder.getApplication()     // Catch: java.lang.Exception -> L5c
            int r6 = com.bytedance.common.utility.DeviceUtils.getScreenWidth(r0)     // Catch: java.lang.Exception -> L5c
            int r1 = r2.right     // Catch: java.lang.Exception -> L5c
            int r0 = r2.left     // Catch: java.lang.Exception -> L5c
            int r5 = r1 - r0
            if (r5 > 0) goto L21
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.DESKTOP     // Catch: java.lang.Exception -> L5c
            goto L6a
        L21:
            int r4 = r6 / r5
            int r1 = r1 + r0
            int r3 = r1 / 2
            int r2 = r6 / 2
            r0 = 4
            int r5 = r5 / r0
            if (r4 >= r0) goto L2f
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.FOLDER     // Catch: java.lang.Exception -> L5c
            goto L6a
        L2f:
            int r1 = r2 - r3
            if (r1 <= r5) goto L3f
            int r0 = r2 / 2
            int r0 = r0 - r3
            int r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Exception -> L5c
            if (r0 >= r5) goto L56
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.FOLDER     // Catch: java.lang.Exception -> L5c
            goto L6a
        L3f:
            int r0 = -r5
            if (r1 >= r0) goto L4f
            int r6 = r6 + r2
            int r0 = r6 / 2
            int r0 = r0 - r3
            int r0 = java.lang.Math.abs(r0)     // Catch: java.lang.Exception -> L5c
            if (r0 >= r5) goto L56
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.FOLDER     // Catch: java.lang.Exception -> L5c
            goto L6a
        L4f:
            int r0 = r4 % 2
            if (r0 != 0) goto L56
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.FOLDER     // Catch: java.lang.Exception -> L5c
            goto L6a
        L56:
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.DESKTOP     // Catch: java.lang.Exception -> L5c
            goto L6a
        L59:
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.UNKNOWN     // Catch: java.lang.Exception -> L5c
            goto L6a
        L5c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.fak2.lau20"
            java.lang.String r2 = "gicloc1"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation r1 = com.ss.android.ugc.aweme.feed.fakeicon.AppIconLocation.UNKNOWN
        L6a:
            java.lang.String r0 = "<set-?>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            X.C0I7J.LIZ = r1
            X.01Z8 r0 = X.C01Z8.LIZIZ
            com.ss.android.ugc.aweme.global.config.settings.pojo.IESSettingsProxy r0 = r0.LIZ
            java.lang.Integer r2 = r0.getFirstInstallTime()
            int r1 = r2.intValue()
            r0 = 1659693600(0x62ecea20, float:2.185151E21)
            if (r1 <= r0) goto La1
            java.lang.Object r0 = r7.l1
            X.0I7L r0 = (X.C0I7L) r0
            X.0I7H r1 = r0.a
            com.ss.android.ugc.aweme.feed.fakeicon.FakeIconEventReactorWorkStatus r0 = new com.ss.android.ugc.aweme.feed.fakeicon.FakeIconEventReactorWorkStatus
            r0.<init>(r1)
            r1.LIZIZ(r0)
            java.lang.Object r0 = r7.l1
            X.0I7L r0 = (X.C0I7L) r0
            X.0I7H r0 = r0.a
            r0.startTimer()
            X.0Hll r0 = X.C454820Hll.LIZ
            r0.LIZJ()
        L9e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        La1:
            int r0 = r2.intValue()
            if (r0 > 0) goto Lbc
            com.bytedance.ies.abmock.SettingsManager r1 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.Object r0 = r7.l1
            X.0I7L r0 = (X.C0I7L) r0
            r1.registerConfigurationCallbacks(r0)
            java.lang.Object r0 = r7.l1
            X.0I7L r0 = (X.C0I7L) r0
            X.0I7H r0 = r0.a
            r0.startTimer()
            goto L9e
        Lbc:
            java.lang.Object r0 = r7.l1
            X.0I7L r0 = (X.C0I7L) r0
            X.0I7H r1 = r0.a
            X.0I7G r0 = new X.0I7G
            r0.<init>()
            r1.LIZIZ(r0)
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS108S0200000_10.call$2(Y.ACallableS108S0200000_10):java.lang.Object");
    }

    public ACallableS108S0200000_10(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
