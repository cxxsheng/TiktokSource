package X;

import android.os.Bundle;
import com.bytedance.android.shopping.anchorv3.comment.model.CommentMeaninglessUiVersion;
import com.bytedance.android.shopping.anchorv3.comment.model.StatTagItem;
import com.bytedance.android.shopping.anchorv3.commentv2.model.CommentStatIdEnum;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Sr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20565815Sr implements C0DU7 {
    public static final /* synthetic */ int k = 0;
    public final String a;
    public final Bundle b;
    public final boolean c;
    public final HashMap<String, String> d;
    public final StatTagItem e;
    public final StatTagItem f;
    public final int g;
    public final boolean h;
    public final long i;
    public final CommentMeaninglessUiVersion j;

    public C20565815Sr() {
        this(null, null, false, null, null, null, 0, false, 0L, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20565815Sr)) {
            return false;
        }
        C20565815Sr c20565815Sr = (C20565815Sr) obj;
        return Intrinsics.areEqual(this.a, c20565815Sr.a) && Intrinsics.areEqual(this.b, c20565815Sr.b) && this.c == c20565815Sr.c && Intrinsics.areEqual(this.d, c20565815Sr.d) && Intrinsics.areEqual(this.e, c20565815Sr.e) && Intrinsics.areEqual(this.f, c20565815Sr.f) && this.g == c20565815Sr.g && this.h == c20565815Sr.h && this.i == c20565815Sr.i && this.j == c20565815Sr.j;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Bundle bundle = this.b;
        int iHashCode2 = (((iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31) + (this.c ? 1231 : 1237)) * 31;
        HashMap<String, String> map = this.d;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        StatTagItem statTagItem = this.e;
        int iHashCode4 = (iHashCode3 + (statTagItem == null ? 0 : statTagItem.hashCode())) * 31;
        StatTagItem statTagItem2 = this.f;
        int iHashCode5 = (((((iHashCode4 + (statTagItem2 != null ? statTagItem2.hashCode() : 0)) * 31) + this.g) * 31) + (this.h ? 1231 : 1237)) * 31;
        long j = this.i;
        return ((iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31) + this.j.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentMeaninglessVO(copywriter=");
        sb.append(this.a);
        sb.append(", extras=");
        sb.append(this.b);
        sb.append(", fullScreenStyle=");
        sb.append(this.c);
        sb.append(", logExtra=");
        sb.append(this.d);
        sb.append(", statItem=");
        sb.append(this.e);
        sb.append(", tagItem=");
        sb.append(this.f);
        sb.append(", meanlessCount=");
        sb.append(this.g);
        sb.append(", enableTagRevision=");
        sb.append(this.h);
        sb.append(", tabId=");
        sb.append(this.i);
        sb.append(", uiVersion=");
        sb.append(this.j);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20565815Sr(String str, Bundle bundle, boolean z, HashMap map, StatTagItem statTagItem, StatTagItem statTagItem2, int i, boolean z2, long j, CommentMeaninglessUiVersion uiVersion, int i2) {
        str = (i2 & 1) != 0 ? "" : str;
        bundle = (i2 & 2) != 0 ? null : bundle;
        z = (i2 & 4) != 0 ? false : z;
        map = (i2 & 8) != 0 ? null : map;
        statTagItem = (i2 & 16) != 0 ? null : statTagItem;
        statTagItem2 = (i2 & 32) != 0 ? null : statTagItem2;
        i = (i2 & 64) != 0 ? 0 : i;
        z2 = (i2 & 128) != 0 ? false : z2;
        j = (i2 & 256) != 0 ? CommentStatIdEnum.ALL.getStatId() : j;
        uiVersion = (i2 & 512) != 0 ? CommentMeaninglessUiVersion.VERSION_V1 : uiVersion;
        Intrinsics.checkNotNullParameter(uiVersion, "uiVersion");
        this.a = str;
        this.b = bundle;
        this.c = z;
        this.d = map;
        this.e = statTagItem;
        this.f = statTagItem2;
        this.g = i;
        this.h = z2;
        this.i = j;
        this.j = uiVersion;
    }
}
