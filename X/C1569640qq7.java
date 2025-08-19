package X;

import android.view.View;
import com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qq7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1569640qq7 extends BaseProfilePageDelegate {
    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LIZLLL() {
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIIJJI() {
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIILL(View view) {
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJ() {
        VideoBrightHelper.getInstance().LJFF(this.LIZ.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.ad.container.api.profile.BaseProfilePageDelegate
    public final void LJIILIIL() {
        VideoBrightHelper.getInstance().LIZJ(this.LIZ.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1569640qq7(C1569680qqB delegateModel) {
        super(delegateModel);
        Intrinsics.checkNotNullParameter(delegateModel, "delegateModel");
    }
}
