package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.adapter.CategoryStickerAdapter;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteStickerListViewModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0xRM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1823370xRM extends FavoriteFragment {
    public static final /* synthetic */ int B = 0;
    public C0G7D A;

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/gamora/recorder/sticker/favorite/FavoriteFragmentImpl";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.AbstractStickerFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "FavoriteFragmentImpl";
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteFragment, com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final InterfaceC1825220xUL<Effect> HV() {
        final InterfaceC700130RRo stickerDataManager = getStickerDataManager();
        final InterfaceC691960QyN clickController = getClickController();
        final InterfaceC708930Rke tagHandler = getTagHandler();
        final C0G7B c0g7b = new C0G7B(this, this.A, getStickerDataManager());
        return new FavoriteStickerListViewModel(this, stickerDataManager, clickController, tagHandler, c0g7b) { // from class: X.0Ris
            public final C0G8D p;

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.FavoriteStickerListViewModel, X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                super.onStateChanged(lifecycleOwner, event);
            }

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
            public final InterfaceC709010Rkm<Effect> Zk1() {
                return new C0G7A();
            }

            @Override // X.C707800Rip, X.InterfaceC1825220xUL
            public final void loadData(String categoryKey) {
                Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
                if (StringsKt__StringsKt.isBlank(categoryKey)) {
                    return;
                }
                this.p.loadData(categoryKey).observe(getLifecycleOwner(), this.o);
            }

            @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
            public final boolean isCurrentEffectInUse(Effect effect, boolean z) {
                Intrinsics.checkNotNullParameter(effect, "effect");
                String strLIZJ = null;
                if (!z) {
                    if (C701110RVi.LJII(getStickerDataManager(), effect)) {
                        String strLIZJ2 = C425010Gem.LIZJ(effect);
                        Effect currentEffect = getStickerDataManager().getCurrentEffect();
                        if (currentEffect != null) {
                            strLIZJ = C425010Gem.LIZJ(currentEffect);
                        }
                        if (Intrinsics.areEqual(strLIZJ2, strLIZJ)) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                if (C701110RVi.LJI(getStickerDataManager(), effect)) {
                    String strLIZJ3 = C425010Gem.LIZJ(effect);
                    Effect currentEffect2 = getStickerDataManager().getCurrentEffect();
                    if (currentEffect2 != null) {
                        strLIZJ = C425010Gem.LIZJ(currentEffect2);
                    }
                    if (Intrinsics.areEqual(strLIZJ3, strLIZJ)) {
                        return true;
                    }
                    return false;
                }
                return false;
            }

            @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
            public final List<Effect> Yk1(C709000Rkl<Effect> request, int i) {
                String id;
                String id2;
                Intrinsics.checkNotNullParameter(request, "request");
                Effect effectLIZIZ = null;
                if (i == 1) {
                    List<Effect> value = getListData().getValue();
                    if (value != null) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : value) {
                            Effect effect = (Effect) obj;
                            if (effect == null || (id2 = effect.getId()) == null || !StringsKt__StringsKt.contains$default((CharSequence) id2, (CharSequence) MiPushMessage.KEY_TITLE, false, 2, (Object) null)) {
                                arrayList.add(obj);
                            }
                        }
                        effectLIZIZ = C701110RVi.LIZIZ(getStickerDataManager(), arrayList, request.LIZIZ);
                    }
                    return CollectionsKt__CollectionsJVMKt.listOf(effectLIZIZ);
                }
                List<Effect> value2 = getListData().getValue();
                if (value2 != null) {
                    ArrayList arrayList2 = new ArrayList();
                    for (Object obj2 : value2) {
                        Effect effect2 = (Effect) obj2;
                        if (effect2 == null || (id = effect2.getId()) == null || !StringsKt__StringsKt.contains$default((CharSequence) id, (CharSequence) MiPushMessage.KEY_TITLE, false, 2, (Object) null)) {
                            arrayList2.add(obj2);
                        }
                    }
                    List<Effect> listLIZLLL = C701110RVi.LIZLLL(getStickerDataManager(), arrayList2, request.LIZIZ, i);
                    if (listLIZLLL != null) {
                        return listLIZLLL;
                    }
                }
                return CollectionsKt__CollectionsKt.emptyList();
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this, stickerDataManager, clickController, tagHandler);
                Intrinsics.checkNotNullParameter(this, "lifecycleOwner");
                Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
                Intrinsics.checkNotNullParameter(clickController, "clickController");
                Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
                Intrinsics.checkNotNullParameter(c0g7b, "categoryExtStickerRefactor");
                this.p = c0g7b;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.pager.pages.StickerCategoryFragment
    public final CategoryStickerAdapter IV() {
        InterfaceC700130RRo stickerDataManager = getStickerDataManager();
        InterfaceC708930Rke tagHandler = getTagHandler();
        InterfaceC1825220xUL<Effect> listViewModel = getListViewModel();
        C1825290xUS c1825290xUS = getRequiredDependency().LJFF;
        InterfaceC700110RRm interfaceC700110RRm = getOptionalDependency().LIZJ;
        getOptionalDependency().getClass();
        return new C1824910xTq(stickerDataManager, tagHandler, listViewModel, c1825290xUS, interfaceC700110RRm, getOptionalDependency(), getCurEffectCategory(), getPosition());
    }
}
