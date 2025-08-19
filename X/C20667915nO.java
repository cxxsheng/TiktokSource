package X;

import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.share.CommandSharePlatformChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.ForbiddenChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.GuideShareChannel;
import com.ss.android.ugc.aweme.share.improve.strategy.GuideShareChannelNew;
import com.ss.android.ugc.aweme.share.utils.ShareHelper;
import com.ss.android.ugc.aweme.sharer.IntentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15nO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20667915nO {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC1094210eTI LIZIZ(IntentChannel channel, AbstractC1082920eB5 commonModel, String enterFrom) {
        C1082940eB7 c1082940eB7;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if ((commonModel instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) commonModel) != null) {
            Aweme awemeLJIIIIZZ = c1082940eB7.LJIIIIZZ();
            if (C207487161a.LIZ(awemeLJIIIIZZ, channel) || C207487161a.LIZIZ(channel, CommandServiceImpl.LIZJ().LIZIZ(awemeLJIIIIZZ))) {
                return channel;
            }
            C20670715nq c20670715nqLIZJ = ShareHelper.LIZJ(channel.key(), ShareHelper.LIZLLL());
            if (c20670715nqLIZJ == null) {
                return new GuideShareChannel(channel, commonModel, enterFrom);
            }
            int iLIZLLL = c20670715nqLIZJ.LIZLLL();
            if (iLIZLLL != 2) {
                if (iLIZLLL != 3) {
                    if (iLIZLLL != 5) {
                        if (iLIZLLL != 6 && iLIZLLL != 7 && iLIZLLL != 8) {
                            return channel;
                        }
                        return new CommandSharePlatformChannel(CommandServiceImpl.LIZJ().LIZIZ(awemeLJIIIIZZ), commonModel.LIZIZ(), channel, (C20662215mT) null, 24);
                    }
                    return new CommandSharePlatformChannel(CommandServiceImpl.LIZJ().LIZIZ(awemeLJIIIIZZ), commonModel.LIZIZ(), channel, (C20662215mT) null, 24);
                }
                return new GuideShareChannel(channel, commonModel, enterFrom);
            }
            return new ForbiddenChannel(channel);
        }
        return channel;
    }

    public static InterfaceC1094210eTI LIZ(Aweme aweme, IntentChannel channel, SharePackage sharePackage, String enterFrom) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (C207487161a.LIZ(aweme, channel) || C207487161a.LIZIZ(channel, CommandServiceImpl.LIZJ().LIZIZ(aweme))) {
            return channel;
        }
        C20670715nq c20670715nqLIZJ = ShareHelper.LIZJ(channel.key(), ShareHelper.LIZLLL());
        if (c20670715nqLIZJ == null) {
            return new GuideShareChannelNew(aweme, channel, sharePackage, enterFrom);
        }
        int iLIZLLL = c20670715nqLIZJ.LIZLLL();
        if (iLIZLLL != 2) {
            if (iLIZLLL != 3) {
                if (iLIZLLL != 5) {
                    if (iLIZLLL != 6 && iLIZLLL != 7 && iLIZLLL != 8) {
                        return channel;
                    }
                    return new CommandSharePlatformChannel(CommandServiceImpl.LIZJ().LIZIZ(aweme), sharePackage, channel, (C20662215mT) null, 24);
                }
                return new CommandSharePlatformChannel(CommandServiceImpl.LIZJ().LIZIZ(aweme), sharePackage, channel, (C20662215mT) null, 24);
            }
            return new GuideShareChannelNew(aweme, channel, sharePackage, enterFrom);
        }
        return new ForbiddenChannel(channel);
    }
}
