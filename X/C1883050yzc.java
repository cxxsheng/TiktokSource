package X;

import android.text.InputFilter;
import android.text.Spanned;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.ChapterMob;
import com.ss.android.ugc.aweme.shortvideo.edit.chapter.edit.ChapterInputView;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yzc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1883050yzc implements InputFilter {
    public int a;
    public final List<Character> b = new ArrayList();
    public final /* synthetic */ ChapterInputView c;

    public final void LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshLeftNumber charNumber=");
        sb.append(this.a);
        C1115310f1K.LIZ("ChapterInputView", StringBuilderCache.release(sb));
        int iMax = Math.max(Math.min(24, this.a), 0);
        ChapterInputView chapterInputView = this.c;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(iMax / 2);
        if (iRoundToInt == 12) {
            chapterInputView.b.setTextColor(-119723);
        } else {
            chapterInputView.b.setTextColor(-2130706433);
        }
        AppCompatTextView appCompatTextView = chapterInputView.b;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(iRoundToInt);
        sb2.append('/');
        sb2.append(12);
        appCompatTextView.setText(StringBuilderCache.release(sb2));
    }

    public C1883050yzc(ChapterInputView chapterInputView) {
        this.c = chapterInputView;
    }

    @Override // android.text.InputFilter
    public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
        int i5;
        int i6;
        C1883060yzd c1883060yzd;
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
        C1115310f1K.LIZ("ChapterInputView", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.contains$default(source, (CharSequence) "\n", false, 2, (Object) null)) {
            return "";
        }
        if (i4 > i3) {
            CharSequence charSequenceSubSequence = dest.subSequence(i3, i4);
            int length = charSequenceSubSequence.length();
            int i8 = 0;
            while (i8 < length) {
                int iCodePointAt = Character.codePointAt(charSequenceSubSequence, i8);
                if (this.c.LIZ(iCodePointAt)) {
                    i8++;
                    int i9 = this.a - 1;
                    this.a = i9;
                    if (i8 < length) {
                        i8++;
                        this.a = i9 - 1;
                    }
                } else {
                    int i10 = this.a;
                    if (19968 <= iCodePointAt && iCodePointAt < 40870) {
                        i7 = 2;
                    } else {
                        i7 = 1;
                    }
                    this.a = i10 - i7;
                    i8++;
                }
            }
        }
        if (this.a == 24 && i4 <= i3) {
            C1897580zN3 c1897580zN3 = this.c.h;
            if (c1897580zN3 != null && (c1883060yzd = c1897580zN3.LIZLLL) != null) {
                c1883060yzd.LIZIZ(R.string.__res_0x7f1111d5);
            }
            ChapterMob chapterMob = this.c.e;
            if (chapterMob != null) {
                chapterMob.LJIILL("title_length");
            }
            return "";
        }
        ((ArrayList) this.b).clear();
        CharSequence charSequenceSubSequence2 = source.subSequence(i, i2);
        int length2 = charSequenceSubSequence2.length();
        int i11 = 0;
        while (i11 < length2) {
            int iCodePointAt2 = Character.codePointAt(charSequenceSubSequence2, i11);
            char cCharAt = charSequenceSubSequence2.charAt(i11);
            if (this.c.LIZ(iCodePointAt2)) {
                int i12 = this.a;
                if (i12 < 24) {
                    this.a = i12 + 1;
                    ((ArrayList) this.b).add(Character.valueOf(cCharAt));
                    if (i11 < length2 - 1 && (i6 = this.a) < 24) {
                        this.a = i6 + 1;
                        i11++;
                        ((ArrayList) this.b).add(Character.valueOf(charSequenceSubSequence2.charAt(i11)));
                    }
                    i11++;
                }
            } else {
                if (19968 <= iCodePointAt2 && iCodePointAt2 < 40870) {
                    i5 = 2;
                } else {
                    i5 = 1;
                }
                int i13 = this.a;
                if (24 - i13 >= i5) {
                    this.a = i13 + i5;
                    ((ArrayList) this.b).add(Character.valueOf(cCharAt));
                }
                i11++;
            }
            if (this.a >= 24) {
                break;
            }
        }
        LIZ();
        String str = new String(CollectionsKt___CollectionsKt.toCharArray(this.b));
        if (Intrinsics.areEqual(str, charSequenceSubSequence2.toString())) {
            return null;
        }
        return str;
    }
}
