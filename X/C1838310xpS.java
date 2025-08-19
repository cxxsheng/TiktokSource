package X;

import com.bytedance.ies.xbridge.XBridgePlatformType;
import com.bytedance.ies.xbridge.model.idl.CompletionBlock;
import com.bytedance.ies.xbridge.model.idl.XBaseParamModel;
import com.ss.android.ugc.aweme.im.sdk.group.utils.CreateGroupHelper;
import com.ss.android.ugc.aweme.im.service.model.CreateGroupParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS259S0300000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0xpS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838310xpS extends AbstractC1838340xpV {
    public long d;

    @Override // com.bytedance.ies.xbridge.bridgeInterfaces.XCoreIDLBridgeMethod
    public final void handle(XBaseParamModel xBaseParamModel, CompletionBlock callback, XBridgePlatformType type) {
        InterfaceC1838320xpT params = (InterfaceC1838320xpT) xBaseParamModel;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(type, "type");
        this.d = System.currentTimeMillis();
        List<String> uidList = params.getUidList();
        Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(params.getGroupCreateType());
        String createSource = params.getCreateSource();
        String groupName = params.getGroupName();
        String groupDesc = params.getGroupDesc();
        String enterFrom = params.getEnterFrom();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> bizExtension = params.getBizExtension();
        if (bizExtension != null) {
            for (Map.Entry<String, Object> entry : bizExtension.entrySet()) {
                linkedHashMap.put(entry.getKey(), entry.getValue().toString());
            }
        }
        if (uidList.isEmpty()) {
            CompletionBlock.DefaultImpls.onFailure$default(callback, 2, "uidList 为空", null, 4, null);
            C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "v", null);
            return;
        }
        if (intOrNull != null) {
            CreateGroupParams.Companion.getClass();
            if (CreateGroupParams.allTypes.contains(intOrNull)) {
                if (groupName != null && groupName.length() > 20) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 4, "群名称过长", null, 4, null);
                    C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "群名称过长", null);
                    return;
                }
                if (groupDesc != null && groupDesc.length() > 30) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 5, "群简介过长", null, 4, null);
                    C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "群简介过长", null);
                    return;
                }
                if (enterFrom.length() == 0) {
                    CompletionBlock.DefaultImpls.onFailure$default(callback, 6, "enterFrom为空", null, 4, null);
                    C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "enterFrom为空", null);
                    return;
                }
                C1838230xpK.LIZ(enterFrom, this.a);
                CreateGroupHelper createGroupHelper = C1754310vdy.LIZ;
                C1838280xpP c1838280xpP = new C1838280xpP();
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = uidList.iterator();
                while (it.hasNext()) {
                    Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull((String) it.next());
                    if (longOrNull != null) {
                        arrayList.add(longOrNull);
                    }
                }
                c1838280xpP.LIZJ(arrayList);
                c1838280xpP.LIZ = createSource;
                Intrinsics.checkNotNull(intOrNull);
                c1838280xpP.LIZIZ(intOrNull);
                if (groupName != null) {
                    linkedHashMap.put("group_name", groupName);
                }
                if (groupDesc != null) {
                    linkedHashMap.put("group_desc", groupDesc);
                }
                c1838280xpP.LJFF = linkedHashMap;
                c1838280xpP.LJI = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("enter_method", this.a));
                c1838280xpP.LJII = MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", enterFrom), TuplesKt.to("enter_method", this.a), TuplesKt.to("call_from", "ImCreateGroupMethod"), TuplesKt.to("qos_type", "direct_method"));
                CreateGroupParams createGroupParamsLIZ = c1838280xpP.LIZ();
                ALambdaS259S0300000_36 aLambdaS259S0300000_36 = new ALambdaS259S0300000_36(callback, (CompletionBlock<InterfaceC1838350xpW>) this, (C1838310xpS) params, (InterfaceC1838320xpT) 8);
                createGroupHelper.getClass();
                CreateGroupHelper.LIZJ(createGroupParamsLIZ, aLambdaS259S0300000_36);
                return;
            }
        }
        CompletionBlock.DefaultImpls.onFailure$default(callback, 3, "groupCreateType不存在，请检查类型", null, 4, null);
        C553401yz.LIZ(1, this.a, System.currentTimeMillis() - this.d, String.valueOf(params.toJSON()), "groupCreateType不存在，请检查类型", null);
    }
}
