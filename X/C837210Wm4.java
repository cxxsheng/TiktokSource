package X;

import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.divider.DuxDividerLine;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "由于亲子守护小程序不支持深色浅色模式，因此客户端临时做下兼容，保证用户体验")
/* renamed from: X.0Wm4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C837210Wm4 {
    @JvmStatic
    public static final void LIZIZ(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        LIZ(ArraysKt___ArraysKt.toList(views));
    }

    @JvmStatic
    public static final void LJ(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        LIZLLL(-15329245, ArraysKt___ArraysKt.toList(views));
    }

    @JvmStatic
    public static final void LJI(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        LJFF(-15329245, ArraysKt___ArraysKt.toList(views));
    }

    @JvmStatic
    public static final void LIZ(List list) {
        Iterator it = CollectionsKt___CollectionsKt.filterNotNull(list).iterator();
        while (it.hasNext()) {
            ((View) it.next()).setBackgroundColor(-1);
        }
    }

    @JvmStatic
    public static final void LIZJ(View... views) {
        Intrinsics.checkNotNullParameter(views, "views");
        List<View> list = ArraysKt___ArraysKt.toList(views);
        LIZ(list);
        ArrayList arrayList = new ArrayList();
        for (View view : list) {
            if ((view instanceof DuxDividerLine) && view != null) {
                arrayList.add(view);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) it.next(), R.id.underline);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundColor(504764451);
            }
        }
    }

    @JvmStatic
    public static final void LJFF(int i, List<? extends View> list) {
        ArrayList arrayList = new ArrayList();
        for (View view : list) {
            if ((view instanceof TextView) && view != null) {
                arrayList.add(view);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((TextView) it.next()).setTextColor(i);
        }
    }

    @JvmStatic
    public static final void LIZLLL(int i, List<? extends View> list) {
        Drawable drawableMutate;
        ArrayList arrayList = new ArrayList();
        for (View view : list) {
            if ((view instanceof ImageView) && view != null) {
                arrayList.add(view);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ImageView imageView = (ImageView) it.next();
            Drawable drawable = imageView.getDrawable();
            if (drawable != null && (drawableMutate = drawable.mutate()) != null) {
                DrawableCompat.setTint(drawableMutate, i);
                imageView.setImageDrawable(drawableMutate);
            }
        }
    }
}
