package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.io.File;
import java.net.URI;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fCk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1122390fCk {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Type inference failed for: r5v0, types: [X.0fCm] */
    public static void LIZ(final String str, final Function1 function1) {
        final ?? r5 = new InterfaceC1122400fCl() { // from class: X.0fCm
            @Override // X.InterfaceC1122400fCl
            public final void onFailed(String str2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Enable VC Bach Recommend AB: ");
                sb.append(str);
                sb.append(" download failed: ");
                sb.append(str2);
                ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb));
                Function1<C0LS5, Unit> function12 = function1;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("extra msg:");
                sb2.append(str2);
                function12.invoke(new C0LS5(null, StringBuilderCache.release(sb2), 1));
            }

            @Override // X.InterfaceC1122400fCl
            public final void onSuccess(String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                String str2 = str;
                if (Intrinsics.areEqual(str2, "tt_smart_soundtrack")) {
                    C765940TuP.LIZ = path;
                } else if (Intrinsics.areEqual(str2, "tt_hashtag")) {
                    C765930TuO.LIZ = path;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Enable VC Bach Recommend AB: ");
                sb.append(str);
                sb.append(" download success");
                ToolsLogUtil.LIZ(StringBuilderCache.release(sb));
                function1.invoke(new C0LS5("success", ""));
            }
        };
        DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames(new String[]{""}, MapsKt__MapsKt.mutableMapOf(new Pair("", CollectionsKt__CollectionsKt.mutableListOf(str))), new IFetchResourceListener() { // from class: X.0fCj
            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            public final void onFailure(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                r5.onFailed(exception.getMessage());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VCBachModelFetcher: vc model download failed ");
                sb.append(exception.getMessage());
                ToolsLogUtil.LIZIZ(StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            public final void onSuccess(long j) {
                ToolsLogUtil.LIZ("VCBachModelFetcher: vc model download success");
                String str2 = "";
                try {
                    String path = URI.create(AlgorithmResourceManager.Companion.getInstance().getResourceFinder().realFindResourceUri(0, null, str)).getPath();
                    if (!TextUtils.isEmpty(path) && new File(path).exists()) {
                        Intrinsics.checkNotNull(path);
                        str2 = path;
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.rec2.VCBachModelFetcher$downloadVCModel$1", "trgfipat2", "java/lang/Exception", ProfileManager.VERSION);
                }
                if (str2.length() == 0) {
                    r5.onFailed("fetchResourcesByRequirementsAndModelNames success, but tryGetFilePatch empty");
                } else {
                    r5.onSuccess(str2);
                }
            }
        });
    }
}
