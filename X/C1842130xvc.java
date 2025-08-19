package X;

import android.content.Context;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xvc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1842130xvc implements C0LUB<IMMember, C1842120xvb> {
    public final Function1<IMMember, String> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1842130xvc(Function1<? super IMMember, String> headIdGetter) {
        Intrinsics.checkNotNullParameter(headIdGetter, "headIdGetter");
        this.LIZ = headIdGetter;
    }

    @Override // X.C0LUB
    public final Object LIZIZ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LUB
    public final Object LIZJ(C0LUJ c0luj, Continuation<? super Unit> continuation) {
        return Unit.INSTANCE;
    }

    @Override // X.C0LUB
    public final Object LIZ(C0LUJ c0luj, IMMember iMMember, Continuation<? super C1842120xvb> continuation) {
        final String strLJ;
        final IMMember iMMember2 = iMMember;
        if (iMMember2 == null) {
            return C1842120xvb.LJII;
        }
        String singleId = iMMember2.getSingleId();
        String strInvoke = this.LIZ.invoke(iMMember2);
        if (c0luj != null) {
            strLJ = c0luj.LJ();
        } else {
            strLJ = null;
        }
        return new C1842120xvb(singleId, strInvoke, iMMember2, new InterfaceC1838630xpy(iMMember2, strLJ) { // from class: X.0FbE
            public final IMMember LIZ;
            public final String LIZIZ;
            public final Context LIZJ;
            public String LIZLLL;
            public String LJ;
            public C1838590xpu LJFF;
            public C1838590xpu LJI;
            public C1838600xpv LJII;
            public final UrlModel LJIIIIZZ;

            @Override // X.InterfaceC1838630xpy
            public final String LIZ() {
                return null;
            }

            @Override // X.InterfaceC1838630xpy
            public final C1838640xpz LIZJ() {
                return null;
            }

            @Override // X.InterfaceC1838630xpy
            public final UrlModel getAvatar() {
                return this.LJIIIIZZ;
            }

            @Override // X.InterfaceC1838630xpy
            public final C1838600xpv LIZIZ() {
                if (this.LIZIZ != null) {
                    C1838600xpv c1838600xpv = this.LJII;
                    if (c1838600xpv == null) {
                        C1838600xpv c1838600xpv2 = new C1838600xpv(false, this.LJFF, this.LJI, 1);
                        this.LJII = c1838600xpv2;
                        return c1838600xpv2;
                    }
                    return c1838600xpv;
                }
                return null;
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0037  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
            @Override // X.InterfaceC1838630xpy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String getSubtitle() {
                /*
                    Method dump skipped, instructions count: 461
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C397330FbE.getSubtitle():java.lang.String");
            }

            /* JADX WARN: Removed duplicated region for block: B:18:0x0036  */
            /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x00e9  */
            @Override // X.InterfaceC1838630xpy
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String getTitle() {
                /*
                    Method dump skipped, instructions count: 272
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C397330FbE.getTitle():java.lang.String");
            }

            {
                Intrinsics.checkNotNullParameter(iMMember2, "imMember");
                this.LIZ = iMMember2;
                this.LIZIZ = strLJ;
                this.LIZJ = C1740710vI2.LIZJ();
                this.LJIIIIZZ = iMMember2.getDisplayAvatar();
            }
        }, 112);
    }
}
