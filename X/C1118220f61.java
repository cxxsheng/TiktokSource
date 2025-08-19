package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.widget.RemoteViews;
import com.example.ug.explore.api.widget.AppWidgetKey;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f61, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118220f61 extends AbstractC1118160f5v {
    public static final C1118220f61 g = new C1118220f61();

    @Override // com.example.ug.explore.api.widget.desktopguide.BaseDesktopWidgetAction
    public final AppWidgetKey LJJIIZ() {
        return AppWidgetKey.SEARCH_WORD_WITH_HOTSPOT_WIDGET;
    }

    @Override // X.AbstractC1118160f5v
    public final int LJJJ() {
        return C1118690f6m.LIZ();
    }

    @Override // com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final void LJJI(Context context, Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        super.LJJI(context, uri);
    }

    @Override // X.AbstractC1118160f5v, com.example.ug.explore.api.widget.template.BaseAppWidgetAction
    public final RemoteViews LJIJJ(Context context, AppWidgetKey key, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        super.LJIJJ(context, key, i, bundle);
        return null;
    }
}
