package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fcb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public class C398180Fcb implements InterfaceC464590I3q {
    public final /* synthetic */ BaseDesktopWidgetAction a;

    public C398180Fcb(BaseDesktopWidgetAction baseDesktopWidgetAction) {
        this.a = baseDesktopWidgetAction;
    }

    @Override // X.InterfaceC464590I3q
    public void onReceive(Context context, Intent intent) {
        C383510Eu2.LIZIZ(context, intent);
    }

    @Override // X.InterfaceC464590I3q
    public void LJIIJ(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC464590I3q
    public void LJIIJJI(Context context, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC464590I3q
    public void LIZIZ(Context context, Bundle bundle, int[] iArr) {
        C383510Eu2.LIZ(context, iArr);
    }

    @Override // X.InterfaceC464590I3q
    public void LJIIIZ(Context context, Bundle bundle, int[] iArr) {
        C383510Eu2.LIZJ(context, iArr);
    }

    @Override // X.InterfaceC464590I3q
    public void LIZJ(Context context, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a.LJJIJ(null, "remove");
    }

    @Override // X.InterfaceC464590I3q
    public void LJIIIIZZ(int i, Context context, Bundle bundle, String addWidgetType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
        this.a.LJJIJ(null, "install");
    }
}
