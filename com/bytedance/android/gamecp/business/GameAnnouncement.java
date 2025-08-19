package com.bytedance.android.gamecp.business;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247717yi;
import X.C21247917yk;
import X.C260330A2a;
import X.C260390A2g;
import X.C827010WPo;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.gamecp.api.GameAnnouncement")
/* loaded from: classes51.dex */
public final class GameAnnouncement implements InterfaceC2508409lX {
    public static final C21247717yi f;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String a;

    @SerializedName("action_type")
    public Integer b;

    @SerializedName("announcement_type")
    public Integer c;

    @SerializedName("jump_content")
    public String d;
    public final transient ReflectiveFlexDataNode e;

    @Override // X.InterfaceC2508409lX
    public final FlexDataNode getDataNode() {
        return this.e;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes14.dex */
    public static final class GameAnnouncementType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ GameAnnouncementType[] $VALUES;
        public static final C827010WPo Companion;
        public static final GameAnnouncementType H5;
        public static final GameAnnouncementType LIVE;
        public static final GameAnnouncementType ORANGE_ACTIVITY;
        public static final GameAnnouncementType PERSON_PAGE;
        public static final GameAnnouncementType POPLAYER;
        public static final GameAnnouncementType UNKNOWN;
        public static final GameAnnouncementType VIDEO;
        public final int type;

        public static EnumEntries<GameAnnouncementType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static GameAnnouncementType[] values() {
            return (GameAnnouncementType[]) $VALUES.clone();
        }

        static {
            GameAnnouncementType gameAnnouncementType = new GameAnnouncementType("UNKNOWN", 0, 0);
            UNKNOWN = gameAnnouncementType;
            GameAnnouncementType gameAnnouncementType2 = new GameAnnouncementType("H5", 1, 1);
            H5 = gameAnnouncementType2;
            GameAnnouncementType gameAnnouncementType3 = new GameAnnouncementType("LIVE", 2, 2);
            LIVE = gameAnnouncementType3;
            GameAnnouncementType gameAnnouncementType4 = new GameAnnouncementType("VIDEO", 3, 3);
            VIDEO = gameAnnouncementType4;
            GameAnnouncementType gameAnnouncementType5 = new GameAnnouncementType("PERSON_PAGE", 4, 4);
            PERSON_PAGE = gameAnnouncementType5;
            GameAnnouncementType gameAnnouncementType6 = new GameAnnouncementType("POPLAYER", 5, 5);
            POPLAYER = gameAnnouncementType6;
            GameAnnouncementType gameAnnouncementType7 = new GameAnnouncementType("ORANGE_ACTIVITY", 6, 6);
            ORANGE_ACTIVITY = gameAnnouncementType7;
            GameAnnouncementType[] gameAnnouncementTypeArr = {gameAnnouncementType, gameAnnouncementType2, gameAnnouncementType3, gameAnnouncementType4, gameAnnouncementType5, gameAnnouncementType6, gameAnnouncementType7};
            $VALUES = gameAnnouncementTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(gameAnnouncementTypeArr);
            Companion = new C827010WPo();
        }

        public static GameAnnouncementType valueOf(String str) {
            return (GameAnnouncementType) Enum.valueOf(GameAnnouncementType.class, str);
        }

        public GameAnnouncementType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public GameAnnouncement() {
        this.a = "";
        this.b = 0;
        this.c = 0;
        this.d = "";
        this.e = new ReflectiveFlexDataNode(this);
    }

    static {
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk = new C21247917yk(MiPushMessage.KEY_TITLE, 1, c260390A2g, null);
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {new C21247917yk("action_type", 2, c260330A2a, null), new C21247917yk("jump_content", 4, c260390A2g, null), new C21247917yk("announcement_type", 3, c260330A2a, null), c21247917yk};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(GameAnnouncement.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.gamecp.api.GameAnnouncement");
        ArrayList arrayList = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 4);
        f = new C21247717yi(GameAnnouncement.class, c21247617yh, arrayList, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameAnnouncement(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.a = "";
        this.b = 0;
        this.c = 0;
        this.d = "";
        ReflectiveFlexDataNode reflectiveFlexDataNode = new ReflectiveFlexDataNode(this);
        this.e = reflectiveFlexDataNode;
        reflectiveFlexDataNode.initWith(reader, f);
    }
}
