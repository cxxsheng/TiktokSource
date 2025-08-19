package X;

import com.bytedance.android.live.base.model.message.CombinedText;
import com.bytedance.android.live.base.model.message.DisplayItem;
import com.bytedance.android.live.base.model.message.INotifyEffectMessage;
import com.bytedance.android.live.base.model.message.ISceneConfig;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import com.bytedance.android.livesdk.interactivity.enteranim.utils.PriorityQueueManager;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rj7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603740rj7 {
    public static final int LJFF;
    public static final int LJI;
    public final HashMap<Long, LinkedList<C1599860rcr>> LIZ = new HashMap<>();
    public final HashMap<String, BaseEnterUserMessage> LIZIZ = new HashMap<>();
    public final PriorityQueueManager<BaseEnterUserMessage> LIZJ = new PriorityQueueManager<>();
    public final C1603790rjC LIZLLL;
    public boolean LJ;

    static {
        Integer value = new SettingKey<Integer>() { // from class: X.04VZ
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LJFF = value.intValue();
        Integer value2 = new SettingKey<Integer>() { // from class: X.04Va
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LJI = value2.intValue();
    }

    public C1603740rj7(boolean z) {
        C1603940rjR c1603940rjR;
        C1604160rjn c1604160rjn = new C1604160rjn();
        new SettingKey<Boolean>() { // from class: X.081k
            {
                Boolean bool = Boolean.FALSE;
            }
        }.getValue().booleanValue();
        if (z) {
            c1603940rjR = c1604160rjn.LIZ;
        } else {
            c1603940rjR = c1604160rjn.LIZIZ;
        }
        this.LIZLLL = new C1603790rjC(c1603940rjR);
    }

    public static String LIZ(BaseEnterUserMessage baseEnterUserMessage) {
        ISceneConfig sceneConfig;
        INotifyEffectMessage iNotifyEffectMessage;
        CombinedText combinedText;
        List<DisplayItem> displayItems;
        Object next;
        C2529909p0 c2529909p0;
        if (baseEnterUserMessage instanceof C1593130rS0) {
            return "TTLIVESDK_ENTER_ANIM_GAME_DOWNLOAD";
        }
        if (baseEnterUserMessage instanceof C1593160rS3) {
            return "TTLIVESDK_ENTER_ANIM_ECOM";
        }
        if (!(baseEnterUserMessage instanceof C1599860rcr)) {
            return null;
        }
        C1599860rcr userInfo = (C1599860rcr) baseEnterUserMessage;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        if (userInfo.LIZ()) {
            if (!C1408860men.LIZ.getValue().booleanValue() || (iNotifyEffectMessage = userInfo.LJIJ) == null || (combinedText = iNotifyEffectMessage.getCombinedText()) == null || (displayItems = combinedText.getDisplayItems()) == null) {
                return null;
            }
            Iterator<T> it = displayItems.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C2529909p0 c2529909p02 = ((DisplayItem) next).f;
                    if (c2529909p02 != null && c2529909p02.c) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            DisplayItem displayItem = (DisplayItem) next;
            if (displayItem == null || (c2529909p0 = displayItem.f) == null) {
                return null;
            }
            return c2529909p0.b;
        }
        INotifyEffectMessage iNotifyEffectMessage2 = userInfo.LJIJ;
        if (iNotifyEffectMessage2 == null || (sceneConfig = iNotifyEffectMessage2.getSceneConfig()) == null || !Intrinsics.areEqual(sceneConfig.getNeedAggregate(), Boolean.TRUE)) {
            return null;
        }
        return sceneConfig.getScene();
    }
}
