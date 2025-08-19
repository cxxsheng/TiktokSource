package Y;

import X.C1FKX;
import X.C2301241Evf;
import X.C707190Rhq;
import X.InterfaceC2334821GKv;
import android.content.Context;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.openplatform.entity.PageInfo;
import com.ss.android.ugc.aweme.openplatform.manager.MetricManager;
import com.ss.android.ugc.aweme.openplatform.manager.StageType;
import com.ss.android.ugc.aweme.openplatform.viewmodel.AuthLevelViewModel;
import com.ss.android.ugc.aweme.sticker.slideslip.BaseStickerSourceManager;
import com.ss.android.ugc.effectmanager.effect.model.CategoryEffectModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AObjectS99S0200000_50 implements Observer {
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
        }
    }

    public static final void onChanged$1(AObjectS99S0200000_50 aObjectS99S0200000_50, Object obj) {
        PageInfo pageInfo = (PageInfo) obj;
        MetricManager metricManagerDl1 = ((AuthLevelViewModel) aObjectS99S0200000_50.l0).dl1();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showAuthPage_");
        sb.append(pageInfo.getLocalAuthLevel());
        metricManagerDl1.LJIILIIL(StringBuilderCache.release(sb), StageType.UI);
        InterfaceC2334821GKv interfaceC2334821GKv = (InterfaceC2334821GKv) aObjectS99S0200000_50.l1;
        Intrinsics.checkNotNull(pageInfo);
        interfaceC2334821GKv.showAuthPage(pageInfo);
    }

    public static final void onChanged$0(AObjectS99S0200000_50 aObjectS99S0200000_50, Object obj) {
        BottomBarConfig bottomBarConfig = (BottomBarConfig) obj;
        if (bottomBarConfig != null) {
            C1FKX c1fkx = (C1FKX) aObjectS99S0200000_50.l0;
            Context context = (Context) aObjectS99S0200000_50.l1;
            c1fkx.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchMixBaseBottomBar.inflateLayout: class=");
            sb.append(c1fkx.getClass().getCanonicalName());
            sb.append(" config=");
            sb.append(bottomBarConfig);
            sb.append(" inited=");
            sb.append(c1fkx.d);
            Log.d("SearchMixBaseBottomBar", StringBuilderCache.release(sb));
            if (!c1fkx.d && c1fkx.LIZJ(bottomBarConfig)) {
                c1fkx.LIZIZ(context);
                c1fkx.d = true;
            }
            if (c1fkx.d) {
                c1fkx.LIZ(bottomBarConfig);
                return;
            }
            return;
        }
        ((C1FKX) aObjectS99S0200000_50.l0).LIZLLL(false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void onChanged$2(AObjectS99S0200000_50 aObjectS99S0200000_50, Object obj) {
        List<Effect> effects;
        LiveDataWrapper liveDataWrapper = (LiveDataWrapper) obj;
        LiveDataWrapper.STATUS status = liveDataWrapper.LIZIZ;
        if (status == LiveDataWrapper.STATUS.SUCCESS) {
            CategoryEffectModel categoryEffectModel = (CategoryEffectModel) liveDataWrapper.LIZ;
            if (categoryEffectModel != null && (effects = categoryEffectModel.getEffects()) != null) {
                BaseStickerSourceManager baseStickerSourceManager = (BaseStickerSourceManager) aObjectS99S0200000_50.l0;
                Pair pair = (Pair) aObjectS99S0200000_50.l1;
                int iLJIIL = baseStickerSourceManager.LJIIL();
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : effects) {
                    if (!baseStickerSourceManager.LJIIIZ((Effect) obj2)) {
                        arrayList.add(obj2);
                    }
                    if (arrayList.size() >= iLJIIL) {
                        break;
                    }
                }
                ((ArrayList) baseStickerSourceManager.LJJIJLIJ).clear();
                List<C2301241Evf> list = baseStickerSourceManager.LJJIJLIJ;
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new C2301241Evf((Effect) it.next(), (String) pair.getSecond()));
                }
                ((ArrayList) list).addAll(arrayList2);
                baseStickerSourceManager.LJJL = ((ArrayList) baseStickerSourceManager.LJJIJLIJ).isEmpty();
            }
            ((BaseStickerSourceManager) aObjectS99S0200000_50.l0).LJJIJ();
            if ((!((ArrayList) ((BaseStickerSourceManager) aObjectS99S0200000_50.l0).LJJIJIIJI).isEmpty()) && ((BaseStickerSourceManager) aObjectS99S0200000_50.l0).LIZLLL()) {
                BaseStickerSourceManager baseStickerSourceManager2 = (BaseStickerSourceManager) aObjectS99S0200000_50.l0;
                if (baseStickerSourceManager2.LJJJJZI) {
                    BaseStickerSourceManager.LJIL(baseStickerSourceManager2, false, false, false, baseStickerSourceManager2.LJJJJZ, false, 55);
                    ((BaseStickerSourceManager) aObjectS99S0200000_50.l0).setNeedRefresh(false);
                    return;
                }
                return;
            }
            return;
        }
        if (status == LiveDataWrapper.STATUS.ERROR) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch single left stickers error, error response: ");
            sb.append(liveDataWrapper.LIZ);
            sb.append(", error msg:");
            sb.append(liveDataWrapper.LIZLLL.getMessage());
            C707190Rhq.LIZ(StringBuilderCache.release(sb));
            if (((BaseStickerSourceManager) aObjectS99S0200000_50.l0).LIZIZ.getStateView() == CommonUiState.LOADING) {
                if (!((ArrayList) ((BaseStickerSourceManager) aObjectS99S0200000_50.l0).LJJIJIIJI).isEmpty()) {
                    BaseStickerSourceManager baseStickerSourceManager3 = (BaseStickerSourceManager) aObjectS99S0200000_50.l0;
                    if (baseStickerSourceManager3.LJJJJZI) {
                        BaseStickerSourceManager.LJIL(baseStickerSourceManager3, false, false, false, baseStickerSourceManager3.LJJJJZ, false, 54);
                        ((BaseStickerSourceManager) aObjectS99S0200000_50.l0).setNeedRefresh(false);
                        return;
                    }
                }
                ((BaseStickerSourceManager) aObjectS99S0200000_50.l0).LIZIZ.changeStateView(CommonUiState.ERROR);
            }
        }
    }

    public AObjectS99S0200000_50(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
