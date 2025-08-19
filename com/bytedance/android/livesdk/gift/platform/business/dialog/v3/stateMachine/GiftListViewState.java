package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import X.C21116717da;
import X.C21117417dh;
import X.InterfaceC21118517ds;
import X.InterfaceC21118617dt;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes27.dex */
public final class GiftListViewState extends MVIState<GiftListViewState> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public final ReadOnlyProperty mode$delegate;
    public final ReadOnlyProperty verticalStyleState$delegate;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Mode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Mode[] $VALUES;
        public static final Mode LandscapeStyle = new Mode("LandscapeStyle", 0);
        public static final Mode VerticalStyle = new Mode("VerticalStyle", 1);

        public static final /* synthetic */ Mode[] $values() {
            return new Mode[]{LandscapeStyle, VerticalStyle};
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

    public final InterfaceC21118517ds<GiftListViewState, Mode> getMode() {
        return (InterfaceC21118517ds) this.mode$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final InterfaceC21118617dt<GiftListViewState, GiftVerticalState> getVerticalStyleState() {
        return (InterfaceC21118617dt) this.verticalStyleState$delegate.getValue(this, $$delegatedProperties[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(GiftListViewState.class, "mode", "getMode()Lcom/bytedance/android/anya/SimpleProperty;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(GiftListViewState.class, "verticalStyleState", "getVerticalStyleState()Lcom/bytedance/android/anya/SubStateProperty;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public GiftListViewState() {
        C21116717da c21116717da = new C21116717da(new C21117417dh(Mode.VerticalStyle, this.propertyChangeCallback, this.propertyAddedCallback));
        KProperty<Object>[] kPropertyArr = $$delegatedProperties;
        this.mode$delegate = c21116717da.LIZ(kPropertyArr[0]);
        this.verticalStyleState$delegate = new C21116717da(new SubStatePropertyImpl(GiftVerticalState.class, null, this.propertyChangeCallback, this.propertyAddedCallback)).LIZ(kPropertyArr[1]);
    }
}
