package com.bytedance.android.format.live.rips.interaction.cleanscreen.actionbar;

import X.AbstractC1443570nYm;
import X.AbstractC2277711Dyo;
import X.C0UUB;
import X.C11HH;
import X.C11HI;
import X.C2277931DzA;
import X.InterfaceC1162704Zy;
import Y.AComparatorS78S0000000_25;
import Y.AConsumerS136S0100000_49;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes46.dex */
public final class FormatLiveActionBarLogic extends BasicRipsLogic<C0UUB> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public List<ActionBarItem> showActionBarItems;

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    private final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveActionBarLogic.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveActionBarLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        Observable<AbstractC1443570nYm<FormatLiveRoom>> observableOnValueChanged;
        C2277931DzA c2277931DzA2;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl12;
        FormatLiveRoom value;
        C2277931DzA c2277931DzA3;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        Observable<AbstractC1443570nYm<FormatLivePlayInfo>> observableOnValueChanged2;
        super.onCreate();
        EventBusWrapper.register(this);
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic != null && (c2277931DzA3 = liveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA3.ol1()) != null && (observableOnValueChanged2 = interfaceC1162704ZyOl1.onValueChanged()) != null) {
            observableOnValueChanged2.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 32), 16));
        }
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 != null && (c2277931DzA2 = liveServiceLogic2.c) != null && (interfaceC1162704ZyPl12 = c2277931DzA2.pl1()) != null && (value = interfaceC1162704ZyPl12.getValue()) != null) {
            showActionBar(value);
        }
        FormatLiveServiceLogic liveServiceLogic3 = getLiveServiceLogic();
        if (liveServiceLogic3 != null && (c2277931DzA = liveServiceLogic3.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (observableOnValueChanged = interfaceC1162704ZyPl1.onValueChanged()) != null) {
            observableOnValueChanged.subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 33), 16));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveActionBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.showActionBarItems = new ArrayList();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C11HH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<ActionBarItem> list = this.showActionBarItems;
        ActionBarItem actionBarItem = ActionBarItem.LocalServiceItem;
        if (!list.contains(actionBarItem)) {
            ALogger.i("FormatLiveInputLogic", "need to show local service entry");
            mobToolbarItemShow(Long.valueOf(event.LIZIZ), event.LIZ);
            AbstractC2277711Dyo action = actionBarItem.getAction();
            FormatLivePlayInfo.Product product = new FormatLivePlayInfo.Product();
            product.setSchema(event.LIZ);
            action.LIZ(product, getLogServiceLogic());
            this.showActionBarItems.add(actionBarItem);
            CollectionsKt___CollectionsKt.sortedWith(this.showActionBarItems, new AComparatorS78S0000000_25(2));
            postState(new ALambdaS933S0100000_49(this, 35));
        }
    }

    public final void showActionBar(FormatLiveRoom formatLiveRoom) {
        if (formatLiveRoom == null) {
            return;
        }
        EnumEntries<ActionBarItem> entries = ActionBarItem.getEntries();
        ArrayList arrayList = new ArrayList();
        for (ActionBarItem actionBarItem : entries) {
            if (actionBarItem.getAction().LIZIZ(formatLiveRoom.getTaskType(), formatLiveRoom)) {
                arrayList.add(actionBarItem);
            }
        }
        List<ActionBarItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(3)));
        this.showActionBarItems = mutableList;
        if (mutableList.isEmpty()) {
            return;
        }
        postState(new ALambdaS933S0100000_49(this, 36));
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onEvent(C11HI event) {
        Intrinsics.checkNotNullParameter(event, "event");
        List<ActionBarItem> list = this.showActionBarItems;
        ActionBarItem actionBarItem = ActionBarItem.ShopCartItem;
        if (!list.contains(actionBarItem)) {
            ALogger.i("FormatLiveInputLogic", "need to show shop cart");
            mobToolbarItemShow(Long.valueOf(event.LIZIZ), event.LIZ);
            AbstractC2277711Dyo action = actionBarItem.getAction();
            FormatLivePlayInfo.Product product = new FormatLivePlayInfo.Product();
            product.setSchema(event.LIZ);
            action.LIZ(product, getLogServiceLogic());
            this.showActionBarItems.add(actionBarItem);
            CollectionsKt___CollectionsKt.sortedWith(this.showActionBarItems, new AComparatorS78S0000000_25(1));
            postState(new ALambdaS933S0100000_49(this, 34));
        }
    }

    public final void showActionBar(FormatLivePlayInfo formatLivePlayInfo) {
        Long lValueOf;
        String schema;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        if (formatLivePlayInfo == null) {
            return;
        }
        EnumEntries<ActionBarItem> entries = ActionBarItem.getEntries();
        ArrayList arrayList = new ArrayList();
        Iterator<ActionBarItem> it = entries.iterator();
        while (true) {
            FormatLiveRoom value = null;
            if (!it.hasNext()) {
                break;
            }
            ActionBarItem next = it.next();
            AbstractC2277711Dyo action = next.getAction();
            int taskType = formatLivePlayInfo.getTaskType();
            FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
            if (liveServiceLogic != null && (c2277931DzA = liveServiceLogic.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null) {
                value = interfaceC1162704ZyPl1.getValue();
            }
            if (action.LIZIZ(taskType, value)) {
                arrayList.add(next);
            }
        }
        List<ActionBarItem> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS78S0000000_25(4)));
        this.showActionBarItems = mutableList;
        if (mutableList.isEmpty()) {
            return;
        }
        for (ActionBarItem actionBarItem : this.showActionBarItems) {
            FormatLivePlayInfo.Product product = formatLivePlayInfo.getProduct();
            if (product != null) {
                lValueOf = Long.valueOf(product.getProductId());
            } else {
                lValueOf = null;
            }
            FormatLivePlayInfo.Product product2 = formatLivePlayInfo.getProduct();
            if (product2 != null) {
                schema = product2.getSchema();
            } else {
                schema = null;
            }
            mobToolbarItemShow(lValueOf, schema);
            actionBarItem.getAction().LIZ(formatLivePlayInfo.getProduct(), getLogServiceLogic());
        }
        postState(new ALambdaS933S0100000_49(this, 37));
    }

    private final void mobToolbarItemShow(Long l, String str) {
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("product_id", String.valueOf(l));
            if (str == null) {
                str = "";
            }
            linkedHashMap.put("schema", str);
            logServiceLogic.LJIJ("format_live_tech_toolbar_item_show", linkedHashMap);
        }
    }
}
