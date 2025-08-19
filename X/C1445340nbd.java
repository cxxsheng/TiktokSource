package X;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryViewModel;
import com.bytedance.android.live.broadcast.category.viewmodel.PreviewGameCategoryWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_SCREEN_RECORD_MINIGAME_CATEGORY_ID;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nbd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445340nbd {
    public static final /* synthetic */ int LJFF = 0;
    public final Context LIZ;
    public final Widget LIZIZ;
    public final CategoryScene LIZJ;
    public final Lazy LIZLLL;
    public final C1445350nbe LJ;

    public final PreviewCategoryViewModel LIZLLL() {
        return (PreviewCategoryViewModel) this.LIZLLL.getValue();
    }

    public final void LIZIZ(CategoryScene categoryScene) {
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
        CategoryScene categoryScene2 = CategoryScene.VIDEO;
        InterfaceC1444590naQ interfaceC1444590naQ = (InterfaceC1444590naQ) C1445410nbk.LIZJ().LIZIZ().LIZ(InterfaceC1444590naQ.class);
        if (interfaceC1444590naQ != null) {
            interfaceC1444590naQ.LIZIZ();
        }
        C1445410nbk.LIZJ().LIZ().getClass();
        Observable<C941030aUE<List<CategoryNode>>> allCategory = C1420870myA.LIZ().getAllCategory(2);
        if (allCategory != null && (observableObserveOn = allCategory.observeOn(AndroidSchedulers.mainThread())) != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableObserveOn.as(C1634230sWI.LJFF(this.LIZIZ))) != null) {
            interfaceC918970Zue.subscribe(this.LJ);
        }
    }

    public final void LJ(CategoryNode categoryNode) {
        List<CategoryNode> listEmptyList;
        if (categoryNode != null && categoryNode.categoryId != null) {
            listEmptyList = CollectionsKt__CollectionsJVMKt.listOf(categoryNode);
        } else {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        CategoryNode categoryNodeDefaultNode = CategoryNode.defaultNode();
        Intrinsics.checkNotNullExpressionValue(categoryNodeDefaultNode, "defaultNode(...)");
        arrayList.add(categoryNodeDefaultNode);
        if ((!C1445370nbg.LIZ.getValue().booleanValue() || !(!listEmptyList.isEmpty())) && (listEmptyList = LIZLLL().Zk1().getValue()) == null) {
            listEmptyList = arrayList;
        }
        if (!listEmptyList.isEmpty()) {
            CategoryNode categoryNode2 = listEmptyList.get(0);
            if (categoryNode2.isOtherCategory && C079A.LIZ()) {
                return;
            }
            LIZLLL().cl1().setValue(Boolean.FALSE);
            LIZLLL().bl1().postValue(categoryNode2);
        }
    }

    public final void LJFF(CategoryNode categoryNode) {
        Intrinsics.checkNotNullParameter(categoryNode, "categoryNode");
        List<CategoryNode> value = LIZLLL().Zk1().getValue();
        ArrayList arrayList = new ArrayList();
        arrayList.add(categoryNode);
        int i = !categoryNode.isOtherCategory ? 1 : 0;
        if (value != null) {
            for (CategoryNode categoryNode2 : value) {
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
        PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_BROADCAST_GAME_CATEGORY;
        String json = GsonProtectorUtils.toJson(GsonHelper.get(), arrayList);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, json);
        LIZLLL().Zk1().postValue(arrayList);
    }

    public static CategoryNode LIZJ(long j, List list) {
        if (j != 0 && list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                CategoryNode categoryNode = (CategoryNode) it.next();
                if (categoryNode.subCategories != null && (!r0.isEmpty())) {
                    CategoryNode categoryNodeLIZJ = LIZJ(j, categoryNode.subCategories);
                    if (categoryNodeLIZJ != null) {
                        return categoryNodeLIZJ;
                    }
                } else {
                    Long l = categoryNode.categoryId;
                    if (l != null && l.longValue() == j) {
                        return categoryNode;
                    }
                }
            }
            return null;
        }
        return null;
    }

    public final void LIZ(HashMap<CategoryScene, List<CategoryNode>> map, Function0<Unit> function0) {
        final List<CategoryNode> list;
        if (map == null || (list = map.get(this.LIZJ)) == null || list.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        CategoryNode categoryNodeDefaultNode = CategoryNode.defaultNode();
        Intrinsics.checkNotNullExpressionValue(categoryNodeDefaultNode, "defaultNode(...)");
        arrayList.add(categoryNodeDefaultNode);
        List<CategoryNode> value = LIZLLL().Zk1().getValue();
        List<CategoryNode> list2 = arrayList;
        if (value != null) {
            list2 = value;
        }
        if (!list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            boolean z = false;
            for (CategoryNode categoryNode : list2) {
                Long l = categoryNode.categoryId;
                if (l != null) {
                    CategoryNode categoryNodeLIZJ = LIZJ(l.longValue(), list);
                    if (categoryNodeLIZJ == null) {
                        categoryNode.isRemoved = true;
                        arrayList2.add(categoryNode);
                    } else {
                        arrayList2.add(categoryNodeLIZJ);
                    }
                    z = true;
                }
            }
            if (z) {
                PluginProperty<String> pluginProperty = LivePluginProperties.LIVE_BROADCAST_GAME_CATEGORY;
                String json = GsonProtectorUtils.toJson(GsonHelper.get(), arrayList2);
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, json);
                LIZLLL().Zk1().postValue(arrayList2);
                Long value2 = LiveConfigSettingKeysCollection$LIVE_SCREEN_RECORD_MINIGAME_CATEGORY_ID.INSTANCE.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                CategoryNode categoryNodeLIZJ2 = LIZJ(value2.longValue(), list);
                if (categoryNodeLIZJ2 != null && (this.LIZIZ instanceof PreviewGameCategoryWidget)) {
                    ((LiveData) LIZLLL().r.getValue()).postValue(categoryNodeLIZJ2);
                } else {
                    LIZLLL().bl1().postValue(arrayList2.get(0));
                }
            }
        }
        if (C079A.LIZ()) {
            List<CategoryNode> list3 = (List) ((LiveData) LIZLLL().i.getValue()).getValue();
            HashMap map2 = new HashMap();
            if (list3 != null) {
                for (CategoryNode categoryNode2 : list3) {
                    map2.put(categoryNode2.categoryId, categoryNode2);
                    for (CategoryNode categoryNode3 : categoryNode2.subCategories) {
                        map2.put(categoryNode3.categoryId, categoryNode3);
                    }
                }
            }
            boolean z2 = false;
            for (CategoryNode categoryNode4 : list) {
                if (map2.isEmpty()) {
                    break;
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator<CategoryNode> it = categoryNode4.subCategories.iterator();
                while (it.hasNext()) {
                    CategoryNode next = it.next();
                    if (map2.get(next.categoryId) == null) {
                        next.isNewCategory = true;
                        categoryNode4.isNewCategory = true;
                        it.remove();
                        arrayList3.add(next);
                        z2 = true;
                    }
                }
                if (!arrayList3.isEmpty()) {
                    categoryNode4.subCategories.addAll(0, arrayList3);
                }
            }
            if (z2 && function0 != null) {
                function0.invoke();
            }
            Single.create(new SingleOnSubscribe() { // from class: X.0nbf
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Object> it2) {
                    Intrinsics.checkNotNullParameter(it2, "it");
                    C1445340nbd c1445340nbd = this.LIZ;
                    List<CategoryNode> list4 = list;
                    c1445340nbd.getClass();
                    PluginProperty<String> pluginProperty2 = LivePluginProperties.LIVE_BROADCAST_GAME_CATEGORY_LOCAL_CACHE;
                    String json2 = GsonProtectorUtils.toJson(GsonHelper.get(), list4);
                    pluginProperty2.getClass();
                    C289910BHu.LJ(pluginProperty2, json2);
                }
            }).subscribeOn(Schedulers.io()).subscribe(new LiveEmptyObserver());
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0nbe] */
    public C1445340nbd(Context context, LiveWidget widget, CategoryScene mCategoryScene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widget, "widget");
        Intrinsics.checkNotNullParameter(mCategoryScene, "mCategoryScene");
        this.LIZ = context;
        this.LIZIZ = widget;
        this.LIZJ = mCategoryScene;
        this.LIZLLL = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 101));
        this.LJ = new LiveEmptyObserver<C941030aUE<List<? extends CategoryNode>>>() { // from class: X.0nbe
            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onError(Throwable e) {
                Intrinsics.checkNotNullParameter(e, "e");
                super.onError(e);
                HashMap<CategoryScene, List<CategoryNode>> value = this.a.LIZLLL().Yk1().getValue();
                if (value != null) {
                    value.put(this.a.LIZJ, null);
                }
                this.a.LIZLLL().Yk1().postValue(value);
                ALogger.stacktrace(6, "NewStartLiveFragmentTag", e.getStackTrace());
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.Observer
            public final void onNext(Object obj) {
                C1430760nE7 t2 = (C1430760nE7) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                T t3 = t2.data;
                if (t3 != 0) {
                    C1445340nbd c1445340nbd = this.a;
                    HashMap value = c1445340nbd.LIZLLL().Yk1().getValue();
                    if (value != null) {
                        value.put(c1445340nbd.LIZJ, t3);
                    }
                    c1445340nbd.LIZLLL().Yk1().postValue(value);
                }
            }

            @Override // com.bytedance.android.livesdk.user.LiveEmptyObserver, io.reactivex.SingleObserver
            public final void onSuccess(Object obj) {
                C1430760nE7 t2 = (C1430760nE7) obj;
                Intrinsics.checkNotNullParameter(t2, "t");
                T t3 = t2.data;
                if (t3 != 0) {
                    C1445340nbd c1445340nbd = this.a;
                    HashMap value = c1445340nbd.LIZLLL().Yk1().getValue();
                    if (value != null) {
                        value.put(c1445340nbd.LIZJ, t3);
                    }
                    c1445340nbd.LIZLLL().Yk1().postValue(value);
                }
            }
        };
    }
}
