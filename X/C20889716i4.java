package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.revlink.impl.mergepk.pkbase.PkBaseDataContext;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16i4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20889716i4 implements InterfaceC20883516h4 {
    public final InterfaceC20900516jo a;
    public final String b;
    public final C20894116im c;
    public final String d;
    public final C20888316hq e;

    @Override // X.InterfaceC20523115Cg
    public final void LIZIZ() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String LLIZ() {
        return "RevenueLinkAudienceComponent";
    }

    @Override // X.InterfaceC20523115Cg
    public final void detach() {
    }

    @Override // X.InterfaceC20523115Cg
    public final String getComponentName() {
        return this.d;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20900516jo getContext() {
        return this.a;
    }

    @Override // X.InterfaceC20873516fS
    public final InterfaceC20901816k1 getLinkInstanceService() {
        return this.a;
    }

    @Override // X.InterfaceC20889516i2, X.InterfaceC20885716hQ
    public final InterfaceC20901616jz getContext() {
        return this.a;
    }

    public final void LIZ() {
        String nickName;
        String linkMicIdStr;
        IBaseUser user;
        C20888316hq c20888316hq = this.e;
        IAnchorLinkUser guestInfo = C20900316jm.LJJIIZ(this).getGuestInfo(this.b, null);
        String str = "";
        if (guestInfo == null || (user = guestInfo.getUser()) == null || (nickName = user.getNickName()) == null) {
            nickName = "";
        }
        c20888316hq.getClass();
        String strLIZ = C20888316hq.LIZ(nickName);
        PkBaseDataContext pkBaseDataContext = this.c.h.i;
        IAnchorLinkUser guestInfo2 = C20900316jm.LJJIIZ(this).getGuestInfo(this.b, null);
        if (guestInfo2 != null && (linkMicIdStr = guestInfo2.getLinkMicIdStr()) != null) {
            str = linkMicIdStr;
        }
        if (pkBaseDataContext.OJ0(str)) {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f11ac69, strLIZ), 0);
        } else {
            C21198317qk.LIZIZ(C1419670mwE.LIZIZ(R.string.__res_0x7f119aab, strLIZ), 0);
        }
    }

    public C20889716i4(InterfaceC20900516jo context, String uid, C20894116im pkContextHolder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(pkContextHolder, "pkContextHolder");
        this.a = context;
        this.b = uid;
        this.c = pkContextHolder;
        this.d = "AudienceWindowBizImpl";
        this.e = new C20888316hq();
    }
}
