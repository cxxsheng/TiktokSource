package X;

import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.live.RoomAuthStatus;
import com.bytedance.android.livesdkapi.depend.model.live.RoomOthersData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamRecognitionCandidate;
import com.bytedance.android.livesdkapi.depend.model.live.StreamRecognitionContainers;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionBusiness;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionButton;
import com.bytedance.android.livesdkapi.imagerecognition.ImageRecognitionEntry;
import com.bytedance.android.livesdkapi.imagerecognition.ScaleConfig;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sGm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624610sGm {
    public static final /* synthetic */ int LIZ = 0;

    public static C1624630sGo LIZJ() {
        C1624630sGo value = C1624650sGq.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return value;
    }

    public static ImageRecognitionButton LIZIZ(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        RoomAuthStatus roomAuthStatus = DataCenterExtensionsKt.room(dataCenter).getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.isEnableClearEntranceOption()) {
            return LIZ(dataCenter, ImageRecognitionEntry.ClearScreen);
        }
        LJFF("RoomAuth", ImageRecognitionEntry.ClearScreen);
        return null;
    }

    public static ImageRecognitionButton LIZLLL(DataCenter dataCenter) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        RoomAuthStatus roomAuthStatus = DataCenterExtensionsKt.room(dataCenter).getRoomAuthStatus();
        if (roomAuthStatus != null && roomAuthStatus.isEnableLongPressOption()) {
            return LIZ(dataCenter, ImageRecognitionEntry.LongPressPanel);
        }
        LJFF("RoomAuth", ImageRecognitionEntry.LongPressPanel);
        return null;
    }

    public static ScaleConfig LJ(int i) {
        C1624640sGp c1624640sGp;
        Map<Integer, C1624640sGp> mapLJ = LIZJ().LJ();
        if (mapLJ != null && (c1624640sGp = mapLJ.get(Integer.valueOf(i))) != null) {
            return new ScaleConfig(c1624640sGp.LIZLLL(), c1624640sGp.LIZIZ(), c1624640sGp.LIZ(), c1624640sGp.LIZJ());
        }
        return null;
    }

    public static void LJFF(String str, ImageRecognitionEntry imageRecognitionEntry) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disabled entry=");
        sb.append(imageRecognitionEntry);
        sb.append(" reason=");
        sb.append(str);
        C0B0F.LIZ(StringBuilderCache.release(sb));
    }

    public static ImageRecognitionButton LIZ(DataCenter dataCenter, ImageRecognitionEntry imageRecognitionEntry) {
        boolean z;
        StreamRecognitionContainers recognitionContainers;
        List<StreamRecognitionCandidate> list;
        ImageRecognitionButton imageRecognitionButtonProvide;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User = iUserService.user()) != null && interfaceC1485280oe3User.isLogin()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            LJFF("not login", imageRecognitionEntry);
            return null;
        }
        if (((Number) dataCenter.get("data_link_state", (String) 0)).intValue() > 2) {
            LJFF("link state", imageRecognitionEntry);
            return null;
        }
        C1624630sGo value = C1624650sGq.LIZ.getValue();
        List<Integer> listLJFF = value.LJFF();
        if (listLJFF == null) {
            listLJFF = CollectionsKt__CollectionsKt.emptyList();
        }
        if (!value.LIZ()) {
            LJFF("setting", imageRecognitionEntry);
            return null;
        }
        RoomOthersData roomOthersData = DataCenterExtensionsKt.room(dataCenter).others;
        if (roomOthersData != null && (recognitionContainers = roomOthersData.getRecognitionContainers()) != null && (list = recognitionContainers.recognitionCandidates) != null && !list.isEmpty()) {
            for (StreamRecognitionCandidate streamRecognitionCandidate : list) {
                if (listLJFF.contains(Integer.valueOf(streamRecognitionCandidate.scene))) {
                    LJFF("in block list", imageRecognitionEntry);
                } else {
                    ImageRecognitionBusiness imageRecognitionBusiness = (ImageRecognitionBusiness) ((HashMap) C1624620sGn.LIZ).get(Integer.valueOf(streamRecognitionCandidate.scene));
                    if (imageRecognitionBusiness != null && (imageRecognitionButtonProvide = imageRecognitionBusiness.provide(imageRecognitionEntry)) != null && imageRecognitionButtonProvide.canShow()) {
                        return imageRecognitionButtonProvide;
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("no available candidate. candidate num is ");
            sb.append(list.size());
            LJFF(StringBuilderCache.release(sb), imageRecognitionEntry);
            return null;
        }
        LJFF("no server data", imageRecognitionEntry);
        return null;
    }
}
