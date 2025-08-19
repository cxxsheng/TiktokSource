package X;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.hello.ImSceneSayHelloHelper;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0yKn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857740yKn {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
        spannableStringBuilder.append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        spannableStringBuilder.append((CharSequence) C0FEA.LIZ(R.string.__res_0x7f113a90));
        spannableStringBuilder.append((CharSequence) C0FEA.LIZ(R.string.__res_0x7f113a8b));
        String string = spannableStringBuilder.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static void LIZJ(View view, String convId) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(convId, "convId");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(convId);
        Map<String, Boolean> map = ImSceneSayHelloHelper.LIZ;
        EntryLightInteractionConf entryLightInteractionConfLIZ = ImSceneSayHelloHelper.LIZ(conversationLJII);
        if (TextUtils.isEmpty(entryLightInteractionConfLIZ.a)) {
            return;
        }
        String str = entryLightInteractionConfLIZ.a;
        Intrinsics.checkNotNull(str);
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) C0FEA.LIZ(R.string.__res_0x7f110170), false, 2, (Object) null)) {
            strLIZ = C0FEA.LIZ(R.string.__res_0x7f110170);
        } else {
            String str2 = entryLightInteractionConfLIZ.a;
            Intrinsics.checkNotNull(str2);
            if (StringsKt__StringsKt.contains$default((CharSequence) str2, (CharSequence) C0FEA.LIZ(R.string.__res_0x7f110164), false, 2, (Object) null)) {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f110164);
            } else {
                strLIZ = C0FEA.LIZ(R.string.__res_0x7f11016e);
            }
        }
        if (view != null) {
            C1435805cv.LIZIZ(view, LIZ(strLIZ));
        }
    }

    public static void LIZIZ(InterfaceC1857730yKm sessionState, View itemView, boolean z, boolean z2, CharSequence charSequence, DmtTextView dmtTextView) {
        String strLJII;
        int iLIZLLL;
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionState.getId());
        if (conversationLJII != null) {
            if (conversationLJII.getSettingInfo() != null && conversationLJII.getSettingInfo().isMute()) {
                spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f114b9e)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
            if (conversationLJII.isStickTop()) {
                spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f114ba2)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
            }
        }
        String title = sessionState.getTitle();
        if (!TextUtils.isEmpty(title)) {
            spannableStringBuilder.append((CharSequence) title).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        if (sessionState instanceof C1857690yKi) {
            strLJII = ((C1857690yKi) sessionState).LJIIIIZZ();
        } else if (sessionState instanceof C1857700yKj) {
            strLJII = ((C1857700yKj) sessionState).LJII();
        } else {
            strLJII = "";
        }
        if (!TextUtils.isEmpty(strLJII)) {
            spannableStringBuilder.append((CharSequence) strLJII).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        UnreadState unreadStateLIZIZ = sessionState.LIZIZ();
        if (unreadStateLIZIZ != null) {
            iLIZLLL = unreadStateLIZIZ.LIZLLL();
        } else {
            iLIZLLL = 0;
        }
        String strRelease = null;
        if (iLIZLLL > 0) {
            if (z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(itemView.getContext().getString(R.string.__res_0x7f114272, String.valueOf(iLIZLLL)));
                sb.append(',');
                strRelease = StringBuilderCache.release(sb);
            } else if (z2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(itemView.getContext().getString(R.string.__res_0x7f113aa1));
                sb2.append(',');
                strRelease = StringBuilderCache.release(sb2);
            }
            if (!TextUtils.isEmpty(strRelease)) {
                spannableStringBuilder.append((CharSequence) strRelease);
            }
        }
        if (!TextUtils.isEmpty(charSequence)) {
            spannableStringBuilder.append(charSequence);
        }
        if (dmtTextView != null && dmtTextView.getVisibility() == 0) {
            spannableStringBuilder.append(dmtTextView.getText());
        }
        if ((sessionState instanceof C1857620yKb) && ((C1857620yKb) sessionState).LJJIII) {
            spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa4)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        } else if ((sessionState instanceof C1857630yKc) && ((C1857660yKf) sessionState).LJIILJJIL) {
            spannableStringBuilder.append((CharSequence) C1740710vI2.LIZJ().getString(R.string.__res_0x7f113aa5)).append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
        }
        C1435805cv.LIZJ(itemView, spannableStringBuilder.toString());
    }
}
