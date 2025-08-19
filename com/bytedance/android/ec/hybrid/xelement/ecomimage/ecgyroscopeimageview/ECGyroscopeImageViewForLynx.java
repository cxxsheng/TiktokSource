package com.bytedance.android.ec.hybrid.xelement.ecomimage.ecgyroscopeimageview;

import X.C1777080wEh;
import X.RunnableC1777090wEi;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.shopping.anchorv3.AnchorV3ParamKt;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class ECGyroscopeImageViewForLynx extends LynxUI<C1777080wEh> {
    public String a;
    public Float b;
    public Float c;
    public boolean d;

    @LynxUIMethod
    public final void pause() {
        getView().g = false;
    }

    @LynxUIMethod
    public final void play() {
        getView().g = true;
    }

    @LynxUIMethod
    public final void reload() {
        C1777080wEh view = getView();
        TimonTransmit.android_view_View_post(view.a, new RunnableC1777090wEi(view));
        view.j = 0L;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onPropsUpdated() {
        super.onPropsUpdated();
        if (AnchorV3ParamKt.isNotNullOrEmpty(this.a) && this.b != null && this.c != null && this.d) {
            C1777080wEh view = getView();
            TimonTransmit.android_view_View_post(view.a, new RunnableC1777090wEi(view));
            this.d = false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECGyroscopeImageViewForLynx(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        Intrinsics.checkNotNull(context);
        return new C1777080wEh(context);
    }

    @LynxProp(name = "image-height-scale")
    public final void setImageHeightScale(float f) {
        this.c = Float.valueOf(f);
        getView().setImageScaleY(f);
    }

    @LynxProp(name = "image-width-scale")
    public final void setImageWidthScale(float f) {
        this.b = Float.valueOf(f);
        getView().setImageScaleX(f);
    }

    @LynxProp(name = "src")
    public final void setSrc(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!TextUtils.equals(url, this.a)) {
            this.d = true;
            this.a = url;
            getView().setSrc(url);
        }
    }
}
