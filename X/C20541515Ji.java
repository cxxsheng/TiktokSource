package X;

import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecurityInterventionConfig;
import com.ss.android.ugc.aweme.im.security.detectors.skyeye.bean.ImSecuritySkyEyeConversationSettingsConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Ji, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20541515Ji {
    public final ImSecurityInterventionConfig LIZ;
    public final ImSecuritySkyEyeConversationSettingsConfig LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;
    public final String LJI;
    public final String LJII;

    public C20541515Ji(ImSecurityInterventionConfig interventionConfig, ImSecuritySkyEyeConversationSettingsConfig settingsConfig, String bizScene, String interventionCode, boolean z, long j, String oppoUserId, String str) {
        Intrinsics.checkNotNullParameter(interventionConfig, "interventionConfig");
        Intrinsics.checkNotNullParameter(settingsConfig, "settingsConfig");
        Intrinsics.checkNotNullParameter(bizScene, "bizScene");
        Intrinsics.checkNotNullParameter(interventionCode, "interventionCode");
        Intrinsics.checkNotNullParameter(oppoUserId, "oppoUserId");
        this.LIZ = interventionConfig;
        this.LIZIZ = settingsConfig;
        this.LIZJ = bizScene;
        this.LIZLLL = interventionCode;
        this.LJ = z;
        this.LJFF = j;
        this.LJI = oppoUserId;
        this.LJII = str;
    }
}
