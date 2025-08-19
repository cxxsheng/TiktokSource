package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.shortvideo.upload.UploadException;
import com.ss.bduploader.BDImageInfo;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tay, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C753890Tay {
    @JvmStatic
    public static RuntimeException LIZ(BDImageInfo bDImageInfo, String extraInfo) {
        Intrinsics.checkNotNullParameter(extraInfo, "extraInfo");
        if (bDImageInfo == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(extraInfo);
            sb.append(" null info errorMsg:");
            C1374160lkp.LIZJ();
            sb.append(Unit.INSTANCE);
            return new RuntimeException(StringBuilderCache.release(sb));
        }
        if (bDImageInfo.mErrorCode == 30411) {
            ApiServerException apiServerException = new ApiServerException((int) bDImageInfo.mErrorCode);
            apiServerException.setErrorMsg(C739390Ssg.LIZJ(R.string.__res_0x7f11b557));
            Intrinsics.checkNotNull(apiServerException);
            return apiServerException;
        }
        return new UploadException(bDImageInfo);
    }
}
