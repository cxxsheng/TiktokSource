package com.alibaba.gaiax.api;

import android.content.Context;
import android.view.View;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import kotlin.jvm.functions.Function1;

/* loaded from: classes46.dex */
public interface IGXRegisterCenter {

    public static final class DefaultImpls {
    }

    IGXRegisterCenter registerExtensionBizMapRelation(GXRegisterCenterApi.GXIExtensionBizMap gXIExtensionBizMap);

    IGXRegisterCenter registerExtensionColor(GXRegisterCenterApi.GXIExtensionColor gXIExtensionColor);

    IGXRegisterCenter registerExtensionDataBinding(GXRegisterCenterApi.GXIExtensionDataBinding gXIExtensionDataBinding);

    IGXRegisterCenter registerExtensionException(GXRegisterCenterApi.GXIExtensionException gXIExtensionException);

    IGXRegisterCenter registerExtensionExpression(GXRegisterCenterApi.GXIExtensionExpression gXIExtensionExpression);

    IGXRegisterCenter registerExtensionFontFamily(GXRegisterCenterApi.GXIExtensionFontFamily gXIExtensionFontFamily);

    IGXRegisterCenter registerExtensionSize(GXRegisterCenterApi.GXIExtensionSize gXIExtensionSize);

    IGXRegisterCenter registerExtensionStaticProperty(GXRegisterCenterApi.GXIExtensionStaticProperty gXIExtensionStaticProperty);

    IGXRegisterCenter registerExtensionTemplateSource(GXRegisterCenterApi.GXIExtensionTemplateSource gXIExtensionTemplateSource, int i);

    IGXRegisterCenter registerExtensionViewClass(GXRegisterCenterApi.GXIExtensionViewClass gXIExtensionViewClass);

    IGXRegisterCenter registerExtensionViewSupport(String str, Class<?> cls);

    IGXRegisterCenter registerExtensionViewSupport(String str, Function1<? super Context, ? extends View> function1);

    IGXRegisterCenter registerGXMonitor(GXRegisterCenterApi.GXMonitor gXMonitor);

    IGXRegisterCenter registerImageLoader(GXRegisterCenterApi.GXImageLoader gXImageLoader);

    void reset();
}
