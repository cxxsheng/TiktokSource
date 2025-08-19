package X;

import Y.ACListenerS2S3200000_48;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.utils.EmojiViewHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.multicomponent.ab.FeedTagBgColorOptimize;
import com.ss.android.ugc.aweme.feed.recommend.experiment.FamiliarRecommendGuideUIExperiment;
import com.ss.android.ugc.aweme.feed.recommend.manager.FansRecommendVisibilityGuideManager;
import com.ss.android.ugc.aweme.feed.tag.template.element.TemplateTagView;
import com.ss.android.ugc.aweme.im.extension.ViewExtensionKt;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.1D32, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D32 {
    public static long LIZ;
    public static long LIZIZ;
    public static final SimpleDateFormat LIZJ = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SSS", Locale.getDefault());

    public static String LJFF(long j) {
        try {
            String str = LIZJ.format(new Date(j));
            Intrinsics.checkNotNull(str);
            return str;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.rec2.ut.FamiliarRecommendUiUtils", "getTime", "java/lang/Exception", ProfileManager.VERSION);
            return String.valueOf(j);
        }
    }

    public static float LIZJ(TextView textView, String emojiStr) {
        Intrinsics.checkNotNullParameter(textView, "textView");
        Intrinsics.checkNotNullParameter(emojiStr, "emojiStr");
        if (EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(textView.getContext(), emojiStr) != null) {
            return (textView.getLineHeight() * ((r1.getIntrinsicWidth() + 0.0f) / r1.getIntrinsicHeight())) + 0.5f;
        }
        return textView.getPaint().measureText(emojiStr);
    }

    public static Bitmap LIZ(int i, Bitmap bitmap) {
        if (bitmap.getWidth() == 0 || bitmap.getHeight() == 0) {
            return bitmap;
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint(1);
        Matrix matrix = new Matrix();
        float f = i;
        matrix.postScale(f / bitmap.getWidth(), f / bitmap.getHeight());
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmap, 0, 0, bitmap.getWidth(), bitmap.getHeight(), matrix, false);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, tileMode, tileMode));
        float f2 = f / 2;
        canvas.drawCircle(f2, f2, f2, paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static View LJ(TemplateTagView rootView, ACListenerS2S3200000_48 clickListener) throws Throwable {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(rootView.getContext()), R.layout.__res_0x7f0d10d8, rootView, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS932S0100000_48(clickListener, 132));
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setContentDescription("推荐按钮");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i2r);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            C19452010wl.LIZIZ.LIZ().LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 13);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kfb);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            C19452010wl.LIZIZ.LIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 18, 18);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, C1D33.a);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static void LJI(Context context, String targetStr, ArrayList resList) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(targetStr, "targetStr");
        Intrinsics.checkNotNullParameter(resList, "resList");
        List listLJIIL = EmojiViewHelper.LJIIL(context, targetStr, null);
        StringBuilder sb = new StringBuilder(targetStr);
        Iterator it = ((ArrayList) listLJIIL).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            int iIndexOf = sb.indexOf(str);
            if (iIndexOf > 0) {
                resList.add(sb.substring(0, iIndexOf));
            }
            resList.add(sb.substring(iIndexOf, str.length() + iIndexOf));
            sb = new StringBuilder(sb.substring(iIndexOf + str.length(), sb.length()));
        }
        if (sb.length() > 0) {
            resList.add(sb.toString());
        }
    }

    public static View LIZLLL(Aweme aweme, ViewGroup rootView, String str, ACListenerS2S3200000_48 clickListener) throws Throwable {
        int i;
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        FansRecommendVisibilityGuideManager.LIZ.getClass();
        FansRecommendVisibilityGuideManager.LIZJ("getFriendRecommendGuideView");
        if (FamiliarRecommendGuideUIExperiment.LIZ().LJIIIIZZ() == 1) {
            i = R.layout.__res_0x7f0d10d6;
            z = true;
        } else {
            if (FamiliarRecommendGuideUIExperiment.LIZ().LJIIIIZZ() == 2) {
                i = R.layout.__res_0x7f0d10d9;
            } else {
                i = R.layout.__res_0x7f0d10d7;
            }
            z = false;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(rootView.getContext()), i, rootView, false);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i2r);
        if (textView != null) {
            textView.setText(C2253561D2h.LIZ.LIZLLL(aweme, str));
        }
        if (z && ((Boolean) FeedTagBgColorOptimize.LIZ.getValue()).booleanValue()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setBackgroundResource(R.drawable.__res_0x7f081d2e);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        ViewExtensionFunctionsKt.onDebounceClick(500L, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, new ALambdaS932S0100000_48(clickListener, 131));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, C1D33.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C2253561D2h.LIZ.LIZLLL(aweme, str));
        sb.append("按钮");
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setContentDescription(StringBuilderCache.release(sb));
        if (FamiliarRecommendGuideUIExperiment.LIZ().LIZLLL() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kb__res_0x7f0a4670)) != null) {
            UtilityKotlinExtentionsKt.setVisibilityGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        C19452010wl c19452010wl = C19452010wl.LIZIZ;
        if (c19452010wl.LIZIZ().LJ()) {
            C19452110wm c19452110wmLIZLLL = c19452010wl.LIZ().LIZLLL();
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kfb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                ViewExtensionKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19452110wmLIZLLL.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19452110wmLIZLLL.LIZIZ, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i2r);
            if (textView2 != null) {
                textView2.setTextSize(1, c19452110wmLIZLLL.LIZJ);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kb__res_0x7f0a4670);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                ViewExtensionKt.LJII(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19452110wmLIZLLL.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, c19452110wmLIZLLL.LIZLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kfb);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                c19452010wl.LIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 18, 18);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.i2r);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                c19452010wl.LIZ().LJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, 13);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.kb__res_0x7f0a4670);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 != null) {
                c19452010wl.LIZ().LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, 12, 12);
            }
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate.setTag("friend_recommend_guide_tag");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static Bitmap LIZIZ(Bitmap originBitmap, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(originBitmap, "originBitmap");
        if (i == 0) {
            return LIZ(i2, originBitmap);
        }
        Bitmap bitmapLIZ = LIZ(i2, originBitmap);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Paint paint = new Paint();
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        paint.setShader(new BitmapShader(bitmapLIZ, tileMode, tileMode));
        float f = i2;
        float f2 = f / 2;
        canvas.drawCircle(f2, f2, f2, paint);
        paint.reset();
        paint.setAntiAlias(true);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        if (i4 != 0) {
            if (i4 == 1) {
                canvas.drawCircle(i3 - f2, f2, UnitUtils.dp2px(2.0d) + f2, paint);
            }
            return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        }
        canvas.drawCircle(0.0f, f, f2 + UnitUtils.dp2px(2.0d), paint);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }
}
