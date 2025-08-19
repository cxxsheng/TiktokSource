package com.bytedance.android.live.revlink.impl.control;

import X.C0Q60;
import X.C971340bH7;
import X.InterfaceC20896516jA;
import X.InterfaceC20901816k1;
import androidx.lifecycle.ViewModel;
import com.bytedance.tools.kcp.ultrasettings.runtime.UltraSettingsManager;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.TypesJVMKt;

/* loaded from: classes39.dex */
public final class RevLinkLiveFeedViewModel extends ViewModel {
    public static final C971340bH7 d = new C971340bH7();
    public static final ReadOnlyProperty<Object, Boolean> e;
    public final InterfaceC20896516jA a;
    public final InterfaceC20901816k1 b;
    public final Set<Long> c = new LinkedHashSet();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes45.dex */
    public static final class FeedPkLostType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedPkLostType[] $VALUES;
        public static final FeedPkLostType LINK_FINISHED;
        public static final FeedPkLostType PK_FINISHED;

        public static EnumEntries<FeedPkLostType> getEntries() {
            return $ENTRIES;
        }

        public static FeedPkLostType[] values() {
            return (FeedPkLostType[]) $VALUES.clone();
        }

        static {
            FeedPkLostType feedPkLostType = new FeedPkLostType("LINK_FINISHED", 0);
            LINK_FINISHED = feedPkLostType;
            FeedPkLostType feedPkLostType2 = new FeedPkLostType("PK_FINISHED", 1);
            PK_FINISHED = feedPkLostType2;
            FeedPkLostType[] feedPkLostTypeArr = {feedPkLostType, feedPkLostType2};
            $VALUES = feedPkLostTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(feedPkLostTypeArr);
        }

        public static FeedPkLostType valueOf(String str) {
            return (FeedPkLostType) Enum.valueOf(FeedPkLostType.class, str);
        }

        public FeedPkLostType(String str, int i) {
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.c.clear();
    }

    static {
        C0Q60 c0q60 = new C0Q60("enable_report_inner_feed_pk_lost", Boolean.TRUE, TypesJVMKt.getJavaType(Reflection.typeOf(Boolean.TYPE)), false);
        e = UltraSettingsManager.LIZ().LIZ(c0q60.LIZ, c0q60.LIZIZ, c0q60.LIZJ, c0q60.LIZLLL, C971340bH7.LIZ[0]);
    }

    public RevLinkLiveFeedViewModel(InterfaceC20896516jA interfaceC20896516jA, InterfaceC20901816k1 interfaceC20901816k1) {
        this.a = interfaceC20896516jA;
        this.b = interfaceC20901816k1;
    }
}
