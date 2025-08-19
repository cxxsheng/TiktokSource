package X;

import android.content.Context;
import android.os.SystemClock;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.ies.ugc.aweme.photos.ab.PhotoPlayFinishMobOpt;
import com.bytedance.ies.ugc.aweme.photos.ab.SlidesPlayMobTimerDuration;
import com.bytedance.ies.ugc.aweme.photos.mob.PhotosPlayMobAssistant;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.SlidesAbsPlayMob$appendCommonParams$1$1;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonModel;
import com.ss.android.ugc.aweme.horizon.model.HorizonImageLoadParams;
import com.ss.android.ugc.aweme.search.api.spv.model.SlidesPhotosConfig;
import com.ss.android.ugc.aweme.search.api.spv.ui.ISlidesPhotosView;
import com.ss.android.ugc.aweme.util.AwemeUtilKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* renamed from: X.0tJM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public abstract class AbstractC1664650tJM implements InterfaceC1661570tEO, ViewPager.OnPageChangeListener, HorizonImageLoadListener, ByteXGenericLifecycleObserver {
    public static final /* synthetic */ int z = 0;
    public final ViewGroup a;
    public final AbstractC1660500tCf b;
    public final ISlidesPhotosView c;
    public final Lazy d;
    public final Fragment e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public int i;
    public final String j;
    public final String k;
    public final SlidesPhotosConfig l;

    /* renamed from: m, reason: collision with root package name */
    public Aweme f3597m;
    public int n;
    public boolean o;
    public boolean p;
    public boolean q;
    public Boolean r;
    public float s;

    /* renamed from: t, reason: collision with root package name */
    public Boolean f3598t;
    public long u;
    public Boolean v;
    public long w;
    public boolean x;
    public InterfaceC1067450dm8 y;

    public abstract void LJIILL(boolean z2);

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
    }

    public abstract void onPause();

    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onLifecycleDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onLifecycleDestroy() {
        unbind();
    }

    @Override // X.InterfaceC1661570tEO
    public final InterfaceC1661810tEm LIZIZ() {
        return LJIIL();
    }

    public final C1664610tJI LJIIL() {
        return (C1664610tJI) this.h.getValue();
    }

    public final C1664690tJQ LJIILIIL() {
        Aweme aweme = this.f3597m;
        if (aweme != null) {
            return (C1664690tJQ) aweme.getOtherParam(this.j);
        }
        return null;
    }

    @Override // X.InterfaceC1079190e54
    public final int getReadCount() {
        C1664690tJQ c1664690tJQLJIILIIL = LJIILIIL();
        if (c1664690tJQLJIILIIL != null) {
            return c1664690tJQLJIILIIL.LIZ();
        }
        return 0;
    }

    @Override // X.InterfaceC1661570tEO
    public final void pause() {
        if (this.q) {
            this.q = false;
            onPause();
        }
    }

    public final boolean LJIIJJI() {
        if (!Intrinsics.areEqual("homepage_hot", this.b.LIZ)) {
            return false;
        }
        int enterFrom = this.l.getEnterFrom();
        if (enterFrom != 0 && enterFrom != 6) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1661570tEO
    public final void LJI() {
        C1664690tJQ c1664690tJQLJIILIIL = LJIILIIL();
        if (c1664690tJQLJIILIIL != null && !c1664690tJQLJIILIIL.LIZJ) {
            if (!c1664690tJQLJIILIIL.LIZIZ) {
                boolean z2 = true;
                if (this.c.getImageCount() != 1 && (this.c.getCurrentPosition() != this.n || this.s != 100.0f)) {
                    z2 = false;
                }
                c1664690tJQLJIILIIL.LIZIZ = z2;
            }
            if (c1664690tJQLJIILIIL.LIZIZ) {
                LJIL(c1664690tJQLJIILIIL, "onTimerFinish");
            }
        }
    }

    public final boolean LJIIJ() {
        if (!Intrinsics.areEqual("homepage_hot", this.b.LIZ)) {
            return false;
        }
        int enterFrom = this.l.getEnterFrom();
        if (enterFrom != 0 && enterFrom != 1 && enterFrom != 4 && enterFrom != 6) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1661570tEO
    public final void unbind() {
        Aweme aweme;
        C1661740tEf c1661740tEf;
        if (!this.o) {
            return;
        }
        this.o = false;
        Aweme aweme2 = this.f3597m;
        C1661740tEf c1661740tEf2 = null;
        if (aweme2 != null && (c1661740tEf = (C1661740tEf) aweme2.getOtherParam(this.k)) != null) {
            c1661740tEf.LIZ.remove(Integer.valueOf(hashCode()));
            c1661740tEf2 = c1661740tEf;
        }
        this.i = 0;
        LJIIL().LIZIZ.clear();
        if (this.p) {
            this.p = false;
            Lifecycle lifecycle = (Lifecycle) this.f.getValue();
            if (lifecycle != null) {
                lifecycle.removeObserver(this);
            }
            if (LJIIJJI()) {
                EventBusWrapper.unregister(this);
            }
        }
        this.x = false;
        if (c1661740tEf2 != null && !c1661740tEf2.LIZ.isEmpty()) {
            LJIJJLI(LJIILIIL(), "unbind");
            if (LJIIJ()) {
                LJIJJ(LJIILIIL(), "unbind");
                return;
            }
            return;
        }
        LJIIIIZZ("unbind when refs empty", true);
        if (c1661740tEf2 != null && (aweme = this.f3597m) != null) {
            aweme.removeOtherParam(this.k);
        }
    }

    @Override // X.InterfaceC1079190e54
    public final void LJII(InterfaceC1067450dm8 interfaceC1067450dm8) {
        this.y = interfaceC1067450dm8;
    }

    public final void LJIIIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @Override // X.InterfaceC1661570tEO
    public final void bind(CommonHorizonModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onCompleted(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIL().LJI(params);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onFailed(HorizonImageLoadParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        LJIIL().LJI(params);
    }

    @Override // X.InterfaceC1661570tEO
    public final void start(boolean z2) {
        if (!z2 && this.q) {
            return;
        }
        this.q = true;
        LJIILL(z2);
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onBlurHashCompleted(C1664360tIt loadParams) {
        Intrinsics.checkNotNullParameter(loadParams, "loadParams");
        C1664610tJI c1664610tJILJIIL = LJIIL();
        c1664610tJILJIIL.getClass();
        C1664620tJJ c1664620tJJLJ = c1664610tJILJIIL.LJ(loadParams.LIZ);
        c1664620tJJLJ.LJIIJJI = System.currentTimeMillis();
        c1664620tJJLJ.LJIIL = loadParams;
    }

    @Override // com.ss.android.ugc.aweme.horizon.api.HorizonImageLoadListener
    public final void onStarted(int i) {
        C1664620tJJ c1664620tJJLJ = LJIIL().LJ(i);
        if (c1664620tJJLJ.LJI != -1) {
            c1664620tJJLJ.LIZLLL = 0;
        }
        c1664620tJJLJ.LJI = 2;
        c1664620tJJLJ.LJIIIZ = C1349370l6q.LIZJ();
        c1664620tJJLJ.LJIIJ = -1L;
    }

    public final void LJIILJJIL(boolean z2) {
        C1664690tJQ c1664690tJQLJIILIIL = LJIILIIL();
        if (c1664690tJQLJIILIIL != null && !c1664690tJQLJIILIIL.LIZJ) {
            c1664690tJQLJIILIIL.LIZIZ = true;
            if (!z2 && !c1664690tJQLJIILIIL.LIZ.LIZIZ()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPhotoFinish: byUser=");
            sb.append(z2);
            LJIL(c1664690tJQLJIILIIL, StringBuilderCache.release(sb));
        }
    }

    public final void LJIILLIIL(String trigger) {
        boolean z2;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1664690tJQ c1664690tJQLJIILIIL = LJIILIIL();
        if (c1664690tJQLJIILIIL != null) {
            C1664670tJO c1664670tJO = c1664690tJQLJIILIIL.LIZ;
            synchronized (c1664670tJO) {
                z2 = c1664670tJO.g;
            }
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pauseTimer: trigger=");
                sb.append(trigger);
                LJIIIZ(StringBuilderCache.release(sb));
                C1664670tJO c1664670tJO2 = c1664690tJQLJIILIIL.LIZ;
                c1664670tJO2.LJI(null, true);
                c1664670tJO2.LJ();
            }
        } else {
            c1664690tJQLJIILIIL = null;
        }
        LJIJJLI(c1664690tJQLJIILIIL, trigger);
        LJIJJ(c1664690tJQLJIILIIL, trigger);
    }

    public final void LJJ(int i) {
        List listLIZJ;
        ImageUrlStruct currentImageUrlStruct = this.c.getCurrentImageUrlStruct();
        if (currentImageUrlStruct == null || (listLIZJ = C1660490tCe.LIZJ(currentImageUrlStruct)) == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryMobShowStart:");
        sb.append(i);
        LJIIIZ(StringBuilderCache.release(sb));
        C1499630p1C.LIZ(listLIZJ);
    }

    @Override // X.InterfaceC1079190e54
    public final void LJ(boolean z2) {
        if (Intrinsics.areEqual(this.f3598t, Boolean.valueOf(z2))) {
            return;
        }
        this.f3598t = Boolean.valueOf(z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInPlayRegion(isIn=");
        sb.append(z2);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        int enterFrom = this.l.getEnterFrom();
        boolean z3 = false;
        if (enterFrom != 1) {
            if (enterFrom != 6 && enterFrom != 8 && enterFrom != 9) {
                return;
            }
            if (z2) {
                this.q = true;
                if (C1664720tJT.LIZ) {
                    C1664720tJT.LIZ = false;
                    z3 = true;
                }
                LJIJI(strRelease, !z3);
                return;
            }
            this.q = false;
            LJIILLIIL(strRelease);
            return;
        }
        if (z2) {
            LJIJ(strRelease, false);
        } else {
            LJIJJLI(LJIILIIL(), strRelease);
        }
    }

    @Override // X.InterfaceC1079190e54
    public final void LJFF(boolean z2) {
        if (!LJIIJ() || Intrinsics.areEqual(this.v, Boolean.valueOf(z2))) {
            return;
        }
        this.v = Boolean.valueOf(z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setInPicPlayRegion(isIn=");
        sb.append(z2);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        if (z2) {
            LJIIZILJ(strRelease, false);
        } else {
            if (!LJIIJ()) {
                return;
            }
            LJIJJ(LJIILIIL(), strRelease);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C1043940dAD event) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!LJIIJJI()) {
            return;
        }
        int i = event.LIZJ;
        Object value = this.d.getValue();
        boolean z2 = false;
        if (value != null) {
            iHashCode = value.hashCode();
        } else {
            iHashCode = 0;
        }
        if (i != iHashCode) {
            return;
        }
        if (this.l.getEnterFrom() == 6) {
            if (!Intrinsics.areEqual(this.f3598t, Boolean.TRUE)) {
                return;
            }
        } else if (Intrinsics.areEqual(this.r, Boolean.FALSE)) {
            return;
        }
        if (!this.q) {
            return;
        }
        if (event.LIZ != 1) {
            z2 = true;
        }
        LJFF(z2);
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        if (this.q) {
            C1664690tJQ c1664690tJQLJIILIIL = LJIILIIL();
            if (c1664690tJQLJIILIIL != null) {
                c1664690tJQLJIILIIL.LIZLLL.add(Integer.valueOf(i));
            }
            if (this.i != i) {
                LJIIL().LJFF(this.i);
                C1664610tJI c1664610tJILJIIL = LJIIL();
                int i2 = !this.c.isStoppedByDrag() ? 1 : 0;
                C1664620tJJ c1664620tJJLJ = c1664610tJILJIIL.LJ(i);
                c1664620tJJLJ.LIZ = System.currentTimeMillis();
                c1664620tJJLJ.LJFF = i;
                c1664620tJJLJ.LJII = i2;
                LJJ(i);
            } else if (this.x) {
                LJJ(i);
            }
            this.x = false;
        }
        this.i = i;
    }

    @Override // X.InterfaceC1661570tEO
    public final void select(boolean z2) {
        if (Intrinsics.areEqual(this.r, Boolean.valueOf(z2))) {
            return;
        }
        this.r = Boolean.valueOf(z2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select(");
        sb.append(z2);
        sb.append(')');
        LJIIIZ(StringBuilderCache.release(sb));
        if (!z2) {
            LJIIIIZZ("select(false)", this.q);
        } else {
            if (this.l.getEnterFrom() != 0 || !this.q) {
                return;
            }
            LJIJI("select", false);
        }
    }

    @Override // X.InterfaceC1661570tEO
    public final void LIZJ(int i, float f) {
        this.s = f;
        if (this.c.getImageCount() != 1 && i == this.n && f == 100.0f) {
            LJIILJJIL(true);
        }
    }

    public final void LJIIIIZZ(String str, boolean z2) {
        Aweme aweme;
        C1664670tJO c1664670tJO;
        C1664690tJQ c1664690tJQLJIILIIL = LJIILIIL();
        LJIJJLI(c1664690tJQLJIILIIL, str);
        LJIJJ(c1664690tJQLJIILIIL, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelTimer: trigger=");
        sb.append(str);
        LJIIIZ(StringBuilderCache.release(sb));
        if (c1664690tJQLJIILIIL != null && (c1664670tJO = c1664690tJQLJIILIIL.LIZ) != null) {
            c1664670tJO.LJI(null, true);
            c1664670tJO.LIZ();
        }
        if (z2 && (aweme = this.f3597m) != null) {
            aweme.removeOtherParam(this.j);
        }
    }

    public final void LJIIZILJ(String str, boolean z2) {
        if (!LJIIJ()) {
            return;
        }
        if (Intrinsics.areEqual(this.v, Boolean.FALSE)) {
            this.w = -1L;
            return;
        }
        if (!z2 && this.w > 0) {
            return;
        }
        this.w = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPicPlayStartTime: reset=");
        sb.append(z2);
        sb.append(", trigger=");
        sb.append(str);
        LJIIIZ(StringBuilderCache.release(sb));
    }

    public final void LJIJ(String str, boolean z2) {
        if (Intrinsics.areEqual(this.f3598t, Boolean.FALSE)) {
            this.u = -1L;
            return;
        }
        if (!z2 && this.u > 0) {
            return;
        }
        this.u = SystemClock.elapsedRealtime();
        C1664610tJI c1664610tJILJIIL = LJIIL();
        int currentPosition = this.c.getCurrentPosition();
        int i = !this.c.isStoppedByDrag() ? 1 : 0;
        C1664620tJJ c1664620tJJLJ = c1664610tJILJIIL.LJ(currentPosition);
        c1664620tJJLJ.LIZ = System.currentTimeMillis();
        c1664620tJJLJ.LJFF = currentPosition;
        c1664620tJJLJ.LJII = i;
        if (this.c.getCurrentImageUrlStruct() != null) {
            LJJ(this.c.getCurrentPosition());
        } else {
            this.x = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayStartTime: reset=");
        sb.append(z2);
        sb.append(", trigger=");
        sb.append(str);
        LJIIIZ(StringBuilderCache.release(sb));
    }

    public final void LJIJI(String trigger, boolean z2) {
        boolean z3;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        C1664690tJQ c1664690tJQLJIILIIL = LJIILIIL();
        if (c1664690tJQLJIILIIL == null) {
            c1664690tJQLJIILIIL = new C1664690tJQ(new C1664670tJO(((Number) SlidesPlayMobTimerDuration.LIZ.getValue()).longValue(), new InterfaceC1664700tJR(this) { // from class: X.0tGh
                public final SoftReference<InterfaceC1661570tEO> LIZ;

                @Override // X.InterfaceC1664700tJR
                public final void LIZ() {
                }

                @Override // X.InterfaceC1664700tJR
                public final void onStart() {
                }

                @Override // X.InterfaceC1664700tJR
                public final void onFinish() {
                    InterfaceC1661570tEO interfaceC1661570tEO = this.LIZ.get();
                    if (interfaceC1661570tEO != null) {
                        interfaceC1661570tEO.LJI();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "playMob");
                    this.LIZ = new SoftReference<>(this);
                }
            }));
            Aweme aweme = this.f3597m;
            if (aweme != null) {
                aweme.putOtherParams(this.j, c1664690tJQLJIILIIL);
            }
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startTimer: trigger=");
            sb.append(trigger);
            LJIIIZ(StringBuilderCache.release(sb));
            int currentPosition = this.c.getCurrentPosition();
            c1664690tJQLJIILIIL.LIZIZ = false;
            c1664690tJQLJIILIIL.LIZJ = false;
            c1664690tJQLJIILIIL.LIZLLL.clear();
            c1664690tJQLJIILIIL.LIZLLL.add(Integer.valueOf(currentPosition));
            C1664670tJO c1664670tJO = c1664690tJQLJIILIIL.LIZ;
            c1664670tJO.LJI(new InterfaceC1664700tJR(this) { // from class: X.0tGh
                public final SoftReference<InterfaceC1661570tEO> LIZ;

                @Override // X.InterfaceC1664700tJR
                public final void LIZ() {
                }

                @Override // X.InterfaceC1664700tJR
                public final void onStart() {
                }

                @Override // X.InterfaceC1664700tJR
                public final void onFinish() {
                    InterfaceC1661570tEO interfaceC1661570tEO = this.LIZ.get();
                    if (interfaceC1661570tEO != null) {
                        interfaceC1661570tEO.LJI();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "playMob");
                    this.LIZ = new SoftReference<>(this);
                }
            }, false);
            c1664670tJO.LJII();
        } else {
            c1664690tJQLJIILIIL.LIZLLL.add(Integer.valueOf(this.c.getCurrentPosition()));
            C1664670tJO c1664670tJO2 = c1664690tJQLJIILIIL.LIZ;
            synchronized (c1664670tJO2) {
                z3 = c1664670tJO2.h;
            }
            if (z3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resumeTimer: trigger=");
                sb2.append(trigger);
                LJIIIZ(StringBuilderCache.release(sb2));
                C1664670tJO c1664670tJO3 = c1664690tJQLJIILIIL.LIZ;
                c1664670tJO3.LJI(new InterfaceC1664700tJR(this) { // from class: X.0tGh
                    public final SoftReference<InterfaceC1661570tEO> LIZ;

                    @Override // X.InterfaceC1664700tJR
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1664700tJR
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC1664700tJR
                    public final void onFinish() {
                        InterfaceC1661570tEO interfaceC1661570tEO = this.LIZ.get();
                        if (interfaceC1661570tEO != null) {
                            interfaceC1661570tEO.LJI();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "playMob");
                        this.LIZ = new SoftReference<>(this);
                    }
                }, false);
                c1664670tJO3.LJFF();
            } else if (!c1664690tJQLJIILIIL.LIZ.LIZLLL() && !c1664690tJQLJIILIIL.LIZ.LIZIZ()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("startTimer: trigger=");
                sb3.append(trigger);
                LJIIIZ(StringBuilderCache.release(sb3));
                C1664670tJO c1664670tJO4 = c1664690tJQLJIILIIL.LIZ;
                c1664670tJO4.LJI(new InterfaceC1664700tJR(this) { // from class: X.0tGh
                    public final SoftReference<InterfaceC1661570tEO> LIZ;

                    @Override // X.InterfaceC1664700tJR
                    public final void LIZ() {
                    }

                    @Override // X.InterfaceC1664700tJR
                    public final void onStart() {
                    }

                    @Override // X.InterfaceC1664700tJR
                    public final void onFinish() {
                        InterfaceC1661570tEO interfaceC1661570tEO = this.LIZ.get();
                        if (interfaceC1661570tEO != null) {
                            interfaceC1661570tEO.LJI();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(this, "playMob");
                        this.LIZ = new SoftReference<>(this);
                    }
                }, false);
                c1664670tJO4.LJII();
            }
        }
        LJIJ(trigger, z2);
        LJIIZILJ(trigger, z2);
    }

    public final void LJIJJ(C1664690tJQ c1664690tJQ, String str) {
        if (!LJIIJ()) {
            return;
        }
        long j = this.w;
        if (j < 0) {
            return;
        }
        this.w = -1L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopCalPicPlayTime: trigger=");
        sb.append(str);
        LJIIIZ(StringBuilderCache.release(sb));
        if (c1664690tJQ == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        Aweme aweme = this.f3597m;
        if (aweme != null && C21629519e6.LJJJIL(aweme) && jElapsedRealtime > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
            LIZLLL(aweme, null, eventMapBuilderNewBuilder);
            eventMapBuilderNewBuilder.appendParam("read_cnt", c1664690tJQ.LIZ());
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("is_note", AwemeUtilKt.isFromNotes(aweme) ? 1 : 0);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_playtime_feed", mapBuilder, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.SlidesAbsPlayMob", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.SlidesAbsPlayMob", "tryMobPicPlayTime", "(JLcom/bytedance/ies/ugc/aweme/bean/PlayData;)V", "0");
            LJIIIZ("mobPicPlayTime: " + mapBuilder);
        }
    }

    public final void LJIJJLI(C1664690tJQ c1664690tJQ, String str) {
        int i;
        long j = this.u;
        if (j < 0) {
            return;
        }
        this.u = -1L;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopCalPlayTime: trigger=");
        sb.append(str);
        LJIIIZ(StringBuilderCache.release(sb));
        if (c1664690tJQ == null) {
            return;
        }
        LJIIL().LJFF(this.c.getCurrentPosition());
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        Aweme aweme = this.f3597m;
        if (aweme != null && C21629519e6.LJJJIL(aweme)) {
            int enterFrom = this.l.getEnterFrom();
            if (enterFrom != 2 && enterFrom != 9) {
                i = 0;
            } else {
                i = 100;
            }
            if (jElapsedRealtime > i) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
                LIZLLL(aweme, "graphic_playtime", eventMapBuilderNewBuilder);
                eventMapBuilderNewBuilder.appendParam("read_cnt", c1664690tJQ.LIZ());
                eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
                eventMapBuilderNewBuilder.appendParam("is_note", AwemeUtilKt.isFromNotes(aweme) ? 1 : 0);
                eventMapBuilderNewBuilder.appendParam("is_slides", C1660490tCe.LJIIJJI(aweme) ? 1 : 0);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                TrackerAttributionWrapper.mobClickHelperOnEventV3("graphic_playtime", mapBuilder, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.SlidesAbsPlayMob", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.SlidesAbsPlayMob", "tryMobPlayTime", "(JLcom/bytedance/ies/ugc/aweme/bean/PlayData;)V", "0");
                LJIIIZ("mobPlayTime: " + mapBuilder);
            }
        }
    }

    public final void LJIL(C1664690tJQ c1664690tJQ, String str) {
        Aweme aweme = this.f3597m;
        if (aweme == null || c1664690tJQ.LIZJ) {
            return;
        }
        c1664690tJQ.LIZJ = true;
        if (!C21629519e6.LJJJIL(aweme)) {
            return;
        }
        if (((Boolean) PhotoPlayFinishMobOpt.LIZ.getValue()).booleanValue()) {
            if (this.l.getEnterFrom() != 4 && this.l.getEnterFrom() != 7) {
                PhotosPlayMobAssistant photosPlayMobAssistant = (PhotosPlayMobAssistant) this.g.getValue();
                if (photosPlayMobAssistant != null) {
                    photosPlayMobAssistant.a.setValue(new C1300520jq3(aweme.getAid(), this.c.hashCode()));
                }
            } else {
                String str2 = this.b.LIZ;
                if (str2 == null) {
                    str2 = "";
                }
                EventBusWrapper.post(new C1965607gB(str2, aweme, true));
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Intrinsics.checkNotNullExpressionValue(eventMapBuilderNewBuilder, "newBuilder(...)");
        LIZLLL(aweme, "finish_tuji", eventMapBuilderNewBuilder);
        C1044620dBJ.LIZ("fast_type", C16EO.LJIILIIL(aweme), eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("log_pb", C14KB.LIZJ(aweme, this.l.getPageType()));
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("finish_tuji", mapBuilder, "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.SlidesAbsPlayMob", "com.ss.android.ugc.aweme.discover.mixfeed.ui.photosview.mob.SlidesAbsPlayMob", "tryMobFinish", "(Lcom/bytedance/ies/ugc/aweme/bean/PlayData;Ljava/lang/String;)V", "0");
        LJIIIZ("mobFinish: trigger=" + str + ", " + mapBuilder);
    }

    public AbstractC1664650tJM(ViewGroup container, C1661240tDr params, ISlidesPhotosView photosView) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(photosView, "photosView");
        this.a = container;
        this.b = params;
        this.c = photosView;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 407));
        this.e = params.LIZIZ;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 198));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 199));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 249));
        String str = params.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("slides_play_data_");
        sb.append(str);
        this.j = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("slides_refs_data_");
        sb2.append(params.LIZ);
        this.k = StringBuilderCache.release(sb2);
        this.l = params.LIZJ;
        this.u = -1L;
        this.w = -1L;
    }

    public final void LIZLLL(Aweme aweme, String str, EventMapBuilder eventMapBuilder) {
        InterfaceC1067450dm8 interfaceC1067450dm8LIZIZ = this.y;
        if (interfaceC1067450dm8LIZIZ == null) {
            interfaceC1067450dm8LIZIZ = C1079320e5H.LIZIZ((Context) this.d.getValue(), this.b.LIZ, aweme.getAid());
        }
        C1068800doJ.LJFF(eventMapBuilder, interfaceC1067450dm8LIZIZ, CollectionsKt__CollectionsKt.emptyList());
        eventMapBuilder.appendParam("enter_from", this.b.LIZ);
        eventMapBuilder.appendParam("aweme_type", aweme.getAwemeType());
        eventMapBuilder.appendParam("group_id", aweme.getAid());
        eventMapBuilder.appendParam("author_id", aweme.getAuthorUid());
        eventMapBuilder.appendParam("is_note", AwemeUtilKt.LJFF(aweme));
        eventMapBuilder.appendParam(FamiliarFeedService.INSTANCE.getFamiliarFeedStaticsService().LJFF(aweme));
        eventMapBuilder.appendParam("pic_cnt", this.c.getImageCount());
        if (this.l.getEnterFrom() == 1) {
            eventMapBuilder.appendParam("from_page", "graphic_detail");
        }
        if (Intrinsics.areEqual(this.b.LIZ, "general_search") && str != null) {
            C1028470clG.LIZ(eventMapBuilder, aweme, str, this.b.LIZ, false);
        }
        C21588319Ty.LIZIZ.LJFF(aweme, this.a.getContext(), new SlidesAbsPlayMob$appendCommonParams$1$1(eventMapBuilder));
    }

    @Override // X.InterfaceC1661570tEO
    public final void LIZ(float f, boolean z2, int i, boolean z3) {
        boolean z4;
        this.s = f;
        if (this.q && this.c.getImageCount() != 1 && i == this.n) {
            int currentClipType = this.c.getCurrentClipType();
            if (currentClipType != 0 && currentClipType != 2) {
                if (f == 100.0f) {
                    LJIILJJIL(false);
                    return;
                }
                return;
            }
            if (!z2 && !z3) {
                z4 = false;
            } else {
                z4 = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgressChanged: position=");
            sb.append(i);
            sb.append(", progress=");
            sb.append(f);
            sb.append(", stopByDrag=");
            sb.append(z2);
            sb.append(", isDragging=");
            sb.append(z3);
            LJIIIZ(StringBuilderCache.release(sb));
            if (z4 || f == 100.0f) {
                LJIILJJIL(z4);
            }
        }
    }
}
