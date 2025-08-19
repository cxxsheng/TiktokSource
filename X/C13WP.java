package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.13WP, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13WP {
    public Aweme LIZ;
    public final String LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;
    public int LJI;

    public final String toString() {
        String nickname;
        User author;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('{');
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('@');
        Aweme aweme = this.LIZ;
        if (aweme != null && (author = aweme.getAuthor()) != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb2.append(nickname);
        sb2.append(",aid:");
        sb2.append(this.LIZIZ);
        sb2.append('}');
        sb.append(StringBuilderCache.release(sb2));
        sb.append(",cahceTime:");
        sb.append(this.LIZJ);
        sb.append(",state:");
        sb.append(this.LIZLLL);
        sb.append(",cacheReason:");
        sb.append(this.LJ);
        sb.append(",path:");
        sb.append(this.LJFF);
        sb.append(",score:");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C13WP(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZIZ = "";
        this.LIZJ = -1L;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = "";
        this.LJI = -1;
        this.LIZ = aweme;
        String aid = aweme.getAid();
        Intrinsics.checkNotNull(aid);
        this.LIZIZ = aid;
    }

    public C13WP(String aid, String info) throws NumberFormatException {
        int i;
        Intrinsics.checkNotNullParameter(aid, "aid");
        Intrinsics.checkNotNullParameter(info, "info");
        this.LIZIZ = "";
        this.LIZJ = -1L;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = "";
        this.LJI = -1;
        this.LIZIZ = aid;
        if (!TextUtils.isEmpty(info)) {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) info, new String[]{"#"}, false, 0, 6, (Object) null);
            if (listSplit$default.size() >= 4) {
                try {
                    this.LIZJ = Long.parseLong((String) listSplit$default.get(0));
                    this.LJ = Integer.parseInt((String) listSplit$default.get(1));
                    this.LIZLLL = Integer.parseInt((String) listSplit$default.get(2));
                    String str = (String) listSplit$default.get(3);
                    this.LJFF = str != null ? str : "";
                    if (listSplit$default.size() == 5) {
                        i = Integer.parseInt((String) listSplit$default.get(4));
                    } else {
                        i = -1;
                    }
                    this.LJI = i;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.gol2.awe129", "pai", "java/lang/Exception", ProfileManager.VERSION);
                    this.LIZLLL = -1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("parse aweme wrapper info exception:");
                    sb.append(e.getMessage());
                    C13WO.LIZ(StringBuilderCache.release(sb));
                }
            }
        }
    }

    public C13WP(Aweme aweme, long j, int i) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZIZ = "";
        this.LIZJ = -1L;
        this.LIZLLL = -1;
        this.LJ = -1;
        this.LJFF = "";
        this.LJI = -1;
        this.LIZ = aweme;
        String aid = aweme.getAid();
        Intrinsics.checkNotNull(aid);
        this.LIZIZ = aid;
        this.LIZJ = j;
        this.LJ = i;
        this.LIZLLL = 0;
    }
}
