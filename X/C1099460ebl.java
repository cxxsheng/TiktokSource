package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ecom.pigeon.base.api.IOperationCallback;
import com.ss.android.ecom.pigeon.base.api.PigeonError;
import com.ss.android.ecom.pigeon.base.http.BizResponse;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ebl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1099460ebl extends C1099670ec6 {
    public final Function0<PigeonSessionInfo> LIZLLL;
    public final String LJ;
    public final String LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1099460ebl(String host, String pathPrefix, InterfaceC1100100ecn dep, Function0<PigeonSessionInfo> sessionInfoGetter) {
        super(dep, host);
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(pathPrefix, "pathPrefix");
        Intrinsics.checkNotNullParameter(dep, "dep");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        this.LIZLLL = sessionInfoGetter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("/chat/api/");
        sb.append(pathPrefix);
        sb.append("/conversation/withdraw_message");
        this.LJ = StringBuilderCache.release(sb);
        this.LJFF = "/chat/api/appbackstage/conversation/get_history_msg";
    }

    public final void LJI(String bizConversationId, String pigeonBizType, String cursor, IOperationCallback<? super BizResponse> callback) {
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(cursor, "cursor");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LIZIZ(this.LJFF, MapsKt__MapsKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType), TuplesKt.to("cursor", cursor), TuplesKt.to("bizConversationId", bizConversationId), TuplesKt.to("direction", "0")), callback);
    }

    public final void LJII(String pigeonBizType, String serverMessageId, String bizConversationId, String otherUserId, String pigeonCommerceEntityId, final IOperationCallback<? super Boolean> callback) {
        Intrinsics.checkNotNullParameter(pigeonBizType, "pigeonBizType");
        Intrinsics.checkNotNullParameter(serverMessageId, "serverMessageId");
        Intrinsics.checkNotNullParameter(bizConversationId, "bizConversationId");
        Intrinsics.checkNotNullParameter(otherUserId, "otherUserId");
        Intrinsics.checkNotNullParameter(pigeonCommerceEntityId, "pigeonCommerceEntityId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJ(this.LJ, CollectionsKt__CollectionsKt.listOf((Object[]) new Pair[]{new Pair("serverMessageId", serverMessageId), new Pair("bizConversationId", bizConversationId), new Pair("pigeonShopId", otherUserId), new Pair("pigeonCommerceEntityId", pigeonCommerceEntityId)}), MapsKt__MapsJVMKt.mapOf(TuplesKt.to("PIGEON_BIZ_TYPE", pigeonBizType)), new IOperationCallback<BizResponse>() { // from class: X.0eb9
            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onFail(PigeonError error) {
                Intrinsics.checkNotNullParameter(error, "error");
                callback.onFail(error);
            }

            @Override // com.ss.android.ecom.pigeon.base.api.IOperationCallback
            public final void onSuccess(BizResponse data) {
                Intrinsics.checkNotNullParameter(data, "data");
                callback.onSuccess(Boolean.TRUE);
            }
        });
    }
}
