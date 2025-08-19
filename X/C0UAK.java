package X;

import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.sticker.repository.api.IStickerRepository;
import com.ss.android.ugc.aweme.sticker.slideslip.config.EditInsertPropConfig;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.business.InfiniSlideEffectComponent;
import com.ss.android.ugc.aweme.tools.infini.effect.slide.refactor.fetcher.SlideFetchScene;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0UAK, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0UAK implements C0UAL {
    public final LifecycleOwner LIZ;
    public final C2301191Eva LIZIZ;
    public final InterfaceC700130RRo LIZJ;
    public final Function3<String, Boolean, Boolean, Unit> LIZLLL;
    public final Function2<String, Boolean, Unit> LJ;
    public final Function0<Observer<LiveDataWrapper<CategoryEffectModel>>> LJFF;
    public final Lazy LJI;
    public Map<String, String> LJII;
    public final SlideFetchScene LJIIIIZZ;

    @Override // X.C0UAL
    public final SlideFetchScene getScene() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0UAL
    public final void LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll((Map) this.LJI.getValue());
        if (C422910GbO.LIZ()) {
            linkedHashMap.put("get_collect_status", "true");
        }
        this.LJII = linkedHashMap;
        ToolsLogUtil.i(C1098190eZi.LIZIZ, "edit slide slip fetch default effect list ");
        LIZJ(this, false, 7);
    }

    @Override // X.C0UAL
    public final void LIZIZ(EditInsertPropConfig insertConfig) {
        Intrinsics.checkNotNullParameter(insertConfig, "insertConfig");
    }

    public static void LIZJ(C0UAK c0uak, boolean z, int i) {
        String enterMethod;
        String first;
        IStickerRepository iStickerRepositoryLJJIJIIJIL;
        C0G6E c0g6eLJIIIZ;
        MutableLiveData mutableLiveDataLJIJJ = null;
        if ((i & 1) != 0) {
            enterMethod = "";
        } else {
            enterMethod = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        c0uak.getClass();
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        c0uak.LIZLLL.invoke(enterMethod, Boolean.valueOf(z), false);
        String strInvoke = c0uak.LIZIZ.LIZ.LJI.invoke();
        if (strInvoke != null && !StringsKt__StringsKt.isBlank(strInvoke)) {
            first = c0uak.LIZIZ.LIZ.LJI.invoke();
            Intrinsics.checkNotNull(first);
        } else {
            first = c0uak.LIZIZ.LIZ.LJIIIIZZ.invoke().getFirst();
        }
        String category = first;
        Map<String, String> map = c0uak.LJII;
        Intrinsics.checkNotNullParameter(category, "category");
        InterfaceC700130RRo interfaceC700130RRo = c0uak.LIZJ;
        if (interfaceC700130RRo != null && (iStickerRepositoryLJJIJIIJIL = interfaceC700130RRo.LJJIJIIJIL()) != null && (c0g6eLJIIIZ = iStickerRepositoryLJJIJIIJIL.LJIIIZ()) != null) {
            mutableLiveDataLJIJJ = c0g6eLJIIIZ.LJIJJ(map, category, true, false);
        }
        Observer<LiveDataWrapper<CategoryEffectModel>> observerInvoke = c0uak.LJFF.invoke();
        if (observerInvoke != null && mutableLiveDataLJIJJ != null) {
            mutableLiveDataLJIJJ.removeObserver(observerInvoke);
            mutableLiveDataLJIJJ.observe(c0uak.LIZ, observerInvoke);
        }
        c0uak.LJ.invoke(enterMethod, false);
    }

    public C0UAK(InfiniSlideEffectComponent lifecycleOwner, C2301191Eva slideConfig, InterfaceC700130RRo stickerDataManager, Function3 changeStateView, Function2 changeSlideData, Function0 hotObserver) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(slideConfig, "slideConfig");
        Intrinsics.checkNotNullParameter(stickerDataManager, "stickerDataManager");
        Intrinsics.checkNotNullParameter(changeStateView, "changeStateView");
        Intrinsics.checkNotNullParameter(changeSlideData, "changeSlideData");
        Intrinsics.checkNotNullParameter(hotObserver, "hotObserver");
        this.LIZ = lifecycleOwner;
        this.LIZIZ = slideConfig;
        this.LIZJ = stickerDataManager;
        this.LIZLLL = changeStateView;
        this.LJ = changeSlideData;
        this.LJFF = hotObserver;
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(611));
        this.LJIIIIZZ = SlideFetchScene.FETCH_DATA_LIST;
    }
}
