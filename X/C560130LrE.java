package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

@SettingsKey("im_search_msg_subtitle_hint")
/* renamed from: X.0LrE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C560130LrE {

    @Group(isDefault = true, value = "线上")
    public static final C560140LrF LIZ;
    public static final C560140LrF LIZIZ;

    static {
        C560140LrF c560140LrF = new C560140LrF(MapsKt__MapsKt.mapOf(TuplesKt.to(105, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[分享评论]"))), TuplesKt.to(110, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[卡片]"))), TuplesKt.to(118, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[交换答案]"))), TuplesKt.to(19, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[话题]"))), TuplesKt.to(21, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[直播]"))), TuplesKt.to(22, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[音乐]"))), TuplesKt.to(24, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[游戏]"))), TuplesKt.to(26, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[网页]"))), TuplesKt.to(5, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[表情]"))), TuplesKt.to(502, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[位置]"))), TuplesKt.to(77, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[分享图文]"))), TuplesKt.to(8, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("default_hint", "[分享视频]")))));
        LIZ = c560140LrF;
        try {
            C560140LrF c560140LrF2 = (C560140LrF) SettingsManager.getInstance().getValueSafely("im_search_msg_subtitle_hint", C560140LrF.class, c560140LrF);
            if (c560140LrF2 != null) {
                c560140LrF = c560140LrF2;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ab.ImFTSOptimizeSearchType", "<clinit>", "java/lang/Exception", ProfileManager.VERSION);
            c560140LrF = LIZ;
        }
        LIZIZ = c560140LrF;
    }
}
