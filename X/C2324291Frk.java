package X;

import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.RandomKt;

/* renamed from: X.1Frk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324291Frk extends AbstractC2294591Ekw<C2325371FtU> implements InterfaceC1830370xce {
    public final TextView a;
    public final CharSequence b;
    public final /* synthetic */ C2324301Frl c;

    @Override // X.InterfaceC1830370xce
    public final int LLZ() {
        return 1;
    }

    @Override // X.AbstractC2294591Ekw
    public final void onBind(C2325371FtU data) {
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter(data, "data");
        List<String> listLIZ = this.c.LIZ.LIZ();
        if (listLIZ.isEmpty()) {
            this.a.setText(this.b);
            return;
        }
        int iNextInt = RandomKt.Random(System.nanoTime()).nextInt(listLIZ.size());
        TextView textView = this.a;
        if (iNextInt >= 0 && iNextInt < listLIZ.size()) {
            charSequence = listLIZ.get(iNextInt);
        } else {
            charSequence = this.b;
        }
        textView.setText(charSequence);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324291Frk(C2324301Frl c2324301Frl, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c2324301Frl;
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tv_text);
        CharSequence text = itemView.getContext().getText(R.string.__res_0x7f11181a);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        this.b = text;
    }
}
