package X;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.tools.biz.render.RenderChangeFrom;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewRenderInfo;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.videoquality.watch.ChangeLog;
import com.ss.android.ugc.aweme.videoquality.watch.ChangeLogType;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;

/* renamed from: X.0Tn3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761380Tn3 {
    public static final String LIZJ(ChangeLog changeLog) {
        Intrinsics.checkNotNullParameter(changeLog, "<this>");
        String string = new JSONArray().put(FormatExtensionKtKt.toJSONObject(changeLog)).toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final String LIZIZ(PreviewRenderInfo previewRenderInfo) {
        Intrinsics.checkNotNullParameter(previewRenderInfo, "<this>");
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("canvasWidthOnSurface", Integer.valueOf(previewRenderInfo.getCanvasWidthOnSurface()));
        jsonObject.addProperty("canvasHeightOnSurface", Integer.valueOf(previewRenderInfo.getCanvasHeightOnSurface()));
        jsonObject.addProperty("originWidthOnSurface", Integer.valueOf(previewRenderInfo.getOriginWidthOnSurface()));
        jsonObject.addProperty("originalHeightOnSurface", Integer.valueOf(previewRenderInfo.getOriginalHeightOnSurface()));
        jsonObject.addProperty("renderCanvasWidth", Integer.valueOf(previewRenderInfo.getRenderCanvasWidth()));
        jsonObject.addProperty("renderCanvasHeight", Integer.valueOf(previewRenderInfo.getRenderCanvasHeight()));
        jsonObject.addProperty("resizeWidth", Integer.valueOf(previewRenderInfo.getResizeWidth()));
        jsonObject.addProperty("resizeHeight", Integer.valueOf(previewRenderInfo.getResizeHeight()));
        jsonObject.addProperty("imageFillMode", Integer.valueOf(previewRenderInfo.getImageFillMode().getMode()));
        jsonObject.addProperty("previewMode", Integer.valueOf(previewRenderInfo.getPreviewMode().getMode()));
        jsonObject.addProperty("style", previewRenderInfo.getStyle());
        jsonObject.addProperty("disableSeekAfterPrepare", Boolean.valueOf(previewRenderInfo.getDisableSeekAfterPrepare()));
        jsonObject.addProperty("imageResizeAlgorithm", Integer.valueOf(previewRenderInfo.getImageResizeAlgorithm().getAlgro()));
        jsonObject.addProperty("ratio", Float.valueOf(previewRenderInfo.getRatio()));
        String string = jsonObject.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public static final ChangeLog LIZ(String assetId, String packUuid, RenderChangeFrom action, String contents) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(contents, "contents");
        return new ChangeLog(assetId, packUuid, System.currentTimeMillis(), action, ChangeLogType.business, contents);
    }
}
