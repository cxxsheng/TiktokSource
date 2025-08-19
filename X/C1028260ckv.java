package X;

import X.C1026830cic;
import X.C1027600cjr;
import X.C1028260ckv;
import Y.AConsumerS111S0100000_24;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.service.models.DetailPromotion;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS588S0200000_12;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONObject;

/* renamed from: X.0ckv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028260ckv extends RelativeLayout implements ViewPager.OnPageChangeListener {
    public boolean a;
    public boolean b;
    public View c;
    public LinearLayout d;
    public ViewPager e;
    public DuxImageView f;
    public Disposable g;
    public Function1<? super DetailPromotion, Unit> h;
    public Function2<? super DetailPromotion, ? super Integer, Unit> i;
    public Function3<? super Context, ? super DetailPromotion, ? super Integer, Unit> j;
    public Function2<? super Boolean, ? super String, Unit> k;
    public List<DetailPromotion> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f2822m;
    public boolean n;
    public Aweme o;
    public int p;
    public JSONObject q;
    public String r;
    public Integer s;

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public final Function1<DetailPromotion, Unit> getOnClickCloseListener() {
        return this.h;
    }

    public final Function2<DetailPromotion, Integer, Unit> getOnClickGoodDetailListener() {
        return this.i;
    }

    public final Function2<Boolean, String, Unit> getOnGotPromotionsListener() {
        return this.k;
    }

    public final Function3<Context, DetailPromotion, Integer, Unit> getOnPageSelectedListener() {
        return this.j;
    }

    public final String getEnterFrom() {
        String str = this.r;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        if (getChildCount() != 0) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        }
        EventBusWrapper.unregister(this);
    }

    public final void setOnClickCloseListener(Function1<? super DetailPromotion, Unit> function1) {
        this.h = function1;
    }

    public final void setOnClickGoodDetailListener(Function2<? super DetailPromotion, ? super Integer, Unit> function2) {
        this.i = function2;
    }

    public final void setOnGotPromotionsListener(Function2<? super Boolean, ? super String, Unit> function2) {
        this.k = function2;
    }

    public final void setOnPageSelectedListener(Function3<? super Context, ? super DetailPromotion, ? super Integer, Unit> function3) {
        this.j = function3;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.r = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1028260ckv(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void setInCleanMode(boolean z) {
        int i;
        this.b = z;
        if (!z && this.a) {
            i = 0;
        } else {
            i = 8;
        }
        setVisibility(i);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        Object orNull;
        Function3<? super Context, ? super DetailPromotion, ? super Integer, Unit> function3;
        this.s = Integer.valueOf(i);
        List<DetailPromotion> list = this.l;
        if (list != null && (orNull = CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (function3 = this.j) != null) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            function3.invoke(context, orNull, Integer.valueOf(i + 1));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.car.AwemeFeedProductCard", "com_ss_android_ugc_aweme_commerce_sdk_card_AwemeFeedProductCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onStopTrackingTouchEvent(C1028270ckw event) {
        Aweme aweme;
        String aid;
        String aid2;
        Video video;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.o != null && (aweme = event.LIZIZ) != null) {
            Integer numValueOf = null;
            if (aweme.getAid() != null) {
                Aweme aweme2 = event.LIZIZ;
                if (aweme2 != null) {
                    aid = aweme2.getAid();
                } else {
                    aid = null;
                }
                Aweme aweme3 = this.o;
                if (aweme3 != null) {
                    aid2 = aweme3.getAid();
                } else {
                    aid2 = null;
                }
                if (Intrinsics.areEqual(aid, aid2)) {
                    Aweme aweme4 = this.o;
                    if (aweme4 != null && (video = aweme4.getVideo()) != null) {
                        numValueOf = Integer.valueOf(video.getDuration());
                    }
                    int iLJI = (int) (C0G0D.LJI(numValueOf) * (event.LIZ / 100));
                    int i = this.p;
                    if (iLJI < i) {
                        LIZ(i - iLJI, this.o);
                    } else {
                        LIZ(0, this.o);
                    }
                }
            }
        }
    }

    public final void LIZ(int i, final Aweme aweme) {
        if (aweme == null) {
            return;
        }
        Disposable disposable = this.g;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.g = Observable.create(new ObservableOnSubscribe() { // from class: com.ss.android.ugc.aweme.commerce.sdk.card.AwemeFeedProductCard$getCardDetailPromotions$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<List<DetailPromotion>> emitter) {
                int i2;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                C1027600cjr c1027600cjr = C1027600cjr.LIZ;
                String aid = aweme.getAid();
                String authorUid = aweme.getAuthorUid();
                String secAuthorUid = aweme.getSecAuthorUid();
                String strLIZ = C1026830cic.LIZ(aweme);
                String enterFrom = this.getEnterFrom();
                Integer numValueOf = Integer.valueOf(aweme.isAd() ? 1 : 0);
                if (aweme.getStarAtlasInfo() != null) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                C1027600cjr.LIZ(c1027600cjr, aid, authorUid, secAuthorUid, null, null, strLIZ, null, enterFrom, numValueOf, Integer.valueOf(i2), new ALambdaS588S0200000_12(this, (C1028260ckv) emitter, (ObservableEmitter<List<DetailPromotion>>) 3), 216);
            }
        }).delaySubscription(i, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 337), 23), new AConsumerS111S0100000_24(new ALambdaS908S0100000_24(this, 338), 23));
    }
}
