package X;

import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QhP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C681440QhP extends RecyclerView.ViewHolder {
    public final InterfaceC700130RRo a;
    public final InterfaceC681450QhQ b;
    public final InterfaceC681430QhO c;
    public final ImageView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C681440QhP(AppCompatActivity activity, String panel, InterfaceC700130RRo stickerDataManager, InterfaceC681450QhQ mobHelper, View itemView, InterfaceC681430QhO interfaceC681430QhO) {
        super(itemView);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(mobHelper, "mobHelper");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.a = stickerDataManager;
        this.b = mobHelper;
        this.c = interfaceC681430QhO;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._43_res_0x7f0a052e);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }
}
