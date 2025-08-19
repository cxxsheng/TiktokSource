package X;

import Y.AObjectS71S0200000_14;
import Y.ASListenerS7S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.ECQuickUtilKt;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.view.ECHybridListContainer;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.store.mall.follows.basic.BaseFollowStoreViewModel;
import com.bytedance.android.shopping.store.mall.follows.basic.PlayAreaConfig;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.FreeSpaceBox;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0NJn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C596120NJn<T extends BaseFollowStoreViewModel> extends QFragmentPresenter {
    public final Class<T> a;
    public ECHybridListContainer b;
    public long c;
    public final Map<String, Pair<Integer, Integer>> d;
    public Pair<String, Integer> e;
    public String f;
    public int g;
    public final Set<String> h;
    public PlayAreaConfig i;
    public final Lazy j;
    public final C596130NJo k;

    public final T LLJLIL() {
        return (T) this.j.getValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventCenter.unregisterJsEventSubscriber("ec.shop.manualTriggerPlayControl", this.k);
    }

    public final float LLJL() {
        Float fLJII;
        C0NJ8 c0nj8Bl1 = LLJLIL().bl1();
        if (c0nj8Bl1 != null && (fLJII = c0nj8Bl1.LJII()) != null) {
            return (1 - fLJII.floatValue()) / 2;
        }
        return 0.2f;
    }

    public final PlayAreaConfig LLJLILLLLZIIL() {
        PlayAreaConfig playAreaConfig = this.i;
        if (playAreaConfig == null) {
            float fLLJL = LLJL();
            float fLLJL2 = 1 - LLJL();
            View view = getQuery().find(R.id.gzk).view();
            int[] iArr = {0, 0};
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            int i = iArr[1];
            Pair pair = new Pair(Integer.valueOf(i), Integer.valueOf(view.getHeight() + i));
            int iIntValue = ((Number) pair.getFirst()).intValue();
            float fIntValue = ((Number) pair.getSecond()).intValue() - iIntValue;
            int i2 = ((int) (fLLJL * fIntValue)) + iIntValue;
            int i3 = iIntValue + ((int) (fIntValue * fLLJL2));
            PlayAreaConfig playAreaConfig2 = new PlayAreaConfig(i2, i3, i3 - i2);
            this.i = playAreaConfig2;
            return playAreaConfig2;
        }
        return playAreaConfig;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        EventCenter.registerJsEventSubscriber("ec.shop.manualTriggerPlayControl", this.k);
        View view = getQuery().find(R.id.gzk).view();
        ECHybridListContainer eCHybridListContainer = (ECHybridListContainer) getQuery().find(R.id.gzl).view();
        this.b = eCHybridListContainer;
        if (eCHybridListContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hybridContainer");
            eCHybridListContainer = null;
        }
        eCHybridListContainer.getRecyclerView().addOnScrollListener(new ASListenerS7S0100000_14(this, 15));
        LLJLIL().c.observe(ECQuickUtilKt.lifecycleOwnerSafe(getQContext()), new AObjectS71S0200000_14(view, this, 14));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NJo] */
    public C596120NJn(Class vmClazz, Fragment f) {
        super(f);
        Intrinsics.checkNotNullParameter(f, "f");
        Intrinsics.checkNotNullParameter(vmClazz, "vmClazz");
        this.a = vmClazz;
        this.d = new LinkedHashMap();
        this.h = new LinkedHashSet();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, (C596120NJn<BaseFollowStoreViewModel>) 476));
        this.k = new JsEventSubscriber(this) { // from class: X.0NJo
            public final /* synthetic */ C596120NJn<BaseFollowStoreViewModel> a;

            {
                this.a = this;
            }

            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Integer numValueOf;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("FollowStore");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("manualTriggerPlayControl--skip:");
                XReadableMap params = jsEvent.getParams();
                String strOptString = null;
                if (params != null) {
                    numValueOf = Integer.valueOf(XCollectionsKt.optInt(params, FreeSpaceBox.TYPE, 0));
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(",item_id:");
                XReadableMap params2 = jsEvent.getParams();
                if (params2 != null) {
                    strOptString = XCollectionsKt.optString(params2, "item_id", "");
                }
                sb.append(strOptString);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null) {
                    C596120NJn<BaseFollowStoreViewModel> c596120NJn = this.a;
                    if (XCollectionsKt.optInt(params3, FreeSpaceBox.TYPE, 0) == 1) {
                        String strOptString2 = XCollectionsKt.optString(params3, "item_id", "");
                        if (C337620D5h.LIZJ(strOptString2) && strOptString2 != null) {
                            c596120NJn.h.add(strOptString2);
                        }
                    }
                }
                this.a.LLJLLL(false, true, true);
            }
        };
    }

    public final float LLJJL(ECHybridListEngine eCHybridListEngine, ECHybridListItemVO eCHybridListItemVO) {
        BaseViewHolder baseViewHolderFindViewHolderById;
        String itemId;
        Map<String, String> mapLJIIIIZZ;
        String str;
        View viewTryFindElementByName;
        String itemId2 = eCHybridListItemVO.getItemId();
        if (itemId2 == null || (baseViewHolderFindViewHolderById = eCHybridListEngine.findViewHolderById(null, itemId2)) == null) {
            return 0.0f;
        }
        if (!this.d.containsKey(itemId2) && (itemId = eCHybridListItemVO.getItemId()) != null) {
            Integer itemType = eCHybridListItemVO.getItemType();
            if (itemType == null) {
                str = "";
            } else {
                C0NJ8 c0nj8Bl1 = LLJLIL().bl1();
                if (c0nj8Bl1 != null && (mapLJIIIIZZ = c0nj8Bl1.LJIIIIZZ()) != null && (str = mapLJIIIIZZ.get(itemType.toString())) != null) {
                }
            }
            if ((baseViewHolderFindViewHolderById instanceof ECLynxCardHolder) && (viewTryFindElementByName = baseViewHolderFindViewHolderById.tryFindElementByName(str)) != null) {
                int[] iArr = new int[2];
                int[] iArr2 = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewTryFindElementByName, iArr);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(baseViewHolderFindViewHolderById.itemView, iArr2);
                this.d.put(itemId, new Pair<>(Integer.valueOf(iArr[1] - iArr2[1]), Integer.valueOf(viewTryFindElementByName.getHeight())));
            }
        }
        Pair pair = (Pair) ((LinkedHashMap) this.d).get(itemId2);
        if (pair != null) {
            PlayAreaConfig playAreaConfigLLJLILLLLZIIL = LLJLILLLLZIIL();
            int iIntValue = ((Number) pair.getSecond()).intValue();
            if (iIntValue > 0) {
                int[] iArr3 = {0, 0};
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(baseViewHolderFindViewHolderById.itemView, iArr3);
                int iLJI = iArr3[1] + C337620D5h.LJI((Integer) pair.getFirst());
                float fCoerceAtMost = (RangesKt___RangesKt.coerceAtMost(playAreaConfigLLJLILLLLZIIL.getEndPlay(), C337620D5h.LJI((Integer) pair.getSecond()) + iLJI) - RangesKt___RangesKt.coerceAtLeast(iLJI, playAreaConfigLLJLILLLLZIIL.getStartPlay())) / iIntValue;
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("FollowStore");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("itemId:");
                sb.append(itemId2);
                sb.append(" ,showPct：");
                sb.append(fCoerceAtMost);
                eCLoggerTag.d(StringBuilderCache.release(sb));
                return fCoerceAtMost;
            }
        }
        return 0.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x0278  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJLLL(boolean r19, boolean r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 692
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C596120NJn.LLJLLL(boolean, boolean, boolean):void");
    }
}
