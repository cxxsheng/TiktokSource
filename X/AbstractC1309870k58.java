package X;

import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.lighten.loader.SmartImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.photos.widget.TeenPhotosViewPager;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM;
import com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k58, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1309870k58 extends SearchVideoPlayerViewHelper {
    public C1311410k7c o;
    public boolean p;
    public boolean q;

    @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper, X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZ() {
        C1311410k7c c1311410k7c = this.o;
        if (c1311410k7c != null) {
            c1311410k7c.LIZ(this.f);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper, X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZJ() {
        C1311410k7c c1311410k7c = this.o;
        if (c1311410k7c != null) {
            c1311410k7c.LJFF(0, 0L);
        }
        C1311410k7c c1311410k7c2 = this.o;
        if (c1311410k7c2 != null) {
            c1311410k7c2.LJIIL();
        }
        this.q = false;
        this.p = false;
        super.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper, X.AbstractC1309890k5A, X.AbstractC1309930k5E
    public final void LIZLLL() {
        super.LIZLLL();
        Context context = this.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        TeenPhotosViewPager teenPhotosViewPager = new TeenPhotosViewPager(context, null);
        FrameLayout frameLayoutLJIIL = LJIIL();
        if (frameLayoutLJIIL != null) {
            frameLayoutLJIIL.addView(teenPhotosViewPager);
        }
        this.o = new C1311410k7c(teenPhotosViewPager, new C1308580k33());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1309870k58(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }

    @Override // com.ss.android.ugc.aweme.teen.search.general.player.SearchVideoPlayerViewHelper, X.InterfaceC1309980k5J
    public final void LJJLIL(int i, int i2, String aid, boolean z) {
        String aid2;
        Integer num;
        boolean z2;
        SmartImageView smartImageViewLJIIIIZZ;
        int i3;
        TeenSharedVideoStateVM teenSharedVideoStateVMLJIILIIL;
        C1309880k59 c1309880k59;
        String aid3;
        TeenAmeBaseFragment teenAmeBaseFragment;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Aweme aweme = this.f;
        if (aweme != null) {
            aid2 = aweme.getAid();
        } else {
            aid2 = null;
        }
        boolean z3 = false;
        if (Intrinsics.areEqual(aid, aid2) && (num = this.g) != null && i == num.intValue() && i2 == this.h) {
            C1310450k64 c1310450k64 = this.b;
            if (c1310450k64 != null && (teenAmeBaseFragment = c1310450k64.LIZ) != null) {
                z2 = teenAmeBaseFragment.d;
            } else {
                z2 = false;
            }
            if (z && z2) {
                TeenSharedVideoStateVM teenSharedVideoStateVMLJIILIIL2 = LJIILIIL();
                if (teenSharedVideoStateVMLJIILIIL2 != null) {
                    Aweme aweme2 = this.f;
                    if (aweme2 == null || (aid3 = aweme2.getAid()) == null) {
                        aid3 = "";
                    }
                    if (C1308590k34.LIZIZ(teenSharedVideoStateVMLJIILIIL2, aid3)) {
                        z3 = true;
                    }
                }
                if (z3 && (teenSharedVideoStateVMLJIILIIL = LJIILIIL()) != null && (c1309880k59 = teenSharedVideoStateVMLJIILIIL.b) != null) {
                    i3 = c1309880k59.LJIIIIZZ;
                } else {
                    i3 = -1;
                }
                if (i3 != -1) {
                    C1311410k7c c1311410k7c = this.o;
                    if (c1311410k7c != null) {
                        c1311410k7c.LJFF(i3, 0L);
                    }
                    C1311410k7c c1311410k7c2 = this.o;
                    if (c1311410k7c2 != null) {
                        C1311410k7c.LJIIIZ(c1311410k7c2, 3);
                    }
                    this.p = true;
                    this.q = true;
                } else if (!this.p) {
                    C1311410k7c c1311410k7c3 = this.o;
                    if (c1311410k7c3 != null) {
                        C1311410k7c.LJIIIZ(c1311410k7c3, 3);
                    }
                    this.p = true;
                    this.q = true;
                } else if (!this.q) {
                    C1311410k7c c1311410k7c4 = this.o;
                    if (c1311410k7c4 != null) {
                        c1311410k7c4.LJI();
                    }
                    this.q = true;
                }
            } else {
                if (this.p && this.q) {
                    C1311410k7c c1311410k7c5 = this.o;
                    if (c1311410k7c5 != null) {
                        c1311410k7c5.LJ();
                    }
                    this.q = false;
                }
                if (!z2 && (smartImageViewLJIIIIZZ = LJIIIIZZ()) != null) {
                    UiExtKt.LJIILLIIL(smartImageViewLJIIIIZZ);
                }
            }
        } else if (this.p && this.q) {
            C1311410k7c c1311410k7c6 = this.o;
            if (c1311410k7c6 != null) {
                c1311410k7c6.LJ();
            }
            this.q = false;
        }
        super.LJJLIL(i, i2, aid, z);
    }
}
