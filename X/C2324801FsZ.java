package X;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.content.res.AppCompatResources;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.viewmodel.ShoppingGuideViewModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2324801FsZ extends AbstractC2294591Ekw<C2325391FtW> implements InterfaceC1830370xce {
    public final TextView a;
    public C2325391FtW b;
    public final /* synthetic */ C2324751FsU c;

    @Override // X.AbstractC2294591Ekw
    public final void LLJILJIL() {
        C2324811Fsa c2324811Fsa;
        C2325391FtW c2325391FtW = this.b;
        if (c2325391FtW != null) {
            c2324811Fsa = c2325391FtW.LIZLLL;
        } else {
            c2324811Fsa = null;
        }
        i2(c2324811Fsa);
    }

    @Override // X.InterfaceC1830370xce
    public final int LLZ() {
        C2325391FtW c2325391FtW = this.b;
        if (c2325391FtW != null) {
            return c2325391FtW.LJFF;
        }
        return 0;
    }

    public final void i2(C2324811Fsa c2324811Fsa) {
        String str;
        if (c2324811Fsa == null || (str = c2324811Fsa.LJII) == null || this.c.LIZJ.contains(str)) {
            return;
        }
        C2324901Fsj c2324901Fsj = new C2324901Fsj();
        C2324751FsU c2324751FsU = this.c;
        c2324901Fsj.LIZLLL = c2324811Fsa.LIZ;
        c2324901Fsj.LJIIJ = c2324811Fsa.LJ;
        c2324901Fsj.LJI = str;
        c2324901Fsj.LJFF = c2324811Fsa.LJI;
        c2324901Fsj.LJIIIIZZ = c2324811Fsa.LIZJ;
        c2324901Fsj.LJIIIZ = c2324811Fsa.LIZLLL;
        c2324901Fsj.LJII = c2324811Fsa.LIZIZ;
        c2324901Fsj.LJ = "user";
        ShoppingGuideViewModel shoppingGuideViewModel = c2324751FsU.LIZ;
        this.itemView.getContext();
        c2324901Fsj.LIZJ(shoppingGuideViewModel, null, null);
        this.c.LIZJ.add(str);
    }

    @Override // X.AbstractC2294591Ekw
    public final void onBind(C2325391FtW c2325391FtW) throws Resources.NotFoundException {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor;
        Integer numLIZIZ;
        C2325391FtW data = c2325391FtW;
        Intrinsics.checkNotNullParameter(data, "data");
        this.b = data;
        C2322421Foj.LIZLLL(this.a, this.c.LIZ, data.LIZJ);
        Drawable drawableLIZ = C839860WqL.LIZ(this.c.LIZIZ.getBackgroundColor(), new float[]{16.0f, 2.0f, 16.0f, 16.0f}, null, null, null);
        if (drawableLIZ == null) {
            drawableLIZ = AppCompatResources.getDrawable(this.itemView.getContext(), R.drawable.__res_0x7f08112e);
        }
        this.a.setBackground(drawableLIZ);
        String textColor = this.c.LIZIZ.getTextColor();
        if (textColor != null && (numLIZIZ = C2325861FuH.LIZIZ(textColor)) != null) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = numLIZIZ.intValue();
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.itemView.getContext().getResources(), R.color.__res_0x7f06081f);
        }
        this.a.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2324801FsZ(C2324751FsU c2324751FsU, View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = c2324751FsU;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._29__res_0x7f0abdc5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.a = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.AbstractC2294591Ekw
    public final void h2(C2325391FtW data, List payloads) {
        C2325391FtW c2325391FtW;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        if (!payloads.isEmpty()) {
            Object obj = payloads.get(0);
            if ((obj instanceof C2325391FtW) && (c2325391FtW = (C2325391FtW) obj) != null) {
                i2(c2325391FtW.LIZLLL);
            }
        }
    }
}
