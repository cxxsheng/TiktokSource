package X;

import android.net.Uri;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N9z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C593640N9z {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Fragment page, String mallSchema) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(mallSchema, "mallSchema");
        if (mallSchema.length() == 0) {
            Lazy lazy = ECMallLogUtil.LIZ;
            C0NFT c0nft = C0NFT.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mallSchema is empty.");
            sb.append(", mallSchema: ");
            sb.append(mallSchema);
            ECMallLogUtil.LIZIZ(c0nft, StringBuilderCache.release(sb));
            C1026830cic.LIZIZ(new IllegalArgumentException("mallSchema is empty."));
            return;
        }
        String queryParameter = Uri.parse(mallSchema).getQueryParameter("source_btm_token");
        BtmSDK.INSTANCE.updateBtmPage(page, queryParameter);
        if (queryParameter == null || queryParameter.length() == 0) {
            Lazy lazy2 = ECMallLogUtil.LIZ;
            C0NFT c0nft2 = C0NFT.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("schema缺少source_btm_token");
            sb2.append(", schema: ");
            sb2.append(mallSchema);
            ECMallLogUtil.LIZIZ(c0nft2, StringBuilderCache.release(sb2));
            EnsureManager.ensureNotReachHere(new IllegalArgumentException("schema缺少source_btm_token"));
        }
    }
}
