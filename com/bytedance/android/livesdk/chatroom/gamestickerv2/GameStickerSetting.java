package com.bytedance.android.livesdk.chatroom.gamestickerv2;

import X.C2179831ACs;
import X.C2361151HOc;
import X.C2361171HOe;
import X.C417501d4;
import X.C903390ZPi;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdkapi.depend.model.live.gamesticker.GameStickerInfo;
import com.bytedance.android.livesdkapi.gamestickerv2.config.AlignMode;
import com.bytedance.android.livesdkapi.gamestickerv2.config.ComponentMode;
import com.bytedance.android.livesdkapi.gamestickerv2.config.SizeMode;
import com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameSticker;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.AFLambdaS380S0000000_22;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.AFLambdaS411S0000000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class GameStickerSetting {
    public static final GameStickerSetting LIZ = new GameStickerSetting();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((GameStickerSetting$enableRefactor$2) new Function0<Boolean>() { // from class: com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting$enableRefactor$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            return new SSettingKey<Boolean>() { // from class: X.01j8
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue();
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(15));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(16));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(14));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy((GameStickerSetting$enableScene$2) new Function0<List<? extends String>>() { // from class: com.bytedance.android.livesdk.chatroom.gamestickerv2.GameStickerSetting$enableScene$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ List<? extends String> invoke() {
            return new SSettingKey<List<? extends String>>() { // from class: X.01jW
                {
                    new ArrayList();
                    new ArrayList();
                }
            }.getValue();
        }
    });

    public static AlignMode LIZJ(GameStickerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return (AlignMode) LJ(info, AFLambdaS411S0000000_51.get$arr$(11), AFLambdaS405S0000000_46.get$arr$(2), AlignMode.UNKNOWN);
    }

    public static ComponentMode LIZLLL(GameStickerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return (ComponentMode) LJ(info, AFLambdaS411S0000000_51.get$arr$(12), AFLambdaS411S0000000_51.get$arr$(13), ComponentMode.UNKNOWN);
    }

    public final SizeMode LJFF(GameStickerInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        return (SizeMode) LJ(info, AFLambdaS411S0000000_51.get$arr$(15), AFLambdaS380S0000000_22.get$arr$(78), SizeMode.UNKNOWN);
    }

    public final boolean LIZ(int i) {
        List list;
        if (!LIZIZ(i) || (list = (List) LIZLLL.getValue()) == null) {
            return false;
        }
        for (Object obj : list) {
            GameSticker gameSticker = (GameSticker) obj;
            if (gameSticker.getStickerType() == i && gameSticker.getEnableLandscape()) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.1HOe] */
    public final C2361171HOe LJI(int i) {
        Object next;
        List list = (List) LJ.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (((C417501d4) next).LIZ() == i) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C417501d4 c417501d4 = (C417501d4) next;
            if (c417501d4 != null) {
                final String strLIZIZ = c417501d4.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                return new Object(strLIZIZ) { // from class: X.1HOe
                    {
                        Intrinsics.checkNotNullParameter(strLIZIZ, "msg");
                    }
                };
            }
        }
        return null;
    }

    public static boolean LIZIZ(int i) {
        if (!FoldScreenUtils.LJFF() ? !(!PadConfigUtils.LIZ() ? ((com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameStickerSetting) LIZJ.getValue()).getEnable() : ((com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameStickerSetting) LIZJ.getValue()).getEnable() && ((List) LJFF.getValue()).contains("pad")) : !(((com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config.GameStickerSetting) LIZJ.getValue()).getEnable() && ((List) LJFF.getValue()).contains("fold_screen"))) {
            return false;
        }
        List list = (List) LIZLLL.getValue();
        if (list != null) {
            for (Object obj : list) {
                GameSticker gameSticker = (GameSticker) obj;
                if (gameSticker.getEnable() && gameSticker.getStickerType() == i) {
                    C2179831ACs c2179831ACs = AlignMode.Companion;
                    String alignMode = gameSticker.getAlignMode();
                    c2179831ACs.getClass();
                    if (C2179831ACs.LIZ(alignMode) != AlignMode.UNKNOWN) {
                        C903390ZPi c903390ZPi = SizeMode.Companion;
                        String sizeMode = gameSticker.getSizeMode();
                        c903390ZPi.getClass();
                        if (C903390ZPi.LIZ(sizeMode) != SizeMode.UNKNOWN) {
                            C2361151HOc c2361151HOc = ComponentMode.Companion;
                            String componentMode = gameSticker.getComponentMode();
                            c2361151HOc.getClass();
                            if (C2361151HOc.LIZ(componentMode) != ComponentMode.UNKNOWN) {
                                if (obj != null) {
                                    return true;
                                }
                                return false;
                            }
                        } else {
                            continue;
                        }
                    } else {
                        continue;
                    }
                }
            }
            return false;
        }
        return false;
    }

    public static Object LJ(GameStickerInfo gameStickerInfo, Function1 function1, Function1 function12, Object obj) {
        Object objInvoke;
        Object objInvoke2;
        List list = (List) LIZLLL.getValue();
        if (list != null) {
            Iterator it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                GameSticker gameSticker = (GameSticker) next;
                if (gameSticker.getStickerType() == gameStickerInfo.getStickerType() && Intrinsics.areEqual(gameSticker.getGameId(), gameStickerInfo.getStickerGameId()) && gameStickerInfo.getStickerGameId().length() > 0) {
                    if (next != null && (objInvoke2 = function12.invoke(function1.invoke(next))) != null) {
                        return objInvoke2;
                    }
                }
            }
        }
        List list2 = (List) LIZLLL.getValue();
        if (list2 != null) {
            Iterator it2 = list2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                if (((GameSticker) next2).getStickerType() == gameStickerInfo.getStickerType()) {
                    if (next2 == null || (objInvoke = function12.invoke(function1.invoke(next2))) == null) {
                        break;
                    }
                    return objInvoke;
                }
            }
        }
        return obj;
    }
}
