package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import Y.AObserverS275S0100000_49;
import android.text.TextUtils;
import android.util.Pair;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.feed.FeedApi;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.List;

/* renamed from: X.1EO9, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EO9 extends BaseFeedRepository implements IFeedRepository {
    public final FeedApi g;
    public final InterfaceC2181271AIg<FeedDataKey, FeedExtra> h;
    public InterfaceC2284601ENr i;
    public C1EOH<InterfaceC2284461ENd<FeedItem>, C2284531ENk> j;
    public final PublishSubject<Object> k;
    public final PublishSubject<String> l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishSubject<List<ImageModel>> f4800m;
    public final PublishSubject<Pair<String, String>> n;
    public final PublishSubject<String> o;
    public final InterfaceC2284591ENq p;
    public C2181291AIi q;
    public final InterfaceC2284511ENi r;
    public C1EOB s;

    /* renamed from: t, reason: collision with root package name */
    public final C1ENP f4801t;
    public boolean u;
    public C1EN0 v;

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final void Cj0() {
        this.u = true;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final void LJJLIIIJL() {
    }

    @Override // com.bytedance.android.livesdk.feed.repository.BaseFeedRepository, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final InterfaceC2284511ENi Gp0() {
        return this.r;
    }

    @Override // com.bytedance.android.livesdk.feed.repository.BaseFeedRepository, X.InterfaceC2284521ENj
    public final InterfaceC2284461ENd<FeedItem> Mk() {
        return this.q;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final PublishSubject qb1() {
        return this.l;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final PublishSubject t10() {
        return this.f4800m;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final PublishSubject<Object> xc0() {
        return this.k;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final void nJ() {
        InterfaceC2181301AIj<FeedDataKey, FeedItem> interfaceC2181301AIj = this.c;
        if (interfaceC2181301AIj != null) {
            interfaceC2181301AIj.clear();
        }
    }

    @Override // X.InterfaceC2284521ENj
    public final List<FeedItem> B2() {
        return this.c.get(LIZLLL());
    }

    @Override // com.bytedance.android.livesdk.feed.repository.BaseFeedRepository
    public final FeedDataKey LIZLLL() {
        InterfaceC2284601ENr interfaceC2284601ENr = this.i;
        if (interfaceC2284601ENr != null) {
            return ((C2284571ENo) interfaceC2284601ENr).LIZ();
        }
        throw new IllegalStateException("not call init() or params be null");
    }

    @Override // X.InterfaceC2284521ENj
    public final void clear() {
        this.c.LIZLLL(LIZLLL());
        C1EOB c1eob = this.s;
        if (c1eob != null) {
            c1eob.l.clear();
        }
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final void Hn0(C2284571ENo c2284571ENo) {
        this.i = c2284571ENo;
    }

    @Override // X.InterfaceC2284521ENj
    public final FeedItem LK0(final String str) {
        return (FeedItem) this.c.LIZIZ(LIZLLL(), new InterfaceC1636800saR() { // from class: X.1EOF
            @Override // X.InterfaceC1636800saR
            public final boolean test(Object obj) {
                C0B2E c0b2e;
                String str2 = str;
                FeedItem feedItem = (FeedItem) obj;
                if (feedItem != null && (c0b2e = feedItem.item) != null && TextUtils.equals(C815950Vss.LIZ(c0b2e.getMixId()), C815950Vss.LIZ(str2))) {
                    return true;
                }
                return false;
            }
        });
    }

    @Override // X.InterfaceC2284521ENj
    public final void deleteItem(String str) {
        FeedItem feedItemLK0 = LK0(str);
        if (feedItemLK0 != null) {
            this.c.LJI(LIZLLL(), feedItemLK0);
        }
        C2181291AIi c2181291AIi = this.q;
        if (c2181291AIi != null) {
            c2181291AIi.update();
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [CacheKey, com.bytedance.android.livesdk.feed.feed.FeedDataKey] */
    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final C1EOH aj1(String str) {
        String str2;
        int i;
        int i2;
        int i3;
        FeedApi feedApi = this.g;
        InterfaceC2284591ENq interfaceC2284591ENq = this.p;
        InterfaceC2284511ENi interfaceC2284511ENi = this.r;
        PublishSubject<Pair<String, String>> publishSubject = this.n;
        PublishSubject<String> publishSubject2 = this.o;
        PublishSubject<String> publishSubject3 = this.l;
        if (this.u) {
            str2 = "enter_auto_from_room";
        } else {
            str2 = "enter_auto";
        }
        C1EOI c1eoi = new C1EOI(this);
        C1ENP c1enp = this.f4801t;
        ((C2284571ENo) this.i).LIZ();
        C1EOB c1eob = new C1EOB(str, feedApi, interfaceC2284591ENq, interfaceC2284511ENi, publishSubject, this, publishSubject2, publishSubject3, str2, c1eoi, c1enp, this.f4800m);
        this.s = c1eob;
        C1EN0 c1en0 = this.v;
        if (c1en0 != null) {
            c1eob.f4804m = c1en0;
        }
        C2181251AIe c2181251AIe = new C2181251AIe();
        c2181251AIe.LJIIZILJ = this.s;
        c2181251AIe.LJIILIIL = ((C2284571ENo) this.i).LIZ();
        InterfaceC2181301AIj interfaceC2181301AIj = this.c;
        InterfaceC2181271AIg interfaceC2181271AIg = this.h;
        c2181251AIe.LJIILJJIL = interfaceC2181301AIj;
        c2181251AIe.LJIILL = interfaceC2181271AIg;
        C0NTU c0ntu = new C0NTU();
        c0ntu.LIZLLL = false;
        InterfaceC2284601ENr interfaceC2284601ENr = this.i;
        int i4 = 12;
        if (interfaceC2284601ENr == null || (i = ((C2284571ENo) interfaceC2284601ENr).LIZ.D) <= 0) {
            i = 12;
        }
        c0ntu.LIZIZ(i);
        InterfaceC2284601ENr interfaceC2284601ENr2 = this.i;
        if (interfaceC2284601ENr2 != null && (i3 = ((C2284571ENo) interfaceC2284601ENr2).LIZ.D) > 0) {
            i4 = i3;
        }
        c0ntu.LIZJ = i4;
        if (interfaceC2284601ENr2 == null || (i2 = ((C2284571ENo) interfaceC2284601ENr2).LIZ.E) <= 0) {
            i2 = 4;
        }
        c0ntu.LIZIZ = i2;
        c2181251AIe.LJIILLIIL = c0ntu.LIZ();
        C2181291AIi c2181291AIiLIZ = c2181251AIe.LIZ();
        this.j = new C1EOH<>(c2181291AIiLIZ, new C2284531ENk());
        this.q = c2181291AIiLIZ;
        c2181291AIiLIZ.LIZJ.observeForever(new AObserverS275S0100000_49(this, 21));
        c2181291AIiLIZ.LJIIJ.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 106));
        return this.j;
    }

    @Override // com.bytedance.android.livesdk.feed.IFeedRepository
    public final void Sf(String str, String str2) {
        this.n.onNext(new Pair<>(str, str2));
    }

    public C1EO9(InterfaceC2284511ENi interfaceC2284511ENi, FeedApi feedApi, C1636750saM c1636750saM, C1636780saP c1636780saP, C1636750saM c1636750saM2, InterfaceC2284591ENq interfaceC2284591ENq, C1END c1end) {
        super(interfaceC2284511ENi, c1636780saP);
        this.k = PublishSubject.create();
        this.l = PublishSubject.create();
        this.f4800m = PublishSubject.create();
        this.n = PublishSubject.create();
        PublishSubject<String> publishSubjectCreate = PublishSubject.create();
        this.o = publishSubjectCreate;
        this.u = false;
        this.r = interfaceC2284511ENi;
        this.g = feedApi;
        this.h = c1636750saM;
        this.p = interfaceC2284591ENq;
        this.f4801t = c1end;
        this.b.add(publishSubjectCreate.subscribe(new AConsumerS136S0100000_49(this, 105), new AConsumerS182S0000000_19(37)));
    }
}
