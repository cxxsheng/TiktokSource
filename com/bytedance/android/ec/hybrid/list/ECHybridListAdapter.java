package com.bytedance.android.ec.hybrid.list;

import X.C590110MyU;
import X.C590350Mys;
import X.C591970N3o;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.data.entity.ECPreloadConfigItemV3;
import com.bytedance.android.ec.hybrid.list.ECHybridListEngine;
import com.bytedance.android.ec.hybrid.list.ability.AbilityManager;
import com.bytedance.android.ec.hybrid.list.ability.BindViewHolderListener;
import com.bytedance.android.ec.hybrid.list.ability.DataResolver;
import com.bytedance.android.ec.hybrid.list.ability.ItemTypeMappingAbility;
import com.bytedance.android.ec.hybrid.list.ability.LoadMoreHolderCreator;
import com.bytedance.android.ec.hybrid.list.ability.LynxHolderCreator;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridHolderUpdateParams;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListLynxItemConfigVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListSectionVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListStyleVO;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.ECLynxCardPage;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECDefLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLoadMoreViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.ec.hybrid.list.holder.PreloadStatus;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.ECHybridMonitorUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.ALambdaS539S0200000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECHybridListAdapter extends RecyclerView.Adapter<BaseViewHolder> {
    public final Context a;
    public final ECHybridListEngine b;
    public final AbilityManager c;
    public DataResolver d;
    public boolean e;
    public List<?> f;
    public final HashSet<BaseViewHolder> g;
    public final HashMap<String, Stack<ECLynxCardHolder>> h;
    public final HashMap<Integer, Stack<BaseViewHolder>> i;
    public final C590350Mys j;
    public final List<BindViewHolderListener> k;
    public final C590110MyU l;

    /* renamed from: m, reason: collision with root package name */
    public Function2<? super String, ? super Boolean, Unit> f5300m;
    public Function3<? super String, ? super Boolean, ? super Boolean, Unit> n;
    public Function1<? super ECHybridHolderUpdateParams, Unit> o;
    public boolean p;
    public String q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5301t;
    public final List<Long> u;

    static {
        new Object() { // from class: X.0MyS
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        DataResolver dataResolver = this.d;
        if (dataResolver != null) {
            return dataResolver.LJI();
        }
        return 0;
    }

    public final ECHybridListStyleVO LLLLLIL() {
        ArrayList<ECHybridListSectionVO> arrayList;
        ECHybridListSectionVO next;
        DataResolver dataResolver = this.d;
        if (dataResolver == null || (arrayList = dataResolver.e) == null) {
            return null;
        }
        Iterator<ECHybridListSectionVO> it = arrayList.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.getSectionId(), "insert_card_section")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        ECHybridListSectionVO eCHybridListSectionVO = next;
        if (eCHybridListSectionVO == null) {
            return null;
        }
        return eCHybridListSectionVO.getSectionStyle();
    }

    public static String LLLLL(String str) {
        String queryParameter = Uri.parse(str).getQueryParameter("surl");
        if (queryParameter != null) {
            return queryParameter;
        }
        return str;
    }

    public final void addBindListener(BindViewHolderListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((ArrayList) this.k).add(listener);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        BaseViewHolder holder = (BaseViewHolder) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        ECHybridListItemVO itemData = holder.getItemData();
        if (itemData != null) {
            itemData.P = null;
        }
        holder.onUnbind();
        ECHybridListItemVO itemData2 = holder.getItemData();
        if (itemData2 != null) {
            itemData2.I = false;
        }
        holder.setItemData(null);
        holder.setItemConfig(null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        DataResolver dataResolver = this.d;
        if (dataResolver != null) {
            ItemTypeMappingAbility itemTypeMappingAbility = (ItemTypeMappingAbility) this.r.getValue();
            ArrayList<ECHybridListItemVO> arrayList = dataResolver.k;
            if (arrayList != null && i == arrayList.size()) {
                return ECHybridListItemType.HYBRID_LIST_LOAD_MORE_VIEW_HOLDER.getType();
            }
            ArrayList<ECHybridListItemVO> arrayList2 = dataResolver.k;
            if (arrayList2 != null && i >= 0 && i < arrayList2.size()) {
                if (itemTypeMappingAbility != null) {
                    ECHybridListItemVO eCHybridListItemVO = arrayList2.get(i);
                    Intrinsics.checkNotNullExpressionValue(eCHybridListItemVO, "get(...)");
                    return itemTypeMappingAbility.getHybridRecyclerViewItemType(eCHybridListItemVO);
                }
                Integer itemType = arrayList2.get(i).getItemType();
                if (itemType != null) {
                    return itemType.intValue();
                }
                return ECHybridListItemType.INVALID.getType();
            }
            return ECHybridListItemType.INVALID.getType();
        }
        return ECHybridListItemType.INVALID.getType();
    }

    public final ECLynxCardHolder LLLLIL(int i) throws JSONException {
        ECLynxCardHolder eCLynxCardHolderCreateLynxHolder;
        HashMap<String, ECHybridListVO.ECHybridListItemConfig> map;
        ECHybridListVO.ECHybridListItemConfig eCHybridListItemConfig;
        ECHybridListLynxItemConfigVO lynxConfig;
        String str;
        Stack<ECLynxCardHolder> stack;
        DataResolver dataResolver = this.d;
        if (dataResolver != null && (map = dataResolver.d) != null && (eCHybridListItemConfig = map.get(String.valueOf(i))) != null && (lynxConfig = eCHybridListItemConfig.getLynxConfig()) != null && (str = lynxConfig.a) != null && (stack = this.h.get(LLLLL(str))) != null) {
            if (!stack.isEmpty()) {
                Logger.debug();
                if (!StringsKt__StringsJVMKt.equals$default(stack.get(0).z.LIZIZ, str, false, 2, null)) {
                    ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("preload_schema", stack.get(0).z.LIZIZ);
                    jSONObject.put("current_schema", str);
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                    eCHybridMonitorUtil.getClass();
                    ECHybridMonitorUtil.LIZ("ec_hybrid_use_preload", "schema is change", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                } else {
                    Logger.debug();
                    Function2<? super String, ? super Boolean, Unit> function2 = this.f5300m;
                    if (function2 != null) {
                        function2.invoke(str, Boolean.TRUE);
                    }
                    Lazy lazy = ECMallLogUtil.LIZ;
                    C591970N3o c591970N3o = C591970N3o.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" get lynx card holder from cache: ");
                    sb.append(str);
                    ECMallLogUtil.LIZLLL(c591970N3o, StringBuilderCache.release(sb));
                    ECLynxCardHolder eCLynxCardHolderPop = stack.pop();
                    Intrinsics.checkNotNullExpressionValue(eCLynxCardHolderPop, "pop(...)");
                    return eCLynxCardHolderPop;
                }
            } else {
                Function2<? super String, ? super Boolean, Unit> function22 = this.f5300m;
                if (function22 != null) {
                    function22.invoke(str, Boolean.FALSE);
                }
            }
        }
        LynxHolderCreator lynxHolderCreator = (LynxHolderCreator) this.c.getAbility(LynxHolderCreator.class);
        if (lynxHolderCreator == null || (eCLynxCardHolderCreateLynxHolder = lynxHolderCreator.createLynxHolder(this.a)) == null) {
            FrameLayout frameLayout = new FrameLayout(this.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
            return new ECLynxCardHolder(frameLayout, this.b.getSceneId(), ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
        }
        return eCLynxCardHolderCreateLynxHolder;
    }

    public final Integer LLLLLJIL(ECPreloadConfigItemV3 eCPreloadConfigItemV3) {
        if (((Number) this.f5301t.getValue()).intValue() > 0 && eCPreloadConfigItemV3 != null) {
            int iIntValue = ((Number) this.f5301t.getValue()).intValue();
            Double marginLeft = eCPreloadConfigItemV3.getMarginLeft();
            if (marginLeft != null) {
                iIntValue -= ECDensityUtil.INSTANCE.LIZ(Double.valueOf(marginLeft.doubleValue()), null, Boolean.FALSE);
            }
            Double marginRight = eCPreloadConfigItemV3.getMarginRight();
            if (marginRight != null) {
                iIntValue -= ECDensityUtil.INSTANCE.LIZ(Double.valueOf(marginRight.doubleValue()), null, Boolean.FALSE);
            }
            Integer columnNum = eCPreloadConfigItemV3.getColumnNum();
            if (columnNum != null) {
                int iIntValue2 = columnNum.intValue();
                if (iIntValue2 == 1) {
                    return Integer.valueOf(iIntValue);
                }
                if (2 <= iIntValue2 && iIntValue2 < 7) {
                    Double itemGapH = eCPreloadConfigItemV3.getItemGapH();
                    if (itemGapH != null) {
                        return Integer.valueOf((iIntValue - ((iIntValue2 - 1) * ECDensityUtil.INSTANCE.LIZ(Double.valueOf(itemGapH.doubleValue()), null, Boolean.FALSE))) / iIntValue2);
                    }
                    return Integer.valueOf(iIntValue / iIntValue2);
                }
            }
        }
        return null;
    }

    public final BaseViewHolder findViewHolderById(String str, String itemId) {
        ECHybridListItemVO eCHybridListItemVOLIZJ;
        Object obj;
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        DataResolver dataResolver = this.d;
        if (dataResolver == null || (eCHybridListItemVOLIZJ = dataResolver.LIZJ(str, itemId)) == null || (obj = eCHybridListItemVOLIZJ.P) == null || !(obj instanceof BaseViewHolder)) {
            return null;
        }
        return (BaseViewHolder) obj;
    }

    public final BaseViewHolder LLLLJI(int i, ViewGroup viewGroup) {
        ECLoadMoreViewHolder eCLoadMoreViewHolderCreateLoadMoreHolder;
        if (i == ECHybridListItemType.HYBRID_LIST_LOAD_MORE_VIEW_HOLDER.getType()) {
            LoadMoreHolderCreator loadMoreHolderCreator = (LoadMoreHolderCreator) this.c.getAbility(LoadMoreHolderCreator.class);
            if (loadMoreHolderCreator != null && (eCLoadMoreViewHolderCreateLoadMoreHolder = loadMoreHolderCreator.createLoadMoreHolder(viewGroup)) != null) {
                return eCLoadMoreViewHolderCreateLoadMoreHolder;
            }
            FrameLayout frameLayout = new FrameLayout(this.a);
            TextView textView = new TextView(frameLayout.getContext());
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 17;
            frameLayout.addView(textView, layoutParams);
            return new ECDefLoadMoreViewHolder(frameLayout);
        }
        Stack<BaseViewHolder> stack = this.i.get(Integer.valueOf(i));
        if (stack != null && (!stack.isEmpty())) {
            Logger.debug();
            Function3<? super String, ? super Boolean, ? super Boolean, Unit> function3 = this.n;
            if (function3 != null) {
                String strValueOf = String.valueOf(i);
                Boolean bool = Boolean.TRUE;
                function3.invoke(strValueOf, bool, bool);
            }
            BaseViewHolder baseViewHolderPop = stack.pop();
            Intrinsics.checkNotNullExpressionValue(baseViewHolderPop, "pop(...)");
            return baseViewHolderPop;
        }
        ECHybridListEngine.Companion companion = ECHybridListEngine.Companion;
        String sceneId = this.b.getSceneId();
        companion.getClass();
        BaseViewHolder baseViewHolderLIZ = ECHybridListEngine.Companion.LIZ(viewGroup, i, sceneId);
        Function3<? super String, ? super Boolean, ? super Boolean, Unit> function32 = this.n;
        if (function32 != null) {
            function32.invoke(String.valueOf(i), Boolean.FALSE, Boolean.valueOf(baseViewHolderLIZ.xmlFromPreload()));
        }
        return baseViewHolderLIZ;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: LLLLLILLIL, reason: merged with bridge method [inline-methods] */
    public final BaseViewHolder onCreateViewHolder(int i, ViewGroup parent) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(parent, "parent");
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            if (ECHybridListItemType.Companion.isLynxCard(i)) {
                objCreateFailure = LLLLIL(i);
            } else {
                objCreateFailure = LLLLJI(i, parent);
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.hy.lis.ech4", "ocvhol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECHybridMonitorUtil eCHybridMonitorUtil = ECHybridMonitorUtil.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("create ex:");
            String message = thM1869exceptionOrNullimpl.getMessage();
            String str = "none-delivered";
            if (message == null) {
                message = "none-delivered";
            }
            sb.append(message);
            String strRelease = StringBuilderCache.release(sb);
            eCHybridMonitorUtil.getClass();
            ECHybridMonitorUtil.LIZ("error_adapter_create_vh", strRelease, null);
            Lazy lazy = ECMallLogUtil.LIZ;
            C591970N3o c591970N3o = C591970N3o.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error_adapter_create_vh create ex:");
            String message2 = thM1869exceptionOrNullimpl.getMessage();
            if (message2 != null) {
                str = message2;
            }
            sb2.append(str);
            ECMallLogUtil.LIZIZ(c591970N3o, StringBuilderCache.release(sb2));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        BaseViewHolder baseViewHolder = (BaseViewHolder) objCreateFailure;
        if (baseViewHolder == null) {
            final View view = new View(parent.getContext());
            baseViewHolder = new BaseViewHolder(view) { // from class: X.0MyR
                @Override // com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder, com.bytedance.android.ec.hybrid.list.holder.IHybridListViewHolder
                public final boolean needScrollEvent() {
                    return false;
                }
            };
        }
        ViewParent parent2 = baseViewHolder.itemView.getParent();
        if (parent2 != null) {
            if (parent2 instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent2, baseViewHolder.itemView);
            }
            ECHybridMonitorUtil eCHybridMonitorUtil2 = ECHybridMonitorUtil.INSTANCE;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("itemView(viewType:");
            sb3.append(i);
            sb3.append(") has parent");
            String strRelease2 = StringBuilderCache.release(sb3);
            eCHybridMonitorUtil2.getClass();
            ECHybridMonitorUtil.LIZ("error_adapter_create_vh", strRelease2, null);
        }
        baseViewHolder.setAbilityManager(this.c);
        baseViewHolder.setAdapter(this);
        this.g.add(baseViewHolder);
        baseViewHolder.onCreate();
        baseViewHolder.createTiming(jCurrentTimeMillis, System.currentTimeMillis());
        baseViewHolder.itemView.setTranslationZ(1.0f);
        baseViewHolder.itemView.setElevation(-1.0f);
        baseViewHolder.itemView.setTag("type : " + i);
        return baseViewHolder;
    }

    /* JADX WARN: Removed duplicated region for block: B:145:0x02b7 A[PHI: r8
      0x02b7: PHI (r8v2 com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$BindType) = 
      (r8v1 com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$BindType)
      (r8v4 com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder$BindType)
     binds: [B:93:0x01c3, B:95:0x01cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x008e  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r40, int r41) {
        /*
            Method dump skipped, instructions count: 738
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.hybrid.list.ECHybridListAdapter.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
    }

    public ECHybridListAdapter(Context context, ECHybridListEngine listEngine, AbilityManager abilityManager) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listEngine, "listEngine");
        Intrinsics.checkNotNullParameter(abilityManager, "abilityManager");
        this.a = context;
        this.b = listEngine;
        this.c = abilityManager;
        this.g = new HashSet<>();
        this.h = new HashMap<>();
        this.i = new HashMap<>();
        this.j = new C590350Mys();
        this.k = new ArrayList();
        this.l = new C590110MyU();
        this.q = "";
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 26));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 25));
        this.f5301t = LazyKt__LazyJVMKt.lazy(new Function0<Integer>() { // from class: com.bytedance.android.ec.hybrid.list.ECHybridListAdapter$screenWidth$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(UIUtils.getScreenWidth(this.this$0.a));
            }
        });
        this.u = new ArrayList();
    }

    public final void LLLLLL(Function1 function1, String str, Integer num) {
        ECLynxCardHolder eCLynxCardHolder;
        LynxHolderCreator lynxHolderCreator = (LynxHolderCreator) this.c.getAbility(LynxHolderCreator.class);
        if (lynxHolderCreator == null || (eCLynxCardHolder = lynxHolderCreator.createLynxHolder(this.a)) == null) {
            FrameLayout frameLayout = new FrameLayout(this.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
            eCLynxCardHolder = new ECLynxCardHolder(frameLayout, "", ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
        }
        eCLynxCardHolder.setAbilityManager(this.c);
        eCLynxCardHolder.preLoad(str, num, new ALambdaS539S0200000_14(function1, (Function1<? super ECLynxCardHolder, Unit>) eCLynxCardHolder, (ECLynxCardHolder) 9));
    }

    public final boolean LLLLLJLJLL(String str, Integer num, ECPreloadConfigItemV3 eCPreloadConfigItemV3, RecyclerView recyclerView) {
        ECLynxCardHolder eCLynxCardHolder;
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        if (str == null) {
            if (num != null) {
                if (this.i.get(num) == null) {
                    this.i.put(num, new Stack<>());
                }
                long jCurrentTimeMillis = System.currentTimeMillis();
                Stack<BaseViewHolder> stack = this.i.get(num);
                Intrinsics.checkNotNull(stack);
                ECHybridListEngine.Companion companion = ECHybridListEngine.Companion;
                String sceneId = this.b.getSceneId();
                int iIntValue = num.intValue();
                companion.getClass();
                BaseViewHolder baseViewHolderLIZ = ECHybridListEngine.Companion.LIZ(recyclerView, iIntValue, sceneId);
                baseViewHolderLIZ.preLoad("", null, null);
                baseViewHolderLIZ.setPreLoadStatus(new PreloadStatus(num.toString(), true, System.currentTimeMillis() - jCurrentTimeMillis));
                stack.add(baseViewHolderLIZ);
                return true;
            }
            return false;
        }
        String strLLLLL = LLLLL(str);
        if (this.h.get(strLLLLL) == null) {
            this.h.put(strLLLLL, new Stack<>());
        }
        LynxHolderCreator lynxHolderCreator = (LynxHolderCreator) this.c.getAbility(LynxHolderCreator.class);
        if (lynxHolderCreator == null || (eCLynxCardHolder = lynxHolderCreator.createLynxHolder(this.a)) == null) {
            FrameLayout frameLayout = new FrameLayout(this.a);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -2));
            eCLynxCardHolder = new ECLynxCardHolder(frameLayout, "", ECLynxCardPage.Default.INSTANCE, null, null, null, MapsKt__MapsKt.emptyMap(), null, null, true);
        }
        eCLynxCardHolder.preLoad(str, LLLLLJIL(eCPreloadConfigItemV3), new ALambdaS143S1200000_14(this, strLLLLL, eCLynxCardHolder, 3));
        return true;
    }
}
