package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.livesdk.popup.LiveBasePopup;
import com.bytedance.android.livesdk.popup.LiveRepelPopupRegion;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nPw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1438090nPw extends LiveBasePopup<C1438090nPw> {
    public static final /* synthetic */ int x = 0;

    @Override // com.bytedance.android.livesdk.popup.LiveBasePopup
    public final void LJFF() {
    }

    @Override // com.bytedance.android.livesdk.popup.LiveBasePopup
    public final void LIZLLL() {
        super.LIZLLL();
    }

    public C1438090nPw() {
        LiveRepelPopupRegion liveRepelPopupRegion = LiveRepelPopupRegion.NONE;
    }

    public C1438090nPw(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        LiveRepelPopupRegion liveRepelPopupRegion = LiveRepelPopupRegion.NONE;
        this.c = context;
    }

    @Override // com.bytedance.android.livesdk.popup.LiveBasePopup
    public final void LJI(View view, LiveBasePopup popup) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(popup, "popup");
    }
}
