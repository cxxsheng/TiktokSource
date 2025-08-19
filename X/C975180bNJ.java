package X;

import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bNJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C975180bNJ {
    public final String LIZ;
    public String LIZIZ;
    public Uri LIZJ;
    public UrlModel LIZLLL;
    public int LJ;
    public final Map<String, String> LJFF;

    public C975180bNJ() {
        this.LIZ = "";
        this.LIZIZ = "";
        Uri EMPTY = Uri.EMPTY;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        this.LIZJ = EMPTY;
        this.LIZLLL = new UrlModel();
        this.LJ = -1;
        C965350b7S.LIZ.getClass();
        Map<String, String> mapLJI = C965350b7S.LIZIZ.LJI();
        Intrinsics.checkNotNull(mapLJI);
        this.LJFF = mapLJI;
        this.LIZ = "background";
        Uri uri = Uri.parse("https://p26-douyinug.byteimg.com/tos-cn-i-z7tjxiuuom/5c3a5b582b30d1615f8667c2e9440a9e.png~tplv-z7tjxiuuom-image.image");
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.LIZJ = uri;
        String str = mapLJI.get("background_model");
        if (!TextUtils.isEmpty(str)) {
            try {
                Object objFromJson = new Gson().fromJson(str, UrlModel.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                this.LIZLLL = (UrlModel) objFromJson;
                this.LJ = 3;
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.cle11.uni24", "churmod", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log(4, "iconModel", "urlModel parse exception");
                return;
            }
        }
        Map<String, String> map = this.LJFF;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append("_url");
        String str2 = map.get(StringBuilderCache.release(sb));
        if (!TextUtils.isEmpty(str2)) {
            Uri uri2 = Uri.parse(str2);
            Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
            this.LIZJ = uri2;
            this.LJ = 2;
            return;
        }
        String str3 = this.LJFF.get(this.LIZ);
        if (!TextUtils.isEmpty(str3)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str3);
            sb2.append(".png");
            this.LIZIZ = StringBuilderCache.release(sb2);
            this.LJ = 1;
        }
    }
}
