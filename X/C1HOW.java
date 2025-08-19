package X;

import android.view.View;
import com.bytedance.android.livesdk.chatroom.gamestickerv2.componentv2.ComponentState;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* renamed from: X.1HOW, reason: invalid class name */
/* loaded from: classes48.dex */
public interface C1HOW {
    void LIZ(int i);

    void LIZIZ(Function0<Unit> function0, Function0<Unit> function02);

    int LIZJ();

    GameStickerInfo LIZLLL();

    void LJ(GameStickerInfo gameStickerInfo, Function2<? super Integer, ? super String, Unit> function2, Function2<? super Integer, ? super String, Unit> function22);

    void LJFF(GameStickerInfo gameStickerInfo, Function3<? super View, ? super Integer, ? super String, Unit> function3, Function2<? super Integer, ? super String, Unit> function2);

    ComponentMode mode();

    ComponentState state();

    void unload();
}
