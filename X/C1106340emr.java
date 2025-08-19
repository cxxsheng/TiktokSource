package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.pendant_base.dylite_video_task.IDyliteVideoTaskApi;

/* renamed from: X.0emr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106340emr {
    public final IDyliteVideoTaskApi LIZ;
    public final String LIZIZ;

    public C1106340emr(String str, String str2) {
        this.LIZIZ = "";
        if (StringUtilsKt.isNonNullOrEmpty(str2)) {
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                if (str == null) {
                    str = "";
                }
            } else {
                str = AppContextManager.getApiHost().API_HOST_I_SNSSDK;
            }
            this.LIZIZ = str2 == null ? "" : str2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append(str);
            this.LIZ = (IDyliteVideoTaskApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(StringBuilderCache.release(sb)).build().create(IDyliteVideoTaskApi.class);
        }
    }
}
