package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.network.BdpFromSource;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.BdpNetResponse;
import com.bytedance.bdp.appbase.network.BdpNetworkManager;
import com.bytedance.bdp.serviceapi.defaults.network.BdpResponseBody;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0wec, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1793150wec {
    public static void LIZ(final Context context, final Rect rect, final InterfaceC1793160wed interfaceC1793160wed, final String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            BdpThreadUtil.runOnWorkThread(new Runnable() { // from class: X.0web
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap;
                    InterfaceC1793160wed interfaceC1793160wed2;
                    try {
                        BdpNetRequest.Builder builder = new BdpNetRequest.Builder(str, BdpFromSource.image);
                        builder.get();
                        builder.connectTimeOut(1500L);
                        builder.readTimeOut(1500L);
                        builder.writeTimeOut(1500L);
                        BdpNetResponse bdpNetResponseExecute = BdpNetworkManager.with(context).newCall(builder.build()).execute();
                        if (!bdpNetResponseExecute.isSuccessful()) {
                            InterfaceC1793160wed interfaceC1793160wed3 = interfaceC1793160wed;
                            if (interfaceC1793160wed3 != null) {
                                interfaceC1793160wed3.onFailed();
                                return;
                            }
                            return;
                        }
                        BdpResponseBody body = bdpNetResponseExecute.getBody();
                        if (body == null && (interfaceC1793160wed2 = interfaceC1793160wed) != null) {
                            interfaceC1793160wed2.onFailed();
                            return;
                        }
                        int iWidth = rect.width();
                        int iHeight = rect.height();
                        BitmapFactory.Options options = new BitmapFactory.Options();
                        int i = 1;
                        options.inJustDecodeBounds = true;
                        int i2 = options.outWidth;
                        int i3 = options.outHeight;
                        while (true) {
                            if (i2 / i <= iWidth && i3 / i <= iHeight) {
                                break;
                            } else {
                                i *= 2;
                            }
                        }
                        options.inJustDecodeBounds = false;
                        options.inSampleSize = i;
                        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(body, null, options);
                        if ((bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getWidth() != rect.width() || bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream.getHeight() != rect.height()) && (bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream, rect.width(), rect.height(), false)) != null) {
                            InterfaceC1793160wed interfaceC1793160wed4 = interfaceC1793160wed;
                            if (interfaceC1793160wed4 != null) {
                                interfaceC1793160wed4.onSucceed(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                                return;
                            }
                            return;
                        }
                        InterfaceC1793160wed interfaceC1793160wed5 = interfaceC1793160wed;
                        if (interfaceC1793160wed5 != null) {
                            interfaceC1793160wed5.onSucceed(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.uti.ImageUtil$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        InterfaceC1793160wed interfaceC1793160wed6 = interfaceC1793160wed;
                        if (interfaceC1793160wed6 != null) {
                            interfaceC1793160wed6.onFailed();
                        }
                    }
                }
            });
        } else if (interfaceC1793160wed != null) {
            interfaceC1793160wed.onFailed();
        }
    }
}
