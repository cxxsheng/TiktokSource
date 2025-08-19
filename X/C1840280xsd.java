package X;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xsd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840280xsd {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(String eventType, String hasText) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(hasText, "hasText");
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("event_type", eventType);
        c1849320y7D.LJJIFFI("has_text", hasText);
        C1866710yZG.LJFF("im_share_dialog", c1849320y7D.builder());
    }

    public static void LIZ(int i, RecyclerView.LayoutManager layoutManager, int i2, Function1 mobCallback) {
        int i3;
        Intrinsics.checkNotNullParameter(mobCallback, "mobCallback");
        if (layoutManager != null && (layoutManager instanceof LinearLayoutManager)) {
            if (i2 > 0) {
                i3 = i2 - 1;
            } else {
                i3 = 0;
            }
            if (i == Math.min(i3, ((LinearLayoutManager) layoutManager).findLastVisibleItemPosition())) {
                mobCallback.invoke(Integer.valueOf(i + 1));
            }
        }
    }
}
