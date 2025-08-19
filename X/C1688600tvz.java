package X;

import android.content.Context;
import android.view.View;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.event.VideoJumpClickFrom;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tvz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1688600tvz implements InterfaceC23453090u {
    public final Aweme LIZ;
    public final Integer LIZIZ;
    public final Context LIZJ;
    public final VideoJumpClickFrom LIZLLL;
    public final View LJ;
    public final boolean LJFF;
    public final InterfaceC1684230tow LJI;

    public C1688600tvz(Aweme aweme, Integer num, Context context, VideoJumpClickFrom clickFrom, View view, boolean z, InterfaceC1684230tow interfaceC1684230tow, int i) {
        num = (i & 4) != 0 ? null : num;
        clickFrom = (i & 16) != 0 ? VideoJumpClickFrom.CLICK_FROM_NORMAL_VIDEO : clickFrom;
        view = (i & 32) != 0 ? null : view;
        z = (i & 64) != 0 ? true : z;
        interfaceC1684230tow = (i & 128) != 0 ? null : interfaceC1684230tow;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
        this.LIZ = aweme;
        this.LIZIZ = num;
        this.LIZJ = context;
        this.LIZLLL = clickFrom;
        this.LJ = view;
        this.LJFF = z;
        this.LJI = interfaceC1684230tow;
    }
}
