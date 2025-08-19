package X;

import android.content.Context;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.sticker.HalfDetailPageSchemaBlackList;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iES, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1238770iES {
    public static final boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        ArrayList arrayList = new ArrayList();
        arrayList.add("ScanNewActivity");
        DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class().getClass();
        arrayList.add("VideoRecordNewActivity");
        arrayList.add("AwemeAppDebugApplication");
        arrayList.add("FastbotActivity");
        arrayList.addAll((List) HalfDetailPageSchemaBlackList.LIZIZ.getValue());
        return arrayList.contains(context.getClass().getSimpleName());
    }
}
