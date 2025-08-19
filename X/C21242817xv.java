package X;

import android.content.Context;
import com.bytedance.android.live.profit.format.voicechat.model.IVoiceChatStartInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17xv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21242817xv {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final IVoiceChatStartInfo LIZLLL;
    public final long LJ;
    public final long LJFF;

    public C21242817xv(Context context, String userId, String authorId, IVoiceChatStartInfo startInfo, long j) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(authorId, "authorId");
        Intrinsics.checkNotNullParameter(startInfo, "startInfo");
        this.LIZ = context;
        this.LIZIZ = userId;
        this.LIZJ = authorId;
        this.LIZLLL = startInfo;
        this.LJ = j;
        this.LJFF = jCurrentTimeMillis;
    }
}
