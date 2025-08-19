package X;

import android.text.TextUtils;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.videoview.urlselector.Input;
import com.ss.android.ugc.playerkit.videoview.urlselector.Output;
import com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook;
import java.util.HashSet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13NV, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13NV implements VideoUrlHook {
    public static final C13NV a = new C13NV();
    public static final HashSet<String> b = new HashSet<>();

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean LIZIZ() {
        return VideoUrlHook.CC.$default$isEnableOnRetry(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final String getName() {
        return "LocalVideoUrlHook";
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean hookBeforeSelect() {
        return VideoUrlHook.CC.$default$hookBeforeSelect(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final /* synthetic */ boolean isValid() {
        return VideoUrlHook.CC.$default$isValid(this);
    }

    @Override // com.ss.android.ugc.playerkit.videoview.urlselector.VideoUrlHook
    public final Output process(VideoUrlHook.Chain chain) {
        SimVideoUrlModel urlModel;
        Output outputProceed = null;
        if (chain != null) {
            Input input = chain.input();
            if (input != null && (urlModel = input.getUrlModel()) != null) {
                if (b.contains(urlModel.getSourceId()) && !TextUtils.isEmpty(urlModel.getUri())) {
                    return new Output(urlModel.getUri(), this, input);
                }
                if (chain == null) {
                    return null;
                }
                return chain.proceed(input);
            }
            if (chain != null) {
                outputProceed = chain.proceed(input);
            }
        }
        Intrinsics.checkNotNull(outputProceed);
        return outputProceed;
    }
}
