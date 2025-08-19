package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar;

import X.C1621630sBy;
import X.C1673606aB;
import X.C1673706aC;
import X.InterfaceC1792606tN;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddlewareHostApp;
import com.bytedance.android.livesdk.reddot.RedDotDelegate;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class ExtendedToolbarButton implements InterfaceC1792606tN {
    public static final C1673706aC g = new C1673706aC();
    public static final Map<ToolbarButton, WeakReference<C1673606aB>> h = new LinkedHashMap();
    public final boolean a;
    public HighLightMode b;
    public long c;
    public int d;
    public RedDotDelegate e;
    public int f;

    @JvmStatic
    public static final C1673606aB LIZ(ToolbarButton toolbarButton) {
        g.getClass();
        return C1673706aC.LIZ(toolbarButton);
    }

    public static class NetworkIcon extends ExtendedToolbarButton {
        public List<String> i;
        public String j;
        public boolean k;
        public final String l;

        /* renamed from: m, reason: collision with root package name */
        public int f6380m;
        public long n;
        public int o;
        public String p;
        public long q;
        public long r;
        public String s;

        public final int getInteractId() {
            return this.o;
        }

        public final void setGroupType(long j) {
            this.n = j;
        }

        public final void setInteractId(int i) {
            this.o = i;
        }

        public final void setNew(boolean z) {
            this.k = z;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NetworkIcon(String title, String id, List url, boolean z) {
            super(false);
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(id, "id");
            this.i = url;
            this.j = title;
            this.k = z;
            this.l = id;
            this.p = "";
        }
    }

    @Override // X.InterfaceC1792606tN
    public final String debugName() {
        return LJFF();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes25.dex */
    public static final class HighLightMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ HighLightMode[] $VALUES;
        public static final HighLightMode DISABLE;
        public static final HighLightMode FALSE;
        public static final HighLightMode TRUE;

        public static EnumEntries<HighLightMode> getEntries() {
            return $ENTRIES;
        }

        public static HighLightMode[] values() {
            return (HighLightMode[]) $VALUES.clone();
        }

        static {
            HighLightMode highLightMode = new HighLightMode("DISABLE", 0);
            DISABLE = highLightMode;
            HighLightMode highLightMode2 = new HighLightMode("TRUE", 1);
            TRUE = highLightMode2;
            HighLightMode highLightMode3 = new HighLightMode("FALSE", 2);
            FALSE = highLightMode3;
            HighLightMode[] highLightModeArr = {highLightMode, highLightMode2, highLightMode3};
            $VALUES = highLightModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(highLightModeArr);
        }

        public static HighLightMode valueOf(String str) {
            return (HighLightMode) Enum.valueOf(HighLightMode.class, str);
        }

        public HighLightMode(String str, int i) {
        }
    }

    public final String LJFF() {
        if (this instanceof C1673606aB) {
            return ((C1673606aB) this).i.name();
        }
        if (this instanceof NetworkIcon) {
            return ((NetworkIcon) this).j;
        }
        throw new NoWhenBranchMatchedException();
    }

    public final String LJI() {
        String strLJJIII;
        String titleStr;
        if (this instanceof C1673606aB) {
            C1673606aB c1673606aB = (C1673606aB) this;
            if (c1673606aB.i.getTitleId() == 0) {
                strLJJIII = "";
            } else {
                IMiddlewareHostApp iMiddlewareHostApp = (IMiddlewareHostApp) ServiceManager.getService(IMiddlewareHostApp.class);
                if (iMiddlewareHostApp == null || (strLJJIII = iMiddlewareHostApp.replaceBrand(c1673606aB.i.getTitleId())) == null) {
                    strLJJIII = C1621630sBy.LJJIII(c1673606aB.i.getTitleId());
                }
            }
            String titleStr2 = c1673606aB.i.getTitleStr();
            if (titleStr2 != null && titleStr2.length() > 0 && (titleStr = c1673606aB.i.getTitleStr()) != null) {
                return titleStr;
            }
            return strLJJIII;
        }
        if (this instanceof NetworkIcon) {
            return ((NetworkIcon) this).j;
        }
        throw new NoWhenBranchMatchedException();
    }

    public /* synthetic */ ExtendedToolbarButton(boolean z) {
        this(z, HighLightMode.DISABLE, null);
    }

    public ExtendedToolbarButton(boolean z, HighLightMode highLightMode, DefaultConstructorMarker defaultConstructorMarker) {
        this.a = z;
        this.b = highLightMode;
        this.f = -1;
    }
}
