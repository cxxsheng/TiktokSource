package X;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailAwemeQModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.0tzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690760tzT implements InterfaceC1319850kLE, InterfaceC1319840kLD {
    public final /* synthetic */ DetailAwemeQModel LIZ;

    @Override // X.InterfaceC2178708Ys
    public final int getPageType() {
        return 0;
    }

    @Override // X.InterfaceC2178708Ys
    public final Aweme getAweme() {
        return this.LIZ.getAweme();
    }

    @Override // X.InterfaceC2178708Ys
    public final String getEnterFrom() {
        String str = this.LIZ.c;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C1690760tzT(DetailAwemeQModel detailAwemeQModel) {
        this.LIZ = detailAwemeQModel;
    }
}
