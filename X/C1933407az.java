package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.revenue.toolbar.RevToolbarButton;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.07az, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1933407az implements InterfaceC1644040sm7 {
    public static final C1936407bT<C078W> LIZIZ = new C1936407bT<>(Reflection.getOrCreateKotlinClass(C078W.class));
    public final C078V LIZ;

    public C1933407az(C078V original) {
        Intrinsics.checkNotNullParameter(original, "original");
        this.LIZ = original;
    }

    @Override // X.InterfaceC1644040sm7
    public final C078W LIZIZ(AbstractC1934707bC behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        return LJIIIIZZ(behavior);
    }

    @Override // X.InterfaceC1644040sm7
    public final void LJ(RevToolbarButton toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        this.LIZ.LIZ(LJII(toolbarButton));
    }

    @Override // X.InterfaceC1644040sm7
    public final void LJFF(RevToolbarButton toolbarButton) {
        Intrinsics.checkNotNullParameter(toolbarButton, "toolbarButton");
        this.LIZ.LJ(LJII(toolbarButton));
    }

    @Override // X.InterfaceC1644040sm7
    public final boolean LJI(RevToolbarButton button) {
        Intrinsics.checkNotNullParameter(button, "button");
        return this.LIZ.LJIJJ(LJII(button));
    }

    public static C078W LJIIIIZZ(AbstractC1934707bC abstractC1934707bC) {
        C1934807bD c1934807bD = abstractC1934707bC.a;
        C1936407bT<C078W> key = LIZIZ;
        c1934807bD.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = c1934807bD.LIZ.get(key);
        if (obj == null) {
            obj = null;
        }
        C078W c078w = (C078W) obj;
        if (c078w != null) {
            return c078w;
        }
        C1933007av c1933007av = new C1933007av(abstractC1934707bC);
        C1934807bD c1934807bD2 = abstractC1934707bC.a;
        c1934807bD2.getClass();
        c1934807bD2.LIZ.put(key, c1933007av);
        return c1933007av;
    }

    public static ExtendedToolbarButton LJII(RevToolbarButton revToolbarButton) {
        switch (C21061017Nd.LIZ[revToolbarButton.ordinal()]) {
            case 1:
                ExtendedToolbarButton extendedToolbarButtonExtended = ToolbarButton.PK.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended, "extended(...)");
                return extendedToolbarButtonExtended;
            case 2:
                ExtendedToolbarButton extendedToolbarButtonExtended2 = ToolbarButton.VOTE.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended2, "extended(...)");
                return extendedToolbarButtonExtended2;
            case 3:
                ExtendedToolbarButton extendedToolbarButtonExtended3 = ToolbarButton.INTERACT_GAME.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended3, "extended(...)");
                return extendedToolbarButtonExtended3;
            case 4:
                ExtendedToolbarButton extendedToolbarButtonExtended4 = ToolbarButton.LOTTERY.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended4, "extended(...)");
                return extendedToolbarButtonExtended4;
            case 5:
                ExtendedToolbarButton extendedToolbarButtonExtended5 = ToolbarButton.GIFT.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended5, "extended(...)");
                return extendedToolbarButtonExtended5;
            case 6:
                ExtendedToolbarButton extendedToolbarButtonExtended6 = ToolbarButton.FAST_GIFT.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended6, "extended(...)");
                return extendedToolbarButtonExtended6;
            case 7:
                ExtendedToolbarButton extendedToolbarButtonExtended7 = ToolbarButton.MORE.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended7, "extended(...)");
                return extendedToolbarButtonExtended7;
            case 8:
                ExtendedToolbarButton extendedToolbarButtonExtended8 = ToolbarButton.BROADCAST_GIFT.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended8, "extended(...)");
                return extendedToolbarButtonExtended8;
            case 9:
                ExtendedToolbarButton extendedToolbarButtonExtended9 = ToolbarButton.GIFT_ANIMATION.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended9, "extended(...)");
                return extendedToolbarButtonExtended9;
            case 10:
                ExtendedToolbarButton extendedToolbarButtonExtended10 = ToolbarButton.GIFT_EFFECT.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended10, "extended(...)");
                return extendedToolbarButtonExtended10;
            case 11:
                ExtendedToolbarButton extendedToolbarButtonExtended11 = ToolbarButton.INTERACTION.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended11, "extended(...)");
                return extendedToolbarButtonExtended11;
            case 12:
                ExtendedToolbarButton extendedToolbarButtonExtended12 = ToolbarButton.CASH_EXCHANGE.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended12, "extended(...)");
                return extendedToolbarButtonExtended12;
            case 13:
                ExtendedToolbarButton extendedToolbarButtonExtended13 = ToolbarButton.INTERACT_GIFT.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended13, "extended(...)");
                return extendedToolbarButtonExtended13;
            case 14:
                ExtendedToolbarButton extendedToolbarButtonExtended14 = ToolbarButton.TREASURE_BOX.extended();
                Intrinsics.checkNotNullExpressionValue(extendedToolbarButtonExtended14, "extended(...)");
                return extendedToolbarButtonExtended14;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // X.InterfaceC1644040sm7
    public final void LIZ(RevToolbarButton button, AbstractC1934707bC behavior) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.LIZ.LIZIZ(LJII(button), LJIIIIZZ(behavior));
    }

    @Override // X.InterfaceC1644040sm7
    public final void LIZLLL(RevToolbarButton button, AbstractC1934707bC behavior) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        ExtendedToolbarButton extendedToolbarButtonLJII = LJII(button);
        C078W c078wLJIIIIZZ = LJIIIIZZ(behavior);
        if (this.LIZ.LJIIL(extendedToolbarButtonLJII) == c078wLJIIIIZZ) {
            this.LIZ.LJJIIJZLJL(extendedToolbarButtonLJII, c078wLJIIIIZZ);
        }
    }

    @Override // X.InterfaceC1644040sm7
    public final void LIZJ(RevToolbarButton button, AbstractC1934607bB command) {
        C1673606aB c1673606aB;
        AbstractC1128204Mr c079e;
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(command, "command");
        ExtendedToolbarButton extendedToolbarButtonLJII = LJII(button);
        if ((extendedToolbarButtonLJII instanceof C1673606aB) && (c1673606aB = (C1673606aB) extendedToolbarButtonLJII) != null) {
            C078V c078v = this.LIZ;
            ToolbarButton toolbarButton = c1673606aB.i;
            if (command instanceof C1933507b0) {
                C1933507b0 c1933507b0 = (C1933507b0) command;
                c079e = new IconBubbleCommand(c1933507b0.LIZ, c1933507b0.LIZIZ, c1933507b0.LIZJ, c1933507b0.LIZLLL, c1933507b0.LJ, c1933507b0.LJFF, c1933507b0.LJI, c1933507b0.LJII, c1933507b0.LJIIIIZZ, c1933507b0.LJIIIZ, null, null, null);
            } else if (command instanceof C1933707b2) {
                c079e = new C1933207ax(((C1933707b2) command).LIZ);
            } else if (command instanceof C1933807b3) {
                c079e = new C07BA(((C1933807b3) command).LIZ);
            } else if (command instanceof C1934207b7) {
                c079e = new AbstractC1128204Mr() { // from class: X.07ay
                };
            } else if (command instanceof C1934307b8) {
                c079e = new C1934007b5();
            } else if (command instanceof C1933907b4) {
                c079e = new C078Z(((C1933907b4) command).LIZ);
            } else if (command instanceof C1934107b6) {
                c079e = new C079E();
            } else {
                throw new NoWhenBranchMatchedException();
            }
            c078v.LIZLLL(toolbarButton, c079e);
        }
    }
}
