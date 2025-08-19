package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ky, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21417318ky implements QModel {
    public final boolean a;
    public final String b;
    public final Aweme c;
    public final Fragment d;
    public int e;

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public C21417318ky(Fragment fragment, String eventType, Aweme aweme, boolean z) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = z;
        this.b = eventType;
        this.c = aweme;
        this.d = fragment;
    }
}
