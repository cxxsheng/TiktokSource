package com.bytedance.android.live.openplatform.impl.miniappaudience.entrancemonitor;

import X.AbstractC1479680oV1;
import X.AbstractC1479710oV4;
import X.AbstractC1479720oV5;
import X.C1471970oIa;
import X.C1479690oV2;
import X.C909600ZfX;
import X.InterfaceC1479700oV3;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ShowEntranceTask {
    public final EntranceType LIZ;
    public final InterfaceC1479700oV3 LIZIZ;
    public long LIZJ;
    public String LIZLLL;
    public EntranceSource LJ;
    public final StateMachine<AbstractC1479720oV5, AbstractC1479680oV1, AbstractC1479710oV4> LJFF;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Stage {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Stage[] $VALUES;
        public static final Stage Begin;
        public static final Stage Fail;
        public static final Stage Running;
        public static final Stage Success;
        public final String value;

        public static EnumEntries<Stage> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static Stage[] values() {
            return (Stage[]) $VALUES.clone();
        }

        static {
            Stage stage = new Stage("Begin", 0, "begin");
            Begin = stage;
            Stage stage2 = new Stage("Running", 1, "running");
            Running = stage2;
            Stage stage3 = new Stage("Success", 2, "success");
            Success = stage3;
            Stage stage4 = new Stage("Fail", 3, "fail");
            Fail = stage4;
            Stage[] stageArr = {stage, stage2, stage3, stage4};
            $VALUES = stageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(stageArr);
        }

        public static Stage valueOf(String str) {
            return (Stage) Enum.valueOf(Stage.class, str);
        }

        public Stage(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public ShowEntranceTask(EntranceType entranceType, C1471970oIa listener) {
        Intrinsics.checkNotNullParameter(entranceType, "entranceType");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = entranceType;
        this.LIZIZ = listener;
        this.LJFF = C909600ZfX.LIZ(new ALambdaS914S0100000_30(this, 938));
    }

    public final void LIZ(String stageDesc, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(stageDesc, "stageDesc");
        this.LJFF.transition(new C1479690oV2(stageDesc, jSONObject), null);
    }
}
