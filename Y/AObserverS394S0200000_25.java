package Y;

import X.AbstractC21647719h2;
import X.C01Q2;
import X.C1132940fTl;
import X.C1138440fcd;
import X.C1141390fhO;
import X.C1141410fhQ;
import X.C1141450fhU;
import X.C992003nX;
import X.C993203nj;
import androidx.lifecycle.Observer;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster_api.share_fission.model.ShareRightButtonData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.share_fission.feed.quick.root.ShareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1;
import com.ss.android.ugc.aweme.share_fission.push.ShareFissionInnerFeedLocalPush;
import com.ss.android.ugc.aweme.share_fission.view_model.ShareFissionFeedVM;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public class AObserverS394S0200000_25 implements Observer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObserverS394S0200000_25 aObserverS394S0200000_25, Object obj) {
        String pagerNameByIndex = ((AbstractC21647719h2) aObserverS394S0200000_25.l0).getPagerNameByIndex(((Number) obj).intValue());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageName=");
        sb.append(pagerNameByIndex);
        ALog.d("BubbleUtils", StringBuilderCache.release(sb));
        if (!Intrinsics.areEqual("page_feed", pagerNameByIndex)) {
            C1138440fcd c1138440fcd = C1138440fcd.LIZ;
            DuxPopover duxPopover = (DuxPopover) aObserverS394S0200000_25.l1;
            c1138440fcd.getClass();
            C1138440fcd.LIZIZ(duxPopover);
        }
    }

    public static final void onChanged$0(AObserverS394S0200000_25 aObserverS394S0200000_25, Object obj) {
        ArrayList arrayList;
        QLiveData<ShareRightButtonData> qLiveData;
        List<C01Q2> listLIZIZ;
        String strRelease;
        ShareRightButtonData value;
        QLiveData<ShareRightButtonData> qLiveData2;
        ShareRightButtonData.IconType iconType;
        QLiveData<ShareRightButtonData> qLiveData3;
        Integer numLIZ;
        C1141390fhO it = (C1141390fhO) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIL()) {
            C1141410fhQ c1141410fhQLJII = it.LJII();
            if (c1141410fhQLJII != null && Intrinsics.areEqual(c1141410fhQLJII.LJ(), Boolean.TRUE) && (numLIZ = it.LJII().LIZ()) != null && numLIZ.intValue() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(numLIZ.intValue() / 100.0f);
                sb.append((char) 20803);
                strRelease = StringBuilderCache.release(sb);
            } else {
                strRelease = "现金";
            }
            ShareFissionFeedVM shareFissionFeedVMLIZ = ((C992003nX) aObserverS394S0200000_25.l0).LIZ();
            if (shareFissionFeedVMLIZ != null && (qLiveData3 = shareFissionFeedVMLIZ.k) != null) {
                value = qLiveData3.getValue();
            } else {
                value = null;
            }
            ShareFissionFeedVM shareFissionFeedVMLIZ2 = ((C992003nX) aObserverS394S0200000_25.l0).LIZ();
            if (shareFissionFeedVMLIZ2 != null && (qLiveData2 = shareFissionFeedVMLIZ2.k) != null) {
                CharSequence charSequenceLIZ = UIExtKt.LIZ(1.0f, CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl(strRelease, "#D06812", false, null, 10.0f, null)));
                boolean z = !it.LJIIJJI();
                if (value == null || (iconType = value.LIZJ) == null) {
                    iconType = ShareRightButtonData.IconType.SHARE_ICON;
                }
                qLiveData2.setValue(new ShareRightButtonData(charSequenceLIZ, z, iconType));
            }
            C1141450fhU c1141450fhU = (C1141450fhU) aObserverS394S0200000_25.l1;
            if (c1141450fhU.c == null) {
                Observable<Long> observableInterval = Observable.interval(5000L, TimeUnit.MILLISECONDS);
                final ShareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1 shareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1 = (ShareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1) new Function1<Long, Boolean>() { // from class: com.ss.android.ugc.aweme.share_fission.feed.quick.root.ShareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Boolean invoke(Long l) {
                        Long it2 = l;
                        Intrinsics.checkNotNullParameter(it2, "it");
                        return Boolean.valueOf(!AppMonitor.INSTANCE.isAppBackground());
                    }
                };
                c1141450fhU.c = observableInterval.filter(new Predicate(shareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1) { // from class: X.0fhT
                    public final /* synthetic */ Function1 a;

                    {
                        Intrinsics.checkNotNullParameter(shareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1, "function");
                        this.a = shareFissionFeedRootPresenter$tryDispatchRightButtonSwitchData$1;
                    }

                    @Override // io.reactivex.functions.Predicate
                    public final /* synthetic */ boolean test(Object obj2) {
                        return ((Boolean) this.a.invoke(obj2)).booleanValue();
                    }
                }).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(c1141450fhU, 184), 108), new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(c1141450fhU, 185), 108));
            }
            arrayList = null;
        } else {
            ShareFissionFeedVM shareFissionFeedVMLIZ3 = ((C992003nX) aObserverS394S0200000_25.l0).LIZ();
            if (shareFissionFeedVMLIZ3 != null && (qLiveData = shareFissionFeedVMLIZ3.k) != null) {
                qLiveData.setValue(new ShareRightButtonData(UIExtKt.LIZ(1.0f, CollectionsKt__CollectionsJVMKt.listOf(new C1132940fTl("现金", "#D06812", false, null, 10.0f, null))), false, ShareRightButtonData.IconType.SHARE_ICON));
            }
            C1141450fhU c1141450fhU2 = (C1141450fhU) aObserverS394S0200000_25.l1;
            Disposable disposable = c1141450fhU2.c;
            if (disposable != null) {
                disposable.dispose();
            }
            arrayList = null;
            c1141450fhU2.c = null;
        }
        C993203nj c993203njLIZJ = it.LIZJ();
        if (c993203njLIZJ != null && (listLIZIZ = c993203njLIZJ.LIZIZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLIZIZ, 10));
            for (C01Q2 c01q2 : listLIZIZ) {
                arrayList.add(new C1132940fTl(c01q2.LIZ(), c01q2.LIZIZ(), false, null, 13.0f, null));
            }
        }
        if (it.LJIIL() && arrayList != null && !arrayList.isEmpty() && it.LIZJ().LIZ() != null && it.LIZJ().LIZ().intValue() > 0) {
            ShareFissionInnerFeedLocalPush.LIZ(UIExtKt.LIZ(1.0f, arrayList));
        }
    }

    public AObserverS394S0200000_25(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
