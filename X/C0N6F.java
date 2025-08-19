package X;

import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.data.SkylightCard;

/* renamed from: X.0N6F, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N6F implements AppBarLayout.OnOffsetChangedListener {
    public boolean a = true;
    public final /* synthetic */ MallFollowSkylightComponent b;

    public C0N6F(MallFollowSkylightComponent mallFollowSkylightComponent) {
        this.b = mallFollowSkylightComponent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
    public final void onOffsetChanged(AppBarLayout appBarLayout, int i) {
        Integer numValueOf;
        boolean z;
        SkylightCard skylightCard;
        boolean z2;
        if (appBarLayout != null && (numValueOf = Integer.valueOf(appBarLayout.getTotalScrollRange())) != null && numValueOf.intValue() != 0) {
            if (i / numValueOf.intValue() >= -0.5d) {
                z = true;
            } else {
                z = false;
            }
            if (z != this.a) {
                this.a = z;
                MallFollowSkylightComponent mallFollowSkylightComponent = this.b;
                ECLynxCard eCLynxCard = mallFollowSkylightComponent.g;
                if (eCLynxCard != null) {
                    SkylightCard skylightCard2 = mallFollowSkylightComponent.h;
                    if (skylightCard2 != null && skylightCard2.isFirstShow()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ECLynxCard.LJII(eCLynxCard, z, "list", "other", z2, true, ((C0N6L) this.b.getViewModel()).b, 0, false, 192);
                }
                if (z && (skylightCard = this.b.h) != null) {
                    skylightCard.setFirstShow(false);
                }
            }
        }
    }
}
