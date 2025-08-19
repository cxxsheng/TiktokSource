package X;

import android.os.Bundle;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.model.LightInteractiveReplyParams;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;

/* renamed from: X.1Ck2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public interface InterfaceC2243071Ck2 {
    int LIZ();

    String LIZIZ();

    boolean LIZJ(BaseNotice baseNotice, LightInteractiveReplyParams lightInteractiveReplyParams);

    C2243061Ck1 LIZLLL(BaseNotice baseNotice, C2243081Ck3 c2243081Ck3);

    boolean LJ(BaseNotice baseNotice, C2243081Ck3 c2243081Ck3);

    boolean LJFF(BaseNotice baseNotice, C2243081Ck3 c2243081Ck3);

    void LJI(BaseNotice baseNotice, Aweme aweme, Bundle bundle);

    String getConfigName();

    String getEnterMethod();

    int getSceneType();
}
