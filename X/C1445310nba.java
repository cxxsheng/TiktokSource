package X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445310nba {
    public final Context LIZ;
    public final Widget LIZIZ;
    public final CategoryScene LIZJ;
    public final Lazy LIZLLL;
    public final C1445320nbb LJ;

    public final PreviewCategoryViewModel LIZIZ() {
        return (PreviewCategoryViewModel) this.LIZLLL.getValue();
    }

    public final void LIZ(CategoryScene categoryScene) {
        Observable<C941030aUE<List<CategoryNode>>> observableObserveOn;
        InterfaceC918970Zue interfaceC918970Zue;
        if (categoryScene != this.LIZJ) {
            return;
        }
        Context context = this.LIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        if (!NetworkUtils.isNetworkAvailable(context)) {
            return;
        }
        C1445410nbk.LIZJ().LIZ().getClass();
        Observable<C941030aUE<List<CategoryNode>>> allCategory = C1420870myA.LIZ().getAllCategory(3);
        if (allCategory != null && (observableObserveOn = allCategory.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(this.LIZIZ))) != null) {
            interfaceC918970Zue.subscribe(this.LJ);
        }
    }

    public final void LIZJ(CategoryNode categoryNode) {
        List listEmptyList;
        if (categoryNode != null) {
            listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(categoryNode);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        List list = (List) ((LiveData) LIZIZ().k.getValue()).getValue();
        if (list != null) {
            listEmptyList = list;
        }
        if (!listEmptyList.isEmpty()) {
            CategoryNode categoryNode2 = (CategoryNode) listEmptyList.get(0);
            if (categoryNode2.isOtherCategory) {
                return;
            }
            LIZIZ().cl1().setValue(Boolean.FALSE);
            LIZIZ().al1().postValue(categoryNode2);
        }
    }

    public final void LIZLLL(CategoryNode categoryNode) {
        Intrinsics.checkNotNullParameter(categoryNode, "categoryNode");
        List<CategoryNode> list = (List) ((LiveData) LIZIZ().k.getValue()).getValue();
        ArrayList arrayList = new ArrayList();
        arrayList.add(categoryNode);
        int i = !categoryNode.isOtherCategory ? 1 : 0;
        if (list != null) {
            for (CategoryNode categoryNode2 : list) {
                if (!Intrinsics.areEqual(categoryNode2.categoryId, categoryNode.categoryId)) {
                    arrayList.add(categoryNode2);
                    if (!categoryNode2.isOtherCategory) {
                        i++;
                    }
                    if (i >= 2) {
                        break;
                    }
                }
            }
        }
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_BROADCAST_VIDEO_CATEGORY;
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), arrayList);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, json);
        ((LiveData) LIZIZ().k.getValue()).postValue(arrayList);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nbb] */
    public C1445310nba(Context context, LiveWidget widget, CategoryScene mCategoryScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(mCategoryScene, "mCategoryScene");
        this.LIZ = context;
        this.LIZIZ = widget;
        this.LIZJ = mCategoryScene;
        this.LIZLLL = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 102));
        this.LJ = new LiveEmptyObserver<C941030aUE<List<? extends CategoryNode>>>() { // from class: X.0nbb
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                HashMap<CategoryScene, List<CategoryNode>> value = this.a.LIZIZ().Yk1().getValue();
                if (value != null) {
                    value.put(this.a.LIZJ, null);
                }
                this.a.LIZIZ().Yk1().postValue(value);
                ALogger.stacktrace(6, "NewStartLiveFragmentTag", e.getStackTrace());
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onNext(Object obj) {
                C1430760nE7 t2 = (C1430760nE7) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                T t3 = t2.data;
                if (t3 != 0) {
                    C1445310nba c1445310nba = this.a;
                    HashMap value = c1445310nba.LIZIZ().Yk1().getValue();
                    if (value != null) {
                        value.put(c1445310nba.LIZJ, t3);
                    }
                    c1445310nba.LIZIZ().Yk1().postValue(value);
                }
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.SingleObserver
            public final void onSuccess(Object obj) {
                C1430760nE7 t2 = (C1430760nE7) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                T t3 = t2.data;
                if (t3 != 0) {
                    C1445310nba c1445310nba = this.a;
                    HashMap value = c1445310nba.LIZIZ().Yk1().getValue();
                    if (value != null) {
                        value.put(c1445310nba.LIZJ, t3);
                    }
                    c1445310nba.LIZIZ().Yk1().postValue(value);
                }
            }
        };
    }
}
