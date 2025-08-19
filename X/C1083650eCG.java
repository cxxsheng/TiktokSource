package X;

import android.content.Context;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eCG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1083650eCG {
    public final ActionsManager LIZ;
    public final boolean LIZIZ;
    public final SharePackage LIZJ;
    public final Aweme LIZLLL;
    public final String LJ;
    public final String LJFF;

    public C1083650eCG(ActionsManager actionsManager, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        this.LIZ = actionsManager;
        this.LIZIZ = false;
        this.LIZJ = sharePackage;
        this.LIZLLL = actionsManager.b;
        this.LJ = actionsManager.c;
        this.LJFF = actionsManager.e;
    }

    public final C1082860eAz LIZ(Context context, IMContact iMContact, String str, String str2) {
        String str3;
        C1082860eAz c1082860eAz = new C1082860eAz();
        c1082860eAz.LIZ = this.LIZLLL;
        c1082860eAz.LIZIZ = iMContact;
        c1082860eAz.LIZJ = str;
        boolean z = this.LIZIZ;
        if (z) {
            str2 = "icon";
        }
        c1082860eAz.LIZLLL = str2;
        if (z) {
            str3 = "chat_head";
        } else {
            str3 = "";
        }
        c1082860eAz.LJ = str3;
        ActionsManager actionsManager = this.LIZ;
        c1082860eAz.LJFF = actionsManager.g;
        c1082860eAz.LJI = actionsManager.h;
        c1082860eAz.LJII = actionsManager.n.getExtras().getString("request_id");
        c1082860eAz.LJIIIIZZ = Integer.valueOf(FeedPinchService.INSTANCE.isFromPinchStableView(context, str, this.LIZLLL));
        c1082860eAz.LJIIIZ = this.LIZ.n.getExtras().getString("click_btn");
        return c1082860eAz;
    }
}
