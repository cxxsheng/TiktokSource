package com.bytedance.android.livesdk.dynamicstrategy.api;

import X.AbstractC1620380s9x;
import X.C1594080rTX;
import X.InterfaceC1620630sAM;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes25.dex */
public interface IDynamicStrategyContext {
    void Uk0(List<? extends AbstractC1620380s9x<? extends Object>> list);

    PropertyOwner<C1594080rTX> ZK0(String str);

    void ca1(List<? extends InterfaceC1620630sAM> list);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class Scope {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Scope[] $VALUES;
        public static final Scope GLOBAL;
        public static final Scope LIVE_ROOM;

        public static EnumEntries<Scope> getEntries() {
            return $ENTRIES;
        }

        public static Scope[] values() {
            return (Scope[]) $VALUES.clone();
        }

        static {
            Scope scope = new Scope("GLOBAL", 0);
            GLOBAL = scope;
            Scope scope2 = new Scope("LIVE_ROOM", 1);
            LIVE_ROOM = scope2;
            Scope[] scopeArr = {scope, scope2};
            $VALUES = scopeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(scopeArr);
        }

        public static Scope valueOf(String str) {
            return (Scope) Enum.valueOf(Scope.class, str);
        }

        public Scope(String str, int i) {
        }
    }
}
