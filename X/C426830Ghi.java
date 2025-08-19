package X;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.Set;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ghi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C426830Ghi implements InterfaceC426440Gh5 {
    @Override // X.InterfaceC426440Gh5
    public final void LJ(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426440Gh5
    public final Map<String, String> LIZJ() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZLLL(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // X.InterfaceC426440Gh5
    public final Set<String> LIZIZ(C426320Ggt<VideoPublishEditModel> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        return SetsKt__SetsKt.emptySet();
    }

    @Override // X.InterfaceC426440Gh5
    public final void LIZ(C426320Ggt<VideoPublishEditModel> params) throws IOException {
        Intrinsics.checkNotNullParameter(params, "params");
        Bitmap bitmapLIZIZ = C757550Tgs.LIZIZ(null);
        if (bitmapLIZIZ != null) {
            AwemeDraft awemeDraft = params.LIZIZ;
            Intrinsics.checkNotNull(awemeDraft);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("image_template_");
            sb.append(System.currentTimeMillis());
            File fileLJII = C2268221DjV.LIZ().LJLL().LJ(awemeDraft.LJJIII()).LJII(StringBuilderCache.release(sb), DraftResourceType.IMAGE_TEMPLATE);
            if (!fileLJII.exists()) {
                File parentFile = fileLJII.getParentFile();
                if (parentFile != null) {
                    parentFile.mkdirs();
                }
                fileLJII.createNewFile();
            }
            if (C1120920fAN.LIZLLL(70, Bitmap.CompressFormat.JPEG, bitmapLIZIZ, fileLJII)) {
                awemeDraft.LJZI().setPreviewPath(fileLJII.getAbsolutePath());
            }
        }
    }
}
