package X;

import com.bytedance.android.ec.model.api.LogPbData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.RequestIdService;
import com.ss.android.ugc.aweme.awemeservice.api.IRequestIdService;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.api.TagDetailRelatedVideoResponse;
import com.ss.android.ugc.aweme.commerce.sdk.tagdetail.model.TagDetailVM;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20633515hq extends AbstractC1023460cdB<Aweme, TagDetailRelatedVideoResponse> {
    public final TagDetailVM a;
    public final C1832120xfT b;

    @Override // X.C0G80
    public final boolean checkParams(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return true;
    }

    @Override // X.AbstractC1023460cdB
    public final void refreshList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.AbstractC1023460cdB
    public final boolean isHasMore() {
        return this.a.c;
    }

    @Override // X.AbstractC1023460cdB
    public final List<Aweme> getItems() {
        ArrayList arrayList = new ArrayList();
        Iterator<C20631915ha> it = this.a.b.iterator();
        while (it.hasNext()) {
            Aweme awemeLIZ = it.next().LIZ();
            if (awemeLIZ != null) {
                arrayList.add(awemeLIZ);
            }
        }
        return arrayList;
    }

    @Override // X.AbstractC1023460cdB
    public final void loadMoreList(Object... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.a.Zk1();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xfT] */
    public C20633515hq(TagDetailVM tagDetailVM) {
        Intrinsics.checkNotNullParameter(tagDetailVM, "tagDetailVM");
        this.a = tagDetailVM;
        this.b = new Observer<TagDetailRelatedVideoResponse>() { // from class: X.0xfT
            @Override // io.reactivex.Observer
            public final void onComplete() {
                this.a.mIsLoading = false;
            }

            @Override // io.reactivex.Observer
            public final void onNext(TagDetailRelatedVideoResponse tagDetailRelatedVideoResponse) {
                TagDetailRelatedVideoResponse t2 = tagDetailRelatedVideoResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                this.a.handleData(t2);
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a.mIsLoading = true;
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Exception exc;
                Intrinsics.checkNotNullParameter(e, "e");
                List<InterfaceC410620Fwf> list = this.a.mNotifyListeners;
                if (list != null) {
                    for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                        if (interfaceC410620Fwf != null) {
                            if (e instanceof Exception) {
                                exc = (Exception) e;
                            } else {
                                exc = null;
                            }
                            interfaceC410620Fwf.onFailed(exc);
                        }
                    }
                }
            }
        };
    }

    @Override // X.C0G80
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final void handleData(TagDetailRelatedVideoResponse tagDetailRelatedVideoResponse) {
        String aid;
        if (tagDetailRelatedVideoResponse != null) {
            List<C20631915ha> relatedVideos = tagDetailRelatedVideoResponse.getRelatedVideos();
            if (relatedVideos != null) {
                int i = 0;
                for (Object obj : relatedVideos) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    C20631915ha c20631915ha = (C20631915ha) obj;
                    LogPbData logPB = tagDetailRelatedVideoResponse.getLogPB();
                    if (logPB != null) {
                        logPB.getImprId();
                    }
                    AwemeService.LJIJI().LLIIIZ(c20631915ha.LIZ());
                    IRequestIdService iRequestIdServiceLJ = RequestIdService.LJ();
                    StringBuilder sb = StringBuilderCache.get();
                    Aweme awemeLIZ = c20631915ha.LIZ();
                    if (awemeLIZ != null) {
                        aid = awemeLIZ.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append("20211012");
                    iRequestIdServiceLJ.LIZJ(0, StringBuilderCache.release(sb), null);
                    i = i2;
                }
            }
            List<InterfaceC410620Fwf> list = this.mNotifyListeners;
            if (list != null) {
                for (InterfaceC410620Fwf interfaceC410620Fwf : list) {
                    if (interfaceC410620Fwf != null) {
                        interfaceC410620Fwf.onSuccess();
                    }
                }
            }
        }
    }
}
