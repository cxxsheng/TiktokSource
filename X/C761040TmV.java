package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.domainservice.model.Asset;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.aweme.xray.feature.CreativeNPInjectParams;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0TmV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C761040TmV {
    public static Map<String, Pair<String, String>> LIZ;

    public static Asset LIZ(CreationData creationData, InfiniClipOriginalData infiniClipOriginalData, String from) {
        Object objCreateFailure;
        String originAbsolutePath;
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(from, "from");
        if (infiniClipOriginalData == null) {
            return null;
        }
        try {
            originAbsolutePath = infiniClipOriginalData.getOriginAbsolutePath();
            if (originAbsolutePath.length() == 0) {
                originAbsolutePath = infiniClipOriginalData.getOriginResourcePath();
            }
            String originResourcePath = infiniClipOriginalData.getOriginResourcePath();
            if (FileAdapterUtils.LJIJJLI(originAbsolutePath)) {
                if (LoaderUtil.INSTANCE.isNotNullOrEmpty(infiniClipOriginalData.getOriginAbsolutePath())) {
                    originAbsolutePath = infiniClipOriginalData.getOriginAbsolutePath();
                } else {
                    originAbsolutePath = C453100Hiz.LIZ(C2268221DjV.LIZIZ(), FileAdapterUtils.LJII(originResourcePath));
                    Intrinsics.checkNotNull(originAbsolutePath);
                }
            }
            C2268221DjV.LIZ().LJJJLZIJ();
            AppGenericTemplateService appGenericTemplateService = AppGenericTemplateService.LIZ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.gen13.dat.RecommendMaterialIdHelper", "getAsset", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!StringsKt__StringsJVMKt.startsWith(originAbsolutePath, CreativeNPInjectParams.LJIIIZ, true)) {
            String strValueOf = String.valueOf(infiniClipOriginalData.getAlbumId());
            String recommendMaterialId = infiniClipOriginalData.getRecommendMaterialId();
            if (recommendMaterialId == null) {
                recommendMaterialId = "";
            }
            Asset assetLIZ = C541840L6t.LIZ(originAbsolutePath, originAbsolutePath, strValueOf, recommendMaterialId, 16);
            assetLIZ.setIsUploadType(CreationReviewerExtKt.y(creationData));
            infiniClipOriginalData.setRecommendMaterialId(assetLIZ.getLocalId());
            C1098190eZi c1098190eZi = C1098190eZi.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GenericTemplateRepo generic getAssetId：");
            sb.append(assetLIZ.getLocalId());
            sb.append("  path:");
            sb.append(originAbsolutePath);
            sb.append(" from:");
            sb.append(from);
            ToolsLogUtil.i(c1098190eZi, StringBuilderCache.release(sb));
            return assetLIZ;
        }
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1098190eZi c1098190eZi2 = C1098190eZi.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("GenericTemplateRepo generic getAssetId from:");
            sb2.append(from);
            sb2.append(" error ");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(thM1869exceptionOrNullimpl);
            sb2.append(Unit.INSTANCE);
            ToolsLogUtil.e(c1098190eZi2, StringBuilderCache.release(sb2));
        }
        return null;
    }
}
