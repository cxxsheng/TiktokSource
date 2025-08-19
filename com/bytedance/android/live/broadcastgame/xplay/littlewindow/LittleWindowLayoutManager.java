package com.bytedance.android.live.broadcastgame.xplay.littlewindow;

import X.AbstractC1468140oCP;
import X.C958930ax6;
import X.InterfaceC1468150oCQ;
import android.content.Context;
import android.graphics.Rect;
import com.bytedance.android.live.broadcastgame.api.xplay.LittleWindowPos;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LittleWindowLayoutManager {
    public final Context LIZ;
    public final HashMap<LayoutMode, InterfaceC1468150oCQ> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;
    public Rect LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LayoutMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LayoutMode[] $VALUES;
        public static final LayoutMode CustomSize;
        public static final LayoutMode DragIndicator;
        public static final LayoutMode LargeSize;
        public static final LayoutMode SmallSize;

        public static EnumEntries<LayoutMode> getEntries() {
            return $ENTRIES;
        }

        public static LayoutMode[] values() {
            return (LayoutMode[]) $VALUES.clone();
        }

        static {
            LayoutMode layoutMode = new LayoutMode("LargeSize", 0);
            LargeSize = layoutMode;
            LayoutMode layoutMode2 = new LayoutMode("SmallSize", 1);
            SmallSize = layoutMode2;
            LayoutMode layoutMode3 = new LayoutMode("CustomSize", 2);
            CustomSize = layoutMode3;
            LayoutMode layoutMode4 = new LayoutMode("DragIndicator", 3);
            DragIndicator = layoutMode4;
            LayoutMode[] layoutModeArr = {layoutMode, layoutMode2, layoutMode3, layoutMode4};
            $VALUES = layoutModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(layoutModeArr);
        }

        public static LayoutMode valueOf(String str) {
            return (LayoutMode) Enum.valueOf(LayoutMode.class, str);
        }

        public LayoutMode(String str, int i) {
        }
    }

    public LittleWindowLayoutManager(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        HashMap<LayoutMode, InterfaceC1468150oCQ> map = new HashMap<>();
        this.LIZIZ = map;
        this.LJII = new Rect();
        map.put(LayoutMode.LargeSize, new AbstractC1468140oCP(context) { // from class: X.0oCS
            public final C1467120oAl LIZJ;
            public final int LIZLLL;

            @Override // X.AbstractC1468140oCP
            public final int LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1468140oCP
            public final C1467120oAl LIZJ() {
                return this.LIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZJ = new C1467120oAl(90, 130);
                this.LIZLLL = 124;
            }
        });
        map.put(LayoutMode.SmallSize, new AbstractC1468140oCP(context) { // from class: X.0oCU
            public final C1467120oAl LIZJ;
            public final int LIZLLL;

            @Override // X.AbstractC1468140oCP
            public final int LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1468140oCP
            public final C1467120oAl LIZJ() {
                return this.LIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZJ = new C1467120oAl(90, 82);
                this.LIZLLL = 148;
            }
        });
        map.put(LayoutMode.DragIndicator, new AbstractC1468140oCP(context) { // from class: X.0oCR
            public final C1467120oAl LIZJ;
            public final int LIZLLL;

            @Override // X.AbstractC1468140oCP
            public final int LIZIZ() {
                return this.LIZLLL;
            }

            @Override // X.AbstractC1468140oCP
            public final C1467120oAl LIZJ() {
                return this.LIZJ;
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context);
                Intrinsics.checkNotNullParameter(context, "context");
                this.LIZJ = new C1467120oAl(105, 150);
                this.LIZLLL = 124;
            }
        });
    }

    public final Rect LIZ(LayoutMode mode, LittleWindowPos position, float f, float f2) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(position, "position");
        InterfaceC1468150oCQ interfaceC1468150oCQ = this.LIZIZ.get(mode);
        if (interfaceC1468150oCQ != null) {
            return interfaceC1468150oCQ.LIZ(this.LIZJ, this.LIZLLL, this.LJII, position, new C958930ax6(this.LJ, this.LJFF, f, f2));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("no strategy for mode ");
        sb.append(mode);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
