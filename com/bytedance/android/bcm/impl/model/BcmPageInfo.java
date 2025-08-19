package com.bytedance.android.bcm.impl.model;

import X.C14W9;
import X.C2303201Eyp;
import X.C2303881Ezv;
import X.InterfaceC1175480gaN;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;

/* loaded from: classes47.dex */
public final class BcmPageInfo extends PageInfo {
    public static final C2303201Eyp Companion = new Object() { // from class: X.1Eyp
    };
    public static final long serialVersionUID = 20220211;
    public transient Map<String, BcmParams> f;
    public transient Map<String, BcmParams> g;
    public transient Map<String, Object> h;
    public transient InterfaceC1175480gaN i;

    public final InterfaceC1175480gaN getPageParamsProvider() {
        return this.i;
    }

    @Override // com.bytedance.android.btm.impl.page.model.PageInfo, com.bytedance.android.btm.api.cache.ISavable
    public String save() {
        return super.save();
    }

    public final Map<String, Object> getEventParams() {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        return this.h;
    }

    public final Map<String, BcmParams> getPageParams() {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        return this.f;
    }

    public final Map<String, BcmParams> getUnitParams() {
        if (this.g == null) {
            this.g = new LinkedHashMap();
        }
        return this.g;
    }

    @Override // com.bytedance.android.btm.impl.page.model.PageInfo
    public BcmPageInfo copy() {
        BcmPageInfo bcmPageInfo = new BcmPageInfo();
        copy(bcmPageInfo);
        bcmPageInfo.f = getPageParams();
        bcmPageInfo.g = getUnitParams();
        bcmPageInfo.h = getEventParams();
        return bcmPageInfo;
    }

    public final C14W9 snapshot() {
        C14W9 c14w9 = new C14W9(getPageParams(), getUnitParams());
        getClassSimpleName();
        return c14w9;
    }

    public final void setEventParams(Map<String, Object> map) {
        this.h = map;
    }

    public final void setPageParams(Map<String, BcmParams> map) {
        this.f = map;
    }

    public final void setPageParamsProvider(InterfaceC1175480gaN interfaceC1175480gaN) {
        this.i = interfaceC1175480gaN;
    }

    public final void setUnitParams(Map<String, BcmParams> map) {
        this.g = map;
    }

    @Override // com.bytedance.android.btm.impl.page.model.PageInfo, com.bytedance.android.btm.api.cache.ISavable
    public /* bridge */ /* synthetic */ Object parse(String str) {
        parse(str);
        return this;
    }

    @Override // com.bytedance.android.btm.impl.page.model.PageInfo, com.bytedance.android.btm.api.cache.ISavable
    public PageInfo parse(String str) {
        super.parse(str);
        return this;
    }

    public final void setPageParamsByProvider(Object obj) {
        InterfaceC1175480gaN interfaceC1175480gaN = this.i;
        if (interfaceC1175480gaN == null) {
            if (!(obj instanceof InterfaceC1175480gaN)) {
                obj = null;
            }
            interfaceC1175480gaN = (InterfaceC1175480gaN) obj;
            if (interfaceC1175480gaN == null) {
                return;
            }
        }
        String pageBtm = getPageBtm();
        if (pageBtm == null) {
            pageBtm = "";
        }
        Map<String, BcmParams> pageParams = getPageParams();
        if (pageParams == null) {
            pageParams = new LinkedHashMap<>();
        }
        interfaceC1175480gaN.xs(pageBtm, pageParams);
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIIZI() == 1) {
            if (pageParams != getPageParams()) {
                Map<String, BcmParams> pageParams2 = getPageParams();
                if (pageParams2 != null) {
                    pageParams2.clear();
                }
                Map<String, BcmParams> pageParams3 = getPageParams();
                if (pageParams3 != null) {
                    pageParams3.putAll(pageParams);
                }
            }
        } else {
            this.f = MapsKt__MapsKt.toMutableMap(pageParams);
        }
        ALogger.INSTANCE.bcm("BcmPageInfo_setPageParamsByProvider", false, new ALambdaS881S0100000_50(this, 6));
    }

    @Override // com.bytedance.android.btm.impl.page.model.PageInfo
    public void onPause(Object obj, C2303881Ezv c2303881Ezv) {
        if (BtmSetting.LIZLLL.LIZIZ().LIZIZ().LJJIJ() == 1) {
            setPageParamsByProvider(obj);
        }
        super.onPause(obj, c2303881Ezv);
    }
}
