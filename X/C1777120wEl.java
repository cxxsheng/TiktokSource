package X;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.xiaomi.mipush.sdk.Constants;

/* renamed from: X.0wEl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777120wEl {
    public static Drawable LIZ(String str) {
        String imageFilePath = FrescoHelper.getImageFilePath(str);
        if (!StringUtils.isEmpty(imageFilePath)) {
            try {
                BitmapFactory.Options options = new BitmapFactory.Options();
                options.inJustDecodeBounds = true;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath, options);
                float f = Constants.ASSEMBLE_PUSH_RETRY_INTERVAL;
                float f2 = options.outWidth;
                if (f2 > f) {
                    float f3 = options.outHeight;
                    if (f3 > f) {
                        float fMin = Math.min(f2 / f, f3 / f);
                        float f4 = 1.0f;
                        while (true) {
                            float f5 = 2.0f * f4;
                            if (f5 <= fMin) {
                                f4 = f5;
                            } else {
                                options.inSampleSize = (int) f4;
                                options.inJustDecodeBounds = false;
                                LIZIZ(options.outWidth, options.outHeight, str);
                                return new BitmapDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(imageFilePath, options));
                            }
                        }
                    }
                }
                return BitmapDrawable.createFromPath(imageFilePath);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.ut.fre10", "loimsy", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            } catch (OutOfMemoryError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.ut.fre10", "loimsy", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return null;
            }
        }
        return null;
    }

    public static void LIZIZ(int i, int i2, String str) {
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("item_id", "");
        eventJsonBuilderNewBuilder.addValuePair("url", str);
        eventJsonBuilderNewBuilder.addValuePair("width", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("height", Integer.valueOf(i2));
        C1271630j5S.monitorCommonLog("poi_log", "poi_preview", eventJsonBuilderNewBuilder.build());
    }
}
