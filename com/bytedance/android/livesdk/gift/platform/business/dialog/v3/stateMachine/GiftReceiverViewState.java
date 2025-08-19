package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.C21248617yr;
import X.InterfaceC21118517ds;
import X.InterfaceC21118617dt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import com.bytedance.android.live.base.model.user.IBaseUser;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftReceiverViewState extends MVIState<GiftReceiverViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty mode$delegate;
    public final ReadOnlyProperty receiver$delegate;
    public final ReadOnlyProperty receiverState$delegate;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode IDLE = new Mode("IDLE", 0);
        public static final Mode Receiver = new Mode("Receiver", 1);

        public static final /* synthetic */ Mode[] $values() {
            return new Mode[]{IDLE, Receiver};
        }

        public static EnumEntries<Mode> getEntries() {
            return $ENTRIES;
        }

        public static Mode[] values() {
            return (Mode[]) $VALUES.clone();
        }

        static {
            Mode[] modeArr$values = $values();
            $VALUES = modeArr$values;
            $ENTRIES = EnumEntriesKt.enumEntries(modeArr$values);
        }

        public static Mode valueOf(String str) {
            return (Mode) Enum.valueOf(Mode.class, str);
        }

        public Mode(String str, int i) {
        }
    }

    public final InterfaceC21118517ds<GiftReceiverViewState, Mode> getMode() {
        return (InterfaceC21118517ds) this.mode$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118517ds<GiftReceiverViewState, IBaseUser> getReceiver() {
        return (InterfaceC21118517ds) this.receiver$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final InterfaceC21118617dt<GiftReceiverViewState, GiftReceiverStateMachineState> getReceiverState() {
        return (InterfaceC21118617dt) this.receiverState$delegate.getValue(this, $$delegatedProperties[2]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftReceiverViewState.class, "mode", "getMode()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftReceiverViewState.class, "receiver", "getReceiver()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(GiftReceiverViewState.class, "receiverState", "getReceiverState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl3);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    public GiftReceiverViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(Mode.IDLE, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.mode$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.receiver$delegate = new C21116717da(new C21117417dh(C21248617yr.LIZLLL(IBaseUser.class), this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
        this.receiverState$delegate = new C21116717da(new SubStatePropertyImpl(GiftReceiverStateMachineState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[2]);
    }
}
