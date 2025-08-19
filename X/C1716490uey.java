package X;

import android.content.Context;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1716490uey extends AbstractC1716460uev {
    @Override // X.AbstractC1859420yNV
    public int LJ() {
        return 31;
    }

    @Override // X.AbstractC1716460uev
    public String LJIIJ() {
        return "8";
    }

    @Override // X.AbstractC1716460uev
    public int LJIILJJIL() {
        return 4;
    }

    @Override // X.AbstractC1716460uev
    public final String LJIIJJI() {
        String string = this.LIZ.getString(R.string.__res_0x7f113f69);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1716460uev
    public final String LJIILIIL() {
        String string = this.LIZ.getString(R.string.__res_0x7f114490);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1716460uev
    public final void LJIJI() {
        AbstractC1859050yMu abstractC1859050yMu = this.LJ;
        if (abstractC1859050yMu instanceof C1747190vSU) {
            ((C1747190vSU) abstractC1859050yMu).K = true;
        }
    }

    @Override // X.AbstractC1716460uev
    public final String LJIIL(int i) {
        String string = this.LIZ.getString(R.string.__res_0x7f113f6a, Integer.valueOf(i));
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.AbstractC1716460uev
    public void LJIILLIIL(int i, Function1<? super CharSequence, Unit> hintGetCallBack) {
        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
        LJIIZILJ(i, "a:s_milestone_group_owner_identity_single", hintGetCallBack);
    }

    @Override // X.AbstractC1716460uev
    public final void LJIILL(int i, Function1<? super CharSequence, Unit> hintGetCallBack) {
        Intrinsics.checkNotNullParameter(hintGetCallBack, "hintGetCallBack");
        CharSequence charSequenceLJIJ = LJIJ();
        if (!TextUtils.isEmpty(charSequenceLJIJ)) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZ.getString(R.string.__res_0x7f114491));
            sb.append(']');
            String strRelease = StringBuilderCache.release(sb);
            spannableStringBuilder.append((CharSequence) strRelease);
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i), 0, strRelease.length(), 33);
            spannableStringBuilder.append(charSequenceLJIJ);
            LJIJI();
            hintGetCallBack.invoke(spannableStringBuilder);
            return;
        }
        hintGetCallBack.invoke("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1716490uey(Context context, Conversation conversation, AbstractC1859050yMu session) {
        super(context, conversation, session);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(session, "session");
        Intrinsics.checkNotNullParameter(conversation, "conversation");
    }
}
