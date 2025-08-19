package X;

import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ExtendedToolbarButton;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06vZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1806206vZ implements InterfaceC1822606yD, InterfaceC1792606tN, InterfaceC1806306va {
    public final ExtendedToolbarButton a;
    public boolean b;
    public int c;
    public List<String> d;
    public boolean e;
    public boolean f;
    public String g;
    public int h;
    public String i;
    public int j;
    public C1807106vi k;
    public InterfaceC1824506yW<Object> l;

    /* renamed from: m, reason: collision with root package name */
    public String f1225m;

    @Override // X.InterfaceC1792606tN
    public final String debugName() {
        return this.g;
    }

    @Override // X.InterfaceC1806306va
    public final int getComponentId() {
        return this.h;
    }

    @Override // X.InterfaceC1822606yD
    public final InterfaceC1824506yW<Object> getCustomView() {
        return this.l;
    }

    @Override // X.InterfaceC1822606yD
    public final int getGroupType() {
        return this.j;
    }

    public final ToolbarButton LIZ() {
        ExtendedToolbarButton extendedToolbarButton = this.a;
        if (extendedToolbarButton instanceof C1673606aB) {
            return ((C1673606aB) extendedToolbarButton).i;
        }
        return null;
    }

    public final String LJFF() {
        C1673606aB c1673606aB;
        ToolbarButton toolbarButton;
        String strName;
        ExtendedToolbarButton extendedToolbarButton = this.a;
        if (!(extendedToolbarButton instanceof C1673606aB) || (c1673606aB = (C1673606aB) extendedToolbarButton) == null || (toolbarButton = c1673606aB.i) == null || (strName = toolbarButton.name()) == null) {
            return "null";
        }
        return strName;
    }

    public final int hashCode() {
        int i;
        int iHashCode;
        int i2;
        int i3;
        int i4 = 1231;
        if (this.b) {
            i = 1231;
        } else {
            i = 1237;
        }
        int i5 = ((i * 31) + this.c) * 31;
        List<String> list = this.d;
        if (list != null) {
            iHashCode = list.hashCode();
        } else {
            iHashCode = 0;
        }
        int i6 = (i5 + iHashCode) * 31;
        if (this.e) {
            i2 = 1231;
        } else {
            i2 = 1237;
        }
        int i7 = (i6 + i2) * 31;
        if (this.f) {
            i3 = 1231;
        } else {
            i3 = 1237;
        }
        int iHashCode2 = ((((((i7 + i3) * 31) + this.g.hashCode()) * 31) + this.i.hashCode()) * 31) + this.j;
        ExtendedToolbarButton extendedToolbarButton = this.a;
        if (extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) {
            int i8 = iHashCode2 * 31;
            if (!((ExtendedToolbarButton.NetworkIcon) extendedToolbarButton).k) {
                i4 = 1237;
            }
            return i8 + i4;
        }
        return iHashCode2;
    }

    public final void LJI(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.g = str;
    }

    public C1806206vZ(ExtendedToolbarButton extendedToolbarButton) {
        Intrinsics.checkNotNullParameter(extendedToolbarButton, "extendedToolbarButton");
        this.a = extendedToolbarButton;
        this.g = "";
        this.h = -1;
        this.i = "";
        this.j = 2;
        this.f1225m = "";
    }

    public final boolean equals(Object obj) {
        ExtendedToolbarButton.NetworkIcon networkIcon;
        if (this == obj) {
            return true;
        }
        Class<?> cls = null;
        if (obj != null) {
            cls = obj.getClass();
        }
        if (!Intrinsics.areEqual(C1806206vZ.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.data.MoreDialogButtonModel");
        C1806206vZ c1806206vZ = (C1806206vZ) obj;
        if (this.b != c1806206vZ.b || this.c != c1806206vZ.c || !Intrinsics.areEqual(this.d, c1806206vZ.d) || this.e != c1806206vZ.e || this.f != c1806206vZ.f || !Intrinsics.areEqual(this.g, c1806206vZ.g) || !Intrinsics.areEqual(this.i, c1806206vZ.i) || this.j != c1806206vZ.j) {
            return false;
        }
        ExtendedToolbarButton extendedToolbarButton = this.a;
        if (extendedToolbarButton instanceof ExtendedToolbarButton.NetworkIcon) {
            ExtendedToolbarButton extendedToolbarButton2 = c1806206vZ.a;
            if (!(extendedToolbarButton2 instanceof ExtendedToolbarButton.NetworkIcon) || (networkIcon = (ExtendedToolbarButton.NetworkIcon) extendedToolbarButton2) == null || ((ExtendedToolbarButton.NetworkIcon) extendedToolbarButton).k != networkIcon.k) {
                return false;
            }
        }
        return true;
    }
}
