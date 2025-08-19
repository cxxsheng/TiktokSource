package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.utils.RelationLog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.104L, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C104L {
    public int LIZ;
    public String LIZIZ;
    public String LIZJ;

    public C104L() {
        this.LIZIZ = "";
        this.LIZJ = "";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C104L(C104P recUserConfig) {
        this();
        Intrinsics.checkNotNullParameter(recUserConfig, "recUserConfig");
        C19326710cY c19326710cY = recUserConfig.LJFF.LIZ;
        this.LIZ = c19326710cY.LIZIZ;
        String str = c19326710cY.LJIIL;
        this.LIZIZ = str == null ? "unknown" : str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("recommendType: ");
        sb.append(this.LIZ);
        sb.append("  enterFrom: ");
        sb.append(this.LIZIZ);
        this.LIZJ = StringBuilderCache.release(sb);
    }

    public final void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Action][");
        sb.append(this.LIZIZ);
        sb.append("] ");
        sb.append(this.LIZJ);
        sb.append(' ');
        sb.append(msg);
        RelationLog.i("Social_Rec_UserList", StringBuilderCache.release(sb));
    }

    public final void LIZIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Lifecycle][");
        sb.append(this.LIZIZ);
        sb.append("] ");
        sb.append(this.LIZJ);
        sb.append(' ');
        sb.append(msg);
        RelationLog.i("Social_Rec_UserList", StringBuilderCache.release(sb));
    }

    public final void LIZJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Network][");
        sb.append(this.LIZIZ);
        sb.append("] ");
        sb.append(this.LIZJ);
        sb.append(' ');
        sb.append(msg);
        RelationLog.i("Social_Rec_UserList", StringBuilderCache.release(sb));
    }
}
