package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.feedback.FeedbackCard;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.feedback.light.context.LightFeedbackContext;
import com.bytedance.android.livesdk.feedback.service.FeedbackHideCode;
import com.bytedance.android.livesdk.feedback.service.LiveRoomPublicScreenFeedbackConfig;
import com.bytedance.android.livesdk.feedback.service.RoomLightFeedbackConfig;
import com.bytedance.android.livesdk.feedback.service.RoomPublicScreenEmojiFeedbackConfig;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.live.datacontext.ConstantKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0ZVs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C905050ZVs extends LightFeedbackContext {
    public static final /* synthetic */ KProperty<Object>[] A;
    public DataCenter x;
    public final C951570alE y;
    public final InterfaceC1702306eo<C0ZW3> z;

    @Override // X.C0ZW2
    public final InterfaceC1702306eo<C0ZW3> xd0() {
        return this.z;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C905050ZVs.class, "_feedbackConfigService", "get_feedbackConfigService()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        A = new KProperty[]{propertyReference1Impl};
    }

    public C905050ZVs() {
        C951570alE c951570alELIZ = ConstantKt.LIZ(this, new C0ZW3() { // from class: X.04WD
            public final List<C04WE> LIZ = new ArrayList();

            @Override // X.C0ZW3
            public final List<C04WE> LJ() {
                return this.LIZ;
            }

            @Override // X.C0ZW3
            public final void LIZ() {
                Iterator<C04WE> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZJ(FeedbackHideCode.REMOVE_DATA);
                }
            }

            @Override // X.C0ZW3
            public final void LIZIZ() {
                Iterator<C04WE> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    C0ZS5 c0zs5LJ = it.next().LJ();
                    if (c0zs5LJ != null) {
                        c0zs5LJ.reset();
                    }
                }
            }

            @Override // X.C0ZW3
            public final void LIZJ() {
                Iterator<C04WE> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ();
                }
            }

            @Override // X.C0ZW3
            public final void LIZLLL() {
                Iterator<C04WE> it = this.LIZ.iterator();
                while (it.hasNext()) {
                    it.next().onLeaveRoom();
                }
                ((ArrayList) this.LIZ).clear();
            }

            @Override // X.C0ZW3
            public final void LJFF(List<? extends C04WE> configs) {
                Intrinsics.checkNotNullParameter(configs, "configs");
                ArrayList arrayList = (ArrayList) this.LIZ;
                arrayList.clear();
                arrayList.addAll(configs);
            }
        }, AFLambdaS390S0000000_32.get$arr$(328));
        this.y = c951570alELIZ;
        this.z = (InterfaceC1702306eo) c951570alELIZ.LIZ(this, A[0]);
    }

    public final boolean fl1() {
        Room room;
        FeedItem feedItemZU0;
        Room room2;
        FeedbackCard feedbackCard;
        Integer num;
        DataCenter dataCenter = this.x;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            long roomId = room.getRoomId();
            C0ZSC c0zscLIZ = C279640Aqt.LIZ();
            if (c0zscLIZ != null && (feedItemZU0 = c0zscLIZ.zU0(roomId)) != null && (room2 = feedItemZU0.getRoom()) != null && (feedbackCard = room2.mFeedbackCard) != null && (num = feedbackCard.feedbackType) != null && num.intValue() == 10) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0ZW2
    public final String getLynxUrl() {
        if (fl1()) {
            String strLIZ = C905080ZVv.LIZ.getValue().LIZ();
            if (strLIZ == null) {
                return "https://lf-webcast-gr-sourcecdn.bytegecko.com/obj/byte-gurd-source-gr/webcast/mono/lynx/community_feedback_lynx_douyin/pages/live_discuss_feedback/template.js";
            }
            return strLIZ;
        }
        return C905060ZVt.LIZ.getValue().LIZIZ();
    }

    @Override // X.C0ZW2
    public final String getWebUrl() {
        if (fl1()) {
            String strLIZIZ = C905080ZVv.LIZ.getValue().LIZIZ();
            if (strLIZIZ == null) {
                return "";
            }
            return strLIZIZ;
        }
        return C905060ZVt.LIZ.getValue().LIZJ();
    }

    @Override // X.C0ZW2
    public final void q40(final DataCenter dataCenter) {
        this.x = dataCenter;
        if (dataCenter != null && DataCenterExtensionsKt.isPortrait(dataCenter, true)) {
            long roomId = DataCenterExtensionsKt.room(dataCenter).getRoomId();
            String ownerUserIdString = DataCenterExtensionsKt.room(dataCenter).getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            final C904080ZRz c904080ZRz = new C904080ZRz(roomId, ownerUserIdString);
            long roomId2 = DataCenterExtensionsKt.room(dataCenter).getRoomId();
            String ownerUserIdString2 = DataCenterExtensionsKt.room(dataCenter).getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
            List<? extends C04WE> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new RoomLightFeedbackConfig(this, c904080ZRz, dataCenter) { // from class: X.0ZSB
                @Override // com.bytedance.android.livesdk.feedback.service.RoomLightFeedbackConfig, X.C04WE
                public final FeedbackCard LIZLLL(long j) {
                    FeedItem feedItemZU0;
                    Room room;
                    FeedbackCard feedbackCard;
                    Integer num;
                    C0ZSC c0zscLIZ = C279640Aqt.LIZ();
                    if (c0zscLIZ == null || (feedItemZU0 = c0zscLIZ.zU0(j)) == null || (room = feedItemZU0.getRoom()) == null || (feedbackCard = room.mFeedbackCard) == null || (num = feedbackCard.inflowFeedbackType) == null || num.intValue() != 6) {
                        return null;
                    }
                    return feedbackCard;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(this, c904080ZRz, dataCenter);
                    Intrinsics.checkNotNullParameter(this, "lightContext");
                    Intrinsics.checkNotNullParameter(c904080ZRz, "feedbackSession");
                }
            }, new RoomPublicScreenEmojiFeedbackConfig(this, new C904080ZRz(roomId2, ownerUserIdString2), dataCenter));
            if (new SSettingKey<Boolean>() { // from class: X.0OpB
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                long roomId3 = DataCenterExtensionsKt.room(dataCenter).getRoomId();
                String ownerUserIdString3 = DataCenterExtensionsKt.room(dataCenter).getOwnerUserIdString();
                Intrinsics.checkNotNullExpressionValue(ownerUserIdString3, "getOwnerUserIdString(...)");
                listMutableListOf.add(new LiveRoomPublicScreenFeedbackConfig(this, new C904080ZRz(roomId3, ownerUserIdString3), dataCenter));
            }
            ((C0ZW3) ((InterfaceC1702506eq) this.y.LIZ(this, A[0])).getValue()).LJFF(listMutableListOf);
        }
    }
}
