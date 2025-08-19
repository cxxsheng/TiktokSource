package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rbc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703330Rbc extends C707800Rip implements C0RWE {
    @Override // X.C707800Rip, X.InterfaceC1825220xUL
    public final void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
    }

    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.C0RWE
    public final void w20(Effect effect) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        List<String> children = effect.getChildren();
        if (children != null && !children.isEmpty()) {
            this.i.setValue(CommonUiState.NONE);
            Map<String, Effect> mapLIZLLL = getStickerDataManager().LJJIJIIJIL().LJIIIZ().LIZLLL();
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = children.iterator();
            while (it.hasNext()) {
                Effect effect2 = mapLIZLLL.get(it.next());
                if (effect2 != null) {
                    arrayList.add(effect2);
                }
            }
            bl1(arrayList);
            return;
        }
        this.i.setValue(CommonUiState.EMPTY);
        getListDataInternal().setValue(CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final boolean isCurrentEffectInUse(Effect effect, boolean z) {
        Intrinsics.checkNotNullParameter(effect, "effect");
        if (!z) {
            return C701110RVi.LJII(getStickerDataManager(), effect);
        }
        return C701110RVi.LJI(getStickerDataManager(), effect);
    }

    @Override // X.C707800Rip, com.ss.android.ugc.aweme.sticker.view.internal.viewmodels.BaseStickerListViewModel
    public final List<Effect> Yk1(C709000Rkl<Effect> request, int i) {
        Intrinsics.checkNotNullParameter(request, "request");
        int i2 = 0;
        if (i == 1) {
            List<Effect> value = getListData().getValue();
            Effect effect = null;
            if (value != null) {
                InterfaceC700130RRo stickerDataManager = getStickerDataManager();
                int i3 = request.LIZIZ;
                Intrinsics.checkNotNullParameter(stickerDataManager, "<this>");
                if (value.size() >= i3) {
                    if (i3 >= 0) {
                        i2 = i3;
                    }
                    int i4 = i2 + 1;
                    int size = value.size();
                    while (true) {
                        if (i4 >= size) {
                            break;
                        }
                        if (C701110RVi.LJIIIIZZ(stickerDataManager, value.get(i4))) {
                            effect = value.get(i4);
                            break;
                        }
                        i4++;
                    }
                }
            }
            return CollectionsKt__CollectionsJVMKt.listOf(effect);
        }
        List<Effect> value2 = getListData().getValue();
        if (value2 != null) {
            InterfaceC700130RRo stickerDataManager2 = getStickerDataManager();
            int i5 = request.LIZIZ;
            Intrinsics.checkNotNullParameter(stickerDataManager2, "<this>");
            if (value2.size() < i5 || i <= 0) {
                List<Effect> listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                if (listEmptyList != null) {
                    return listEmptyList;
                }
            } else {
                ArrayList arrayList = new ArrayList();
                if (i5 >= 0) {
                    i2 = i5;
                }
                int size2 = value2.size();
                for (int i6 = i2 + 1; i6 < size2; i6++) {
                    if (C701110RVi.LJIIIIZZ(stickerDataManager2, value2.get(i6))) {
                        arrayList.add(value2.get(i6));
                        if (arrayList.size() == i) {
                            return arrayList;
                        }
                    }
                }
                return arrayList;
            }
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C703330Rbc(LifecycleOwner lifecycleOwner, InterfaceC700130RRo stickerDataManager, InterfaceC691960QyN clickController, C1370200leR tagHandler, C0RWJ stickerStatesStore) {
        super(lifecycleOwner, stickerDataManager, clickController, tagHandler, stickerStatesStore, false, 32);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(clickController, "clickController");
        Intrinsics.checkNotNullParameter(tagHandler, "tagHandler");
        Intrinsics.checkNotNullParameter(stickerStatesStore, "stickerStatesStore");
    }
}
