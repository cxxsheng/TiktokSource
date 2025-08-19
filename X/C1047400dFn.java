package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.emoji.model.Emoji;

/* renamed from: X.0dFn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1047400dFn implements InterfaceC1039740d3R {
    public final Fragment a;

    public C1047400dFn(Fragment fragment) {
        this.a = fragment;
    }

    @Override // X.InterfaceC1039740d3R
    public final void u9(Emoji emoji) {
        InterfaceC1047300dFd interfaceC1047300dFd;
        Fragment fragment = this.a;
        if (fragment != null && (interfaceC1047300dFd = (InterfaceC1047300dFd) C1056400dUJ.LIZ(InterfaceC1047300dFd.class, fragment)) != null) {
            interfaceC1047300dFd.u9(emoji);
        }
    }
}
