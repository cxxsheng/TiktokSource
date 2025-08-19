package com.bytedance.android.live.broadcastgame.xplay;

import X.C0PDI;
import X.C12M5;
import X.C1465750o8Y;
import X.C1466840oAJ;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes25.dex */
public interface XplayApi {
    @GET("/webcast/anchor_mount/continue_play")
    Single<ExtraResponse<C1465750o8Y, OpenPlatformRespExtra>> continuePlay(@Query("start_id") long j, @Query(Constants.APP_ID) String str, @Query("room_id") long j2);

    @GET("/webcast/anchor_mount/interact_entrance/target_cell/")
    Single<ExtraResponse<GetInteractEntranceCellResponse, OpenPlatformRespExtra>> getInteractEntranceItem(@Query(Constants.APP_ID) String str, @Query("live_scene") int i, @Query("room_id") long j);

    @GET("/webcast/profit_open_game/interact_game/live_data")
    Observable<C12M5<Object>> getLiveData(@Query("mini_app") String str, @Query("room_id") long j);

    @GET("/webcast/openapi/webcastmate/token")
    Single<ExtraResponse<C0PDI, OpenPlatformRespExtra>> getToken(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("need_rtc_info") boolean z, @Query("is_continue_play") boolean z2);

    @GET("/webcast/profit_open_game/anchor/app_guide")
    Single<ExtraResponse<C1466840oAJ, OpenPlatformRespExtra>> switchToGuide(@Query("mini_app_id") String str, @Query("guide_type") int i);

    @ProtoMessage("webcast.open.anchor_mount_mobile.GetInteractEntranceCellResponse.ResponseData")
    /* loaded from: classes51.dex */
    public static final class GetInteractEntranceCellResponse implements InterfaceC2508409lX {
        public static final C21247717yi c;

        @SerializedName("cell")
        public final InteractEntranceCell a;
        public final transient ReflectiveFlexDataNode b;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof GetInteractEntranceCellResponse) && Intrinsics.areEqual(this.a, ((GetInteractEntranceCellResponse) obj).a);
        }

        @Override // X.InterfaceC2508409lX
        public final FlexDataNode getDataNode() {
            return this.b;
        }

        public final int hashCode() {
            InteractEntranceCell interactEntranceCell = this.a;
            if (interactEntranceCell == null) {
                return 0;
            }
            return interactEntranceCell.hashCode();
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetInteractEntranceCellResponse(interactEntranceItem=");
            sb.append(this.a);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final InteractEntranceCell LIZ() {
            return this.a;
        }

        public GetInteractEntranceCellResponse() {
            this((InteractEntranceCell) null);
        }

        static {
            InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("cell", 1, new C21247617yh("webcast.api.stamp.InteractEntranceCell"), AFLambdaS301S0000000_5.get$arr$(475))};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GetInteractEntranceCellResponse.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.open.anchor_mount_mobile.GetInteractEntranceCellResponse.ResponseData");
            ArrayList arrayList = new ArrayList();
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[0];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            c = new C21247717yi(GetInteractEntranceCellResponse.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
        }

        public GetInteractEntranceCellResponse(InteractEntranceCell interactEntranceCell) {
            this.a = interactEntranceCell;
            this.b = new ReflectiveFlexDataNode(this);
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public GetInteractEntranceCellResponse(ProtoReader reader) {
            this((InteractEntranceCell) null);
            Intrinsics.checkNotNullParameter(reader, "reader");
            ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
            this.b = reflectiveFlexDataNode;
            reflectiveFlexDataNode.initWith(reader, c);
        }
    }
}
