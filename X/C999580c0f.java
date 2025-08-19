package X;

import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;

/* renamed from: X.0c0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999580c0f extends ViewModel {
    public static final NearbyPageType e = NearbyPageType.TAB_NEARBY;
    public volatile boolean a;
    public boolean b;
    public boolean c;
    public volatile C1004220c89 d;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.a = false;
        this.d = null;
        this.c = false;
        this.b = false;
    }
}
