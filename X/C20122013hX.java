package X;

import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;

/* renamed from: X.13hX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20122013hX {
    public static final C20122013hX LIZ = new C20122013hX();

    public static void LIZ(Aweme aweme, String str) {
        if (aweme == null || str == null) {
            return;
        }
        Aweme aweme2 = new Aweme();
        aweme2.setAwemeType(13);
        aweme2.setAid(str);
        aweme2.setForwardItem(aweme);
        if (!ClickVideoPreOptExperiment.LIZIZ("chat")) {
            VideoPreLoadHelper.LIZ(aweme2);
        } else {
            C20073913Zm.LIZLLL(aweme2, "chat", null);
        }
    }
}
