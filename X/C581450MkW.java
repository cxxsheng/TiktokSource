package X;

import android.text.SpannableString;
import android.text.TextPaint;
import android.text.style.ClickableSpan;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.utils.message.MessageViewHelper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C581450MkW {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (str == null) {
            return "";
        }
        switch (str.hashCode()) {
            case 49:
                if (!str.equals(ProfileManager.VERSION)) {
                    return "";
                }
                return "quick_reply";
            case 50:
                if (!str.equals("2")) {
                    return "";
                }
                return "keyword_reply";
            case 51:
                if (!str.equals("3")) {
                    return "";
                }
                return "smart_assistant";
            default:
                return "";
        }
    }

    @JvmStatic
    public static final void LIZJ(DmtTextView dmtTextView, final String str, final C581480MkZ c581480MkZ, final String str2) {
        String strRelease;
        C581540Mkf c581540MkfLIZ;
        if (dmtTextView == null) {
            return;
        }
        if (c581480MkZ == null || (c581540MkfLIZ = c581480MkZ.LIZ()) == null || (strRelease = c581540MkfLIZ.LIZ()) == null) {
            strRelease = "";
        }
        if (strRelease.length() > 8) {
            StringBuilder sb = StringBuilderCache.get();
            String strSubstring = strRelease.substring(0, 8);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            sb.append(strSubstring);
            sb.append("...");
            strRelease = StringBuilderCache.release(sb);
        }
        String strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f114b1a, strRelease);
        SpannableString spannableString = new SpannableString(strLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Mke
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(MessageViewHelper.LJI(C1740710vI2.LIZJ(), C558280LoF.LJFF(str2)));
                ds.setUnderlineText(false);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:10:0x0022  */
            @Override // android.text.style.ClickableSpan
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick(android.view.View r10) {
                /*
                    Method dump skipped, instructions count: 380
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C581530Mke.onClick(android.view.View):void");
            }
        }, strLIZIZ.length() - 4, strLIZIZ.length(), 33);
        dmtTextView.setText(spannableString);
    }

    @JvmStatic
    public static final void LIZIZ(DmtTextView dmtTextView, C581460MkX tips, final String str, final C581480MkZ c581480MkZ, final String targetSecUid, final String str2, final String str3) {
        Intrinsics.checkNotNullParameter(tips, "tips");
        Intrinsics.checkNotNullParameter(targetSecUid, "targetSecUid");
        if (dmtTextView == null) {
            return;
        }
        String strLIZIZ = C0FEA.LIZIZ(R.string.__res_0x7f114b18, String.valueOf(tips.LIZ()));
        int length = strLIZIZ.length() - 6;
        SpannableString spannableString = new SpannableString(strLIZIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan() { // from class: X.0Mkd
            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                ds.setColor(MessageViewHelper.LJI(C1740710vI2.LIZJ(), C558280LoF.LJFF(str2)));
                ds.setUnderlineText(false);
            }

            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Removed duplicated region for block: B:17:0x0073  */
            @Override // android.text.style.ClickableSpan
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onClick(android.view.View r15) {
                /*
                    Method dump skipped, instructions count: 338
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C581520Mkd.onClick(android.view.View):void");
            }
        }, length, strLIZIZ.length(), 33);
        dmtTextView.setText(spannableString);
    }
}
