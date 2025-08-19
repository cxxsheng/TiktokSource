package com.bytedance.android.livesdk.arch.task;

import X.AbstractC1622330sD6;
import X.AbstractC1622700sDh;
import X.C1622070sCg;
import X.C1622730sDk;
import X.InterfaceC1622720sDj;
import X.InterfaceC1622870sDy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RecordTask extends AbstractC1622700sDh {
    public final Type LJ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type Dismiss;
        public static final Type Pending;
        public static final Type Show;
        public static final Type Wait;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("Pending", 0);
            Pending = type;
            Type type2 = new Type("Show", 1);
            Show = type2;
            Type type3 = new Type("Dismiss", 2);
            Dismiss = type3;
            Type type4 = new Type("Wait", 3);
            Wait = type4;
            Type[] typeArr = {type, type2, type3, type4};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordTask(Type type) {
        super(TaskId.Record);
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJ = type;
    }

    @Override // X.AbstractC1622700sDh
    public final void LJFF(InterfaceC1622870sDy session) {
        Intrinsics.checkNotNullParameter(session, "session");
        C1622070sCg c1622070sCg = (C1622070sCg) session.LJ();
        InterfaceC1622720sDj<AbstractC1622330sD6> interfaceC1622720sDjLX0 = session.LIZJ().LX0(c1622070sCg.LJIILL());
        int i = C1622730sDk.LIZ[this.LJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        interfaceC1622720sDjLX0.LJFF(c1622070sCg);
                        interfaceC1622720sDjLX0.LIZ(c1622070sCg);
                        interfaceC1622720sDjLX0.LJII(c1622070sCg);
                        interfaceC1622720sDjLX0.LIZJ(c1622070sCg);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    interfaceC1622720sDjLX0.LJFF(c1622070sCg);
                    interfaceC1622720sDjLX0.LJII(c1622070sCg);
                    interfaceC1622720sDjLX0.LIZ(c1622070sCg);
                }
            } else {
                interfaceC1622720sDjLX0.LJFF(c1622070sCg);
                interfaceC1622720sDjLX0.LJII(c1622070sCg);
                interfaceC1622720sDjLX0.LIZ(c1622070sCg);
                interfaceC1622720sDjLX0.LJIIJ(c1622070sCg);
            }
        } else {
            interfaceC1622720sDjLX0.LJ(c1622070sCg);
        }
        AbstractC1622700sDh.LIZLLL(this);
    }
}
