package X;

import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.net.HttpURLConnection;
import java.net.URL;

/* renamed from: X.0IFb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467560IFb {
    public static String LJI;
    public String LIZ;
    public InterfaceC467580IFd LIZIZ;
    public long LIZJ;
    public final HandlerC467570IFc LIZLLL;
    public final WeakReference<Activity> LJ;
    public final RunnableC467550IFa LJFF = new Runnable() { // from class: X.0IFa
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream;
            BufferedOutputStream bufferedOutputStream;
            C0IFT.LJII("AsynLoadImg", "saveFileRunnable:");
            String strLJIL = C467600IFf.LJIL(this.a.LIZ);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share_qq_");
            sb.append(strLJIL);
            sb.append(".jpg");
            String strRelease = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C467560IFb.LJI);
            sb2.append(strRelease);
            String strRelease2 = StringBuilderCache.release(sb2);
            File file = new File(strRelease2);
            Message messageObtainMessage = obtainMessage();
            if (file.exists()) {
                messageObtainMessage.arg1 = 0;
                messageObtainMessage.obj = strRelease2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("file exists: time:");
                sb3.append(System.currentTimeMillis() - this.a.LIZJ);
                C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb3));
            } else {
                String str = this.a.LIZ;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("getbitmap:");
                sb4.append(str);
                C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb4));
                BufferedOutputStream bufferedOutputStream2 = null;
                try {
                    HttpURLConnection httpURLConnection = (HttpURLConnection) GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_openConnection(new URL(str));
                    httpURLConnection.setDoInput(true);
                    httpURLConnection.connect();
                    InputStream inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream = GlobalProxyLancet.com_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream(httpURLConnection);
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream);
                    inputStreamCom_ss_android_ugc_aweme_net_lancet_UrlConnectionLancet_getInputStream.close();
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("image download finished.");
                    sb5.append(str);
                    C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb5));
                } catch (IOException e) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    C0IFT.LJII("AsynLoadImg", "getbitmap bmp fail---");
                } catch (OutOfMemoryError e2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                    C0IFT.LJII("AsynLoadImg", "getbitmap bmp fail---");
                }
                if (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream != null) {
                    this.a.getClass();
                    String str2 = C467560IFb.LJI;
                    try {
                        try {
                            File file2 = new File(str2);
                            if (!file2.exists()) {
                                file2.mkdir();
                            }
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append(str2);
                            sb6.append(strRelease);
                            String strRelease3 = StringBuilderCache.release(sb6);
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("saveFile:");
                            sb7.append(strRelease);
                            C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb7));
                            bufferedOutputStream = new BufferedOutputStream(new FileOutputStream(new File(strRelease3)));
                        } catch (IOException e3) {
                            e = e3;
                        }
                    } catch (Throwable th) {
                        th = th;
                        bufferedOutputStream = bufferedOutputStream2;
                        if (bufferedOutputStream != null) {
                        }
                        throw th;
                    }
                    try {
                        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.compress(Bitmap.CompressFormat.JPEG, 80, bufferedOutputStream);
                        bufferedOutputStream.flush();
                        try {
                            bufferedOutputStream.close();
                        } catch (IOException e4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        }
                        messageObtainMessage.arg1 = 0;
                        messageObtainMessage.obj = strRelease2;
                    } catch (IOException e5) {
                        e = e5;
                        bufferedOutputStream2 = bufferedOutputStream;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        C0IFT.LIZLLL("AsynLoadImg", "saveFile bmp fail---", e);
                        if (bufferedOutputStream2 != null) {
                            try {
                                bufferedOutputStream2.close();
                            } catch (IOException e6) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e6);
                            }
                        }
                        messageObtainMessage.arg1 = 1;
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("file not exists: download time:");
                        sb8.append(System.currentTimeMillis() - this.a.LIZJ);
                        C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb8));
                        sendMessage(messageObtainMessage);
                    } catch (Throwable th2) {
                        th = th2;
                        try {
                            bufferedOutputStream.close();
                            throw th;
                        } catch (IOException e7) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e7);
                            throw th;
                        }
                    }
                    StringBuilder sb82 = StringBuilderCache.get();
                    sb82.append("file not exists: download time:");
                    sb82.append(System.currentTimeMillis() - this.a.LIZJ);
                    C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb82));
                } else {
                    C0IFT.LJII("AsynLoadImg", "saveFileRunnable:get bmp fail---");
                }
                messageObtainMessage.arg1 = 1;
                StringBuilder sb822 = StringBuilderCache.get();
                sb822.append("file not exists: download time:");
                sb822.append(System.currentTimeMillis() - this.a.LIZJ);
                C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb822));
            }
            sendMessage(messageObtainMessage);
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0IFa] */
    public C467560IFb(Activity activity) {
        this.LJ = new WeakReference<>(activity);
        final Looper mainLooper = activity.getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(mainLooper) { // from class: X.0IFc
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message message) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleMessage:");
                sb.append(message.arg1);
                C0IFT.LJII("AsynLoadImg", StringBuilderCache.release(sb));
                int i = message.arg1;
                if (i == 0) {
                    this.r.LIZIZ.a(i, (String) message.obj);
                } else {
                    this.r.LIZIZ.a(i, null);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "d_<init>_e");
        this.LIZLLL = (HandlerC467570IFc) transmitHandler;
    }
}
