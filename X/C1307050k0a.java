package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.teen.base.model.GeneralCard;
import com.ss.android.ugc.aweme.teen.discovery.adapter.TeenAlbumViewHolder;
import com.ss.android.ugc.aweme.teen.discovery.api.AlbumFeedApi;
import com.ss.android.ugc.aweme.teen.discovery.model.AlbumFeedResponse;
import com.ss.android.ugc.aweme.teen.discovery.model.Channel;
import com.ss.android.ugc.aweme.teen.discovery.model.TeenBallSquareInfo;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0k0a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1307050k0a extends AbstractC1307110k0g {
    public int h;
    public long i;
    public String j;
    public long k;

    /* renamed from: m, reason: collision with root package name */
    public long f3144m;
    public final MutableLiveData<List<GeneralCard>> e = new MutableLiveData<>();
    public final MutableLiveData<TeenBallSquareInfo> f = new MutableLiveData<>();
    public final MutableLiveData<Boolean> g = new MutableLiveData<>();
    public boolean l = true;

    public final void Yk1(Channel channel) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Boolean value = this.b.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            return;
        }
        this.b.setValue(bool);
        AlbumFeedApi.LIZ().getGeneralCards(this.i, C1305620jyH.LIZIZ.getAge(), channel.getChannelId(), 20, 2, this.k, this.f3144m, channel.getKind(), this.j).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AlbumFeedResponse>() { // from class: X.0k0b
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.b.setValue(Boolean.FALSE);
                C1307050k0a c1307050k0a = this.a;
                c1307050k0a.h = 0;
                c1307050k0a.d.setValue(-2);
            }

            @Override // io.reactivex.Observer
            public final void onNext(AlbumFeedResponse albumFeedResponse) {
                boolean z;
                AlbumFeedResponse t2 = albumFeedResponse;
                Intrinsics.checkNotNullParameter(t2, "t");
                this.a.b.setValue(Boolean.FALSE);
                if (t2.getFeedCards().isEmpty()) {
                    this.a.d.setValue(-1);
                    return;
                }
                ArrayList arrayList = new ArrayList();
                List<GeneralCard> value2 = this.a.e.getValue();
                if (value2 != null) {
                    arrayList.addAll(value2);
                }
                List<GeneralCard> feedCards = t2.getFeedCards();
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(feedCards, 10));
                for (GeneralCard generalCard : feedCards) {
                    if (!arrayList.contains(generalCard)) {
                        arrayList.add(generalCard);
                        Lazy<int[]> lazy = TeenAlbumViewHolder.q;
                        C1307170k0m.LIZ(generalCard);
                    }
                    arrayList2.add(Unit.INSTANCE);
                }
                this.a.h = t2.getFeedCards().size();
                this.a.e.setValue(arrayList);
                this.a.j = t2.getNextPageToken();
                this.a.i = t2.getCursor();
                this.a.k = t2.getCardCursor();
                this.a.f3144m += t2.getFeedCards().size();
                MutableLiveData<Boolean> mutableLiveData = this.a.g;
                boolean z2 = true;
                if (t2.getHasMore() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                mutableLiveData.setValue(Boolean.valueOf(z));
                C1307050k0a c1307050k0a = this.a;
                if (t2.getHasMore() != 1) {
                    z2 = false;
                }
                c1307050k0a.l = z2;
                this.a.d.setValue(0);
            }
        });
    }

    public final void Zk1(Channel channel, boolean z, boolean z2) {
        AlbumFeedApi.IAlbumFeedApi iAlbumFeedApiLIZ;
        Intrinsics.checkNotNullParameter(channel, "channel");
        final String channelId = channel.getChannelId();
        final String channelName = channel.getChannelName();
        long j = this.i;
        String str = this.j;
        if (z || !this.l) {
            str = null;
            j = 0;
        }
        this.f3144m = 0L;
        this.k = 0L;
        this.a.setValue(Boolean.TRUE);
        if (z && z2) {
            Object value = AlbumFeedApi.LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            iAlbumFeedApiLIZ = (AlbumFeedApi.IAlbumFeedApi) value;
        } else {
            iAlbumFeedApiLIZ = AlbumFeedApi.LIZ();
        }
        iAlbumFeedApiLIZ.getGeneralCards(j, C1305620jyH.LIZIZ.getAge(), channelId, 20, 1, this.k, this.f3144m, channel.getKind(), str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<AlbumFeedResponse>() { // from class: X.0k0c
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.a.a.setValue(Boolean.FALSE);
                C1307050k0a c1307050k0a = this.a;
                c1307050k0a.h = 0;
                c1307050k0a.f.setValue(null);
                this.a.e.setValue(new ArrayList());
                this.a.c.setValue(-2);
            }

            /* JADX WARN: Removed duplicated region for block: B:29:0x00ec  */
            @Override // io.reactivex.Observer
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNext(com.ss.android.ugc.aweme.teen.discovery.model.AlbumFeedResponse r7) {
                /*
                    Method dump skipped, instructions count: 245
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1307070k0c.onNext(java.lang.Object):void");
            }
        });
    }
}
