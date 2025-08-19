package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Ckt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C326880Ckt extends RecyclerView.ViewHolder {
    public final SimpleDraweeView a;
    public final TextView b;
    public final String c;
    public final String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C326880Ckt(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
        this.a = (SimpleDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g3a);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.g3b);
        String string = view.getContext().getString(R.string.__res_0x7f1128e7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.c = string;
        String string2 = view.getContext().getString(R.string.__res_0x7f1128e8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.d = string2;
    }

    public final void h2(C0AQ8 c0aq8) {
        String str;
        float fMeasureText;
        Object next;
        String strTakeIfNotEmpty;
        TextView tvComment = this.b;
        Intrinsics.checkNotNullExpressionValue(tvComment, "tvComment");
        if (c0aq8 != null) {
            str = c0aq8.LIZIZ;
        } else {
            str = null;
        }
        String str2 = "";
        if (str == null) {
            str = "";
        }
        float fMeasureText2 = 0.0f;
        float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(this.b.getWidth() - C357840Dtj.LIZIZ(6), 0.0f);
        String str3 = this.c;
        String str4 = this.d;
        if (StringUtilsKt.takeIfNotEmpty(str) != null) {
            if (str3 != null && (strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(str3)) != null) {
                fMeasureText = tvComment.getPaint().measureText(strTakeIfNotEmpty);
            } else {
                fMeasureText = 0.0f;
            }
            if (str4 != null && StringUtilsKt.takeIfNotEmpty(str4) != null) {
                fMeasureText2 = tvComment.getPaint().measureText(str4);
            }
            Iterator it = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"\n"}, false, 0, 6, (Object) null).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (!StringsKt__StringsKt.isBlank((String) next)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            String strSubstring = (String) next;
            if (strSubstring == null) {
                strSubstring = "";
            }
            if (tvComment.getPaint().measureText(strSubstring) <= (fCoerceAtLeast - fMeasureText) - fMeasureText2) {
                StringBuilder sb = StringBuilderCache.get();
                if (str3 == null) {
                    str3 = "";
                }
                sb.append(str3);
                sb.append(strSubstring);
                if (str4 != null) {
                    str2 = str4;
                }
                sb.append(str2);
                tvComment.setText(StringBuilderCache.release(sb));
                return;
            }
            ResourceHelper.Companion companion = ResourceHelper.Companion;
            Context context = tvComment.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String string = companion.getString(context, R.string.__res_0x7f11171c, "");
            float fMeasureText3 = fMeasureText + tvComment.getPaint().measureText(string) + fMeasureText2;
            while (StringUtilsKt.isNonNullOrEmpty(strSubstring) && tvComment.getPaint().measureText(strSubstring) > fCoerceAtLeast - fMeasureText3) {
                strSubstring = strSubstring.substring(0, strSubstring.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            if (str3 == null) {
                str3 = "";
            }
            sb2.append(str3);
            sb2.append(strSubstring);
            sb2.append(string);
            if (str4 != null) {
                str2 = str4;
            }
            sb2.append(str2);
            tvComment.setText(StringBuilderCache.release(sb2));
        }
    }
}
