package com.bytedance.android.btm.api.model;

import android.view.View;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.IGetFragmentListener;
import com.bytedance.android.btm.api.inner.IMonitor;
import com.bytedance.android.btm.api.util.BtmPageUtils;
import java.util.List;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class BtmItemBuilder {
    public final BtmItem item;

    public BtmItemBuilder() {
        this("", null);
    }

    public final PageFinder getPageFinder() {
        return this.item.getPageFinder();
    }

    public final BtmItemBuilder copy() {
        return copy(this.item.getBtm());
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "", replaceWith = @ReplaceWith(expression = "obtainEventBtmParams || willJumpToNextPage", imports = {}))
    public final String createBtmId() {
        return BtmSDK.INSTANCE.createBtmId(copy().build());
    }

    public final String obtainEventBtmParams() {
        this.item.set_enterPage(Boolean.FALSE);
        return BtmSDK.INSTANCE.createBtmId(copy().build());
    }

    public final void willJumpToNextPage() {
        this.item.set_enterPage(Boolean.TRUE);
        BtmSDK.INSTANCE.createBtmId(copy().build());
    }

    public final BtmItem build() {
        boolean z;
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        IMonitor monitor = btmSDK.getService().getMonitor();
        boolean z2 = true;
        if (this.item.getBtm().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        monitor.check(z, AFLambdaS348S0000000_50.get$arr$(98));
        IMonitor monitor2 = btmSDK.getService().getMonitor();
        if (this.item.getPageFinder().isEmpty() && this.item.getViewPager() == null && this.item.getGetFragmentListener() == null) {
            z2 = false;
        }
        monitor2.check(z2, AFLambdaS348S0000000_50.get$arr$(99));
        return this.item;
    }

    public final BtmItemBuilder setAddBtmChain(boolean z) {
        this.item.setAddBtmChain(z);
        return this;
    }

    public final BtmItemBuilder setBtmChainLength(int i) {
        this.item.setBtmChainLength(i);
        return this;
    }

    public final BtmItemBuilder setEnterPageTimes(int i) {
        this.item.setEnterPageTimes(i);
        return this;
    }

    public final BtmItemBuilder setUseTopPageWhenNotFindPage(boolean z) {
        this.item.setUseTopPageWhenNotFindPage(z);
        return this;
    }

    public final BtmItemBuilder withPageFinder(PageFinder pageFinder) {
        if (pageFinder != null) {
            this.item.setPageFinder(pageFinder);
        }
        return this;
    }

    @Deprecated(message = "", replaceWith = @ReplaceWith(expression = "createJumpSourceBtmToken / createReportParams", imports = {}))
    public final BtmItemBuilder setEnterPage(boolean z) {
        this.item.set_enterPage(Boolean.valueOf(z));
        return this;
    }

    public final BtmItemBuilder withView(View view) {
        this.item.getPageFinder().view = view;
        return this;
    }

    public final BtmItemBuilder setTargetPagesBtm(List<String> list) {
        this.item.getTargetPagesBtm().clear();
        this.item.getTargetPagesBtm().addAll(list);
        return this;
    }

    public final BtmItemBuilder setTargetPagesBtm(String... strArr) {
        this.item.getTargetPagesBtm().clear();
        for (String str : strArr) {
            if (str != null && str.length() != 0) {
                this.item.getTargetPagesBtm().add(str);
            }
        }
        return this;
    }

    public final BtmItemBuilder withBtmPage(@BtmPage Object obj) {
        BtmSDK.INSTANCE.getService().getMonitor().check(BtmPageUtils.INSTANCE.isPage(obj), new ALambdaS881S0100000_50(obj, 41));
        this.item.getPageFinder().page = obj;
        return this;
    }

    public final BtmItemBuilder copy(String str) {
        BtmItemBuilder btmItemBuilder = new BtmItemBuilder(str, this.item.get_enterPage());
        btmItemBuilder.setEnterPageTimes(this.item.getEnterPageTimes());
        if (this.item.getViewPager() != null) {
            btmItemBuilder.withViewPager(this.item.getViewPager(), this.item.getCurPosition());
        }
        if (this.item.getGetFragmentListener() != null) {
            btmItemBuilder.withGetFragmentListener(this.item.getGetFragmentListener(), this.item.getCurPosition(), this.item.getFragmentManager());
        }
        btmItemBuilder.item.setPageFinder(this.item.getPageFinder());
        btmItemBuilder.item.setContent(this.item.getContent());
        btmItemBuilder.item.setUseTopPageWhenNotFindPage(this.item.getUseTopPageWhenNotFindPage());
        return btmItemBuilder;
    }

    public final BtmItemBuilder withViewPager(ViewPager viewPager, int i) {
        this.item.setViewPager(viewPager);
        this.item.setCurPosition(i);
        return this;
    }

    public BtmItemBuilder(String str, Boolean bool) {
        BtmItem btmItem = new BtmItem();
        this.item = btmItem;
        btmItem.setBtm(str);
        btmItem.set_enterPage(bool);
    }

    public final BtmItemBuilder internalSetUnitParams(String str, Object obj) {
        if (str != null && str.length() != 0 && obj != null) {
            this.item.getContent().put(str, obj);
        }
        return this;
    }

    public final BtmItemBuilder withGetFragmentListener(IGetFragmentListener iGetFragmentListener, int i, FragmentManager fragmentManager) {
        this.item.setGetFragmentListener(iGetFragmentListener);
        this.item.setCurPosition(i);
        this.item.setFragmentManager(fragmentManager);
        return this;
    }
}
