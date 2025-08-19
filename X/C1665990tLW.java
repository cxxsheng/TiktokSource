package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.arch.core.util.Function;
import bolts.Continuation;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.QPerformanceOptAB;
import com.ss.android.ugc.aweme.feed.widget.CoverImageView;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.util.concurrent.Callable;

/* renamed from: X.0tLW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1665990tLW {
    public static void LIZIZ(SmartImageView smartImageView, Context context) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res://");
        sb.append(context.getPackageName());
        sb.append("/");
        sb.append(R.drawable.__res_0x7f084279);
        smartImageView.setImageURI(Uri.parse(StringBuilderCache.release(sb)));
    }

    public static void LIZJ(CoverImageView coverImageView, Context context, C1664490tJ6 c1664490tJ6) {
        if (coverImageView != null && ((Boolean) c1664490tJ6.apply("setImageRes")).booleanValue()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("res://");
            sb.append(context.getPackageName());
            sb.append("/");
            sb.append(R.drawable.__res_0x7f084279);
            coverImageView.setImageURI(Uri.parse(StringBuilderCache.release(sb)));
        }
    }

    public static void LIZ(final SimpleDraweeView simpleDraweeView, final int i, final Function<String, Boolean> function) {
        if (simpleDraweeView == null) {
            return;
        }
        if (!function.apply("setCoverBackgroundSafely-0").booleanValue() && PlayerSettingCenter.isCoverFilterBeforePost().booleanValue()) {
            return;
        }
        if (i == R.drawable.__res_0x7f081463 || i == R.drawable.__res_0x7f081465) {
            i = R.drawable.__res_0x7f081464;
        }
        try {
            if (QPerformanceOptAB.LIZ()) {
                final Context context = simpleDraweeView.getContext();
                Task.call(new Callable<Drawable>() { // from class: X.0dnp
                    @Override // java.util.concurrent.Callable
                    public final Drawable call() {
                        Drawable drawable = null;
                        if (((Boolean) function.apply("setCoverBackgroundSafely-1")).booleanValue()) {
                            try {
                                drawable = context.getDrawable(i);
                                return drawable;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.VideoViewHolderUtils$2", "cal", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                        return drawable;
                    }
                }, Task.BACKGROUND_EXECUTOR).continueWith(new Continuation<Drawable, Void>() { // from class: X.0tLX
                    @Override // bolts.Continuation
                    public final Void then(Task<Drawable> task) {
                        Drawable result = task.getResult();
                        if (result != null && ((Boolean) function.apply("setCoverBackgroundSafely-2")).booleanValue()) {
                            simpleDraweeView.setBackground(result);
                            return null;
                        }
                        return null;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            } else if (function.apply("setCoverBackgroundSafely-3").booleanValue()) {
                simpleDraweeView.setBackgroundResource(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ada.vid161", "secovbasaf1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
    }
}
