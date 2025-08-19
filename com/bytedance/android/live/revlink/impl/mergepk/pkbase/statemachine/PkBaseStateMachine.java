package com.bytedance.android.live.revlink.impl.mergepk.pkbase.statemachine;

import X.AbstractC20896216j7;
import X.AbstractC20916316mM;
import X.AbstractC20930516oe;
import X.AbstractC909830Zfu;
import X.C909840Zfv;
import X.C909880Zfz;
import Y.AObjectS332S0100000_43;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class PkBaseStateMachine {
    public final Function1<AbstractC909830Zfu<? extends AbstractC20930516oe, ? extends AbstractC20916316mM, ? extends AbstractC20896216j7>, Unit> LIZ;
    public final C909840Zfv<AbstractC20930516oe, AbstractC20916316mM, AbstractC20896216j7> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Source {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Source[] $VALUES;
        public static final Source BattleFinishInstantKill;
        public static final Source BattleFinishResponse;
        public static final Source BattleFinishTimeUp;
        public static final Source BattleMsg;
        public static final Source ChangeMode;
        public static final Source CutShort;
        public static final Source DoublePkLinkInPeak;
        public static final Source Init;
        public static final Source LinkerLeave;
        public static final Source MetaUpdate;
        public static final Source MultipleInvite;
        public static final Source NormalToMultiple;
        public static final Source PKTimeUp;
        public static final Source PunishTimeUp;
        public static final Source RelinkSuccess;
        public static final Source RoomClose;
        public static final Source RtcLinkerLeave;
        public static final Source ScoreControl;
        public static final Source StartOpenGame;
        public final String reqSrc;

        public static EnumEntries<Source> getEntries() {
            return $ENTRIES;
        }

        public final String getReqSrc() {
            return this.reqSrc;
        }

        public static Source[] values() {
            return (Source[]) $VALUES.clone();
        }

        static {
            Source source = new Source("Init", 0, "");
            Init = source;
            Source source2 = new Source("BattleMsg", 1, "");
            BattleMsg = source2;
            Source source3 = new Source("MetaUpdate", 2, "");
            MetaUpdate = source3;
            Source source4 = new Source("PKTimeUp", 3, "PKTimeUp");
            PKTimeUp = source4;
            Source source5 = new Source("BattleFinishInstantKill", 4, "");
            BattleFinishInstantKill = source5;
            Source source6 = new Source("BattleFinishTimeUp", 5, "");
            BattleFinishTimeUp = source6;
            Source source7 = new Source("PunishTimeUp", 6, "PunishTimeUp");
            PunishTimeUp = source7;
            Source source8 = new Source("LinkerLeave", 7, "");
            LinkerLeave = source8;
            Source source9 = new Source("RtcLinkerLeave", 8, "RtcLinkerLeave");
            RtcLinkerLeave = source9;
            Source source10 = new Source("CutShort", 9, "CutShort");
            CutShort = source10;
            Source source11 = new Source("MultipleInvite", 10, "");
            MultipleInvite = source11;
            Source source12 = new Source("BattleFinishResponse", 11, "");
            BattleFinishResponse = source12;
            Source source13 = new Source("DoublePkLinkInPeak", 12, "");
            DoublePkLinkInPeak = source13;
            Source source14 = new Source("RoomClose", 13, "RoomClose");
            RoomClose = source14;
            Source source15 = new Source("NormalToMultiple", 14, "");
            NormalToMultiple = source15;
            Source source16 = new Source("ScoreControl", 15, "");
            ScoreControl = source16;
            Source source17 = new Source("ChangeMode", 16, "");
            ChangeMode = source17;
            Source source18 = new Source("RelinkSuccess", 17, "");
            RelinkSuccess = source18;
            Source source19 = new Source("StartOpenGame", 18, "");
            StartOpenGame = source19;
            Source[] sourceArr = {source, source2, source3, source4, source5, source6, source7, source8, source9, source10, source11, source12, source13, source14, source15, source16, source17, source18, source19};
            $VALUES = sourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(sourceArr);
        }

        public static Source valueOf(String str) {
            return (Source) Enum.valueOf(Source.class, str);
        }

        public Source(String str, int i, String str2) {
            this.reqSrc = str2;
        }
    }

    public final void LIZ(AbstractC20916316mM event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C909840Zfv.LIZJ(this.LIZIZ, event);
    }

    public PkBaseStateMachine(AObjectS332S0100000_43 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = C909880Zfz.LIZ(new AObjectS332S0100000_43(this, 337));
    }
}
