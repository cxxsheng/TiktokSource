package X;

import com.ss.android.ugc.aweme.base.ui.AvatarImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;

/* renamed from: X.0y8l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1850280y8l extends C1850260y8j implements InterfaceC1849890y88 {
    public final /* synthetic */ C1850270y8k LIZIZ;

    @Override // X.InterfaceC1849890y88
    public final void LJ() {
        this.LIZIZ.J2();
    }

    @Override // X.InterfaceC1849890y88
    public final RemoteImageView LIZ() {
        boolean z;
        AvatarImageView avatarImageView = this.LIZIZ.d;
        if (avatarImageView != null && avatarImageView.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        C1850270y8k c1850270y8k = this.LIZIZ;
        if (z) {
            return c1850270y8k.d;
        }
        return c1850270y8k.o;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1850280y8l(C1850270y8k c1850270y8k) {
        super(c1850270y8k);
        this.LIZIZ = c1850270y8k;
    }
}
