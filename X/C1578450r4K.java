package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;
import com.bytedance.android.livesdkapi.message.Text;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r4K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1578450r4K {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rHc] */
    public static C1586690rHc LIZJ(final PublicScreenConfig$MessageModelType type, final Text text, final User user, final PSMessageAction actionType) {
        final C1587530rIy c1587530rIy = null;
        final boolean z = false;
        final boolean z2 = true;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        final Object[] objArr = 0 == true ? 1 : 0;
        return new AbstractC1586930rI0(text, user, actionType, c1587530rIy, type, objArr, z, z2) { // from class: X.0rHc
            public final PublicScreenConfig$MessageModelType LJIIJJI;
            public final IBaseUser LJIIL;
            public final IPublicAreaCommon LJIILIIL;
            public final C1586730rHg LJIILJJIL;
            public final boolean LJIILL;
            public final boolean LJIILLIIL;
            public PSMessageAction LJIIZILJ;

            @Override // X.AbstractC1588420rKP
            public final PSMessageAction LIZ() {
                return this.LJIIZILJ;
            }

            @Override // X.AbstractC1588420rKP
            public final IPublicAreaCommon LIZJ() {
                return this.LJIILIIL;
            }

            @Override // X.AbstractC1588420rKP
            public final PublicScreenConfig$MessageModelType LJFF() {
                return this.LJIIJJI;
            }

            @Override // X.AbstractC1588420rKP
            public final IBaseUser LJI() {
                return this.LJIIL;
            }

            @Override // X.AbstractC1588420rKP
            public final boolean LJII() {
                return this.LJIILL;
            }

            @Override // X.AbstractC1588420rKP
            public final boolean LJIIIIZZ() {
                return this.LJIILLIIL;
            }

            @Override // X.AbstractC1586930rI0
            public final C1586730rHg LJIIJJI() {
                return this.LJIILJJIL;
            }

            {
                this.LJIIJJI = type;
                this.LJIIL = user;
                this.LJIILIIL = objArr;
                AnonymousClass0671.LIZ.getClass();
                C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
                Intrinsics.checkNotNullParameter(text, "text");
                C1586890rHw c1586890rHwLIZIZ = C1596210rWy.LIZIZ(text, c1587530rIy);
                c1586890rHwLIZIZ.LJ(C1596180rWv.LJ(user, false, false));
                c1586890rHwLIZIZ.LIZIZ = c1587530rIy;
                this.LJIILJJIL = new C1586730rHg(c1586890rHwLIZIZ, false, 6);
                this.LJIILL = z;
                this.LJIILLIIL = z2;
                if (actionType == PSMessageAction.UNKNOW) {
                    if (z) {
                        pSMessageAction = PSMessageAction.BASIC;
                    } else if (z2) {
                        pSMessageAction = PSMessageAction.SYSTEM;
                    } else {
                        pSMessageAction = PSMessageAction.CHAT;
                    }
                }
                this.LJIIZILJ = pSMessageAction;
            }
        };
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0rHd] */
    @JvmStatic
    public static C1586700rHd LIZ(final IBaseUser iBaseUser, final PSMessageAction actionType, final PublicScreenConfig$MessageModelType type, final IPublicAreaCommon iPublicAreaCommon, final Integer num, final String content, final boolean z, final boolean z2, final boolean z3) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        return new AbstractC1586930rI0(iBaseUser, actionType, type, iPublicAreaCommon, num, content, z, z2, z3) { // from class: X.0rHd
            public final PublicScreenConfig$MessageModelType LJIIJJI;
            public final IBaseUser LJIIL;
            public final IPublicAreaCommon LJIILIIL;
            public final C1586730rHg LJIILJJIL;
            public final boolean LJIILL;
            public final boolean LJIILLIIL;
            public final boolean LJIIZILJ;
            public PSMessageAction LJIJ;

            @Override // X.AbstractC1588420rKP
            public final PSMessageAction LIZ() {
                return this.LJIJ;
            }

            @Override // X.AbstractC1588420rKP
            public final IPublicAreaCommon LIZJ() {
                return this.LJIILIIL;
            }

            @Override // X.AbstractC1588420rKP
            public final boolean LJ() {
                return this.LJIILLIIL;
            }

            @Override // X.AbstractC1588420rKP
            public final PublicScreenConfig$MessageModelType LJFF() {
                return this.LJIIJJI;
            }

            @Override // X.AbstractC1588420rKP
            public final IBaseUser LJI() {
                return this.LJIIL;
            }

            @Override // X.AbstractC1588420rKP
            public final boolean LJII() {
                return this.LJIILL;
            }

            @Override // X.AbstractC1588420rKP
            public final boolean LJIIIZ() {
                return this.LJIIZILJ;
            }

            @Override // X.AbstractC1586930rI0
            public final C1586730rHg LJIIJJI() {
                return this.LJIILJJIL;
            }

            {
                C1586730rHg c1586730rHg;
                this.LJIIJJI = type;
                this.LJIIL = iBaseUser;
                this.LJIILIIL = iPublicAreaCommon;
                if (num != null) {
                    C1586890rHw c1586890rHw = new C1586890rHw();
                    c1586890rHw.LIZIZ(C1596190rWw.LJFF(content));
                    int iIntValue = num.intValue();
                    c1586890rHw.LIZIZ = new C1587530rIy(iIntValue, iIntValue);
                    c1586730rHg = new C1586730rHg(c1586890rHw, false, 6);
                } else {
                    C1586890rHw c1586890rHw2 = new C1586890rHw();
                    c1586890rHw2.LIZIZ(C1596190rWw.LJFF(content));
                    int iLIZJ = C1303410jui.LIZJ();
                    c1586890rHw2.LIZIZ = new C1587530rIy(iLIZJ, iLIZJ);
                    c1586730rHg = new C1586730rHg(c1586890rHw2, false, 6);
                }
                this.LJIILJJIL = c1586730rHg;
                this.LJIILL = z;
                this.LJIILLIIL = z2;
                this.LJIIZILJ = z3;
                if (actionType == PSMessageAction.UNKNOW) {
                    if (z) {
                        pSMessageAction = PSMessageAction.BASIC;
                    } else {
                        pSMessageAction = PSMessageAction.CHAT;
                    }
                }
                this.LJIJ = pSMessageAction;
            }
        };
    }
}
