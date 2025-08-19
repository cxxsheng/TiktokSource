package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9C, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1081750e9C extends RecyclerView.ViewHolder {
    public final C1082370eAC a;
    public final C1034450cuu b;
    public final C970203k1 c;
    public final InterfaceC1034370cum d;
    public RecyclerView e;
    public InterfaceC1082820eAv f;

    public void i2(IMContact contact) {
        Intrinsics.checkNotNullParameter(contact, "contact");
        ImSharePanelPopoverHelper.LIZ.LIZ(0, new C1081910e9S(contact, this.c, new C1081920e9T(new ALambdaS855S0100000_24(this, 637), 1), null, 8), new ALambdaS549S0200000_24(this, contact, 84), new ALambdaS497S0200000_24(this, contact, 118), new ALambdaS961S0100000_24(this, 62));
    }

    public /* synthetic */ AbstractC1081750e9C(View view, C1082370eAC c1082370eAC, C1034450cuu c1034450cuu, C970203k1 c970203k1) {
        this(view, c970203k1, c1034450cuu, c1082370eAC, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1081750e9C(View itemView, C970203k1 c970203k1, C1034450cuu c1034450cuu, C1082370eAC config, InterfaceC1034370cum interfaceC1034370cum) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = c1034450cuu;
        this.c = c970203k1;
        this.d = interfaceC1034370cum;
    }

    public final void h2(int i, String btnName, String clickType, boolean z, IMContact iMContact) {
        String str;
        boolean z2;
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C1082370eAC c1082370eAC = this.a;
        SharePackage sharePackage = c1082370eAC.LIZLLL;
        if (sharePackage != null) {
            String str2 = c1082370eAC.LJIIL;
            if (str2 == null) {
                str2 = "";
            }
            C1034450cuu c1034450cuu = this.b;
            if (c1034450cuu == null || (str = c1034450cuu.h) == null) {
                str = "";
            }
            int i2 = i + 1;
            if (c1034450cuu != null && !c1034450cuu.g) {
                z2 = true;
            } else {
                z2 = false;
            }
            C1082360eAB.LIZIZ(str2, sharePackage, str, btnName, i2, z2, z, clickType, iMContact);
        }
    }
}
