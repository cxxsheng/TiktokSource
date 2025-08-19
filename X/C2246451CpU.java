package X;

import com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.reminder.NoticeType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2246451CpU {
    public final C2246471CpW LIZ;
    public final AbstractC2166008Tv LIZIZ;
    public final NoticeType LIZJ;

    public C2246451CpU(C2246471CpW homePush, AbstractC2166008Tv secondaryPush, NoticeType noticeType) {
        Intrinsics.checkNotNullParameter(homePush, "homePush");
        Intrinsics.checkNotNullParameter(secondaryPush, "secondaryPush");
        Intrinsics.checkNotNullParameter(noticeType, "noticeType");
        this.LIZ = homePush;
        this.LIZIZ = secondaryPush;
        this.LIZJ = noticeType;
    }
}
