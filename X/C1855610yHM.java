package X;

import com.ss.android.ugc.aweme.im.incentive_chat.api.group.settings.IncentiveChatCircleGroupSettings;
import java.util.List;

/* renamed from: X.0yHM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855610yHM {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final List<String> LIZJ;
    public static final List<String> LIZLLL;
    public static final int LJ;
    public static final int LJFF;
    public static final boolean LJI;
    public static final boolean LJII;
    public static final boolean LJIIIIZZ;
    public static final int LJIIIZ;
    public static final int LJIIJ;
    public static final boolean LJIIJJI;
    public static final boolean LJIIL;

    static {
        IncentiveChatCircleGroupSettings incentiveChatCircleGroupSettings = IncentiveChatCircleGroupSettings.INSTANCE;
        LIZ = incentiveChatCircleGroupSettings.getEnable();
        LIZIZ = incentiveChatCircleGroupSettings.getEnableQueryDb();
        LIZJ = incentiveChatCircleGroupSettings.getGroupOn();
        LIZLLL = incentiveChatCircleGroupSettings.getGroupOff();
        LJ = incentiveChatCircleGroupSettings.getQueryDbIntervalHour();
        LJFF = incentiveChatCircleGroupSettings.getUploadGroupIntervalHour();
        LJI = incentiveChatCircleGroupSettings.getEnableUploadToServer();
        LJII = incentiveChatCircleGroupSettings.getEnableUploadAfterQueryDb();
        LJIIIIZZ = incentiveChatCircleGroupSettings.getEnableUploadAfterExt();
        LJIIIZ = incentiveChatCircleGroupSettings.getQueryPageSize();
        LJIIJ = incentiveChatCircleGroupSettings.getQueryRetryCount();
        LJIIJJI = incentiveChatCircleGroupSettings.getEnableCheckGroup();
        LJIIL = incentiveChatCircleGroupSettings.getEnableCheckGroupOnSetting();
    }
}
