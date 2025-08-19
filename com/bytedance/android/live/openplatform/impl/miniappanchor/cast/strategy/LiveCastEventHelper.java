package com.bytedance.android.live.openplatform.impl.miniappanchor.cast.strategy;

import X.C04YG;
import X.C1134204Oz;
import X.C1469660oEr;
import X.C2359291HGy;
import X.C274780Aj3;
import X.InterfaceC1702306eo;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveCastEventHelper {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class CastScene {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CastScene[] $VALUES;
        public static final CastScene MULTI;
        public static final CastScene SINGLE;
        public final String value;

        public static EnumEntries<CastScene> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static CastScene[] values() {
            return (CastScene[]) $VALUES.clone();
        }

        static {
            CastScene castScene = new CastScene("SINGLE", 0, "single");
            SINGLE = castScene;
            CastScene castScene2 = new CastScene("MULTI", 1, "multi");
            MULTI = castScene2;
            CastScene[] castSceneArr = {castScene, castScene2};
            $VALUES = castSceneArr;
            $ENTRIES = EnumEntriesKt.enumEntries(castSceneArr);
        }

        public static CastScene valueOf(String str) {
            return (CastScene) Enum.valueOf(CastScene.class, str);
        }

        public CastScene(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZJ(String str, Map map) {
        C2359291HGy.LIZLLL().sendLog(str, map, C274780Aj3.class);
    }

    @JvmStatic
    public static final void LIZIZ(OpenPlatformContext openPlatformContext, CastScene castScene) {
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
        Intrinsics.checkNotNullParameter(castScene, "castScene");
        Map mapLIZ = LIZ(openPlatformContext, castScene);
        mapLIZ.put("close_from", "more_panel");
        LIZJ("livesdk_anchor_screenprojection_screenpack_end_button_click", mapLIZ);
    }

    public static Map LIZ(OpenPlatformContext openPlatformContext, CastScene castScene) {
        int i;
        String str;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        LiveMode value;
        Room room = openPlatformContext.g;
        Pair[] pairArr = new Pair[3];
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
        if (roomContextLIZLLL != null && (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) != null && (value = interfaceC1702306eoYl1.getValue()) != null) {
            i = C1134204Oz.LIZ[value.ordinal()];
        } else {
            i = -1;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i != 5) {
                            str = "";
                        } else {
                            str = "media";
                        }
                    } else {
                        str = "voice_live";
                    }
                } else {
                    str = "third_party";
                }
            } else {
                str = "game";
            }
        } else {
            str = "video_live";
        }
        pairArr[0] = TuplesKt.to("live_type", str);
        pairArr[1] = TuplesKt.to("cast_scene", castScene.getValue());
        pairArr[2] = TuplesKt.to("cast_biz_value", "applet");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
        C1469660oEr.LJ(room, mapMutableMapOf);
        return mapMutableMapOf;
    }
}
