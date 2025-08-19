package X;

import com.bytedance.ies.sdk.widgets.NextLiveData;

/* renamed from: X.0ZNY, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZNY implements C07VH {
    public final NextLiveData<Boolean> a = new NextLiveData<>();

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        this.a.setValue(Boolean.FALSE);
    }
}
