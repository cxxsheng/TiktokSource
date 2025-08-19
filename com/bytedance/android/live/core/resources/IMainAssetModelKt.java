package com.bytedance.android.live.core.resources;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class IMainAssetModelKt {
    public static final AnchorGuide LIZ(IAssetsModel iAssetsModel) {
        Intrinsics.checkNotNullParameter(iAssetsModel, "<this>");
        IMainAssetModel iMainAssetModel = (IMainAssetModel) iAssetsModel.castToOrNull(IMainAssetModel.class);
        if (iMainAssetModel != null) {
            return iMainAssetModel.getAnchorGuide();
        }
        return null;
    }
}
