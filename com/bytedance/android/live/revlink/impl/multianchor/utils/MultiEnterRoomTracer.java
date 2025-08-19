package com.bytedance.android.live.revlink.impl.multianchor.utils;

import X.C1615600s2F;
import X.C20885116hK;
import X.C20885316hM;
import X.C20900616jp;
import X.C21223317um;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702406ep;
import X.InterfaceC20885016hJ;
import X.InterfaceC20885416hN;
import X.InterfaceC20893416if;
import X.InterfaceC20901816k1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes39.dex */
public final class MultiEnterRoomTracer {
    public final InterfaceC20901816k1 LIZ;
    public MultiLoadSource LIZIZ;
    public boolean LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;
    public long LJIILJJIL;
    public long LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public boolean LJIJJLI;
    public boolean LJIL;
    public String LJJ;
    public FirstSeiType LJJI = FirstSeiType.Empty;
    public long LJJIFFI;
    public long LJJII;
    public boolean LJJIII;
    public Boolean LJJIIJ;
    public boolean LJJIIJZLJL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes27.dex */
    public static final class FirstSeiType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FirstSeiType[] $VALUES;
        public static final FirstSeiType Empty;
        public static final FirstSeiType InnerSei;
        public static final FirstSeiType PlayerSei;

        public static EnumEntries<FirstSeiType> getEntries() {
            return $ENTRIES;
        }

        public static FirstSeiType[] values() {
            return (FirstSeiType[]) $VALUES.clone();
        }

        static {
            FirstSeiType firstSeiType = new FirstSeiType("Empty", 0);
            Empty = firstSeiType;
            FirstSeiType firstSeiType2 = new FirstSeiType("InnerSei", 1);
            InnerSei = firstSeiType2;
            FirstSeiType firstSeiType3 = new FirstSeiType("PlayerSei", 2);
            PlayerSei = firstSeiType3;
            FirstSeiType[] firstSeiTypeArr = {firstSeiType, firstSeiType2, firstSeiType3};
            $VALUES = firstSeiTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(firstSeiTypeArr);
        }

        public static FirstSeiType valueOf(String str) {
            return (FirstSeiType) Enum.valueOf(FirstSeiType.class, str);
        }

        public FirstSeiType(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes36.dex */
    public static final class MultiLoadSource {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MultiLoadSource[] $VALUES;
        public static final MultiLoadSource LinkerEnter;
        public static final MultiLoadSource RoomEnter;
        public static final MultiLoadSource SeiBackUp;

        public static EnumEntries<MultiLoadSource> getEntries() {
            return $ENTRIES;
        }

        public static MultiLoadSource[] values() {
            return (MultiLoadSource[]) $VALUES.clone();
        }

        static {
            MultiLoadSource multiLoadSource = new MultiLoadSource("RoomEnter", 0);
            RoomEnter = multiLoadSource;
            MultiLoadSource multiLoadSource2 = new MultiLoadSource("LinkerEnter", 1);
            LinkerEnter = multiLoadSource2;
            MultiLoadSource multiLoadSource3 = new MultiLoadSource("SeiBackUp", 2);
            SeiBackUp = multiLoadSource3;
            MultiLoadSource[] multiLoadSourceArr = {multiLoadSource, multiLoadSource2, multiLoadSource3};
            $VALUES = multiLoadSourceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(multiLoadSourceArr);
        }

        public static MultiLoadSource valueOf(String str) {
            return (MultiLoadSource) Enum.valueOf(MultiLoadSource.class, str);
        }

        public MultiLoadSource(String str, int i) {
        }
    }

    public final boolean LIZ() {
        if (this.LJIILJJIL != 0 && this.LJIILLIIL != 0 && this.LJIIIZ != 0 && this.LJIIJ != 0) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        this.LJIILIIL = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seiUpdateStart source=");
        sb.append(this.LIZIZ);
        C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
    }

    public final void LJ() {
        if (this.LJIILJJIL == 0) {
            this.LJIILJJIL = System.currentTimeMillis();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("seiUpdateDone source=");
            sb.append(this.LIZIZ);
            C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
            LJI();
        }
    }

    public final void LJIIIIZZ() {
        Integer numValueOf;
        InterfaceC1702406ep<InterfaceC20885016hJ> interfaceC1702406epZk1;
        InterfaceC20885016hJ value;
        C1615600s2F.LIZ.getClass();
        InterfaceC20885416hN interfaceC20885416hN = C1615600s2F.LIZLLL;
        if (interfaceC20885416hN.getMultiAnchorPreInflate()) {
            InterfaceC20885016hJ.LIZ.getClass();
            C20885116hK.d.getClass();
            C20885116hK c20885116hKLIZ = C20885316hM.LIZ(null);
            if (c20885116hKLIZ != null && (interfaceC1702406epZk1 = c20885116hKLIZ.Zk1()) != null && (value = interfaceC1702406epZk1.getValue()) != null) {
                numValueOf = Integer.valueOf(value.LIZIZ());
            } else {
                numValueOf = null;
            }
        } else {
            numValueOf = -1;
        }
        boolean multiAnchorWindowSimplify = interfaceC20885416hN.getMultiAnchorWindowSimplify();
        this.LJIILL = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("windowManagerStart source=");
        sb.append(this.LIZIZ);
        sb.append(" cacheWindowCnt=");
        sb.append(numValueOf);
        sb.append(" simplify=");
        sb.append(multiAnchorWindowSimplify);
        C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
        this.LJIILIIL = 0L;
        this.LJIILJJIL = 0L;
        if (numValueOf != null && numValueOf.intValue() > 0 && this.LIZIZ == MultiLoadSource.RoomEnter) {
            this.LJJIIJ = Boolean.TRUE;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:84:0x031c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI() {
        /*
            Method dump skipped, instructions count: 809
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.revlink.impl.multianchor.utils.MultiEnterRoomTracer.LJI():void");
    }

    public MultiEnterRoomTracer(C20900616jp c20900616jp) {
        this.LIZ = c20900616jp;
    }

    public final void LIZLLL(MultiLoadSource source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LJII = System.currentTimeMillis();
        this.LIZIZ = source;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiLinkStart source=");
        sb.append(source);
        C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
    }

    public final void LJII(int i) {
        this.LJIILLIIL = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("windowManagerDone cost ");
        sb.append(this.LJIILLIIL - this.LJIILL);
        sb.append("ms window=");
        sb.append(i);
        sb.append(" viewCache=");
        sb.append(this.LJJIIJ);
        C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
        LJI();
    }

    public final void LJIIIZ(Map<String, String> map) {
        boolean z;
        String str;
        String value;
        InterfaceC20893416if interfaceC20893416ifLLLLLLZZ;
        InterfaceC1162204Zt<String> interfaceC1162204ZtAl0;
        Intrinsics.checkNotNullParameter(map, "map");
        long j = this.LJIILJJIL;
        if (j != 0 && j < this.LJIIIZ && this.LJIJJ) {
            z = true;
        } else {
            z = false;
        }
        map.put("enter_source", String.valueOf(this.LIZIZ));
        String str2 = ProfileManager.VERSION;
        if (!z) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        map.put("first_sei_valid", str);
        if (!LIZ()) {
            str2 = "0";
        }
        map.put("all_done", str2);
        map.put("total_duration", String.valueOf(this.LJJIFFI));
        InterfaceC20901816k1 interfaceC20901816k1 = this.LIZ;
        if (interfaceC20901816k1 == null || (interfaceC20893416ifLLLLLLZZ = interfaceC20901816k1.LLLLLLZZ()) == null || (interfaceC1162204ZtAl0 = interfaceC20893416ifLLLLLLZZ.Al0()) == null || (value = interfaceC1162204ZtAl0.getValue()) == null) {
            value = "";
        }
        map.put("live_source", value);
    }

    public final void LIZIZ(long j, String reqSrc, boolean z) {
        Intrinsics.checkNotNullParameter(reqSrc, "reqSrc");
        if ((Intrinsics.areEqual(reqSrc, "multi_anchor_link_widget_create") || Intrinsics.areEqual(reqSrc, "enter_room_preload")) && !z && this.LJIIJ == 0) {
            this.LJIIJ = System.currentTimeMillis();
            this.LJIIJJI = j;
            this.LJIIL = 0L;
            this.LJIL = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("linkListDone source=");
            sb.append(this.LIZIZ);
            C21223317um.LJ("MultiEnterRoomTracer", StringBuilderCache.release(sb), null);
            LJI();
        }
    }

    public static void LIZJ(long j, long j2, String key, Map map) {
        Intrinsics.checkNotNullParameter(map, "map");
        Intrinsics.checkNotNullParameter(key, "key");
        if (j != 0 && j2 != 0) {
            map.put(key, String.valueOf(RangesKt___RangesKt.coerceAtLeast(j2 - j, 0L)));
        }
    }
}
