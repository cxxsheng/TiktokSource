package com.alibaba.gaiax.template.factory;

import com.alibaba.gaiax.GXRegisterCenter;
import com.alibaba.gaiax.api.GXRegisterCenterApi;
import com.alibaba.gaiax.template.GXIExpression;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes46.dex */
public final class GXExpressionFactory {
    public static final GXExpressionFactory INSTANCE = new GXExpressionFactory();

    public final GXIExpression create(Object obj) {
        return create(null, obj);
    }

    public final Boolean isTrue(Object obj) {
        return isTrue(null, obj);
    }

    public final String valuePath(Object obj) {
        if (obj instanceof String) {
            String str = (String) obj;
            if (StringsKt__StringsJVMKt.startsWith$default(str, "$", false, 2, null)) {
                String strSubstring = str.substring(1, str.length());
                Intrinsics.checkNotNullExpressionValue(strSubstring, "(this as java.lang.Strin…ing(startIndex, endIndex)");
                return strSubstring;
            }
        }
        return null;
    }

    public final GXIExpression create(String str, Object obj) {
        GXRegisterCenterApi.GXIExtensionExpression extensionExpression$GaiaX;
        if (obj == null || (extensionExpression$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionExpression$GaiaX()) == null) {
            return null;
        }
        return extensionExpression$GaiaX.create(str, obj);
    }

    public final Boolean isTrue(String str, Object obj) {
        GXRegisterCenterApi.GXIExtensionExpression extensionExpression$GaiaX = GXRegisterCenter.Companion.getInstance().getExtensionExpression$GaiaX();
        if (extensionExpression$GaiaX != null) {
            return Boolean.valueOf(extensionExpression$GaiaX.isTrue(str, obj));
        }
        return null;
    }
}
