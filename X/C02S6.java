package X;

import android.content.Intent;
import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.poi.data.PoiCommentImage;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.02S6, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02S6 {
    public final ArrayList<PoiCommentImage> LIZ = new ArrayList<>();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiContributionImageData(commentImageList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C02S6(Intent intent) {
        Uri data;
        String queryParameter;
        ArrayList arrayList;
        List listTake;
        Serializable serializableExtra = intent != null ? intent.getSerializableExtra("poi_comment_image_list") : null;
        if ((serializableExtra instanceof ArrayList) && (arrayList = (ArrayList) serializableExtra) != null && (listTake = CollectionsKt___CollectionsKt.take(arrayList, 35)) != null) {
            for (Object obj : listTake) {
                if (obj instanceof PoiCommentImage) {
                    this.LIZ.add(obj);
                }
            }
        }
        if (intent != null && (data = intent.getData()) != null && data.isHierarchical() && (queryParameter = data.getQueryParameter(MiPushMessage.KEY_EXTRA)) != null && queryParameter.length() != 0) {
            try {
                Object objFromJson = GsonUtil.getGson().fromJson(new JSONObject(URLDecoder.decode(queryParameter, "UTF-8")).optString("poi_comment_image_list"), new TypeToken<List<? extends PoiCommentImage>>() { // from class: X.02S7
                }.getType());
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                Result.m1866constructorimpl(Boolean.valueOf(this.LIZ.addAll((List) objFromJson)));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.h.poi227", "obtimlifsc", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
    }
}
