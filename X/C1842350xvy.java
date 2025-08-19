package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.ShareParams;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.sharer.ui.ITipParams;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* renamed from: X.0xvy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1842350xvy {
    public String LIZ;
    public List<IMContact> LIZIZ;
    public SharePackage LIZJ;
    public Serializable LIZLLL;
    public String LJ;
    public IImShareCallback LJFF;
    public Map<String, String> LJI;
    public Boolean LJII;
    public ITipParams LJIIIIZZ;

    public final ShareParams LIZ() {
        ShareParams shareParams = new ShareParams();
        shareParams.a = this.LIZ;
        shareParams.b = this.LIZIZ;
        shareParams.d = this.LIZLLL;
        shareParams.c = this.LIZJ;
        shareParams.f = this.LJFF;
        shareParams.e = this.LJ;
        shareParams.g = this.LJI;
        shareParams.h = this.LJII;
        shareParams.i = this.LJIIIIZZ;
        return shareParams;
    }
}
