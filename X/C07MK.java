package X;

import com.bytedance.android.live.base.model.longpresspanel.ItemConfig;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.livesdk.config.LiveSettingUnloginSceneGuide;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07MK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07MK {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZJ() {
        Integer num = C07MO.LIZ.getValue().LIZ;
        if (num != null && num.intValue() == 0) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final List<ItemConfig> LIZ() {
        List<ItemConfig> list = C07MO.LIZ.getValue().LIZJ;
        if (list == null) {
            if (LiveFlavorUtils.isDylite) {
                ItemConfig itemConfig = new ItemConfig();
                itemConfig.setIdentity("live_notification");
                itemConfig.setType(2);
                itemConfig.setPriority(1900);
                ItemConfig itemConfig2 = new ItemConfig();
                itemConfig2.setIdentity("dislike_current_live");
                itemConfig2.setType(2);
                itemConfig2.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                ItemConfig itemConfig3 = new ItemConfig();
                itemConfig3.setIdentity("report");
                itemConfig3.setType(2);
                itemConfig3.setPriority(1600);
                ItemConfig itemConfig4 = new ItemConfig();
                itemConfig4.setIdentity("recommend_to_friends");
                itemConfig4.setType(1);
                itemConfig4.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                ItemConfig itemConfig5 = new ItemConfig();
                itemConfig5.setIdentity("follow");
                itemConfig5.setType(2);
                itemConfig5.setPriority(1800);
                ItemConfig itemConfig6 = new ItemConfig();
                itemConfig6.setIdentity("unfollow");
                itemConfig6.setType(2);
                itemConfig6.setPriority(1500);
                ItemConfig itemConfig7 = new ItemConfig();
                itemConfig7.setIdentity("feed_live_share");
                itemConfig7.setType(2);
                itemConfig7.setPriority(1200);
                ItemConfig itemConfig8 = new ItemConfig();
                itemConfig8.setIdentity("im_message");
                itemConfig8.setType(0);
                itemConfig8.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                return CollectionsKt__CollectionsKt.mutableListOf(itemConfig, itemConfig2, itemConfig3, itemConfig4, itemConfig5, itemConfig6, itemConfig7, itemConfig8);
            }
            ItemConfig itemConfig9 = new ItemConfig();
            itemConfig9.setIdentity("live_notification");
            itemConfig9.setType(2);
            itemConfig9.setPriority(1900);
            ItemConfig itemConfig10 = new ItemConfig();
            itemConfig10.setIdentity("opt_recommend");
            itemConfig10.setType(2);
            itemConfig10.setPriority(1700);
            ItemConfig itemConfig11 = new ItemConfig();
            itemConfig11.setIdentity("dislike_current_live");
            itemConfig11.setType(2);
            itemConfig11.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            ItemConfig itemConfig12 = new ItemConfig();
            itemConfig12.setIdentity("report");
            itemConfig12.setType(2);
            itemConfig12.setPriority(1600);
            ItemConfig itemConfig13 = new ItemConfig();
            itemConfig13.setIdentity("recommend_to_friends");
            itemConfig13.setType(1);
            itemConfig13.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            ItemConfig itemConfig14 = new ItemConfig();
            itemConfig14.setIdentity("follow");
            itemConfig14.setType(2);
            itemConfig14.setPriority(1800);
            ItemConfig itemConfig15 = new ItemConfig();
            itemConfig15.setIdentity("unfollow");
            itemConfig15.setType(2);
            itemConfig15.setPriority(1500);
            ItemConfig itemConfig16 = new ItemConfig();
            itemConfig16.setIdentity("feed_live_share");
            itemConfig16.setType(2);
            itemConfig16.setPriority(1200);
            ItemConfig itemConfig17 = new ItemConfig();
            itemConfig17.setIdentity("im_message");
            itemConfig17.setType(0);
            itemConfig17.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            return CollectionsKt__CollectionsKt.mutableListOf(itemConfig9, itemConfig10, itemConfig11, itemConfig12, itemConfig13, itemConfig14, itemConfig15, itemConfig16, itemConfig17);
        }
        return list;
    }

    @JvmStatic
    public static final List<ItemConfig> LIZIZ() {
        List<ItemConfig> list = C07MO.LIZ.getValue().LIZIZ;
        if (list == null) {
            if (LiveFlavorUtils.isDylite) {
                ItemConfig itemConfig = new ItemConfig();
                itemConfig.setIdentity("live_notification");
                itemConfig.setType(2);
                itemConfig.setPriority(1900);
                ItemConfig itemConfig2 = new ItemConfig();
                itemConfig2.setIdentity("dislike_current_live");
                itemConfig2.setType(2);
                itemConfig2.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                ItemConfig itemConfig3 = new ItemConfig();
                itemConfig3.setIdentity("report");
                itemConfig3.setType(2);
                itemConfig3.setPriority(1600);
                ItemConfig itemConfig4 = new ItemConfig();
                itemConfig4.setIdentity("recommend_to_friends");
                itemConfig4.setType(1);
                itemConfig4.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                ItemConfig itemConfig5 = new ItemConfig();
                itemConfig5.setIdentity("follow");
                itemConfig5.setType(2);
                itemConfig5.setPriority(1800);
                ItemConfig itemConfig6 = new ItemConfig();
                itemConfig6.setIdentity("unfollow");
                itemConfig6.setType(2);
                itemConfig6.setPriority(1500);
                ItemConfig itemConfig7 = new ItemConfig();
                itemConfig7.setIdentity("float_window");
                itemConfig7.setType(2);
                itemConfig7.setPriority(1400);
                ItemConfig itemConfig8 = new ItemConfig();
                itemConfig8.setIdentity("feed_live_share");
                itemConfig8.setType(2);
                itemConfig8.setPriority(1200);
                ItemConfig itemConfig9 = new ItemConfig();
                itemConfig9.setIdentity("pk_feedback");
                itemConfig9.setType(2);
                itemConfig9.setPriority(900);
                ItemConfig itemConfig10 = new ItemConfig();
                itemConfig10.setIdentity("im_message");
                itemConfig10.setType(0);
                itemConfig10.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
                ItemConfig itemConfig11 = new ItemConfig();
                itemConfig11.setIdentity("screen_record");
                itemConfig11.setType(2);
                itemConfig11.setPriority(1000);
                return CollectionsKt__CollectionsKt.mutableListOf(itemConfig, itemConfig2, itemConfig3, itemConfig4, itemConfig5, itemConfig6, itemConfig7, itemConfig8, itemConfig9, itemConfig10, itemConfig11);
            }
            ItemConfig itemConfig12 = new ItemConfig();
            itemConfig12.setIdentity("live_notification");
            itemConfig12.setType(2);
            itemConfig12.setPriority(1900);
            ItemConfig itemConfig13 = new ItemConfig();
            itemConfig13.setIdentity("opt_recommend");
            itemConfig13.setType(2);
            itemConfig13.setPriority(1700);
            ItemConfig itemConfig14 = new ItemConfig();
            itemConfig14.setIdentity("dislike_current_live");
            itemConfig14.setType(2);
            itemConfig14.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            ItemConfig itemConfig15 = new ItemConfig();
            itemConfig15.setIdentity("report");
            itemConfig15.setType(2);
            itemConfig15.setPriority(1600);
            ItemConfig itemConfig16 = new ItemConfig();
            itemConfig16.setIdentity("recommend_to_friends");
            itemConfig16.setType(1);
            itemConfig16.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            ItemConfig itemConfig17 = new ItemConfig();
            itemConfig17.setIdentity("follow");
            itemConfig17.setType(2);
            itemConfig17.setPriority(1800);
            ItemConfig itemConfig18 = new ItemConfig();
            itemConfig18.setIdentity("unfollow");
            itemConfig18.setType(2);
            itemConfig18.setPriority(1500);
            ItemConfig itemConfig19 = new ItemConfig();
            itemConfig19.setIdentity("float_window");
            itemConfig19.setType(2);
            itemConfig19.setPriority(1400);
            ItemConfig itemConfig20 = new ItemConfig();
            itemConfig20.setIdentity("add_to_desktop");
            itemConfig20.setType(2);
            itemConfig20.setPriority(1300);
            ItemConfig itemConfig21 = new ItemConfig();
            itemConfig21.setIdentity("feed_live_share");
            itemConfig21.setType(2);
            itemConfig21.setPriority(1200);
            ItemConfig itemConfig22 = new ItemConfig();
            itemConfig22.setIdentity("audio_feedback");
            itemConfig22.setType(2);
            itemConfig22.setPriority(1100);
            ItemConfig itemConfig23 = new ItemConfig();
            itemConfig23.setIdentity("pk_feedback");
            itemConfig23.setType(2);
            itemConfig23.setPriority(900);
            ItemConfig itemConfig24 = new ItemConfig();
            itemConfig24.setIdentity("im_message");
            itemConfig24.setType(0);
            itemConfig24.setPriority(Integer.valueOf(Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            ItemConfig itemConfig25 = new ItemConfig();
            itemConfig25.setIdentity("screen_record");
            itemConfig25.setType(2);
            itemConfig25.setPriority(1000);
            return CollectionsKt__CollectionsKt.mutableListOf(itemConfig12, itemConfig13, itemConfig14, itemConfig15, itemConfig16, itemConfig17, itemConfig18, itemConfig19, itemConfig20, itemConfig21, itemConfig22, itemConfig23, itemConfig24, itemConfig25);
        }
        return list;
    }

    @JvmStatic
    public static final boolean LIZLLL(boolean z) {
        if (!LIZJ()) {
            if (!z && LiveSettingUnloginSceneGuide.alignNewPanelEnable()) {
                return true;
            }
            return false;
        }
        return true;
    }
}
