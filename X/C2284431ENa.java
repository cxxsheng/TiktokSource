package X;

import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import Y.AObserverS275S0100000_49;
import android.text.TextUtils;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.media.IPlayable;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.feed.IFeedRepository;
import com.bytedance.android.livesdk.feed.feed.FeedDataKey;
import com.bytedance.android.livesdk.feed.repository.BaseFeedRepository;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.List;

/* renamed from: X.1ENa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2284431ENa extends C2284441ENb<FeedItem> {
    public C2284531ENk A;
    public InterfaceC2284461ENd<FeedItem> B;
    public String C;
    public final int D;
    public final int E;
    public String F;
    public FeedDataKey G;
    public final InterfaceC2284591ENq H;
    public final long I;
    public final IFeedRepository s;

    /* renamed from: t, reason: collision with root package name */
    public final MutableLiveData<Integer> f4797t = new MutableLiveData<>();
    public final MutableLiveData<IPlayable> u = new MutableLiveData<>();
    public final MutableLiveData<Integer> v = new MutableLiveData<>();
    public final MutableLiveData<Integer> w = new MutableLiveData<>();
    public final MutableLiveData<List<ImageModel>> x = new MutableLiveData<>();
    public final MutableLiveData<BaseFeedRepository.ApiDataStatus> y = new MutableLiveData<>();
    public final MutableLiveData<BaseFeedRepository.ApiDataStatus> z = new MutableLiveData<>();

    /* renamed from: J, reason: collision with root package name */
    public final MutableLiveData<IBaseUser.Status> f4796J = new MutableLiveData<>();

    public void el1() {
    }

    public boolean gl1() {
        return false;
    }

    public String cl1() {
        return this.C;
    }

    public FeedDataKey al1() {
        return FeedDataKey.LIZ(this.I, this.F, cl1());
    }

    public final FeedDataKey bl1() {
        if (this.G == null) {
            this.G = al1();
        }
        return this.G;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void start() {
        try {
            C1EOH c1eohAj1 = this.s.aj1(cl1());
            this.B = (InterfaceC2284461ENd) c1eohAj1.LIZ;
            C2284531ENk c2284531ENk = (C2284531ENk) c1eohAj1.LIZIZ;
            this.A = c2284531ENk;
            c2284531ENk.LIZ.observeForever(new AObserverS275S0100000_49(this, 8));
            this.A.LIZIZ.observeForever(new AObserverS275S0100000_49(this, 9));
            Zk1(this.B);
            this.z.observeForever(new AObserverS275S0100000_49(this, 10));
            Yk1(this.s.qb1().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 67), new AConsumerS182S0000000_19(3)));
            Yk1(this.s.t10().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 68), new AConsumerS182S0000000_19(3)));
            LifecycleObserver lifecycleObserver = this.s;
            if (lifecycleObserver instanceof BaseFeedRepository) {
                Yk1(((BaseFeedRepository) lifecycleObserver).d.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 69), new AConsumerS182S0000000_19(3)));
                Yk1(((BaseFeedRepository) this.s).e.observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 70), new AConsumerS182S0000000_19(3)));
            }
            el1();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.f.vie1.bas134", "st", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.i("BaseFeedDataViewModel", e.getMessage());
        }
    }

    public final boolean fl1(String str) {
        InterfaceC2284461ENd<T> interfaceC2284461ENd;
        this.s.Sf(str, null);
        dl1(str);
        if ((this.e.getValue() != null && this.e.getValue().isLoading()) || (interfaceC2284461ENd = this.k) == 0) {
            return false;
        }
        interfaceC2284461ENd.refresh();
        this.f4797t.setValue(0);
        el1();
        return true;
    }

    public final void dl1(String str) {
        if (TextUtils.isEmpty(str) || TextUtils.equals(str, "enter_auto") || TextUtils.equals(str, "detail_loadmore") || !this.H.isLogin()) {
            return;
        }
        Integer value = this.v.getValue();
        if (value == null) {
            this.v.setValue(1);
        } else {
            this.v.setValue(Integer.valueOf(value.intValue() + 1));
        }
    }

    public final void hl1(String str, String str2) {
        if (!StringUtils.isEmpty(str)) {
            this.C = str;
        }
        if (!StringUtils.isEmpty(str2)) {
            this.F = str2;
        }
    }

    public C2284431ENa(IFeedRepository iFeedRepository, InterfaceC2284561ENn interfaceC2284561ENn, InterfaceC2284591ENq interfaceC2284591ENq) {
        this.s = iFeedRepository;
        if (interfaceC2284561ENn != null) {
            this.C = interfaceC2284561ENn.k2();
            this.D = interfaceC2284561ENn.Qm();
            this.E = interfaceC2284561ENn.Hr();
            this.F = interfaceC2284561ENn.un();
            this.H = interfaceC2284591ENq;
            this.I = interfaceC2284561ENn.EH();
            iFeedRepository.Hn0(new C2284571ENo(this));
        }
    }
}
