package X;

import android.view.View;
import android.widget.TextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.sticker.data.GrootDetailInfoStruct;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "use GrootStickerCoreView instead", replaceWith = @ReplaceWith(expression = "GrootStickerCoreView", imports = {}))
/* renamed from: X.0U1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C769900U1x {
    public C1050103wu LIZ;
    public View LIZIZ;

    public final void LIZ(GrootDetailInfoStruct grootDetailInfoStruct) {
        C1050103wu c1050103wu = this.LIZ;
        if (c1050103wu != null && grootDetailInfoStruct != null) {
            C0CV8 c0cv8 = new C0CV8(grootDetailInfoStruct.getIcon(), grootDetailInfoStruct.getSpeciesName(), grootDetailInfoStruct.getLatinName(), grootDetailInfoStruct.getCategoryName());
            TextView textView = c1050103wu.c;
            if (textView != null) {
                C0T36 c0t36LJIIIIZZ = C0T36.LJIIIIZZ();
                String string = c1050103wu.getContext().getString(R.string.__res_0x7f1137e6);
                c0t36LJIIIIZZ.getClass();
                textView.setTypeface(C0T36.LJIIJJI(string));
            }
            TextView textView2 = c1050103wu.c;
            if (textView2 != null) {
                String string2 = c0cv8.LIZIZ;
                if (string2 == null || string2.length() <= 0) {
                    string2 = c1050103wu.getContext().getString(R.string.__res_0x7f1137df);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                }
                textView2.setText(string2);
            }
        }
    }
}
