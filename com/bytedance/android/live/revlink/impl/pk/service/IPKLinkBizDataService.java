package com.bytedance.android.live.revlink.impl.pk.service;

import X.AbstractC20947716rQ;
import X.C20881816gn;
import X.C20914216m1;
import X.C20916416mN;
import X.C20924716ni;
import X.C20925416np;
import X.C20940916qK;
import X.C20941016qL;
import X.C20944816qx;
import X.C20946116rA;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.livesdk.link.model.IBattleConfigSetting;
import com.bytedance.android.livesdk.link.model.IBattleRivalTag;
import com.bytedance.android.livesdk.link.model.IBattleShellConfig;
import com.bytedance.android.livesdk.link.model.ISpecifyGiftConfig;
import com.bytedance.android.livesdk.link.model.ISwitchSceneData;
import com.bytedance.android.livesdk.link.model.IVoteSetting;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes39.dex */
public interface IPKLinkBizDataService {
    String A30(String str, String str2);

    C20944816qx A71();

    C20881816gn Bf();

    C20941016qL Bo0();

    IVoteSetting Cb();

    boolean FF();

    IBattleShellConfig Fe0();

    void Fz();

    void GD0();

    IRoom K9();

    void Nk();

    void OK0();

    C20925416np QA0(ISwitchSceneData iSwitchSceneData);

    boolean VE0();

    String VQ0();

    C20924716ni Vv();

    int WH0();

    int Z2();

    void a7();

    boolean dh1();

    boolean g11();

    IBattleConfigSetting getBattleConfigSetting();

    String getFlexActivityId();

    long getLinkStartTime();

    ISpecifyGiftConfig getSpecifyGiftConfig();

    C20916416mN getVoteSetting();

    void gk1(String str);

    Map<String, String> h1(String str);

    boolean it0();

    boolean jD();

    boolean jb0();

    void ks();

    ArrayList<IBattleRivalTag> ll();

    boolean m6();

    void mK(IRoom iRoom, long j, String str, String str2, int i, int i2, C20940916qK c20940916qK);

    C20946116rA oX0();

    void sS(boolean z);

    String sf1();

    Disposable v61(IRoom iRoom, long j, String str, String str2, int i, int i2, C20940916qK c20940916qK, AObjectS134S0000000_43 aObjectS134S0000000_43, AObjectS332S0100000_43 aObjectS332S0100000_43);

    void wU(C20914216m1 c20914216m1);

    AbstractC20947716rQ zf();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class OpenBattleSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ OpenBattleSource[] $VALUES;
        public static final OpenBattleSource JoinChannel;
        public static final OpenBattleSource RTSAck;
        public static final OpenBattleSource SEIAck;
        public static final OpenBattleSource SwitchFromAnchor;
        public final String source;

        public static EnumEntries<OpenBattleSource> getEntries() {
            return $ENTRIES;
        }

        public final String getSource() {
            return this.source;
        }

        public static OpenBattleSource[] values() {
            return (OpenBattleSource[]) $VALUES.clone();
        }

        static {
            OpenBattleSource openBattleSource = new OpenBattleSource("JoinChannel", 0, "join_channel");
            JoinChannel = openBattleSource;
            OpenBattleSource openBattleSource2 = new OpenBattleSource("SEIAck", 1, "sei_ack");
            SEIAck = openBattleSource2;
            OpenBattleSource openBattleSource3 = new OpenBattleSource("RTSAck", 2, "rts_ack");
            RTSAck = openBattleSource3;
            OpenBattleSource openBattleSource4 = new OpenBattleSource("SwitchFromAnchor", 3, "switch_from_anchor");
            SwitchFromAnchor = openBattleSource4;
            OpenBattleSource[] openBattleSourceArr = {openBattleSource, openBattleSource2, openBattleSource3, openBattleSource4};
            $VALUES = openBattleSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(openBattleSourceArr);
        }

        public static OpenBattleSource valueOf(String str) {
            return (OpenBattleSource) Enum.valueOf(OpenBattleSource.class, str);
        }

        public OpenBattleSource(String str, int i, String str2) {
            this.source = str2;
        }
    }
}
