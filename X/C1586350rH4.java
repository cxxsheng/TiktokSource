package X;

import com.bytedance.android.live.fifa.core.IChannelLinkService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.model.ChannelLinkUserInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rH4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586350rH4 {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ(IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel) {
        Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
        switch (C1586370rH6.LIZ[volumeLevel.ordinal()]) {
            case 1:
                return 0;
            case 2:
                return 20;
            case 3:
                return 40;
            case 4:
                return 60;
            case 5:
                return 80;
            case 6:
                return 100;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static int LIZIZ(int i, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel) {
        Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
        if (i != 0) {
            return R.drawable.__res_0x7f087117;
        }
        switch (C1586370rH6.LIZ[volumeLevel.ordinal()]) {
            case 1:
                return R.drawable.__res_0x7f087118;
            case 2:
                return R.drawable.__res_0x7f087119;
            case 3:
                return R.drawable.__res_0x7f08711a;
            case 4:
                return R.drawable.__res_0x7f08711b;
            case 5:
                return R.drawable.__res_0x7f08711c;
            case 6:
                return R.drawable.__res_0x7f08711d;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    public static String LIZJ(int i, IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel volumeLevel) {
        Intrinsics.checkNotNullParameter(volumeLevel, "volumeLevel");
        if (i != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f119330));
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11932f));
            return StringBuilderCache.release(sb);
        }
        int iOrdinal = volumeLevel.ordinal();
        if (iOrdinal == IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.SILENT.ordinal()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119330));
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119333));
            return StringBuilderCache.release(sb2);
        }
        int iOrdinal2 = IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_1.ordinal();
        if (iOrdinal <= IChannelLinkService.IOnlineUserLinkerStatus.VolumeLevel.LEVEL_5.ordinal() && iOrdinal2 <= iOrdinal) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f119330));
            sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f119336));
            return StringBuilderCache.release(sb3);
        }
        return "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZLLL(ChannelLinkUserInfo userInfo, InterfaceC1579180r5V chatChannel) {
        String strLJJIII;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(chatChannel, "chatChannel");
        String nickName = userInfo.LIZ.getNickName();
        Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
        String strLJJIII2 = "";
        if (userInfo.LIZIZ.LIZ != ChannelLinkUserInfo.ChannelUserRole.Manager) {
            strLJJIII = "";
        } else {
            strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119331);
        }
        if (!Intrinsics.areEqual(userInfo.LIZ.getIdStr(), ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()) && ((Boolean) chatChannel.LIZ().c).booleanValue()) {
            int i = C1586370rH6.LIZIZ[userInfo.LIZIZ.LIZ.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ae39);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                }
            } else {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11ae37);
                Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(nickName);
        sb.append(", ");
        sb.append(strLJJIII);
        sb.append(", ");
        sb.append(strLJJIII2);
        return StringBuilderCache.release(sb);
    }
}
