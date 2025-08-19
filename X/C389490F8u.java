package X;

import Y.AObjectS21S1000000_8;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerDetailPageEnterParam;
import com.bytedance.kmp.touch_infra.commonsubscibe.data_layer.model.SubScribeManagerPageEnterParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.serialization.json.Json;

/* renamed from: X.0F8u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C389490F8u {
    public static final void LIZ(SubScribeManagerDetailPageEnterParam param) {
        Intrinsics.checkNotNullParameter(param, "param");
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        String strEncodeToString = r1.encodeToString(SubScribeManagerDetailPageEnterParam.Companion.serializer(), param);
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoCommonSubscribeManageDetailPage, param: ");
        sb.append(strEncodeToString);
        C0F81.LIZIZ(StringBuilderCache.release(sb), false);
        new LinkedHashMap().put("key_detail_page_enter_param", strEncodeToString);
        new C0FYF();
        C0FYF.LIZIZ(new AObjectS21S1000000_8(strEncodeToString, 5));
    }

    public static final void LIZIZ(String str) {
        String str2;
        if (str == null) {
            str2 = "local-test";
        } else {
            str2 = str;
        }
        SubScribeManagerPageEnterParam subScribeManagerPageEnterParam = new SubScribeManagerPageEnterParam(str2, C1F8P.LIZ().LIZIZ());
        subScribeManagerPageEnterParam.LIZ = str;
        Json.Default r1 = Json.Default;
        r1.getSerializersModule();
        String strEncodeToString = r1.encodeToString(SubScribeManagerPageEnterParam.Companion.serializer(), subScribeManagerPageEnterParam);
        CoroutineScope coroutineScope = C0F81.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gotoCommonSubscribeManagePage, param: ");
        sb.append(strEncodeToString);
        C0F81.LIZIZ(StringBuilderCache.release(sb), false);
        new LinkedHashMap().put("key_manager_page_enter_from", strEncodeToString);
        new C0FYF();
        C0FYF.LIZIZ(new AObjectS21S1000000_8(strEncodeToString, 6));
    }
}
