package X;

import android.text.TextUtils;
import com.ss.android.ttve.nativePort.TEEffectUtils;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.IFetchResourceListener;
import com.ss.ugc.effectplatform.algorithm.AlgorithmModelResourceFinder;
import com.ss.ugc.effectplatform.algorithm.AlgorithmResourceManager;
import java.net.URI;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RT7, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RT7 {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(final C0RTB c0rtb) {
        final String audioAECResnet44KModelName = TEEffectUtils.getAudioAECResnet44KModelName();
        DownloadableModelSupport.getInstance().fetchResourcesByRequirementsAndModelNames(new String[]{"AudioAECModel"}, MapsKt__MapsKt.mutableMapOf(new Pair("AudioAECModel", CollectionsKt__CollectionsKt.mutableListOf(audioAECResnet44KModelName))), new IFetchResourceListener() { // from class: X.0RTC
            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            public final void onFailure(Exception exception) {
                Intrinsics.checkNotNullParameter(exception, "exception");
                C0RTB c0rtb2 = c0rtb;
                if (c0rtb2 != null) {
                    c0rtb2.onFail(exception);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.IFetchResourceListener
            public final void onSuccess(long j) {
                AlgorithmModelResourceFinder resourceFinder = AlgorithmResourceManager.Companion.getInstance().getResourceFinder();
                String str = audioAECResnet44KModelName;
                Intrinsics.checkNotNull(str);
                String strRealFindResourceUri = resourceFinder.realFindResourceUri(0, null, str);
                if (TextUtils.isEmpty(strRealFindResourceUri)) {
                    C0RTB c0rtb2 = c0rtb;
                    if (c0rtb2 != null) {
                        c0rtb2.onSuccess("");
                        return;
                    }
                    return;
                }
                String path = URI.create(strRealFindResourceUri).getPath();
                C0RTB c0rtb3 = c0rtb;
                if (c0rtb3 != null) {
                    Intrinsics.checkNotNull(path);
                    c0rtb3.onSuccess(path);
                }
            }
        });
    }
}
