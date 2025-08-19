package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.shortvideo.view.HashTagMentionEditText;
import com.ss.android.ugc.aweme.shortvideo.view.MentionEditText;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0TqO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763450TqO {
    public static final boolean LIZ(HashTagMentionEditText hashTagMentionEditText, C763460TqP param) {
        int selectionStart;
        String str;
        int i;
        int length;
        Intrinsics.checkNotNullParameter(hashTagMentionEditText, "<this>");
        Intrinsics.checkNotNullParameter(param, "param");
        boolean z = param.LJFF;
        int i2 = param.LIZ;
        String str2 = param.LJ;
        String str3 = param.LIZLLL;
        String str4 = param.LIZJ;
        int i3 = param.LJI;
        String str5 = param.LIZIZ;
        if (z) {
            selectionStart = 0;
        } else {
            selectionStart = hashTagMentionEditText.getSelectionStart();
        }
        Editable text = hashTagMentionEditText.getText();
        if (text == null) {
            return false;
        }
        if (i2 != 0) {
            if (i2 != 1) {
                str = "";
            } else {
                str = "#";
            }
        } else {
            str = "@";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str5);
        SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
        if (z) {
            i = hashTagMentionEditText.n;
        } else {
            i = hashTagMentionEditText.f12634m;
        }
        MentionEditText.MentionSpan mentionSpan = new MentionEditText.MentionSpan(new C763480TqR(i, i2, i3, spannableString.toString(), str4, str2, str3));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, mentionSpan, 0, spannableString.length(), 33);
        if (hashTagMentionEditText.getMentionTextTypeface() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(hashTagMentionEditText.getMentionTextTypeface()), 0, spannableString.length(), 33);
        }
        mentionSpan.d.setStarAtlasTag(z);
        MentionEditText.MentionSpan[] mentionText = hashTagMentionEditText.getMentionText();
        if (!z && mentionText != null && ArraysKt___ArraysKt.contains(mentionText, mentionSpan)) {
            CreativeStyleToastFactory.LIZLLL(hashTagMentionEditText.getContext(), hashTagMentionEditText.getContext().getResources().getString(R.string.__res_0x7f1105c2), CreativeStyleToastFactory.ToastScene.PUBLISH);
            return false;
        }
        if (TextUtils.isEmpty(text)) {
            text.insert(0, spannableString);
            text.append((CharSequence) " ");
            return true;
        }
        int length2 = text.length();
        if (z) {
            if (text.length() + spannableString.length() + 1 > 100) {
                if (spannableString.length() + 1 > text.length()) {
                    length = text.length();
                } else {
                    length = spannableString.length() + 1;
                }
                text.delete(0, length);
            }
            text.insert(selectionStart, " ");
            text.insert(selectionStart, spannableString);
        } else if (selectionStart <= length2 && selectionStart >= 0) {
            if (selectionStart > 0) {
                int i4 = selectionStart - 1;
                if (TextUtils.equals(text.subSequence(i4, selectionStart), str)) {
                    text.delete(i4, selectionStart);
                    length2--;
                    selectionStart = i4;
                }
            }
            int iMin = Math.min(length2, Math.max(0, selectionStart));
            text.insert(iMin, spannableString);
            if (text.length() > iMin && text.length() < spannableString.length() + iMin) {
                return true;
            }
            text.insert(Math.min(iMin + spannableString.length(), text.length()), " ");
            return true;
        }
        return true;
    }

    public static final void LIZIZ(MentionEditText mentionEditText, String str, String str2, Boolean bool, int i, boolean z) {
        Intrinsics.checkNotNullParameter(mentionEditText, "<this>");
        Editable text = mentionEditText.getText();
        if (text == null) {
            return;
        }
        MentionEditText.MentionSpan[] mentionText = mentionEditText.getMentionText();
        if (mentionText != null) {
            int length = mentionText.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    break;
                }
                MentionEditText.MentionSpan mentionSpan = mentionText[i2];
                if (mentionSpan.c == 12) {
                    if (Intrinsics.areEqual(mentionSpan.a, str2)) {
                        return;
                    }
                    int spanStart = text.getSpanStart(mentionSpan);
                    text.delete(spanStart, mentionSpan.b.length() + spanStart);
                } else {
                    i2++;
                }
            }
        }
        if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(' ');
            sb.append(str);
            SpannableString spannableString = new SpannableString(StringBuilderCache.release(sb));
            if (bool != null) {
                Pair<Integer, String> pairLIZ = C746350T9i.LIZ(bool.booleanValue());
                int iIntValue = pairLIZ.getFirst().intValue();
                String second = pairLIZ.getSecond();
                if (text.length() + spannableString.length() > iIntValue) {
                    Context context = mentionEditText.getContext();
                    if (second.length() == 0) {
                        second = mentionEditText.getContext().getString(R.string.__res_0x7f117ac2, C746350T9i.LIZ(bool.booleanValue()).getFirst());
                        Intrinsics.checkNotNullExpressionValue(second, "getString(...)");
                    }
                    CreativeStyleToastFactory.LIZLLL(context, second, CreativeStyleToastFactory.ToastScene.PUBLISH);
                    return;
                }
            }
            Drawable drawable = mentionEditText.getContext().getResources().getDrawable(R.drawable.__res_0x7f0827fa);
            drawable.setTint(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.__res_0x7f0601f2));
            drawable.setBounds(new Rect(0, 0, (int) mentionEditText.getTextSize(), (int) mentionEditText.getTextSize()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new C2187508as(drawable), 0, 1, 33);
            MentionEditText.MentionSpan mentionSpan2 = new MentionEditText.MentionSpan(new C763480TqR(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText.getContext(), R.color.__res_0x7f0601f2), 12, 1, spannableString.toString(), str2, null, null));
            TextExtraStruct textExtraStruct = mentionSpan2.d;
            textExtraStruct.hotspotText = str;
            textExtraStruct.sentenceId = str2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, mentionSpan2, 0, spannableString.length(), 33);
            int iCoerceAtMost = RangesKt___RangesKt.coerceAtMost(i, text.length());
            text.insert(iCoerceAtMost, spannableString);
            if (z) {
                text.insert(iCoerceAtMost + spannableString.length(), " ");
            }
        }
    }
}
