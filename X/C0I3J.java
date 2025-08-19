package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3J, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0I3J implements C0I3V {
    public final /* synthetic */ C0I3K LIZ;

    public C0I3J(C0I3K this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this.LIZ = this$0;
    }

    @Override // X.C0I3V
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0I3V
    public final void LIZLLL(Context context, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
    }

    @Override // X.C0I3V
    public final void LJ(Context context, String addWidgetType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(addWidgetType, "addWidgetType");
        this.LIZ.LJI("install");
    }

    @Override // X.C0I3V
    public final void onReceive(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    @Override // X.C0I3V
    public void LIZJ(Context context, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ.LJI("remove");
    }

    @Override // X.C0I3V
    public void LIZIZ(Context context, Bundle bundle, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(this, "this");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
    }
}
