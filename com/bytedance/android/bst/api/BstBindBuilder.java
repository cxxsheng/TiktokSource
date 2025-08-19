package com.bytedance.android.bst.api;

import android.view.View;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BstBindBuilder {
    public String btm;
    public BtmItemBuilder btmItemBuilder;
    public String eventType;
    public BaseBstModel model;
    public Object uniqueKey;
    public View view;
    public final List<String> forbidAutoEvents = new ArrayList();
    public final Map<String, BcmParams> bcmContent = new LinkedHashMap();
    public int businessTagId = -1;
    public final ArrayList<BstEventInterceptor> eventInterceptors = new ArrayList<>();

    public final String getBtm() {
        return this.btm;
    }

    public final BtmItemBuilder getBtmItemBuilder() {
        return this.btmItemBuilder;
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final BaseBstModel getModel() {
        return this.model;
    }

    public final Object getUniqueKey() {
        return this.uniqueKey;
    }

    public final View getView() {
        return this.view;
    }

    public final BstBindItem build() {
        View view = this.view;
        if (view != null && this.btm != null && this.model != null) {
            String str = this.btm;
            if (str == null) {
                Intrinsics.throwNpe();
            }
            BstBindItem bstBindItem = new BstBindItem(view, str);
            BaseBstModel baseBstModel = this.model;
            if (baseBstModel == null) {
                Intrinsics.throwNpe();
            }
            bstBindItem.LIZ = baseBstModel;
            bstBindItem.LIZIZ = this.uniqueKey;
            bstBindItem.LIZLLL.addAll(this.eventInterceptors);
            bstBindItem.LJ.putAll(this.bcmContent);
            ((ArrayList) bstBindItem.LJI).addAll(this.forbidAutoEvents);
            bstBindItem.LJFF = this.businessTagId;
            BtmItemBuilder btmItemBuilder = this.btmItemBuilder;
            if (btmItemBuilder != null) {
                String str2 = this.btm;
                if (str2 == null) {
                    Intrinsics.throwNpe();
                }
                bstBindItem.LIZJ = btmItemBuilder.copy(str2);
            }
            return bstBindItem;
        }
        return null;
    }

    public final void setBtm(String str) {
        this.btm = str;
    }

    public final void setBtmItemBuilder(BtmItemBuilder btmItemBuilder) {
        this.btmItemBuilder = btmItemBuilder;
    }

    public final void setEventType(String str) {
        this.eventType = str;
    }

    public final void setModel(BaseBstModel baseBstModel) {
        this.model = baseBstModel;
    }

    public final void setUniqueKey(Object obj) {
        this.uniqueKey = obj;
    }

    public final void setView(View view) {
        this.view = view;
    }

    public final BstBindBuilder withBtmBindBuilder(BtmItemBuilder btmItemBuilder) {
        this.btmItemBuilder = btmItemBuilder;
        return this;
    }

    public final BstBindBuilder withBusinessTag(int i) {
        this.businessTagId = i;
        return this;
    }

    public final void addBstEventInterceptor(BstEventInterceptor bstEventInterceptor) {
        this.eventInterceptors.add(bstEventInterceptor);
    }

    public final void addForbidAutoEvent(String str) {
        this.forbidAutoEvents.add(str);
    }

    public final void setBcmUnitDescription(BcmParams bcmParams) {
        setBcmUnitParams(MiPushMessage.KEY_DESC, bcmParams);
    }

    private final void printBuildError(String str) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BstBindBuilder(View:");
        sb.append(System.identityHashCode(this.view));
        sb.append(" Btm:");
        sb.append(this.btm);
        sb.append(" Model:");
        BaseBstModel baseBstModel = this.model;
        if (baseBstModel != null) {
            numValueOf = Integer.valueOf(baseBstModel.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(") ");
        sb.append("error");
        sb.append('(');
        sb.append(str);
        sb.append(')');
        ExtKt.bstLog("BstBindItem", StringBuilderCache.release(sb));
    }

    public final BstBindBuilder setBcmUnitParams(String str, BcmParams bcmParams) {
        if (str.length() == 0) {
            return this;
        }
        this.bcmContent.put(str, bcmParams);
        return this;
    }

    public final BstBindBuilder appendBcmUnitParams(String str, BcmParams bcmParams) {
        if (str.length() == 0) {
            return this;
        }
        Map<String, BcmParams> map = this.bcmContent;
        BcmParams bcmParams2 = map.get(str);
        if (bcmParams2 == null) {
            bcmParams2 = new BcmParams();
            map.put(str, bcmParams2);
        }
        bcmParams2.merge(bcmParams);
        return this;
    }
}
