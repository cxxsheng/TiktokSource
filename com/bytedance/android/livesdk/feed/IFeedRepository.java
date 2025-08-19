package com.bytedance.android.livesdk.feed;

import X.C1EOH;
import X.C2284571ENo;
import X.InterfaceC2284511ENi;
import X.InterfaceC2284521ENj;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.feed.FeedItem;
import io.reactivex.subjects.PublishSubject;

/* loaded from: classes46.dex */
public interface IFeedRepository extends InterfaceC2284521ENj<FeedItem> {
    void Cj0();

    InterfaceC2284511ENi Gp0();

    void Hn0(C2284571ENo c2284571ENo);

    void LJJLIIIJL();

    void Sf(String str, String str2);

    C1EOH aj1(String str);

    void nJ();

    void pW0(LifecycleOwner lifecycleOwner);

    PublishSubject qb1();

    PublishSubject t10();

    PublishSubject<Object> xc0();
}
