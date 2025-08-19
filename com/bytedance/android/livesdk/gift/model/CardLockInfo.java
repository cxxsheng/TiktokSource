package com.bytedance.android.livesdk.gift.model;

import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C260330A2a;
import X.C260360A2d;
import X.C260390A2g;
import X.InterfaceC21248217yn;
import X.InterfaceC21252217zR;
import Y.AObjectS332S0100000_43;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public interface CardLockInfo extends FlexModel<CardLockInfo> {
    public static final Companion Companion = Companion.LIZ;

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final C21247917yk LIZIZ;
        public static final C21247917yk LIZJ;
        public static final C21247917yk LIZLLL;
        public static final C21247917yk LJ;
        public static final C21247917yk LJFF;
        public static final C21247917yk LJI;
        public static final C21247817yj LJII;

        public static C21247817yj LIZ() {
            return LJII;
        }

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* loaded from: classes27.dex */
        public static final class LockStatus {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ LockStatus[] $VALUES;
            public static final LockStatus LOCKED;
            public static final LockStatus NOT_UPLOADED;
            public static final LockStatus REVIEWING;
            public static final LockStatus REVIEW_FAILED;
            public static final LockStatus UNKNOWN;
            public static final LockStatus UNLOCKED;
            public final String pbName;
            public final int v;

            public static EnumEntries<LockStatus> getEntries() {
                return $ENTRIES;
            }

            public final String getPbName() {
                return this.pbName;
            }

            public final int getV() {
                return this.v;
            }

            public static LockStatus[] values() {
                return (LockStatus[]) $VALUES.clone();
            }

            static {
                LockStatus lockStatus = new LockStatus("UNKNOWN", 0, 0, "unknown");
                UNKNOWN = lockStatus;
                LockStatus lockStatus2 = new LockStatus("LOCKED", 1, 1, "locked");
                LOCKED = lockStatus2;
                LockStatus lockStatus3 = new LockStatus("NOT_UPLOADED", 2, 2, "not_uploaded");
                NOT_UPLOADED = lockStatus3;
                LockStatus lockStatus4 = new LockStatus("REVIEWING", 3, 3, "reviewing");
                REVIEWING = lockStatus4;
                LockStatus lockStatus5 = new LockStatus("REVIEW_FAILED", 4, 4, "review_failure");
                REVIEW_FAILED = lockStatus5;
                LockStatus lockStatus6 = new LockStatus("UNLOCKED", 5, 5, "review_success");
                UNLOCKED = lockStatus6;
                LockStatus[] lockStatusArr = {lockStatus, lockStatus2, lockStatus3, lockStatus4, lockStatus5, lockStatus6};
                $VALUES = lockStatusArr;
                $ENTRIES = EnumEntriesKt.enumEntries(lockStatusArr);
            }

            public static LockStatus valueOf(String str) {
                return (LockStatus) Enum.valueOf(LockStatus.class, str);
            }

            public LockStatus(String str, int i, int i2, String str2) {
                this.v = i2;
                this.pbName = str2;
            }
        }

        static {
            C21247917yk c21247917yk = new C21247917yk("lock_status", 1, C260330A2a.LIZJ, null);
            LIZIZ = c21247917yk;
            C260390A2g c260390A2g = C260390A2g.LIZJ;
            C21247917yk c21247917yk2 = new C21247917yk("toast", 2, c260390A2g, null);
            LIZJ = c21247917yk2;
            C21247917yk c21247917yk3 = new C21247917yk(MiPushCommandMessage.KEY_REASON, 3, c260390A2g, null);
            LIZLLL = c21247917yk3;
            C21247917yk c21247917yk4 = new C21247917yk("schema", 4, c260390A2g, null);
            LJ = c21247917yk4;
            C21247917yk c21247917yk5 = new C21247917yk("cell_text", 5, c260390A2g, null);
            LJFF = c21247917yk5;
            C21247917yk c21247917yk6 = new C21247917yk("custom_button_color", 6, C260360A2d.LIZJ, null);
            LJI = c21247917yk6;
            int i = 0;
            InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk4, c21247917yk2, c21247917yk3, c21247917yk5, c21247917yk, c21247917yk6};
            AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(CardLockInfoFlexImpl.class));
            C21247617yh c21247617yh = new C21247617yh("webcast.data.CardLockInfo");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            do {
                InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
                if (interfaceC21252217zR instanceof C21247917yk) {
                    arrayList2.add(interfaceC21252217zR);
                }
                i++;
            } while (i < 6);
            LJII = new C21247817yj(CardLockInfoFlexImpl.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
        }
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castTo(Class cls);

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    /* synthetic */ InterfaceC21248217yn castToOrNull(Class cls);

    String getCellText();

    int getLockStatus();

    String getReason();

    String getSchema();

    String getToast();

    boolean getUseCustomButtonColor();

    void setLockStatus(int i);

    void setReason(String str);

    void setToast(String str);
}
