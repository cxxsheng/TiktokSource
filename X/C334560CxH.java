package X;

import android.text.TextUtils;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv3.repository.dto.RecommendInShopProductStruct;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* renamed from: X.0CxH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C334560CxH extends CommonActionHandler<C319500CXp> {
    public final AnchorV4VM a;

    public C334560CxH(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    public static String LIZ(int i, boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("a1.b8094.c140930.d123011_i");
            sb.append(i + 1);
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("a1.b8094.c14667.d7374_i");
        sb2.append(i + 1);
        return StringBuilderCache.release(sb2);
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<C319500CXp> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        Object obj;
        String str;
        Object obj2;
        Number number;
        Object obj3;
        Map map2;
        Object obj4;
        Object obj5;
        String string;
        Double doubleOrNull;
        Intrinsics.checkNotNullParameter(action, "action");
        CheckParamResult.Companion companion = CheckParamResult.Companion;
        Map map3 = null;
        if (map != null) {
            obj = map.get("is_instant_revision");
        } else {
            obj = null;
        }
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        int iIntValue = 0;
        if (!TextUtils.isEmpty(str)) {
            if (map != null && (obj5 = map.get("index")) != null && (string = obj5.toString()) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(string)) != null) {
                iIntValue = (int) doubleOrNull.doubleValue();
            }
        } else {
            if (map != null) {
                obj2 = map.get("index");
            } else {
                obj2 = null;
            }
            if (!(obj2 instanceof Number) || (number = (Number) obj2) == null) {
                number = 0;
            }
            iIntValue = number.intValue();
        }
        C336550D1e c336550D1e = C336550D1e.LIZ;
        if (map != null) {
            obj3 = map.get("item");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof Map) {
            map2 = (Map) obj3;
        } else {
            map2 = null;
        }
        c336550D1e.getClass();
        RecommendInShopProductStruct recommendInShopProductStruct = (RecommendInShopProductStruct) C336550D1e.LIZ(RecommendInShopProductStruct.class, map2);
        if (map != null) {
            obj4 = map.get("params");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof Map) {
            map3 = (Map) obj4;
        }
        return companion.normalResult(new C319500CXp(recommendInShopProductStruct, iIntValue, map3, !TextUtils.isEmpty(str)));
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0114  */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext r25, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction r26, X.C319500CXp r27, com.bytedance.android.ecom.arch.slice.action.ActionUIContext r28) {
        /*
            Method dump skipped, instructions count: 533
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C334560CxH.onHandle(com.bytedance.android.ecom.arch.slice.action.ActionContext, com.bytedance.android.ecom.arch.slice.action.SlcCommonAction, java.lang.Object, com.bytedance.android.ecom.arch.slice.action.ActionUIContext):void");
    }
}
