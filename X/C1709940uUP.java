package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.assistenthelper.fragment.SmartAssistantDialogFragment;
import com.ss.android.ugc.aweme.im.sdk.chat.rips.inputtips.idletips.smartassistant.model.ws.SuggestMsg;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uUP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709940uUP extends RecyclerView.ViewHolder {
    public final SmartAssistantDialogFragment.EnterParams a;
    public final Function1<SuggestMsg, Unit> b;
    public final DuxTextView c;
    public final RemoteImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public C1709940uUP(SmartAssistantDialogFragment.EnterParams enterParams, View itemView, Function1<? super SuggestMsg, Unit> clickListener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = enterParams;
        this.b = clickListener;
        this.c = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2ij_res_0x7f0ab963);
        this.d = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m7p);
        C1720800ulv.LIZIZ(itemView);
    }
}
