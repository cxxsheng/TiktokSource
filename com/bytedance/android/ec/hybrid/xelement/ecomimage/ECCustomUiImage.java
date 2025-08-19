package com.bytedance.android.ec.hybrid.xelement.ecomimage;

import X.C784160Uih;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ECCustomUiImage extends ECLynxImage<ECFrescoImageView> {
    public String[] monitorTag;

    @Override // com.bytedance.android.ec.hybrid.xelement.ecomimage.ECLynxImage, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    @Override // com.bytedance.android.ec.hybrid.xelement.ecomimage.ECLynxImage, com.lynx.tasm.behavior.ui.LynxUI
    public ECFrescoImageView createView(Context context) {
        ECFrescoImageView eCFrescoImageViewCreateView = super.createView(context);
        Intrinsics.checkNotNullExpressionValue(eCFrescoImageViewCreateView, "createView(...)");
        return eCFrescoImageViewCreateView;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(defaultBoolean = false, name = "extra-load-info")
    public final void setExtraLoadInfo(boolean z) {
        ((ECFrescoImageView) getView()).setExtraLoadInfo(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "fade-duration")
    public final void setFadeDuration(int i) {
        if (getView() != 0) {
            ((ECFrescoImageView) getView()).setFadeDuration(i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "pierced-src")
    public final void setPiercedSrc(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        ((ECFrescoImageView) getView()).setPiercedSrc(url);
    }

    public ECCustomUiImage(LynxContext lynxContext) {
        super(lynxContext);
        String[] strArr = new String[2];
        int i = 0;
        do {
            strArr[i] = "";
            i++;
        } while (i < 2);
        this.monitorTag = strArr;
    }

    @Override // com.bytedance.android.ec.hybrid.xelement.ecomimage.ECLynxImage, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void onBorderRadiusUpdated(int i) {
        super.onBorderRadiusUpdated(i);
        ((ECFrescoImageView) this.mView).recordUseRadiusBitmap(Boolean.valueOf(getHasRadius()));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMonitorParams(Map<String, ? extends Object> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (getView() != 0) {
            ((ECFrescoImageView) getView()).setMonitorParams(params);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "gecko-source")
    public final void setGeckoSource(ReadableMap source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String string = source.getString("channel");
        String string2 = source.getString("bundle");
        if (StringUtilsKt.isNonNullOrEmpty(string) && StringUtilsKt.isNonNullOrEmpty(string2) && getView() != 0) {
            ECFrescoImageView eCFrescoImageView = (ECFrescoImageView) getView();
            Intrinsics.checkNotNull(string);
            Intrinsics.checkNotNull(string2);
            eCFrescoImageView.setGeckoSource(new C784160Uih(string, string2));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "monitor-info")
    public final void setMonitorInfo(ReadableMap source) {
        Intrinsics.checkNotNullParameter(source, "source");
        String string = source.getString("bizTag");
        if (string != null) {
            ECFrescoImageView eCFrescoImageView = (ECFrescoImageView) getView();
            if (eCFrescoImageView != null) {
                eCFrescoImageView.setBizTag(string);
            }
            this.monitorTag[0] = string;
        }
        String string2 = source.getString("sceneTag");
        if (string2 != null) {
            ECFrescoImageView eCFrescoImageView2 = (ECFrescoImageView) getView();
            if (eCFrescoImageView2 != null) {
                eCFrescoImageView2.setSceneTag(string2);
            }
            this.monitorTag[1] = string2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void setMonitorTag(String[] monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        if (monitor.length != 2) {
            return;
        }
        this.monitorTag = monitor;
        ECFrescoImageView eCFrescoImageView = (ECFrescoImageView) getView();
        if (eCFrescoImageView != null) {
            eCFrescoImageView.setBizTag(monitor[0]);
        }
        ECFrescoImageView eCFrescoImageView2 = (ECFrescoImageView) getView();
        if (eCFrescoImageView2 != null) {
            eCFrescoImageView2.setSceneTag(monitor[1]);
        }
    }
}
