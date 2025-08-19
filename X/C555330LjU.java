package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LjU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555330LjU extends BaseDesktopWidgetAction {
    public static final C555330LjU f = new C555330LjU();
    public static final C555320LjT g = new C398180Fcb() { // from class: X.0LjT
        {
            C555330LjU c555330LjU = C555330LjU.f;
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIJJI(Context context, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            C20553215Nv.LIZIZ.LJJIII().LIZ(context);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void onReceive(Context context, Intent intent) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(intent, "intent");
            C383510Eu2.LIZIZ(context, intent);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZ(context, widgetIds);
            C20553215Nv.LIZIZ.LJJIII().LJFF(context);
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LIZJ(Context context, int i, Bundle bundle) {
            Intrinsics.checkNotNullParameter(context, "context");
            super.LIZJ(context, i, bundle);
            C20553215Nv.LIZIZ.LJJIII().LJIIJ(context, new int[]{i});
        }

        @Override // X.C398180Fcb, X.InterfaceC464590I3q
        public final void LJIIIZ(Context context, Bundle bundle, int[] widgetIds) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
            C383510Eu2.LIZJ(context, widgetIds);
            InterfaceC555310LjS interfaceC555310LjSLJJIII = C20553215Nv.LIZIZ.LJJIII();
            AppWidgetManager.getInstance(context);
            interfaceC555310LjSLJJIII.LIZLLL(context, widgetIds);
        }
    };

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final InterfaceC464590I3q LJIILL() {
        return g;
    }

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.STREAK_PET_WIDGET;
    }
}
