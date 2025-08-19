package X;

import android.content.Context;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.services.RetrofitService;
import com.ss.android.ugc.incentive_publish.share.command.ShareGenerateCommandApi;

/* renamed from: X.0fr7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147420fr7 {
    public final Context LIZ;
    public final ShareGenerateCommandApi LIZIZ = (ShareGenerateCommandApi) RetrofitService.createIRetrofitServicebyMonsterPlugin(false).createNewRetrofit(GoldBoosterKtxKt.LIZ).create(ShareGenerateCommandApi.class);

    public C1147420fr7(Context context) {
        this.LIZ = context;
    }
}
