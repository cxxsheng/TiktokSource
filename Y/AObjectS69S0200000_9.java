package Y;

import X.C0G5H;
import X.C0G6Q;
import X.C0G6R;
import X.C414420G6r;
import androidx.lifecycle.LiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.DetailViewModel;
import com.ss.android.ugc.aweme.tools.cutsamemv.detail.MvDetailItemFragment;
import com.ss.android.ugc.aweme.tools.cutsamemv.model.NewMvItem;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import com.ss.android.ugc.effectmanager.effect.model.PanelInfoModel;
import io.reactivex.ObservableEmitter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class AObjectS69S0200000_9 implements Observer {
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
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
        }
    }

    public static final void onChanged$0(AObjectS69S0200000_9 aObjectS69S0200000_9, Object obj) {
        ((Observer) aObjectS69S0200000_9.l0).onChanged(obj);
        if (obj != null) {
            ((LiveData) aObjectS69S0200000_9.l1).removeObserver(aObjectS69S0200000_9);
        }
    }

    public static final void onChanged$2(AObjectS69S0200000_9 aObjectS69S0200000_9, Object obj) {
        NewMvItem newMvItem = (NewMvItem) obj;
        NewMvItem newMvItem2 = ((MvDetailItemFragment) aObjectS69S0200000_9.l0).c;
        if (newMvItem2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("data");
            newMvItem2 = null;
        }
        if (Intrinsics.areEqual(newMvItem2, newMvItem)) {
            MvDetailItemFragment mvDetailItemFragment = (MvDetailItemFragment) aObjectS69S0200000_9.l0;
            mvDetailItemFragment.D = true;
            ThreadExtensionKt.LIZLLL(100L, new ALambdaS840S0100000_9(mvDetailItemFragment, 269));
            CreativeMonitorExperiment.LJII("favourite_icon_show", new ALambdaS232S0300000_9((MvDetailItemFragment) aObjectS69S0200000_9.l0, newMvItem, (DetailViewModel) aObjectS69S0200000_9.l1, 56));
        }
    }

    public static final void onChanged$1(AObjectS69S0200000_9 aObjectS69S0200000_9, Object obj) {
        Integer num = (Integer) obj;
        if (num != null) {
            if (num.intValue() == 1) {
                ((C0G5H) aObjectS69S0200000_9.l0).onLoading();
            } else if (num.intValue() == 3) {
                ((C0G5H) aObjectS69S0200000_9.l0).LIZ((List) ((C414420G6r) aObjectS69S0200000_9.l1).d.getValue(), ((C414420G6r) aObjectS69S0200000_9.l1).e);
            } else {
                if (num.intValue() != 2) {
                    return;
                }
                ((C0G5H) aObjectS69S0200000_9.l0).onError(((C414420G6r) aObjectS69S0200000_9.l1).f);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$3(AObjectS69S0200000_9 aObjectS69S0200000_9, Object obj) {
        LiveDataWrapper.STATUS status;
        List<Effect> listEmptyList;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && (status = liveDataWrapper.LIZIZ) != null) {
            int i = C0G6Q.LIZ[status.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Throwable runtimeException = liveDataWrapper.LIZLLL;
                    if (runtimeException == null) {
                        runtimeException = new RuntimeException("error not defined for categoryEffectList");
                    }
                    ((ObservableEmitter) aObjectS69S0200000_9.l0).tryOnError(runtimeException);
                    ((LiveData) aObjectS69S0200000_9.l1).removeObserver(aObjectS69S0200000_9);
                    return;
                }
                return;
            }
            CategoryEffectModel categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ;
            if (categoryEffectModel == null || (listEmptyList = categoryEffectModel.getEffects()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ((ObservableEmitter) aObjectS69S0200000_9.l0).onNext(listEmptyList);
            ((LiveData) aObjectS69S0200000_9.l1).removeObserver(aObjectS69S0200000_9);
            ((ObservableEmitter) aObjectS69S0200000_9.l0).onComplete();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$4(AObjectS69S0200000_9 aObjectS69S0200000_9, Object obj) {
        LiveDataWrapper.STATUS status;
        List<EffectCategoryModel> categoryList;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        if (liveDataWrapper != null && (status = liveDataWrapper.LIZIZ) != null) {
            int i = C0G6R.LIZ[status.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    Throwable runtimeException = liveDataWrapper.LIZLLL;
                    if (runtimeException == null) {
                        runtimeException = new RuntimeException("error not defined for panelInfo");
                    }
                    ((ObservableEmitter) aObjectS69S0200000_9.l0).tryOnError(runtimeException);
                    ((LiveData) aObjectS69S0200000_9.l1).removeObserver(aObjectS69S0200000_9);
                    return;
                }
                return;
            }
            PanelInfoModel panelInfoModel = (PanelInfoModel) liveDataWrapper.LIZ;
            if (panelInfoModel != null && (categoryList = panelInfoModel.getCategoryList()) != null && !categoryList.isEmpty()) {
                List listDrop = CollectionsKt___CollectionsKt.drop(categoryList, 1);
                if (!(listDrop instanceof Collection) || !listDrop.isEmpty()) {
                    Iterator it = listDrop.iterator();
                    while (it.hasNext()) {
                        String key = ((EffectCategoryModel) it.next()).getKey();
                        if (key == null || key.length() == 0) {
                            ((LiveData) aObjectS69S0200000_9.l1).removeObserver(aObjectS69S0200000_9);
                            ((ObservableEmitter) aObjectS69S0200000_9.l0).onComplete();
                            return;
                        }
                    }
                }
                ObservableEmitter observableEmitter = (ObservableEmitter) aObjectS69S0200000_9.l0;
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listDrop, 10));
                Iterator it2 = listDrop.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((EffectCategoryModel) it2.next()).getKey());
                }
                observableEmitter.onNext(arrayList);
                ((LiveData) aObjectS69S0200000_9.l1).removeObserver(aObjectS69S0200000_9);
                ((ObservableEmitter) aObjectS69S0200000_9.l0).onComplete();
                return;
            }
            ((LiveData) aObjectS69S0200000_9.l1).removeObserver(aObjectS69S0200000_9);
            ((ObservableEmitter) aObjectS69S0200000_9.l0).onComplete();
        }
    }

    public AObjectS69S0200000_9(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj2;
        this.l1 = obj;
    }
}
