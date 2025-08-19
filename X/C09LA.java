package X;

import com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter.TheaterGuideDynamicPresenter;

/* renamed from: X.09LA, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09LA implements C050A {
    public final /* synthetic */ TheaterGuideDynamicPresenter LIZ;

    @Override // X.C050A
    public final void LIZ() {
        ((C09LB) this.LIZ.a.getValue()).d.postValue(Boolean.FALSE);
    }

    @Override // X.C050A
    public final void onCloseClick() {
        ((C09LB) this.LIZ.a.getValue()).d.postValue(Boolean.TRUE);
    }

    public C09LA(TheaterGuideDynamicPresenter theaterGuideDynamicPresenter) {
        this.LIZ = theaterGuideDynamicPresenter;
    }

    @Override // X.C050A
    public final void LIZIZ(boolean z) {
        ((C09LB) this.LIZ.a.getValue()).e.postValue(Boolean.valueOf(!z));
    }
}
