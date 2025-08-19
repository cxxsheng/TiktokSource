package com.bytedance.android.live.effect.soundeffect;

import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public final class SoundRepelContext extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final C951570alE b = C1606420rnR.LIZ(this, SoundEffectState.ENABLE, AFLambdaS390S0000000_32.get$arr$(332));
    public final C951570alE c;
    public final C951570alE d;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class SoundEffectState {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SoundEffectState[] $VALUES;
        public static final SoundEffectState DISABLE_CAUSE_KTV;
        public static final SoundEffectState DISABLE_CAUSE_SOUNDSTICKER;
        public static final SoundEffectState ENABLE;
        public static final SoundEffectState USING;

        public static EnumEntries<SoundEffectState> getEntries() {
            return $ENTRIES;
        }

        public static SoundEffectState[] values() {
            return (SoundEffectState[]) $VALUES.clone();
        }

        static {
            SoundEffectState soundEffectState = new SoundEffectState("ENABLE", 0);
            ENABLE = soundEffectState;
            SoundEffectState soundEffectState2 = new SoundEffectState("USING", 1);
            USING = soundEffectState2;
            SoundEffectState soundEffectState3 = new SoundEffectState("DISABLE_CAUSE_KTV", 2);
            DISABLE_CAUSE_KTV = soundEffectState3;
            SoundEffectState soundEffectState4 = new SoundEffectState("DISABLE_CAUSE_SOUNDSTICKER", 3);
            DISABLE_CAUSE_SOUNDSTICKER = soundEffectState4;
            SoundEffectState[] soundEffectStateArr = {soundEffectState, soundEffectState2, soundEffectState3, soundEffectState4};
            $VALUES = soundEffectStateArr;
            $ENTRIES = EnumEntriesKt.enumEntries(soundEffectStateArr);
        }

        public static SoundEffectState valueOf(String str) {
            return (SoundEffectState) Enum.valueOf(SoundEffectState.class, str);
        }

        public SoundEffectState(String str, int i) {
        }
    }

    public final InterfaceC1162204Zt<Boolean> getEffectGameState() {
        return (InterfaceC1162204Zt) this.d.LIZ(this, e[2]);
    }

    public final InterfaceC1162204Zt<Boolean> getKtvState() {
        return (InterfaceC1162204Zt) this.c.LIZ(this, e[1]);
    }

    public final InterfaceC1162204Zt<SoundEffectState> getSoundEffectState() {
        return (InterfaceC1162204Zt) this.b.LIZ(this, e[0]);
    }

    public final boolean getSoundEffectUsing() {
        if (getSoundEffectState().getValue() == SoundEffectState.USING) {
            return true;
        }
        return false;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(SoundRepelContext.class, "soundEffectState", "getSoundEffectState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(SoundRepelContext.class, "ktvState", "getKtvState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(SoundRepelContext.class, "effectGameState", "getEffectGameState()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl3);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public SoundRepelContext() {
        Boolean bool = Boolean.FALSE;
        this.c = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
        this.d = C1606420rnR.LIZ(this, bool, AFLambdaS390S0000000_32.get$arr$(332));
    }
}
