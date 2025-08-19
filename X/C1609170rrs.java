package X;

import Y.AActionS592S0100000_32;
import Y.AConsumerS119S0100000_32;
import Y.AFunctionS464S0100000_32;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.PointF;
import android.os.SystemClock;
import android.util.SparseArray;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.config.DIGG_TAP_MAX_INTERVAL;
import com.bytedance.android.livesdk.interactivity.like.DiggApi;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* renamed from: X.0rrs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1609170rrs extends AbstractC1609180rrt {
    public C1609280rs3 d;
    public final ArrayList<ImageModel> e;
    public boolean f;
    public final ArrayList<Integer> g;
    public final SparseArray<Bitmap> h;
    public final Set<Bitmap> i;
    public final Room j;
    public long k;
    public Disposable l;

    /* renamed from: m, reason: collision with root package name */
    public CompositeDisposable f3492m;
    public int n;

    public final String getSpm() {
        return "a100.a100.a175";
    }

    @Override // X.AbstractC1609180rrt
    public View getView() {
        return this;
    }

    public final Room getRoom() {
        return this.j;
    }

    @Override // X.AbstractC1609180rrt, X.InterfaceC958000avb
    public View getTapView() {
        C1609280rs3 c1609280rs3 = this.d;
        if (c1609280rs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapView");
            return null;
        }
        return c1609280rs3;
    }

    @Override // X.AbstractC1609180rrt, X.InterfaceC958000avb
    public final void clear() {
        super.clear();
        int size = this.h.size() - 1;
        for (int i = 0; i < size; i++) {
            this.h.valueAt(i).recycle();
        }
    }

    @Override // X.AbstractC1609180rrt, X.InterfaceC958000avb
    public final void load() {
        super.load();
        this.f3492m = new CompositeDisposable();
        if (this.d == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapView");
        }
    }

    @Override // X.AbstractC1609180rrt, X.InterfaceC958000avb
    public final void unload() {
        super.unload();
        CompositeDisposable compositeDisposable = this.f3492m;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        CompositeDisposable compositeDisposable2 = this.f3492m;
        if (compositeDisposable2 != null) {
            compositeDisposable2.clear();
        }
        C1609280rs3 c1609280rs3 = this.d;
        if (c1609280rs3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tapView");
            c1609280rs3 = null;
        }
        if ((c1609280rs3 instanceof InterfaceC1608730rrA) && c1609280rs3 != null) {
            c1609280rs3.clear();
        }
    }

    @Override // X.InterfaceC958000avb
    public final Bitmap LIZ() {
        Resources resources;
        Set<Bitmap> customBitmaps = this.i;
        Intrinsics.checkNotNullExpressionValue(customBitmaps, "customBitmaps");
        if ((!customBitmaps.isEmpty()) && this.f) {
            Set<Bitmap> customBitmaps2 = this.i;
            Intrinsics.checkNotNullExpressionValue(customBitmaps2, "customBitmaps");
            return (Bitmap) CollectionsKt___CollectionsKt.random(customBitmaps2, Random.Default);
        }
        if (getContext() == null || this.g.isEmpty()) {
            return null;
        }
        int iIntValue = ((Number) CollectionsKt___CollectionsKt.random(this.g, Random.Default)).intValue();
        Context context = getContext();
        if (context == null || (resources = context.getResources()) == null) {
            return null;
        }
        Bitmap bitmap = this.h.get(iIntValue);
        if (bitmap != null) {
            return bitmap;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inPreferredConfig = Bitmap.Config.ARGB_4444;
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(resources, iIntValue, options);
        this.h.put(iIntValue, bitmapDecodeResource);
        return bitmapDecodeResource;
    }

    @Override // X.AbstractC1609180rrt, X.InterfaceC958000avb
    public final void init() throws Resources.NotFoundException {
        Context context = getContext();
        if (context != null) {
            this.d = new C1609280rs3(context);
            Resources resources = context.getResources();
            if (resources != null) {
                Room room = this.j;
                if (room != null && room.isMediaRoom()) {
                    TypedArray typedArrayObtainTypedArray = resources.obtainTypedArray(R.array.__res_0x7f03006d);
                    int length = typedArrayObtainTypedArray.length();
                    for (int i = 0; i < length; i++) {
                        this.g.add(Integer.valueOf(typedArrayObtainTypedArray.getResourceId(i, 0)));
                    }
                    typedArrayObtainTypedArray.recycle();
                } else {
                    TypedArray typedArrayObtainTypedArray2 = resources.obtainTypedArray(R.array.__res_0x7f030069);
                    int length2 = typedArrayObtainTypedArray2.length();
                    for (int i2 = 0; i2 < length2; i2++) {
                        this.g.add(Integer.valueOf(typedArrayObtainTypedArray2.getResourceId(i2, 0)));
                    }
                    typedArrayObtainTypedArray2.recycle();
                }
            }
            C1608530rqq.LIZIZ(getSpm(), "Start Fetch Digg Icon");
            Room room2 = this.j;
            if (room2 != null) {
                Observable<R> observableFlatMap = ((DiggApi) LiveClient.get().getService(DiggApi.class)).getIcons(room2.getRoomId()).subscribeOn(Schedulers.io()).flatMap(new AFunctionS464S0100000_32((Function1) new ALambdaS890S0100000_6(this, 574), 32));
                final AFLambdaS367S0000000_13 aFLambdaS367S0000000_13 = AFLambdaS367S0000000_13.get$arr$(18);
                Disposable disposableSubscribe = observableFlatMap.filter(new Predicate(aFLambdaS367S0000000_13) { // from class: X.0rru
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS367S0000000_13, "function");
                        this.a = aFLambdaS367S0000000_13;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.a.invoke(obj)).booleanValue();
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS890S0100000_6(this, 575), 355), new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 776), 355), new AActionS592S0100000_32(this, 35));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                CompositeDisposable compositeDisposable = this.f3492m;
                if (compositeDisposable != null) {
                    compositeDisposable.add(disposableSubscribe);
                }
            }
            super.init();
        }
    }

    @Override // X.AbstractC1609180rrt, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.int.lik.LikeView", "com_bytedance_android_livesdk_interactivity_like_LikeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1609170rrs(Context context, DataCenter dataCenter) {
        Room room;
        super(context, dataCenter);
        this.e = new ArrayList<>();
        this.g = new ArrayList<>();
        this.h = new SparseArray<>();
        this.i = Collections.newSetFromMap(new ConcurrentHashMap());
        if (dataCenter != null) {
            room = DataCenterExtensionsKt.room(dataCenter);
        } else {
            room = null;
        }
        this.j = room;
    }

    @Override // X.InterfaceC958000avb
    public final boolean LIZJ(PointF point, boolean z) {
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk1;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtZk12;
        Intrinsics.checkNotNullParameter(point, "point");
        Long value = DIGG_TAP_MAX_INTERVAL.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        long jLongValue = value.longValue();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        boolean z2 = true;
        try {
            if (z) {
                if (jElapsedRealtime - this.k <= jLongValue) {
                    Disposable disposable = this.l;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    this.l = Observable.timer(jLongValue, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 777), 355));
                    this.n++;
                    for (InterfaceC1609200rrv interfaceC1609200rrv : getControllerList()) {
                        if (interfaceC1609200rrv instanceof InterfaceC1609160rrr) {
                            ((InterfaceC1609160rrr) interfaceC1609200rrv).LIZ(point, this.n);
                        }
                    }
                    C1709906g2.k.getClass();
                    C1709906g2 c1709906g2LIZ = C1709406fx.LIZ();
                    if (c1709906g2LIZ != null && (interfaceC1162204ZtZk12 = c1709906g2LIZ.Zk1()) != null) {
                        interfaceC1162204ZtZk12.setValue(Long.valueOf(System.currentTimeMillis()));
                    }
                } else {
                    z2 = false;
                    this.n = 0;
                }
            } else {
                if (jElapsedRealtime - this.k <= jLongValue) {
                    this.n++;
                } else {
                    this.n = 1;
                }
                Disposable disposable2 = this.l;
                if (disposable2 != null) {
                    disposable2.dispose();
                }
                this.l = Observable.timer(jLongValue, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 778), 355));
                for (InterfaceC1609200rrv interfaceC1609200rrv2 : getControllerList()) {
                    if (interfaceC1609200rrv2 instanceof InterfaceC1609160rrr) {
                        ((InterfaceC1609160rrr) interfaceC1609200rrv2).LIZ(point, this.n);
                    }
                }
                C1709906g2.k.getClass();
                C1709906g2 c1709906g2LIZ2 = C1709406fx.LIZ();
                if (c1709906g2LIZ2 != null && (interfaceC1162204ZtZk1 = c1709906g2LIZ2.Zk1()) != null) {
                    interfaceC1162204ZtZk1.setValue(Long.valueOf(System.currentTimeMillis()));
                }
            }
            return z2;
        } finally {
            this.k = jElapsedRealtime;
        }
    }
}
