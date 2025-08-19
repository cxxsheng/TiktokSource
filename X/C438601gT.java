package X;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;

@SettingsKey("notice_smart_preload_feature_type_configs")
/* renamed from: X.01gT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C438601gT {

    @Group(isDefault = true, value = "默认配置")
    public static final C438501gS LIZ;

    static {
        new C438601gT();
        ArrayList arrayList = new ArrayList();
        arrayList.add(41);
        arrayList.add(492);
        arrayList.add(497);
        arrayList.add(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        arrayList.add(526);
        arrayList.add(527);
        arrayList.add(528);
        arrayList.add(530);
        arrayList.add(532);
        arrayList.add(533);
        arrayList.add(539);
        arrayList.add(541);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(45);
        arrayList2.add(515);
        arrayList2.add(542);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(31);
        arrayList3.add(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        arrayList3.add(525);
        arrayList3.add(529);
        arrayList3.add(531);
        arrayList3.add(534);
        arrayList3.add(9001);
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(Integer.valueOf(MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
        ArrayList arrayList5 = new ArrayList();
        arrayList5.add(433);
        ArrayList arrayList6 = new ArrayList();
        arrayList6.add(9009);
        arrayList6.add(9002);
        ArrayList arrayList7 = new ArrayList();
        arrayList7.add(458);
        arrayList7.add(524);
        ArrayList arrayList8 = new ArrayList();
        arrayList8.add(485);
        LIZ = new C438501gS("other", CollectionsKt__CollectionsKt.listOf((Object[]) new C438401gR[]{new C438401gR("like", arrayList), new C438401gR("at", arrayList2), new C438401gR(UGCMonitor.EVENT_COMMENT, arrayList3), new C438401gR("danmaku", arrayList4), new C438401gR("visitor", arrayList5), new C438401gR("recommend", arrayList6), new C438401gR("favor", arrayList7), new C438401gR("reward", arrayList8)}));
    }
}
