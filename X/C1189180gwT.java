package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoEnterModel;
import com.ss.android.ugc.aweme.search.vision.model.data.PhotoSearchUIConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gwT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1189180gwT extends ViewModel implements InterfaceC1195620h6r {
    public static final /* synthetic */ int c = 0;
    public PhotoEnterModel a;
    public PhotoSearchUIConfig b;

    @Override // X.InterfaceC1195620h6r
    public final void N4(PhotoEnterModel photoEnterModel) {
        Intrinsics.checkNotNullParameter(photoEnterModel, "photoEnterModel");
        this.a = photoEnterModel;
    }
}
