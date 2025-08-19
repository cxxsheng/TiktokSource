package X;

import android.view.View;
import com.ss.android.ugc.aweme.privacy.permissions.mate.item.BaseMatePermissionItemRegistry;
import com.ss.android.ugc.aweme.privacy.permissions.mate.ui.MatePublishPermissionItemView;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DBe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2255871DBe implements InterfaceC2255841DBb, C1DBP {
    public final BaseMatePermissionItemRegistry LIZ;
    public final InterfaceC2255891DBg LIZIZ;

    @Override // X.C1DBP
    public final void LIZ(boolean z) {
        this.LIZ.LIZ(z);
    }

    @Override // X.C1DBP
    public final void LIZIZ(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.LIZIZ(block);
    }

    @Override // X.C1DBP
    public final void setSubtitleClickListener(Function1<? super View, Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ.setSubtitleClickListener(block);
    }

    public C2255871DBe(C1DB4 panelContext, BaseMatePermissionItemRegistry registry, MatePublishPermissionItemView matePublishPermissionItemView) {
        Intrinsics.checkNotNullParameter(panelContext, "panelContext");
        Intrinsics.checkNotNullParameter(registry, "registry");
        this.LIZ = registry;
        this.LIZIZ = matePublishPermissionItemView;
        C2255901DBh c2255901DBh = registry.LJ;
        if (c2255901DBh != null) {
            BaseMatePermissionItemRegistry baseMatePermissionItemRegistry = c2255901DBh.LIZ;
            baseMatePermissionItemRegistry.LIZJ = panelContext;
            baseMatePermissionItemRegistry.LIZIZ = matePublishPermissionItemView;
        }
    }
}
