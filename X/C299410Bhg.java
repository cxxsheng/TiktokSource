package X;

import com.bytedance.android.live.base.model.message.guestlink.IGuestLinkChannelInfo;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.multilink.base.model.guestlink.IGuestLinkEnterChannelResponse;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bhg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C299410Bhg {
    public boolean LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public IGuestLinkEnterChannelResponse LIZLLL;
    public final PublishSubject LJ;
    public IGuestLinkChannelInfo LJFF;

    public final void LIZ() {
        this.LIZ = false;
        this.LIZJ = false;
        LIZIZ(new C299420Bhh(), "reset");
    }

    public C299410Bhg() {
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
        C299420Bhh c299420Bhh = new C299420Bhh();
        this.LJFF = c299420Bhh;
        publishSubjectCreate.onNext(c299420Bhh);
    }

    public final void LIZIZ(IGuestLinkChannelInfo channelInfo, String source) {
        Intrinsics.checkNotNullParameter(channelInfo, "channelInfo");
        Intrinsics.checkNotNullParameter(source, "source");
        long j = channelInfo.d;
        IGuestLinkChannelInfo iGuestLinkChannelInfo = this.LJFF;
        if (j == iGuestLinkChannelInfo.d && channelInfo.i < iGuestLinkChannelInfo.i) {
            ALogger.e("GuestLinkState", "update ChannelInfo failed, cause: invalid version");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateChannelInfo: ");
        sb.append(channelInfo);
        sb.append(", source: ");
        sb.append(source);
        ALogger.i("GuestLinkState", StringBuilderCache.release(sb));
        this.LJFF = channelInfo;
        this.LJ.onNext(channelInfo);
        if (channelInfo instanceof C299420Bhh) {
            this.LIZLLL = null;
        }
    }
}
