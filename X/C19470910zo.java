package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10zo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19470910zo<UNREAD_ID> {
    public final UNREAD_ID LIZ;
    public final String LIZIZ;
    public boolean LIZJ;
    public IUnwatchStateMachine.WatchedScene LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UnwatchItemStruct(itemId=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(", unwatched=");
        sb.append(this.LIZJ);
        sb.append(", watchedScene=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int hashCode() {
        UNREAD_ID unread_id = this.LIZ;
        if (unread_id != null) {
            return unread_id.hashCode();
        }
        return 0;
    }

    public final boolean equals(Object obj) {
        C19470910zo c19470910zo;
        if (obj == this) {
            return true;
        }
        if ((obj instanceof C19470910zo) && (c19470910zo = (C19470910zo) obj) != null) {
            return Intrinsics.areEqual(c19470910zo.LIZ, this.LIZ);
        }
        return false;
    }

    public /* synthetic */ C19470910zo(Object obj, String str, boolean z, int i) {
        this(obj, str, (i & 4) != 0 ? true : z, (IUnwatchStateMachine.WatchedScene) null);
    }

    public C19470910zo(UNREAD_ID unread_id, String uid, boolean z, IUnwatchStateMachine.WatchedScene watchedScene) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = unread_id;
        this.LIZIZ = uid;
        this.LIZJ = z;
        this.LIZLLL = watchedScene;
    }
}
