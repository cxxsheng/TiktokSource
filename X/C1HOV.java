package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerScene;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HOV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HOV implements C1HOT {
    public static final C1HOV LIZ = new C1HOV();

    @Override // X.C1HOT
    public final void LIZ() {
        C529270KiY c529270KiY = C529270KiY.LIZ;
    }

    @Override // X.C1HOT
    public final void LIZIZ() {
    }

    @Override // X.C1HOT
    public final void LIZLLL() {
    }

    @Override // X.C1HOT
    public final void getSetting() {
        GameStickerSetting gameStickerSetting = GameStickerSetting.LIZ;
    }

    @Override // X.C1HOT
    public final void getTaskManager() {
    }

    @Override // X.C1HOT
    public final C183O LJFF(GameStickerScene scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return C915590ZpC.LIZ(scene);
    }

    @Override // X.C1HOT
    public final C1HOU LIZJ(Context context, String roomId, GameStickerScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return new C1HOU(context, roomId, scene);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1HOT
    public final void LJ(Fragment fragment, LifecycleOwner owner, GameStickerScene scene) {
        C1HOY c1hoy;
        String str;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(scene, "scene");
        C183O c183oLIZ = C915590ZpC.LIZ(scene);
        if (c183oLIZ == null) {
            C1627510sLS c1627510sLSLIZ = C183P.LIZIZ(fragment, null).LIZ(C183O.class);
            C183P.LIZLLL(scene.name(), c1627510sLSLIZ);
            c1hoy = (C1HOY) c1627510sLSLIZ;
        } else {
            c1hoy = c183oLIZ;
        }
        c1hoy.JZ0(null);
        c1hoy.jQ0(null);
        c1hoy.pk();
        c1hoy.Ir0(null);
        c1hoy.B81(null);
        c1hoy.li0(owner);
        c1hoy.th0(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(scene.name());
        sb.append(" fragment:");
        sb.append(fragment.hashCode());
        sb.append(" init context ");
        if (c183oLIZ != null) {
            str = "already exit";
        } else {
            str = "success";
        }
        sb.append(str);
        ALogger.d("GameStickerContext", StringBuilderCache.release(sb));
    }
}
