package X;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.sdk.share.panel.viewmodel.SharePanelViewModel;
import com.ss.android.ugc.aweme.im.sdk.share.utils.ImSharePanelPopoverHelper;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e9R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public abstract class AbstractC1081900e9R extends RecyclerView.ViewHolder {
    public final SharePanelViewModel a;
    public final boolean b;
    public IMContact c;

    public abstract Pair<View, List<View>> i2();

    public void onAttachedToWindow() {
        String string;
        String string2;
        Bundle extras;
        Bundle extras2;
        if (!CollectionsKt___CollectionsKt.contains(this.a.LIZLLL(), this.c)) {
            String str = C1848800y6N.LIZ;
            Integer numValueOf = Integer.valueOf(getAdapterPosition());
            IMContact iMContact = this.c;
            Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(this.a.b);
            SharePackage sharePackage = this.a.b;
            if (sharePackage != null && (extras2 = sharePackage.getExtras()) != null) {
                string = extras2.getString("enter_from");
            } else {
                string = null;
            }
            SharePackage sharePackage2 = this.a.b;
            if (sharePackage2 == null || (extras = sharePackage2.getExtras()) == null || (string2 = extras.getString("enter_method")) == null) {
                string2 = "click_share_button";
            }
            C1848800y6N.LJLJL(numValueOf, iMContact, awemeExtractAwemeFromSharePackage, false, string, string2, null);
        }
        IMContact iMContact2 = this.c;
        if (iMContact2 != null) {
            this.a.LIZLLL().add(iMContact2);
        }
    }

    public void h2(IMContact contact) {
        View first;
        Intrinsics.checkNotNullParameter(contact, "contact");
        this.c = contact;
        ImSharePanelPopoverHelper imSharePanelPopoverHelperLJIIL = IMInternalProxy.get().getShareService().LJIIL();
        Pair<View, List<View>> pairI2 = i2();
        List<View> second = null;
        if (pairI2 != null) {
            first = pairI2.getFirst();
        } else {
            first = null;
        }
        Pair<View, List<View>> pairI22 = i2();
        if (pairI22 != null) {
            second = pairI22.getSecond();
        }
        imSharePanelPopoverHelperLJIIL.LIZ(this.a.l ? 1 : 0, new C1081910e9S(contact, new C970203k1(first, second), new C1081920e9T(new ALambdaS855S0100000_24(this, 622), 1), "BaseSharePanelViewHolder"), new ALambdaS855S0100000_24(this, 623), new ALambdaS497S0200000_24(this, contact, 116), new ALambdaS961S0100000_24(this, 61));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1081900e9R(View itemView, SharePanelViewModel viewModel, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        this.b = z;
    }
}
