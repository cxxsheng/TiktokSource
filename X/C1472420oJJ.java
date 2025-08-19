package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.businesstools.model.BusinessToolType;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oJJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1472420oJJ extends AbstractC1472480oJP {
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final BusinessToolType LJ;
    public final int LJFF;

    @Override // X.AbstractC1472480oJP
    public final int LIZ() {
        return this.LJFF;
    }

    @Override // X.AbstractC1472480oJP
    public final BusinessToolType LIZIZ() {
        return this.LJ;
    }

    @Override // X.AbstractC1472480oJP
    public final String LIZJ() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1472420oJJ(String title, String description, String settingDesc, boolean z) {
        super(description);
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(settingDesc, "settingDesc");
        this.LIZIZ = title;
        this.LIZJ = settingDesc;
        this.LIZLLL = z;
        this.LJ = BusinessToolType.PrivateMsg;
        this.LJFF = R.drawable.__res_0x7f086f10;
    }
}
