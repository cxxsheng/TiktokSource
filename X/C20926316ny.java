package X;

import com.bytedance.android.live.revlink.impl.plantform.AnchorLinkUserCenterV2;
import com.bytedance.android.livesdk.link.model.IAnchorLinkUser;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20926316ny implements InterfaceC20913416lt, InterfaceC20950216rp, InterfaceC20913916ly {
    public final C20974716vm LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final AnchorLinkUserCenterV2 LIZLLL;
    public final InterfaceC20923716nY LJ;
    public final InterfaceC20961816th LJFF;
    public final C20949916rm LJI;
    public final C20936116pY LJII;
    public final C20922316nK LJIIIIZZ;
    public C20954816sZ LJIIIZ;
    public final List<InterfaceC20973716vc> LJIIJ;

    @Override // X.InterfaceC20913916ly
    public final int LJFF() {
        return this.LJII.LJFF();
    }

    @Override // X.InterfaceC20913416lt
    public final String LIZ() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC20913416lt
    public final C20954816sZ LIZJ() {
        return this.LJIIIZ;
    }

    @Override // X.InterfaceC20913416lt
    public final String getUid() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC20950216rp
    public final NextLiveData<Boolean> LLLILZLLLI() {
        return this.LJI.LJI;
    }

    @Override // X.InterfaceC20913416lt
    public final boolean LIZLLL() {
        return Intrinsics.areEqual(this.LIZIZ, this.LIZ.LLZLL());
    }

    @Override // X.InterfaceC20913416lt
    public final boolean isSelf() {
        return Intrinsics.areEqual(this.LIZIZ, this.LIZ.Y5());
    }

    @Override // X.InterfaceC20913416lt
    public final String LJ() {
        String interactId;
        IAnchorLinkUser guestInfo = this.LIZLLL.getGuestInfo(this.LIZIZ, null);
        if (guestInfo == null || (interactId = guestInfo.getInteractId()) == null) {
            return this.LIZJ;
        }
        return interactId;
    }

    public C20926316ny(C20954816sZ initLayoutState, final C20974716vm context, final String uid, String secUID, String linkerID, final AnchorLinkUserCenterV2 userCenter, InterfaceC20923716nY interfaceC20923716nY, InterfaceC20961816th linkOutManager) {
        C20949916rm c20949916rm = new C20949916rm(context, uid, linkerID, userCenter, interfaceC20923716nY);
        C20936116pY c20936116pY = new C20936116pY(uid, context);
        C20922316nK c20922316nK = new C20922316nK(uid, secUID, linkOutManager, context);
        InterfaceC20973716vc interfaceC20973716vc = new InterfaceC20973716vc(uid, userCenter, context) { // from class: X.16nz
            @Override // X.InterfaceC20973716vc
            public final void LIZIZ() {
            }

            @Override // X.InterfaceC20973716vc
            public final void detach() {
            }

            {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(userCenter, "userCenter");
                Intrinsics.checkNotNullParameter(context, "context");
            }
        };
        Intrinsics.checkNotNullParameter(initLayoutState, "initLayoutState");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUID, "secUID");
        Intrinsics.checkNotNullParameter(linkerID, "linkerID");
        Intrinsics.checkNotNullParameter(userCenter, "userCenter");
        Intrinsics.checkNotNullParameter(linkOutManager, "linkOutManager");
        this.LIZ = context;
        this.LIZIZ = uid;
        this.LIZJ = linkerID;
        this.LIZLLL = userCenter;
        this.LJ = interfaceC20923716nY;
        this.LJFF = linkOutManager;
        this.LJI = c20949916rm;
        this.LJII = c20936116pY;
        this.LJIIIIZZ = c20922316nK;
        this.LJIIIZ = initLayoutState;
        this.LJIIJ = CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC20973716vc[]{c20949916rm, c20936116pY, c20922316nK, interfaceC20973716vc});
    }
}
