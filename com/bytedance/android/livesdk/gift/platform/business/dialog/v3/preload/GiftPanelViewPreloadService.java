package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload;

import X.C07VH;
import X.C1295704vQ;
import X.C1646760sqV;
import X.C1650070svq;
import X.C17ZJ;
import X.C17ZK;
import X.InterfaceC1642330sjM;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ItemListData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.inflater.AsyncLayoutInflater;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftPanelViewPreloadService implements C07VH {
    public static final C1650070svq j = (C1650070svq) GiftPreloadSettingsKt.LIZIZ.getValue(null, GiftPreloadSettingsKt.LIZ[0]);
    public static final boolean k = ((Boolean) GiftPreloadSettingsKt.LJFF.getValue()).booleanValue();
    public final Context a;
    public final InterfaceC1642330sjM b;
    public final IRoom c;
    public final CompositeDisposable d;
    public boolean e;
    public final boolean f;
    public AsyncLayoutInflater g;
    public GiftPanelPreloadViewModel h;
    public final LinkedList<ItemListData> i;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PreloadSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PreloadSource[] $VALUES;
        public static final PreloadSource CLICK_ACTION_DOWN;
        public static final PreloadSource CLOSE_PANEL;
        public static final PreloadSource ENTER_ROOM_DELAY;
        public static final PreloadSource OPEN_RECHARGE_PANEL;

        public static EnumEntries<PreloadSource> getEntries() {
            return $ENTRIES;
        }

        public static PreloadSource[] values() {
            return (PreloadSource[]) $VALUES.clone();
        }

        static {
            PreloadSource preloadSource = new PreloadSource("CLICK_ACTION_DOWN", 0);
            CLICK_ACTION_DOWN = preloadSource;
            PreloadSource preloadSource2 = new PreloadSource("OPEN_RECHARGE_PANEL", 1);
            OPEN_RECHARGE_PANEL = preloadSource2;
            PreloadSource preloadSource3 = new PreloadSource("ENTER_ROOM_DELAY", 2);
            ENTER_ROOM_DELAY = preloadSource3;
            PreloadSource preloadSource4 = new PreloadSource("CLOSE_PANEL", 3);
            CLOSE_PANEL = preloadSource4;
            PreloadSource[] preloadSourceArr = {preloadSource, preloadSource2, preloadSource3, preloadSource4};
            $VALUES = preloadSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(preloadSourceArr);
        }

        public static PreloadSource valueOf(String str) {
            return (PreloadSource) Enum.valueOf(PreloadSource.class, str);
        }

        public PreloadSource(String str, int i) {
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.dispose();
        this.e = false;
    }

    public final void LIZ() {
        this.d.add(Observable.timer(300L, TimeUnit.MILLISECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 323), 192)));
    }

    @Override // X.C07VH
    public final void onStart() {
        this.e = true;
        this.g = new AsyncLayoutInflater(this.a);
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(this.a);
        if (fragmentActivityLIZIZ != null) {
            this.h = (GiftPanelPreloadViewModel) ViewModelProviders.of(fragmentActivityLIZIZ).get(GiftPanelPreloadViewModel.class);
        }
        IBaseUser owner = this.c.getOwner();
        if (owner != null && owner.isFollowing()) {
            this.d.add(Observable.timer(10L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 324), 192)));
        }
    }

    public final void LIZJ(PreloadSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        if (k) {
            return;
        }
        RxUtilKt.LIZIZ(Observable.just(source).observeOn(Schedulers.computation()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS916S0100000_32(this, 325), 192)), this.d);
    }

    public final void LIZIZ(PreloadSource source) {
        boolean zLIZLLL;
        Intrinsics.checkNotNullParameter(source, "source");
        if (!k && !this.b.isAnchor()) {
            C17ZK.j4.getClass();
            if (C17ZJ.LIZ() == null) {
                if (source == PreloadSource.CLICK_ACTION_DOWN) {
                    zLIZLLL = j.LIZ();
                } else if (source == PreloadSource.OPEN_RECHARGE_PANEL) {
                    zLIZLLL = j.LIZJ();
                } else if (source == PreloadSource.ENTER_ROOM_DELAY) {
                    zLIZLLL = j.LIZIZ();
                } else if (source == PreloadSource.CLOSE_PANEL) {
                    zLIZLLL = j.LIZLLL();
                } else {
                    return;
                }
                if (zLIZLLL) {
                    GiftPanelPreloadViewModel giftPanelPreloadViewModel = this.h;
                    if (giftPanelPreloadViewModel != null && giftPanelPreloadViewModel.Yk1()) {
                        return;
                    }
                    RxUtilKt.LIZIZ(Observable.just(source).observeOn(Schedulers.computation()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS505S0200000_32(this, source, 109), 192)), this.d);
                }
            }
        }
    }

    public GiftPanelViewPreloadService(Context context, InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = context;
        this.b = roomDataService;
        this.c = roomDataService.k6();
        this.d = new CompositeDisposable();
        this.f = C1646760sqV.LIZIZ();
        this.i = new LinkedList<>();
    }
}
