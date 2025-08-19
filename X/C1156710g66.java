package X;

import com.bytedance.ug.sdk.luckycat.impl.model.SchemaUIConfig;
import com.bytedance.ug.sdk.luckycat.impl.popup.utils.LuckyCatPopupConfig;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g66, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1156710g66 {
    @JvmStatic
    public static LuckyCatPopupConfig LIZ(String str) {
        SchemaUIConfig schemaUIConfig = SchemaUIConfig.createConfig(str);
        Intrinsics.checkExpressionValueIsNotNull(schemaUIConfig, "schemaUIConfig");
        int height = schemaUIConfig.getHeight();
        int width = schemaUIConfig.getWidth();
        int heightPercent = schemaUIConfig.getHeightPercent();
        int widthPercent = schemaUIConfig.getWidthPercent();
        double aspectRatio = schemaUIConfig.getAspectRatio();
        int radius = schemaUIConfig.getRadius();
        String maskColor = schemaUIConfig.getMaskColor();
        boolean zIsCloseByMask = schemaUIConfig.isCloseByMask();
        String popupEnterType = schemaUIConfig.getPopupEnterType();
        String popupEnterType2 = schemaUIConfig.getPopupEnterType();
        String originContainerID = schemaUIConfig.getOriginContainerID();
        boolean zIsPreloadPopup = schemaUIConfig.isPreloadPopup();
        boolean zIsBlockBackPress = schemaUIConfig.isBlockBackPress();
        schemaUIConfig.isUseDialogFullScreenStyle();
        LuckyCatPopupConfig luckyCatPopupConfig = new LuckyCatPopupConfig();
        luckyCatPopupConfig.setHeight(height);
        luckyCatPopupConfig.setWidth(width);
        luckyCatPopupConfig.setHeightPercent(heightPercent);
        luckyCatPopupConfig.setWidthPercent(widthPercent);
        luckyCatPopupConfig.setAspectRatio(aspectRatio);
        luckyCatPopupConfig.setRadius(radius);
        Intrinsics.checkExpressionValueIsNotNull(maskColor, "maskColor");
        luckyCatPopupConfig.setMaskColor(maskColor);
        luckyCatPopupConfig.setCloseByMask(zIsCloseByMask);
        luckyCatPopupConfig.setPopupEnterType(popupEnterType);
        luckyCatPopupConfig.setPopupExitType(popupEnterType2);
        luckyCatPopupConfig.setOriginContainerId(originContainerID);
        luckyCatPopupConfig.setPreload(zIsPreloadPopup);
        luckyCatPopupConfig.setBlockBackPress(zIsBlockBackPress);
        luckyCatPopupConfig.setUseDialogFullScreenStyle(schemaUIConfig.isUseDialogFullScreenStyle());
        return luckyCatPopupConfig;
    }
}
