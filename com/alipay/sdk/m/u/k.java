package com.alipay.sdk.m.u;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.io.ByteArrayInputStream;
import java.io.Closeable;

/* loaded from: classes14.dex */
public class k {
    public static void a(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Throwable unused) {
            }
        }
    }

    public static Drawable a(String str, Context context) {
        return a(str, context, 480);
    }

    public static Drawable a(String str, Context context, int i) {
        ByteArrayInputStream byteArrayInputStream;
        try {
            byteArrayInputStream = new ByteArrayInputStream(com.alipay.sdk.m.n.a.a(str));
        } catch (Throwable unused) {
            byteArrayInputStream = null;
        }
        try {
            BitmapFactory.Options options = new BitmapFactory.Options();
            if (i <= 0) {
                i = ReportExperiment.MASK_REPORT;
            }
            options.inDensity = i;
            options.inTargetDensity = context.getResources().getDisplayMetrics().densityDpi;
            BitmapDrawable bitmapDrawable = new BitmapDrawable(context.getResources(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeStream(byteArrayInputStream, null, options));
            a(byteArrayInputStream);
            return bitmapDrawable;
        } catch (Throwable unused2) {
            a(byteArrayInputStream);
            return null;
        }
    }
}
