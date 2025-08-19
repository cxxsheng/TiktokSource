package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.familiar.feed.api.pinch.model.PinchDetailFeedParam;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;

/* renamed from: X.0mTH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401720mTH extends ViewModel implements InterfaceC1401730mTI {
    public static final C1297210jki e = new C1297210jki();
    public final QArchLiveData<PinchDetailFeedParam> a;
    public final QArchLiveData b;
    public final QArchLiveData<Boolean> c;
    public final QArchLiveData d;

    public C1401720mTH() {
        QArchLiveData<PinchDetailFeedParam> qArchLiveData = new QArchLiveData<>();
        this.a = qArchLiveData;
        this.b = qArchLiveData;
        new MutableLiveData();
        QArchLiveData<Boolean> qArchLiveData2 = new QArchLiveData<>();
        this.c = qArchLiveData2;
        this.d = qArchLiveData2;
    }
}
