package X;

import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.AbsToolbarPromptManager;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RDj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696440RDj extends AbsToolbarPromptManager implements InterfaceC680210QfQ {
    public final ObjectContainer a;
    public boolean b;
    public AbsToolbarItemConfiguration c;

    @Override // X.InterfaceC691220QxB
    public final List<AbsToolbarItemConfiguration> LIZLLL(List<? extends AbsToolbarItemConfiguration> configList) {
        Intrinsics.checkNotNullParameter(configList, "configList");
        return null;
    }

    @Override // X.InterfaceC691220QxB
    public final AbsToolbarItemConfiguration LIZIZ() {
        return this.c;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC691220QxB
    public final boolean isShowing() {
        if (this.c != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC691220QxB
    public final void LIZJ(int i) {
        AbsToolbarItemConfiguration absToolbarItemConfiguration = this.c;
        if (absToolbarItemConfiguration != null) {
            absToolbarItemConfiguration.LJIIJJI(i);
        }
    }

    @Override // X.InterfaceC691220QxB
    public final void LJ(AbsToolbarItemConfiguration absToolbarItemConfiguration) {
        this.c = absToolbarItemConfiguration;
        if (absToolbarItemConfiguration == null) {
            this.b = true;
        }
    }

    public C696440RDj(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC691220QxB
    public final boolean LJI(AbsToolbarItemConfiguration config) {
        C694510R5y c694510R5yU7;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!this.b || this.c != null) {
            return false;
        }
        Integer num = (Integer) config.b.getValue();
        if (num != null && num.intValue() == 0) {
            return false;
        }
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        InterfaceC688630Qt0 interfaceC688630Qt0 = (InterfaceC688630Qt0) ((InterfaceC419010GOi) objLJII).B41(InterfaceC688630Qt0.class);
        if (interfaceC688630Qt0 != null && (c694510R5yU7 = interfaceC688630Qt0.U7()) != null && Intrinsics.areEqual(c694510R5yU7.LIZLLL(), Boolean.TRUE)) {
            return false;
        }
        return config.LJFF();
    }

    @Override // X.InterfaceC691220QxB
    public final void LJFF(SmartImageView itemView, AbsToolbarItemConfiguration config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.c = config;
        this.b = false;
    }
}
