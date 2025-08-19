package com.bytedance.android.btm.api.model;

import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.android.btm.api.IGetFragmentListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes47.dex */
public class BtmItem {
    public Boolean _enterPage;
    public boolean addBtmChain;
    public FragmentManager fragmentManager;
    public IGetFragmentListener getFragmentListener;
    public boolean useTopPageWhenNotFindPage;
    public ViewPager viewPager;
    public String btm = "";
    public int enterPageTimes = 1;
    public List<String> targetPagesBtm = new ArrayList();
    public PageFinder pageFinder = new PageFinder();
    public int curPosition = -1;
    public int btmChainLength = 10;
    public Map<String, Object> content = new LinkedHashMap();

    public final boolean getAddBtmChain() {
        return this.addBtmChain;
    }

    public final String getBtm() {
        return this.btm;
    }

    public final int getBtmChainLength() {
        return this.btmChainLength;
    }

    public final Map<String, Object> getContent() {
        return this.content;
    }

    public final int getCurPosition() {
        return this.curPosition;
    }

    public final int getEnterPageTimes() {
        return this.enterPageTimes;
    }

    public final FragmentManager getFragmentManager() {
        return this.fragmentManager;
    }

    public final IGetFragmentListener getGetFragmentListener() {
        return this.getFragmentListener;
    }

    public final PageFinder getPageFinder() {
        return this.pageFinder;
    }

    public final List<String> getTargetPagesBtm() {
        return this.targetPagesBtm;
    }

    public final boolean getUseTopPageWhenNotFindPage() {
        return this.useTopPageWhenNotFindPage;
    }

    public final ViewPager getViewPager() {
        return this.viewPager;
    }

    public final Boolean get_enterPage() {
        return this._enterPage;
    }

    public final boolean getEnterPage() {
        Boolean bool = this._enterPage;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BtmItem(btm='");
        sb.append(this.btm);
        sb.append("', _enterPage=");
        sb.append(this._enterPage);
        sb.append(", enterPageTimes=");
        sb.append(this.enterPageTimes);
        sb.append(", targetPagesBtm=");
        sb.append(this.targetPagesBtm);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", useTopPageWhenNotFindPage= ");
        sb.append(this.useTopPageWhenNotFindPage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setAddBtmChain(boolean z) {
        this.addBtmChain = z;
    }

    public final void setBtm(String str) {
        this.btm = str;
    }

    public final void setBtmChainLength(int i) {
        this.btmChainLength = i;
    }

    public final void setContent(Map<String, Object> map) {
        this.content = map;
    }

    public final void setCurPosition(int i) {
        this.curPosition = i;
    }

    public final void setEnterPageTimes(int i) {
        this.enterPageTimes = i;
    }

    public final void setFragmentManager(FragmentManager fragmentManager) {
        this.fragmentManager = fragmentManager;
    }

    public final void setGetFragmentListener(IGetFragmentListener iGetFragmentListener) {
        this.getFragmentListener = iGetFragmentListener;
    }

    public final void setPageFinder(PageFinder pageFinder) {
        this.pageFinder = pageFinder;
    }

    public final void setTargetPagesBtm(List<String> list) {
        this.targetPagesBtm = list;
    }

    public final void setUseTopPageWhenNotFindPage(boolean z) {
        this.useTopPageWhenNotFindPage = z;
    }

    public final void setViewPager(ViewPager viewPager) {
        this.viewPager = viewPager;
    }

    public final void set_enterPage(Boolean bool) {
        this._enterPage = bool;
    }
}
