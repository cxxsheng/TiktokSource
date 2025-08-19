package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import com.ss.android.ugc.aweme.im.service.rips.ContentState;
import com.ss.android.ugc.aweme.im.service.rips.UnreadState;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857710yKk implements InterfaceC1857730yKm {

    @SerializedName("id")
    public final String LIZ;

    @SerializedName("type")
    public final int LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("avatar")
    public final AppImageUri LIZLLL;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final ContentState LJ;

    @SerializedName("time")
    public final String LJFF;

    @SerializedName("unread")
    public final UnreadState LJI;
    public transient Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1857710yKk)) {
            return false;
        }
        C1857710yKk c1857710yKk = (C1857710yKk) obj;
        return Intrinsics.areEqual(this.LIZ, c1857710yKk.LIZ) && this.LIZIZ == c1857710yKk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1857710yKk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1857710yKk.LIZLLL) && Intrinsics.areEqual(this.LJ, c1857710yKk.LJ) && Intrinsics.areEqual(this.LJFF, c1857710yKk.LJFF) && Intrinsics.areEqual(this.LJI, c1857710yKk.LJI) && Intrinsics.areEqual(this.LJII, c1857710yKk.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31;
        AppImageUri appImageUri = this.LIZLLL;
        int iHashCode2 = (((iHashCode + (appImageUri == null ? 0 : appImageUri.hashCode())) * 31) + this.LJ.hashCode()) * 31;
        String str = this.LJFF;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJI.hashCode()) * 31;
        Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5 = this.LJII;
        return iHashCode3 + (function5 != null ? function5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NoticeMigrationItemState(id=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", avatar=");
        sb.append(this.LIZLLL);
        sb.append(", content=");
        sb.append(this.LJ);
        sb.append(", timeDescription=");
        sb.append(this.LJFF);
        sb.append(", unreadState=");
        sb.append(this.LJI);
        sb.append(", click=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1857730yKm
    public final Function5<View, View, Integer, Integer, Map<String, String>, Unit> LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1857730yKm
    public final UnreadState LIZIZ() {
        return this.LJI;
    }

    @Override // X.InterfaceC1857730yKm
    public final String LJFF() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1857730yKm
    public final AppImageUri getAvatar() {
        return this.LIZLLL;
    }

    @Override // X.InterfaceC1857730yKm
    public final ContentState getContent() {
        return this.LJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getId() {
        return this.LIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final String getTitle() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC1857730yKm
    public final int getType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1857730yKm
    public final void LIZLLL(Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5) {
        this.LJII = function5;
    }

    public C1857710yKk(String id, int i, String title, AppImageUri appImageUri, ContentState content, String str, UnreadState unreadState, Function5<? super View, ? super View, ? super Integer, ? super Integer, ? super Map<String, String>, Unit> function5) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(unreadState, "unreadState");
        this.LIZ = id;
        this.LIZIZ = i;
        this.LIZJ = title;
        this.LIZLLL = appImageUri;
        this.LJ = content;
        this.LJFF = str;
        this.LJI = unreadState;
        this.LJII = function5;
    }
}
