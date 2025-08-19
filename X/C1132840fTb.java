package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.pendant.pendant_optimize.block.BlockType;
import com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fTb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1132840fTb extends AbsBlockComponent<C1133140fU5> implements InterfaceC1133990fVS {
    public final String c;
    public final Map<String, C1127330fKi> d;
    public C1127330fKi e;
    public float f;

    @Override // X.AbstractC1133610fUq
    public final String LJJLIIJ() {
        return this.c;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final BlockType LJJLJ() {
        return BlockType.CAPSULE;
    }

    @Override // X.InterfaceC1133990fVS
    public final void enable() {
        this.b = true;
        LJIILJJIL(null);
    }

    @Override // X.InterfaceC1133990fVS
    public final boolean LLLZLL() {
        if (this.e != null && this.b) {
            return true;
        }
        return false;
    }

    public final void LLLLLL() {
        List<C1133140fU5> listLLLLLIL = LLLLLIL();
        if (listLLLLLIL != null) {
            for (final C1133140fU5 c1133140fU5 : listLLLLLIL) {
                PendantCapsuleView pendantCapsuleView = c1133140fU5.c;
                if (pendantCapsuleView != null) {
                    pendantCapsuleView.hideCapsule(new AnimatorListenerAdapter() { // from class: X.0fUG
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationEnd(animation);
                            c1133140fU5.hide();
                        }
                    }, true);
                }
            }
        }
    }

    @Override // X.InterfaceC1133990fVS
    public final void LJIILJJIL(C1127330fKi c1127330fKi) {
        C1127330fKi c1127330fKi2 = this.e;
        if (c1127330fKi != null) {
            this.d.put(c1127330fKi.LIZIZ, c1127330fKi);
            if (c1127330fKi2 == null) {
                LLZ(c1127330fKi);
                return;
            }
            if (c1127330fKi2.LIZJ > c1127330fKi.LIZJ) {
                c1127330fKi = c1127330fKi2;
            }
            LLZ(c1127330fKi);
            return;
        }
        if (c1127330fKi2 == null) {
            return;
        }
        LLZ(c1127330fKi2);
    }

    public final void LLZ(C1127330fKi c1127330fKi) {
        C1132900fTh c1132900fTh;
        boolean z;
        this.e = c1127330fKi;
        C1127350fKk c1127350fKk = c1127330fKi.LIZ;
        if (c1127350fKk != null) {
            c1132900fTh = c1127350fKk.LIZJ;
        } else {
            c1132900fTh = null;
        }
        if (c1132900fTh != null) {
            z = true;
        } else {
            z = false;
        }
        if (this.b) {
            LLLLL(true);
            List<C1133140fU5> listLLLLLIL = LLLLLIL();
            if (listLLLLLIL != null) {
                for (C1133140fU5 c1133140fU5 : listLLLLLIL) {
                    C1127350fKk c1127350fKk2 = c1127330fKi.LIZ;
                    c1133140fU5.show();
                    PendantCapsuleView pendantCapsuleView = c1133140fU5.c;
                    if (pendantCapsuleView != null) {
                        pendantCapsuleView.showCapsule(c1127350fKk2, z);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC1133990fVS
    public final void LJIJI(String str) {
        String str2;
        if (str != null && str.length() != 0) {
            this.d.remove(str);
            C1127330fKi c1127330fKi = this.e;
            Object value = null;
            if (c1127330fKi != null) {
                str2 = c1127330fKi.LIZIZ;
            } else {
                str2 = null;
            }
            if (Intrinsics.areEqual(str, str2)) {
                this.e = null;
                for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
                    C1127330fKi c1127330fKi2 = (C1127330fKi) entry.getValue();
                    C1127330fKi c1127330fKi3 = (C1127330fKi) value;
                    if (c1127330fKi3 == null) {
                        c1127330fKi2.getClass();
                    } else if (c1127330fKi2.LIZJ > c1127330fKi3.LIZJ) {
                    }
                    value = entry.getValue();
                }
                C1127330fKi c1127330fKi4 = (C1127330fKi) value;
                if (c1127330fKi4 == null) {
                    LLLLLL();
                    return;
                } else {
                    LJIILJJIL(c1127330fKi4);
                    return;
                }
            }
            return;
        }
        LLLLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1132840fTb(InterfaceC1126290fJ2 ctx, String tag) {
        super(ctx);
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.c = tag;
        this.d = new LinkedHashMap();
        this.f = 1.0f;
    }

    @Override // com.ss.android.ugc.pendant.pendant_optimize.component.AbsBlockComponent
    public final AbstractC1130440fPj LLLFF(ViewGroup pendant, InterfaceC1136760fZv bContext) {
        Intrinsics.checkNotNullParameter(pendant, "pendant");
        Intrinsics.checkNotNullParameter(bContext, "bContext");
        C1133140fU5 c1133140fU5 = new C1133140fU5(pendant, bContext);
        float f = this.f;
        if (f != c1133140fU5.d) {
            c1133140fU5.d = f;
            PendantCapsuleView pendantCapsuleView = c1133140fU5.c;
            if (pendantCapsuleView != null) {
                pendantCapsuleView.setPendantSizeScale(f);
            }
        }
        return c1133140fU5;
    }

    @Override // X.InterfaceC1133990fVS
    public final boolean LJJII(String str, String str2, String str3) {
        Boolean boolValueOf;
        C1127330fKi c1127330fKi = this.e;
        if (c1127330fKi != null) {
            boolValueOf = Boolean.valueOf(c1127330fKi.LIZ(str, str2, str3));
        } else {
            boolValueOf = null;
        }
        boolean z = false;
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            if (!Intrinsics.areEqual(entry.getValue(), this.e) && ((C1127330fKi) entry.getValue()).LIZ(str, str2, str3)) {
                z = true;
            }
        }
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(boolValueOf, bool)) {
            LJIILJJIL(null);
        }
        if (!Intrinsics.areEqual(boolValueOf, bool) && !z) {
            return false;
        }
        return true;
    }
}
