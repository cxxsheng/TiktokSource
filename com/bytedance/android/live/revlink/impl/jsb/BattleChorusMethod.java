package com.bytedance.android.live.revlink.impl.jsb;

import X.C171W;
import X.C17CZ;
import X.C17NC;
import X.C20897916jO;
import X.C21076917Tg;
import X.C21247817yj;
import X.C658270Pl8;
import X.C670470QBm;
import X.InterfaceC20897816jN;
import X.InterfaceC21248317yo;
import com.bytedance.android.live.browser.jsbridge.base.BattleChorusResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class BattleChorusMethod extends C17NC<C171W, BattleChorusResultModel> {
    public final InterfaceC20897816jN a;
    public final C21247817yj b;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class BattleChorusType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ BattleChorusType[] $VALUES;
        public static final BattleChorusType CloseChorus;
        public static final BattleChorusType OpenChorus;
        public final int type;

        public static EnumEntries<BattleChorusType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static BattleChorusType[] values() {
            return (BattleChorusType[]) $VALUES.clone();
        }

        static {
            BattleChorusType battleChorusType = new BattleChorusType("OpenChorus", 0, 1);
            OpenChorus = battleChorusType;
            BattleChorusType battleChorusType2 = new BattleChorusType("CloseChorus", 1, 2);
            CloseChorus = battleChorusType2;
            BattleChorusType[] battleChorusTypeArr = {battleChorusType, battleChorusType2};
            $VALUES = battleChorusTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(battleChorusTypeArr);
        }

        public static BattleChorusType valueOf(String str) {
            return (BattleChorusType) Enum.valueOf(BattleChorusType.class, str);
        }

        public BattleChorusType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    @Override // X.C17NC
    public final C21247817yj LJIIIIZZ() {
        return this.b;
    }

    public BattleChorusMethod(InterfaceC20897816jN interfaceC20897816jN) {
        this.a = interfaceC20897816jN;
        C171W.LJIJ.getClass();
        this.b = C21076917Tg.LIZJ;
    }

    @Override // X.C17NC
    public final void LJIIIZ(InterfaceC21248317yo interfaceC21248317yo, CallContext callContext) {
        C20897916jO c20897916jOYF0;
        C20897916jO c20897916jOYF02;
        C171W param = (C171W) interfaceC21248317yo;
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        int type = param.getType();
        Long lValueOf = null;
        if (type == BattleChorusType.OpenChorus.getType()) {
            InterfaceC20897816jN interfaceC20897816jN = this.a;
            if (interfaceC20897816jN != null && (c20897916jOYF02 = interfaceC20897816jN.YF0()) != null) {
                lValueOf = Long.valueOf(c20897916jOYF02.LIZ());
            }
            C670470QBm chorusService = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService != null) {
                chorusService.LJFF(String.valueOf(lValueOf));
            }
        } else if (type == BattleChorusType.CloseChorus.getType()) {
            InterfaceC20897816jN interfaceC20897816jN2 = this.a;
            if (interfaceC20897816jN2 != null && (c20897916jOYF0 = interfaceC20897816jN2.YF0()) != null) {
                lValueOf = Long.valueOf(c20897916jOYF0.LIZ());
            }
            C670470QBm chorusService2 = ((C17CZ) C658270Pl8.LIZ(C17CZ.class)).getChorusService();
            if (chorusService2 != null) {
                chorusService2.LIZ(String.valueOf(lValueOf));
            }
        }
        BattleChorusResultModel battleChorusResultModel = new BattleChorusResultModel();
        battleChorusResultModel.LIZ(BattleChorusResultModel.Code.Success);
        finishWithResult(battleChorusResultModel);
    }
}
