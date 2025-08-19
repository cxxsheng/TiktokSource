package X;

import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.15su, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20702115su extends C20702515sy<C20702315sw, InterfaceC20702215sv> implements InterfaceC410620Fwf {
    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC410620Fwf
    public final void onSuccess() {
        V v = this.b;
        if (v != 0) {
            User user = (User) ((C0G8J) this.a).b;
            if (user == null) {
                new Exception();
                ((InterfaceC20702215sv) v).LJLLL();
            } else {
                ((InterfaceC20702215sv) v).d2(user);
            }
        }
    }

    @Override // X.InterfaceC410620Fwf
    public final void onFailed(Exception exc) {
        V v = this.b;
        if (v != 0) {
            ((InterfaceC20702215sv) v).LJLLL();
        }
    }

    public C20702115su(C20702315sw c20702315sw, InterfaceC20702215sv interfaceC20702215sv) {
        super(c20702315sw, interfaceC20702215sv);
        c20702315sw.LIZ(this);
    }
}
