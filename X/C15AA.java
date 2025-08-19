package X;

import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rips.State;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeConfigStruct;
import com.ss.android.ugc.aweme.socialnotice.bean.NoticeSubscribeStruct;
import com.ss.ttm.player.MediaPlayer;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15AA, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C15AA implements State {
    public final SparseArray<NoticeSubscribeStruct> a;
    public final List<NoticeConfigStruct> b;
    public String c;
    public final Boolean d;
    public Boolean e;
    public Boolean f;
    public boolean g;
    public int h;
    public final boolean i;

    /* JADX WARN: Multi-variable type inference failed */
    public C15AA() {
        this(null, 0 == true ? 1 : 0, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C15AA)) {
            return false;
        }
        C15AA c15aa = (C15AA) obj;
        return Intrinsics.areEqual(this.a, c15aa.a) && Intrinsics.areEqual(this.b, c15aa.b) && Intrinsics.areEqual(this.c, c15aa.c) && Intrinsics.areEqual(this.d, c15aa.d) && Intrinsics.areEqual(this.e, c15aa.e) && Intrinsics.areEqual(this.f, c15aa.f) && this.g == c15aa.g && this.h == c15aa.h && this.i == c15aa.i;
    }

    public final int hashCode() {
        SparseArray<NoticeSubscribeStruct> sparseArray = this.a;
        int iHashCode = (sparseArray == null ? 0 : sparseArray.hashCode()) * 31;
        List<NoticeConfigStruct> list = this.b;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.c;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.d;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.e;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.f;
        return ((((((iHashCode5 + (bool3 != null ? bool3.hashCode() : 0)) * 31) + (this.g ? 1231 : 1237)) * 31) + this.h) * 31) + (this.i ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GeneralNoticeTitleState(subscribeArray=");
        sb.append(this.a);
        sb.append(", configList=");
        sb.append(this.b);
        sb.append(", name=");
        sb.append(this.c);
        sb.append(", pinned=");
        sb.append(this.d);
        sb.append(", doNotDisturb=");
        sb.append(this.e);
        sb.append(", showSettingEntrance=");
        sb.append(this.f);
        sb.append(", rightTitleBarVisibleStatus=");
        sb.append(this.g);
        sb.append(", noticeCount=");
        sb.append(this.h);
        sb.append(", folded=");
        sb.append(this.i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C15AA(String str, Boolean bool, int i) {
        this(null, null, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : bool, null, null, false, 0, false);
    }

    public C15AA(SparseArray<NoticeSubscribeStruct> sparseArray, List<NoticeConfigStruct> list, String str, Boolean bool, Boolean bool2, Boolean bool3, boolean z, int i, boolean z2) {
        this.a = sparseArray;
        this.b = list;
        this.c = str;
        this.d = bool;
        this.e = bool2;
        this.f = bool3;
        this.g = z;
        this.h = i;
        this.i = z2;
    }

    public static C15AA LIZ(C15AA c15aa, SparseArray sparseArray, List list, String str, Boolean bool, Boolean bool2, Boolean bool3, boolean z, int i, boolean z2, int i2) {
        boolean z3 = z2;
        int i3 = i;
        boolean z4 = z;
        Boolean bool4 = bool3;
        Boolean bool5 = bool2;
        Boolean bool6 = bool;
        String str2 = str;
        List list2 = list;
        SparseArray sparseArray2 = sparseArray;
        if ((i2 & 1) != 0) {
            sparseArray2 = c15aa.a;
        }
        if ((i2 & 2) != 0) {
            list2 = c15aa.b;
        }
        if ((i2 & 4) != 0) {
            str2 = c15aa.c;
        }
        if ((i2 & 8) != 0) {
            bool6 = c15aa.d;
        }
        if ((i2 & 16) != 0) {
            bool5 = c15aa.e;
        }
        if ((i2 & 32) != 0) {
            bool4 = c15aa.f;
        }
        if ((i2 & 64) != 0) {
            z4 = c15aa.g;
        }
        if ((i2 & 128) != 0) {
            i3 = c15aa.h;
        }
        if ((i2 & 256) != 0) {
            z3 = c15aa.i;
        }
        c15aa.getClass();
        return new C15AA(sparseArray2, list2, str2, bool6, bool5, bool4, z4, i3, z3);
    }
}
