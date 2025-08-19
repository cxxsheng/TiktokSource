package X;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.editor.SubtitleItemEditText;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C545160LJn extends RecyclerView.ViewHolder {
    public final View a;
    public final C0LJJ b;
    public final SubtitleItemEditText c;
    public final ImageView d;
    public final /* synthetic */ C1372310lhq e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C545160LJn(C1372310lhq c1372310lhq, View itemView, C1372290lho listener) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.e = c1372310lhq;
        this.a = itemView;
        this.b = listener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zf0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (SubtitleItemEditText) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zf1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
    }
}
