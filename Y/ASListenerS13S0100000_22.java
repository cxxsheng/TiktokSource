package Y;

import X.AbstractC940920aU3;
import X.C288390BBy;
import X.C932530aGW;
import X.C940490aTM;
import X.C940970aU8;
import X.C941670aVG;
import X.InterfaceC931920aFX;
import X.InterfaceC932060aFl;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.ss.android.ugc.aweme.appointment.api.LiveAppointmentApi;
import com.ss.android.ugc.aweme.appointment.model.AppointmentFetchModel;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.ui.LiveTabCommonLayoutManager;
import com.ss.android.ugc.aweme.xtab.newtab.revisitarea.skylight.util.LiveSkylightLiveStateHelper;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.view.LiveChannelMultiTabView;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ASListenerS13S0100000_22 extends RecyclerView.OnScrollListener {
    public final int $t;
    public Object l0;

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        switch (this.$t) {
            case 0:
                onScrollStateChanged$0(this, recyclerView, i);
                break;
            case 1:
            default:
                super.onScrollStateChanged(recyclerView, i);
                break;
            case 2:
                onScrollStateChanged$1(this, recyclerView, i);
                break;
            case 3:
                onScrollStateChanged$2(this, recyclerView, i);
                break;
            case 4:
                onScrollStateChanged$3(this, recyclerView, i);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        if (1 - this.$t != 0) {
            super.onScrolled(recyclerView, i, i2);
        } else {
            onScrolled$0(this, recyclerView, i, i2);
        }
    }

    public ASListenerS13S0100000_22(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onScrollStateChanged$0(ASListenerS13S0100000_22 aSListenerS13S0100000_22, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
    }

    public static final void onScrollStateChanged$1(ASListenerS13S0100000_22 aSListenerS13S0100000_22, RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrollStateChanged(recyclerView, i);
        ((C941670aVG) aSListenerS13S0100000_22.l0).uV(i);
    }

    public static final void onScrollStateChanged$2(ASListenerS13S0100000_22 aSListenerS13S0100000_22, RecyclerView recyclerView, int i) {
        int iFindLastVisibleItemPosition;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (i == 0) {
            LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL = ((LiveSkyLightComponent) aSListenerS13S0100000_22.l0).LIZLLL();
            if (liveTabFeedCommonViewModelLIZLLL != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.f13754t) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
            LiveSkyLightComponent liveSkyLightComponent = (LiveSkyLightComponent) aSListenerS13S0100000_22.l0;
            LiveTabCommonLayoutManager liveTabCommonLayoutManager = liveSkyLightComponent.h;
            if (liveTabCommonLayoutManager != null && (iFindLastVisibleItemPosition = liveTabCommonLayoutManager.findLastVisibleItemPosition()) != -1 && iFindLastVisibleItemPosition <= CollectionsKt__CollectionsKt.getLastIndex(liveSkyLightComponent.j)) {
                LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                int size = ((ArrayList) liveSkyLightComponent.j).size();
                HashMap map = new HashMap();
                map.put("module_name", "live_cover");
                map.put("total_tab_order", String.valueOf(size));
                map.put("max_tab_order", String.valueOf(iFindLastVisibleItemPosition));
                LiveChannelLogger.LJIIJJI("livesdk_tab_cross_slide", map);
            }
            LiveSkylightLiveStateHelper liveSkylightLiveStateHelperLJIJ = ((LiveSkyLightComponent) aSListenerS13S0100000_22.l0).LJIJ();
            if (liveSkylightLiveStateHelperLJIJ != null) {
                liveSkylightLiveStateHelperLJIJ.LJ();
                liveSkylightLiveStateHelperLJIJ.LIZLLL();
                liveSkylightLiveStateHelperLJIJ.LIZJ();
                C932530aGW.LIZIZ(liveSkylightLiveStateHelperLJIJ.LIZIZ, "start probe on ScrollStop");
            }
        }
    }

    public static final void onScrollStateChanged$3(ASListenerS13S0100000_22 aSListenerS13S0100000_22, RecyclerView recyclerView, int i) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZ;
        MutableLiveData<Boolean> mutableLiveData;
        int iFindLastVisibleItemPosition;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        InterfaceC932060aFl interfaceC932060aFl = ((LiveChannelMultiTabView) aSListenerS13S0100000_22.l0).h;
        if (interfaceC932060aFl != null) {
            interfaceC932060aFl.onScrollStateChanged(i);
        }
        if (i == 0) {
            LiveChannelMultiTabView liveChannelMultiTabView = (LiveChannelMultiTabView) aSListenerS13S0100000_22.l0;
            LiveTabCommonLayoutManager liveTabCommonLayoutManager = liveChannelMultiTabView.d;
            if (liveTabCommonLayoutManager != null && (iFindLastVisibleItemPosition = liveTabCommonLayoutManager.findLastVisibleItemPosition()) != -1 && iFindLastVisibleItemPosition <= CollectionsKt__CollectionsKt.getLastIndex(liveChannelMultiTabView.e)) {
                LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
                int size = ((ArrayList) liveChannelMultiTabView.e).size();
                HashMap map = new HashMap();
                map.put("module_name", "tab");
                map.put("max_tab_order", String.valueOf(iFindLastVisibleItemPosition));
                map.put("total_tab_order", String.valueOf(size));
                LiveChannelLogger.LJIIJJI("livesdk_tab_cross_slide", map);
            }
            InterfaceC931920aFX interfaceC931920aFX = ((LiveChannelMultiTabView) aSListenerS13S0100000_22.l0).f;
            if (interfaceC931920aFX != null && (liveTabFeedCommonViewModelLIZ = interfaceC931920aFX.LIZ()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZ.f13754t) != null) {
                mutableLiveData.setValue(Boolean.TRUE);
            }
        }
    }

    public static final void onScrolled$0(ASListenerS13S0100000_22 aSListenerS13S0100000_22, RecyclerView recyclerView, int i, int i2) {
        LinearLayoutManager linearLayoutManager;
        int itemCount;
        AppointmentFetchModel appointmentFetchModel;
        FeedExtra feedExtra;
        long j;
        Observable<C288390BBy<FeedItem, FeedExtra>> observableSubscribeOn;
        Observable<C288390BBy<FeedItem, FeedExtra>> observableObserveOn;
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i, i2);
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
            RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
            int i3 = 0;
            if (layoutManager2 != null) {
                itemCount = layoutManager2.getItemCount();
            } else {
                itemCount = 0;
            }
            if (itemCount - iFindLastVisibleItemPosition < 2 && (feedExtra = (appointmentFetchModel = (AppointmentFetchModel) aSListenerS13S0100000_22.l0).e) != null && feedExtra.hasMore) {
                AbstractC940920aU3 value = appointmentFetchModel.f.getValue();
                C940970aU8 c940970aU8 = new AbstractC940920aU3() { // from class: X.0aU8
                };
                if (!Intrinsics.areEqual(value, c940970aU8)) {
                    appointmentFetchModel.f.postValue(c940970aU8);
                    LiveAppointmentApi.LIZ.getClass();
                    LiveAppointmentApi liveAppointmentApiLIZ = C940490aTM.LIZ();
                    long jLongValue = ((Number) appointmentFetchModel.d.getValue()).longValue();
                    FeedExtra feedExtra2 = appointmentFetchModel.e;
                    if (feedExtra2 != null) {
                        j = feedExtra2.f5560m;
                        i3 = feedExtra2.n;
                    } else {
                        j = 0;
                    }
                    Observable<C288390BBy<FeedItem, FeedExtra>> appointment = liveAppointmentApiLIZ.getAppointment(jLongValue, j, i3, "aweme_video_feed_label");
                    if (appointment != null && (observableSubscribeOn = appointment.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(appointmentFetchModel, 333), 128), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(appointmentFetchModel, 334), 128))) != null) {
                        ((CompositeDisposable) appointmentFetchModel.g.getValue()).add(disposableSubscribe);
                    }
                }
            }
        }
    }
}
