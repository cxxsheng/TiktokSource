package X;

import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0nWL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442060nWL {
    public static final C1442060nWL LIZIZ;

    @SerializedName("config")
    public List<C1442070nWM> LIZ = new ArrayList();

    public final List<C1442070nWM> LIZ() {
        return this.LIZ;
    }

    static {
        C1442070nWM c1442070nWM = new C1442070nWM();
        c1442070nWM.LJ(LiveMode.VIDEO);
        c1442070nWM.LJFF();
        c1442070nWM.LIZLLL(CollectionsKt__CollectionsKt.mutableListOf("REVERSE_CAMERA", "BEAUTY", "STICKER", "LIVE_INFO", "COMMODITY", "GAME_PROMOTE", "LITTLE_GAME", "WELFARE", "ACTIVITY_ZONE", "MINI_APP", "SHARE", "GROUP_PURCHASE", "PAID_LIVE", "SETTING", "TASK"));
        C1442070nWM c1442070nWM2 = new C1442070nWM();
        c1442070nWM2.LJ(LiveMode.AUDIO);
        c1442070nWM2.LJFF();
        c1442070nWM2.LIZLLL(CollectionsKt__CollectionsKt.mutableListOf("LIVE_INFO", "COMMODITY", "GAME_PROMOTE", "LITTLE_GAME", "ACTIVITY_ZONE", "DOU_PLUS", "MINI_APP", "SHARE", "WELFARE", "TASK", "AUDIO_THEME"));
        C1442070nWM c1442070nWM3 = new C1442070nWM();
        c1442070nWM3.LJ(LiveMode.SCREEN_RECORD);
        c1442070nWM3.LJFF();
        c1442070nWM3.LIZLLL(CollectionsKt__CollectionsKt.mutableListOf("HELP", "GAME_ORIENTATION", "LIVE_INFO", "COMMODITY", "GAME_PROMOTE", "LITTLE_GAME", "ACTIVITY_ZONE", "DOU_PLUS", "MINI_APP", "SHARE", "BROADCAST_MIRROR", "WELFARE", "STAR_GRAPH_TASK", "TASK"));
        C1442070nWM c1442070nWM4 = new C1442070nWM();
        c1442070nWM4.LJ(LiveMode.THIRD_PARTY);
        c1442070nWM4.LJFF();
        c1442070nWM4.LIZLLL(CollectionsKt__CollectionsKt.mutableListOf("HELP", "COMMODITY", "DOU_PLUS", "MINI_APP", "SHARE", "SETTING", "GAME_PROMOTE"));
        C1442070nWM c1442070nWM5 = new C1442070nWM();
        c1442070nWM5.LJ(LiveMode.MEDIA);
        c1442070nWM5.LJFF();
        c1442070nWM5.LIZLLL(CollectionsKt__CollectionsKt.mutableListOf("REVERSE_CAMERA", "BEAUTY", "SHARE", "WELFARE", "SETTING"));
        C1442060nWL c1442060nWL = new C1442060nWL();
        c1442060nWL.LIZ = CollectionsKt__CollectionsKt.mutableListOf(c1442070nWM, c1442070nWM2, c1442070nWM3, c1442070nWM4, c1442070nWM5);
        LIZIZ = c1442060nWL;
    }
}
