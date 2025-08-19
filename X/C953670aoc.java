package X;

import O.O;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0aoc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953670aoc {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(HSImageView hSImageView) {
        Intrinsics.checkNotNullParameter(hSImageView, "<this>");
        hSImageView.setImageURI((String) null);
    }

    public static void LIZ(TextView textView) {
        Context context;
        AssetManager assets;
        if (textView != null && (context = textView.getContext()) != null && (assets = context.getAssets()) != null) {
            try {
                Typeface typefaceCreateFromAsset = Typeface.createFromAsset(assets, "fonts/clarity_mono_bold.otf");
                if (typefaceCreateFromAsset != null) {
                    textView.setTypeface(typefaceCreateFromAsset);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.uti.pai1", "lofonty", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.i("NewUserProfile", "load font error!-" + e);
            }
        }
    }

    public static void LIZLLL(int i, View view) {
        if (view instanceof TextView) {
            ((TextView) view).setTextColor(i);
            return;
        }
        if (view instanceof ImageView) {
            if (view instanceof HSImageView) {
                return;
            }
            ((ImageView) view).setColorFilter(i);
        } else {
            if (!(view instanceof ViewGroup)) {
                return;
            }
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt != null) {
                    LIZLLL(i, childAt);
                }
            }
        }
    }

    public static void LJ(View view, String str) {
        String string;
        try {
            if (!TextUtils.isEmpty(str) && view != null) {
                if (str == null) {
                    string = null;
                } else {
                    string = StringsKt__StringsKt.trim((CharSequence) str).toString();
                }
                LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string), view);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.uti.pai1", "paivcol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PaintedSkinHelper", O.C("paintViewColor error: ", e.getMessage()));
        }
    }

    public static void LJI(int i, List views) {
        Intrinsics.checkNotNullParameter(views, "views");
        try {
            Iterator it = views.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view != null) {
                    LIZLLL(i, view);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.uti.pai1", "paiviecol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PaintedSkinHelper", O.C("paintViewsColor error: ", e.getMessage()));
        }
    }

    public static void LIZJ(View view, String str) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Drawable background = view.getBackground();
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).mutate();
                ((GradientDrawable) background).setStroke(C1621630sBy.LIZJ(0.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.uti.pai1", "paivborcol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PaintedSkinHelper", O.C("paintViewBorderColor error: ", e.getMessage()));
        }
    }

    public static void LJFF(View view, String str) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            Drawable background = view.getBackground();
            String string2 = null;
            if (background instanceof GradientDrawable) {
                ((GradientDrawable) background).mutate();
                GradientDrawable gradientDrawable = (GradientDrawable) background;
                if (str != null) {
                    string = StringsKt__StringsKt.trim((CharSequence) str).toString();
                } else {
                    string = null;
                }
                gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string));
            }
            if (background instanceof ColorDrawable) {
                ((ColorDrawable) background).mutate();
                ColorDrawable colorDrawable = (ColorDrawable) background;
                if (str != null) {
                    string2 = StringsKt__StringsKt.trim((CharSequence) str).toString();
                }
                colorDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(string2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.uti.pai1", "paivdra1col", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PaintedSkinHelper", O.C("paintViewDrawableColor error: ", e.getMessage()));
        }
    }

    public static void LJII(String str, List views) {
        Intrinsics.checkNotNullParameter(views, "views");
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            Iterator it = views.iterator();
            while (it.hasNext()) {
                View view = (View) it.next();
                if (view != null) {
                    LIZLLL(iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor, view);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.pr.ui.uti.pai1", "paiviecol", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("PaintedSkinHelper", O.C("paintViewsColor error: ", e.getMessage()));
        }
    }
}
