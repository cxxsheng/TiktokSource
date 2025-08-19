package X;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.api.IMultipleContentService;
import com.ss.android.ugc.aweme.api.MultipleContentServiceDefaultImpl;
import com.ss.android.ugc.aweme.homepage.ui.view.MainTabStripScrollView;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uEs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1700310uEs implements IMultipleContentService {
    public static final C1700310uEs LIZIZ = new C1700310uEs();
    public final /* synthetic */ IMultipleContentService LIZ = MultipleContentServiceDefaultImpl.LIZLLL();

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final void LIZ(Bundle param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ.LIZ(param);
    }

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final void LIZIZ(MainTabStripScrollView parentView) {
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.LIZ.LIZIZ(parentView);
    }

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final Fragment LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.api.IMultipleContentService
    public final DuxPopover showCollectionToast(View view, int i, int i2, String contentType, String contentId, boolean z, String str, String str2, Function0<Unit> function0) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        return this.LIZ.showCollectionToast(view, i, i2, contentType, contentId, z, str, str2, function0);
    }
}
