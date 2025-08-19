package X;

import Y.AObjectS154S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Rip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public class C707800Rip extends BaseStickerListViewModel {

    /* renamed from: m, reason: collision with root package name */
    public final LifecycleOwner f2094m;
    public final boolean n;
    public final AObjectS154S0100000_16 o;

    public Map<String, String> cl1() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final LifecycleOwner getLifecycleOwner() {
        return this.f2094m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void bl1(List<? extends Effect> effectList) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        ((InterfaceC709010Rkm) this.l.getValue()).LIZ(0, effectList);
        getListDataInternal().setValue(effectList);
    }

    public void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (StringsKt__StringsKt.isBlank(categoryKey)) {
            return;
        }
        getStickerDataManager().LJJIJIIJIL().LJIIIZ().LJIJJ(cl1(), categoryKey, true, false).observe(this.f2094m, this.o);
    }

    public void handleLoadResult(LiveDataWrapper<CategoryEffectModel> wrapper) {
        List<Effect> effects;
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        LiveDataWrapper.STATUS status = wrapper.LIZIZ;
        if (status != null) {
            int i = C414470G6w.LIZ[status.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        CategoryEffectModel categoryEffectModel = wrapper.LIZ;
                        ArrayList arrayList = null;
                        if (categoryEffectModel != null) {
                            effects = categoryEffectModel.getEffects();
                        } else {
                            effects = null;
                        }
                        if (this.n) {
                            if (effects != null) {
                                arrayList = new ArrayList();
                                for (Object obj : effects) {
                                    if (!((Effect) obj).isBusiness()) {
                                        arrayList.add(obj);
                                    }
                                }
                            }
                            effects = arrayList;
                        }
                        if (categoryEffectModel != null && effects != null && !effects.isEmpty()) {
                            this.i.setValue(CommonUiState.NONE);
                            bl1(effects);
                            return;
                        } else {
                            this.i.setValue(CommonUiState.EMPTY);
                            return;
                        }
                    }
                    return;
                }
                this.i.setValue(CommonUiState.ERROR);
                return;
            }
            this.i.setValue(CommonUiState.LOADING);
        }
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public List<Effect> Yk1(C709000Rkl<Effect> request, int i) {
        List<Effect> listLIZLLL;
        Effect effectLIZIZ;
        Intrinsics.checkNotNullParameter(request, "request");
        if (i == 1) {
            List<Effect> value = getListData().getValue();
            if (value != null) {
                effectLIZIZ = C701110RVi.LIZIZ(getStickerDataManager(), value, request.LIZIZ);
            } else {
                effectLIZIZ = null;
            }
            return CollectionsKt__CollectionsJVMKt.listOf(effectLIZIZ);
        }
        List<Effect> value2 = getListData().getValue();
        if (value2 != null && (listLIZLLL = C701110RVi.LIZLLL(getStickerDataManager(), value2, request.LIZIZ, i)) != null) {
            return listLIZLLL;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C707800Rip(LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, InterfaceC708930Rke tagHandler, InterfaceC708950Rkg stickerStatesStore, boolean z, int i) {
        stickerStatesStore = (i & 16) != 0 ? new C0RWJ(stickerDataManager.LJJIJIIJIL().LJIIJ(), 2) : stickerStatesStore;
        z = (i & 32) != 0 ? false : z;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(stickerStatesStore, "stickerStatesStore");
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler, stickerStatesStore);
        this.f2094m = lifecycleOwner;
        this.n = z;
        this.o = new AObjectS154S0100000_16(this, 23);
    }
}
