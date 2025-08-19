package X;

import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import m.l.lynx.svs.api.ILynxService;
import m.l.lynx.svs.impl.LynxServiceImpl;

/* renamed from: X.18ON, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18ON implements C18OO {
    public final void LIZ() {
        ILynxService iLynxServiceLIZLLL = LynxServiceImpl.LIZLLL();
        if (iLynxServiceLIZLLL != null && !iLynxServiceLIZLLL.LIZ()) {
            SplashAdLogger.PICK.w("splashAdManger self init lynx sdk !!!");
            iLynxServiceLIZLLL.LIZIZ(ApplicationHolder.getApplication(), null);
        }
    }
}
