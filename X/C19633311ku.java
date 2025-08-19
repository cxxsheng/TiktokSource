package X;

import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.scene.Scene;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11ku, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19633311ku implements InterfaceC19633711ky {
    public final /* synthetic */ InterfaceC19633711ky LIZ;
    public final /* synthetic */ C19619511ig LIZIZ;

    @Override // X.InterfaceC19633711ky
    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.LIZ.LIZIZ(msg);
        boolean z = GameDetailPreRequestUtil.LIZ;
        C19619511ig c19619511ig = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("game_id", c19619511ig.LIZ);
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ));
        linkedHashMap.put("room_id", c19619511ig.LJ);
        linkedHashMap.put("video_id", c19619511ig.LJIIL);
        linkedHashMap.put("fail_reason", msg);
        GameDetailPreRequestUtil.LJIJI("dygame_tech_game_detail_use_preload_data_failed", linkedHashMap);
    }

    @Override // X.InterfaceC19633711ky
    public final void LIZ(C19633411kv cacheData) {
        Intrinsics.checkNotNullParameter(cacheData, "cacheData");
        this.LIZ.LIZ(cacheData);
        boolean z = GameDetailPreRequestUtil.LIZ;
        C19619511ig c19619511ig = this.LIZIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("game_id", c19619511ig.LIZ);
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ));
        linkedHashMap.put("room_id", cacheData.LIZLLL);
        linkedHashMap.put("video_id", cacheData.LIZJ);
        linkedHashMap.put("real_video_id", c19619511ig.LJIIL);
        linkedHashMap.put("real_room_id", c19619511ig.LJ);
        linkedHashMap.put("data_from", cacheData.LJFF);
        GameDetailPreRequestUtil.LJIJI("dygame_tech_game_detail_use_preload_data_success", linkedHashMap);
    }

    public C19633311ku(C19619511ig c19619511ig, C19633111ks c19633111ks) {
        this.LIZ = c19633111ks;
        this.LIZIZ = c19619511ig;
    }
}
