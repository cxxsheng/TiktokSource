package X;

import android.app.Dialog;
import android.content.Context;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* renamed from: X.0eJR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1088100eJR {
    public SharePackage LIZ;
    public Context LIZIZ;
    public Dialog LIZJ;
    public C1089860eMH LIZLLL;
    public int LJ;
    public int LJFF;
    public int LJI;

    public final InterfaceC1082590eAY LIZIZ() {
        InterfaceC1082590eAY interfaceC1082590eAY;
        C1089860eMH c1089860eMH = this.LIZLLL;
        if (c1089860eMH == null || (interfaceC1082590eAY = c1089860eMH.LJJI) == null) {
            return SceneType.initial;
        }
        return interfaceC1082590eAY;
    }

    public final int LIZJ() {
        C1089860eMH c1089860eMH = this.LIZLLL;
        if (c1089860eMH != null) {
            return c1089860eMH.LJIIJ;
        }
        return -1;
    }

    public final Aweme LIZ() {
        Aweme awemeExtractAwemeFromSharePackage = PlatformAbility.LIZIZ.getShare().extractAwemeFromSharePackage(this.LIZ);
        if (awemeExtractAwemeFromSharePackage == null) {
            return new Aweme();
        }
        return awemeExtractAwemeFromSharePackage;
    }
}
