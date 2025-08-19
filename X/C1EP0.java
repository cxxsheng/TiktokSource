package X;

import Y.ACListenerS85S0100000_49;
import Y.AConsumerS136S0100000_49;
import Y.AConsumerS182S0000000_19;
import Y.AConsumerS196S0000000_49;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.feed.ui.NoticeViewSwitcher;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.ss.android.ugc.aweme.R;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1EP0, reason: invalid class name */
/* loaded from: classes46.dex */
public final class C1EP0 extends C0BF6<FeedItem> {
    public static final /* synthetic */ int g = 0;
    public final NoticeViewSwitcher c;
    public Disposable d;
    public List<C264250AHc> e;
    public int f;

    @Override // X.C0BF6
    public final boolean h2() {
        return true;
    }

    @Override // X.C0BF6
    public final void onViewAttachedToWindow() {
        this.a = true;
        start();
    }

    @Override // X.C0BF6
    public final void onViewDetachedFromWindow() {
        this.a = false;
        Disposable disposable = this.d;
        if (disposable != null && !disposable.isDisposed()) {
            this.d.dispose();
        }
    }

    public final void start() {
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        this.d = ObservableCompat.LIZJ(5L, timeUnit).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS136S0100000_49(this, 99), new AConsumerS196S0000000_49(5));
    }

    public final void j2(C264250AHc c264250AHc) {
        String str;
        if (TextUtils.isEmpty(c264250AHc.LIZLLL())) {
            return;
        }
        HashMap map = new HashMap(1);
        map.put("notice_id", String.valueOf(c264250AHc.getId()));
        if (TTLiveService.getLiveService() != null && TTLiveService.getLiveService().getLiveOntologyRecord() != null) {
            map.put("drawer_page", TTLiveService.getLiveService().getLiveOntologyRecord().getEnterFromMerge());
        }
        if (OrientationUtils.LJIIL()) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        map.put("screen_direction", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_notice_entrance_click", map, C274780Aj3.class);
        ((IRoomService) ServiceManager.getService(IRoomService.class)).actionHandler().handle(this.itemView.getContext(), c264250AHc.LIZLLL());
        RxBus.LIZJ().LIZ(new C1EMA(0));
    }

    @Override // X.C0BF6
    public final void bind(FeedItem feedItem, int i) {
        C264270AHe c264270AHe;
        FeedItem feedItem2 = feedItem;
        if (feedItem2 != null && (c264270AHe = feedItem2.bannerContainer) != null) {
            List<C264250AHc> listLIZ = c264270AHe.LIZ();
            this.e = listLIZ;
            if (!listLIZ.isEmpty()) {
                int size = this.e.size();
                int i2 = this.f;
                if (size > i2) {
                    NoticeViewSwitcher noticeViewSwitcher = this.c;
                    List<C264250AHc> list = this.e;
                    noticeViewSwitcher.setCurrentText(list.get(i2 % list.size()).LJFF());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c.getCurrentView(), new ACListenerS85S0100000_49(this, 11));
                }
            }
        }
    }

    public C1EP0(View view, PublishSubject publishSubject, PublishSubject publishSubject2, PublishSubject publishSubject3) {
        super(view);
        this.c = (NoticeViewSwitcher) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zry);
        publishSubject3.subscribe(new AConsumerS136S0100000_49(this, 100), new AConsumerS182S0000000_19(33));
        publishSubject.subscribe(new AConsumerS136S0100000_49(this, 101), new AConsumerS182S0000000_19(33));
        publishSubject2.subscribe(new AConsumerS136S0100000_49(this, 102), new AConsumerS182S0000000_19(33));
    }
}
