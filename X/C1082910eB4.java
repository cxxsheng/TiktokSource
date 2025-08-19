package X;

import android.app.Dialog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.share.improve.pkg.MiniLunaSharePackage;
import com.ss.android.ugc.aweme.sharePlatformApi.SceneType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eB4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1082910eB4 extends AbstractC1082920eB5 {
    public final String LJII;
    public final int LJIIIIZZ;
    public Dialog LJIIIZ;

    @Override // X.AbstractC1069060doj
    public final Dialog LIZ() {
        return this.LJIIIZ;
    }

    @Override // X.AbstractC1082920eB5
    public final String LJ() {
        return this.LJII;
    }

    @Override // X.AbstractC1082920eB5
    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final Aweme LJIIIIZZ() {
        Aweme aweme;
        Object obj = this.LJ.get("music_card_aweme");
        if (!(obj instanceof Aweme) || (aweme = (Aweme) obj) == null) {
            return new Aweme();
        }
        return aweme;
    }

    public final IImShareCallback LJIIIZ() {
        Object obj = this.LJ.get("music_card_callback");
        if (obj instanceof IImShareCallback) {
            return (IImShareCallback) obj;
        }
        return null;
    }

    @Override // X.AbstractC1069060doj
    public final void LIZLLL(Dialog dialog) {
        this.LJIIIZ = dialog;
    }

    public C1082910eB4(MiniLunaSharePackage sharePackage, Aweme aweme, IImShareCallback iImShareCallback) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        this.LIZIZ = sharePackage;
        if (aweme != null) {
            this.LJ.put("music_card_aweme", aweme);
        }
        if (iImShareCallback != null) {
            this.LJ.put("music_card_callback", iImShareCallback);
        }
        this.LJII = "default";
        SceneType sceneType = SceneType.all;
        this.LJIIIIZZ = 57;
    }
}
