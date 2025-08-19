package X;

import android.database.Cursor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.rips.State;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uxm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728150uxm implements State {
    public final Cursor a;
    public final boolean b;
    public final List<MediaModel> c;
    public final boolean d;
    public final boolean e;
    public final boolean f;

    public C1728150uxm() {
        this(false, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1728150uxm)) {
            return false;
        }
        C1728150uxm c1728150uxm = (C1728150uxm) obj;
        return Intrinsics.areEqual(this.a, c1728150uxm.a) && this.b == c1728150uxm.b && Intrinsics.areEqual(this.c, c1728150uxm.c) && this.d == c1728150uxm.d && this.e == c1728150uxm.e && this.f == c1728150uxm.f;
    }

    public final int hashCode() {
        Cursor cursor = this.a;
        int iHashCode = (((cursor == null ? 0 : cursor.hashCode()) * 31) + (this.b ? 1231 : 1237)) * 31;
        List<MediaModel> list = this.c;
        return ((((((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + (this.d ? 1231 : 1237)) * 31) + (this.e ? 1231 : 1237)) * 31) + (this.f ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumQuickSendState(cursorData=");
        sb.append(this.a);
        sb.append(", visible=");
        sb.append(this.b);
        sb.append(", mediaList=");
        sb.append(this.c);
        sb.append(", enableAnimate=");
        sb.append(this.d);
        sb.append(", onAlbumChange=");
        sb.append(this.e);
        sb.append(", forceEndAnimate=");
        sb.append(this.f);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1728150uxm(boolean z, int i) {
        this(null, false, null, (i & 8) != 0 ? true : z, false, false);
    }

    public C1728150uxm(Cursor cursor, boolean z, List<MediaModel> list, boolean z2, boolean z3, boolean z4) {
        this.a = cursor;
        this.b = z;
        this.c = list;
        this.d = z2;
        this.e = z3;
        this.f = z4;
    }

    public static C1728150uxm LIZ(C1728150uxm c1728150uxm, Cursor cursor, boolean z, List list, boolean z2, boolean z3, boolean z4, int i) {
        boolean z5 = z4;
        boolean z6 = z3;
        boolean z7 = z2;
        List list2 = list;
        boolean z8 = z;
        Cursor cursor2 = cursor;
        if ((i & 1) != 0) {
            cursor2 = c1728150uxm.a;
        }
        if ((i & 2) != 0) {
            z8 = c1728150uxm.b;
        }
        if ((i & 4) != 0) {
            list2 = c1728150uxm.c;
        }
        if ((i & 8) != 0) {
            z7 = c1728150uxm.d;
        }
        if ((i & 16) != 0) {
            z6 = c1728150uxm.e;
        }
        if ((i & 32) != 0) {
            z5 = c1728150uxm.f;
        }
        c1728150uxm.getClass();
        return new C1728150uxm(cursor2, z8, list2, z7, z6, z5);
    }
}
