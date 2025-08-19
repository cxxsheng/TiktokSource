package X;

import android.text.InputFilter;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.Spanned;
import android.text.style.ForegroundColorSpan;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapterdetail.edit.ChapterDetailEditScene;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yzb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883040yzb implements InputFilter {
    public final int a;
    public final TextView b;
    public final boolean c;
    public final int d;
    public int e;
    public final List<Character> f = new ArrayList();
    public final /* synthetic */ ChapterDetailEditScene g;

    public C1883040yzb(ChapterDetailEditScene chapterDetailEditScene, int i, TextView textView, boolean z) {
        this.g = chapterDetailEditScene;
        this.a = i;
        this.b = textView;
        this.c = z;
        this.d = i * 2;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter source=");
        sb.append((Object) source);
        sb.append(',');
        sb.append(i);
        sb.append(',');
        sb.append(i2);
        sb.append(",dest=");
        sb.append((Object) dest);
        sb.append(',');
        sb.append(i3);
        sb.append(',');
        sb.append(i4);
        C1115310f1K.LIZ("ChapterEditScene", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.contains$default(source, (CharSequence) "\n", false, 2, (Object) null) && this.c) {
            return "";
        }
        if (i4 > i3) {
            CharSequence charSequenceSubSequence = dest.subSequence(i3, i4);
            int length = charSequenceSubSequence.length();
            int i8 = 0;
            while (i8 < length) {
                int iCodePointAt = Character.codePointAt(charSequenceSubSequence, i8);
                if (this.g.LLJJJ(iCodePointAt)) {
                    i8++;
                    int i9 = this.e - 1;
                    this.e = i9;
                    if (i8 < length) {
                        i8++;
                        this.e = i9 - 1;
                    }
                } else {
                    int i10 = this.e;
                    if (19968 <= iCodePointAt && iCodePointAt < 40870) {
                        i7 = 2;
                    } else {
                        i7 = 1;
                    }
                    this.e = i10 - i7;
                    i8++;
                }
            }
        }
        int i11 = this.e;
        int i12 = this.d;
        if (i11 == i12 || (i11 == i12 - 1 && i4 <= i3)) {
            CreativeStyleToastFactory.LIZJ(C0QWZ.LIZ(), this.g.getString(R.string.__res_0x7f11118b, Integer.valueOf(this.a)));
            return "";
        }
        ((ArrayList) this.f).clear();
        CharSequence charSequenceSubSequence2 = source.subSequence(i, i2);
        int length2 = charSequenceSubSequence2.length();
        int i13 = 0;
        while (i13 < length2) {
            int iCodePointAt2 = Character.codePointAt(charSequenceSubSequence2, i13);
            char cCharAt = charSequenceSubSequence2.charAt(i13);
            if (this.g.LLJJJ(iCodePointAt2)) {
                int i14 = this.e;
                if (i14 < this.d) {
                    this.e = i14 + 1;
                    ((ArrayList) this.f).add(Character.valueOf(cCharAt));
                    if (i13 < length2 - 1 && (i6 = this.e) < this.d) {
                        this.e = i6 + 1;
                        i13++;
                        ((ArrayList) this.f).add(Character.valueOf(charSequenceSubSequence2.charAt(i13)));
                    }
                    i13++;
                }
            } else {
                if (19968 <= iCodePointAt2 && iCodePointAt2 < 40870) {
                    i5 = 2;
                } else {
                    i5 = 1;
                }
                int i15 = this.d;
                int i16 = this.e;
                if (i15 - i16 >= i5) {
                    this.e = i16 + i5;
                    ((ArrayList) this.f).add(Character.valueOf(cCharAt));
                }
                i13++;
            }
            if (this.e >= this.d) {
                break;
            }
        }
        String str = new String(CollectionsKt___CollectionsKt.toCharArray(this.f));
        TextView textView = this.b;
        if (textView != null && IMExtKt.LJIIIIZZ(textView)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("refreshLeftNumber charNumber=");
            sb2.append(this.e);
            C1115310f1K.LIZ("ChapterEditScene", StringBuilderCache.release(sb2));
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(Math.max(Math.min(this.d, this.e), 0) / 2);
            int i17 = this.d / 2;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            if (iRoundToInt == i17) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(i17);
                sb3.append('/');
                sb3.append(i17);
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb3));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(C0QWZ.LIZ(), R.color.__res_0x7f060156)), 0, spannableStringBuilder.length(), 33);
            } else {
                spannableStringBuilder.append((CharSequence) String.valueOf(iRoundToInt));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-1), 0, spannableStringBuilder.length(), 33);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append('/');
                sb4.append(i17);
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb4));
            }
            SpannableString spannableString = new SpannableString(spannableStringBuilder);
            TextView textView2 = this.b;
            if (textView2 != null) {
                textView2.setText(spannableString);
            }
        }
        if (Intrinsics.areEqual(str, charSequenceSubSequence2.toString())) {
            return null;
        }
        return str;
    }
}
