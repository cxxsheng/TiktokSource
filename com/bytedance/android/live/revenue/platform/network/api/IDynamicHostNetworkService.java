package com.bytedance.android.live.revenue.platform.network.api;

import X.C0AA8;
import X.C1633160sUZ;
import X.C1643140skf;
import X.InterfaceC1458510nws;
import X.InterfaceC1633180sUb;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import com.tt.miniapphost.AppbrandHostConstants;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@BindsService(serviceFullName = "webcast.revenue.biz.foundation.NetworkService")
/* loaded from: classes27.dex */
public interface IDynamicHostNetworkService extends AioContainerService, InterfaceC1458510nws {
    @BindsRpc(rpcName = "RegisterMessage")
    Observable<C1633160sUZ> registerMessage(AioCallContext aioCallContext, @RpcParam(paramName = "method") String str, @RpcParam(paramName = "wrds") Boolean bool, @RpcParam(paramName = "wrds_subkey") String str2);

    @BindsRpc(rpcName = "SendHttp")
    Single<C1643140skf> requestHttp(@RpcParam(paramName = AppbrandHostConstants.Schema_RESERVED_FIELD.PATH) String str, @RpcParam(paramName = "method") String str2, @RpcParam(paramName = "queries") Map<String, String> map, @RpcParam(paramName = "headers") Map<String, String> map2, @RpcParam(paramName = "preferred_response_body_content_type") int i, @RpcParam(paramName = "json_body") InterfaceC1633180sUb interfaceC1633180sUb, @RpcParam(paramName = "form_body") C0AA8 c0aa8);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ContentType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ContentType[] $VALUES;
        public static final ContentType JSON;
        public static final ContentType PROTOBUF;

        public static EnumEntries<ContentType> getEntries() {
            return $ENTRIES;
        }

        public static ContentType[] values() {
            return (ContentType[]) $VALUES.clone();
        }

        static {
            ContentType contentType = new ContentType("JSON", 0);
            JSON = contentType;
            ContentType contentType2 = new ContentType("PROTOBUF", 1);
            PROTOBUF = contentType2;
            ContentType[] contentTypeArr = {contentType, contentType2};
            $VALUES = contentTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(contentTypeArr);
        }

        public static ContentType valueOf(String str) {
            return (ContentType) Enum.valueOf(ContentType.class, str);
        }

        public ContentType(String str, int i) {
        }
    }
}
