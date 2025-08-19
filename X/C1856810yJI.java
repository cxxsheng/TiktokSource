package X;

import androidx.core.app.NotificationManagerCompat;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.im.sdk.setting.DuoshanNoticePushGuideSettings;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856810yJI implements C15LQ {
    public static boolean LIZIZ;
    public static int LIZJ;
    public static final C1856810yJI LIZ = new C1856810yJI();
    public static final CopyOnWriteArrayList<InterfaceC1856820yJJ> LIZLLL = new CopyOnWriteArrayList<>();

    @Override // X.C15LQ
    public final boolean LJFF() {
        if (!LIZIZ && LIZJ != 2) {
            return false;
        }
        return true;
    }

    @Override // X.C15LQ
    public final boolean LIZIZ() {
        if (HomepageCommonService.LJII().LJIJJLI()) {
            IMLog2.LJIIJ(IMModuleTag.DUOSHAN_PUSH, "guide dialog cannot show: another dialog showing", null);
            return true;
        }
        if (!C568800MCl.LJ()) {
            IMLog2.LJIIJ(IMModuleTag.DUOSHAN_PUSH, "guide dialog cannot show: not logged in", null);
            return true;
        }
        if (NotificationManagerCompat.from(AppContextManager.INSTANCE.getApplicationContext()).areNotificationsEnabled()) {
            DefaultIMOpenPushService.LJIILIIL().LIZ();
            IMLog2.LJIIJ(IMModuleTag.DUOSHAN_PUSH, "guide dialog cannot show: notification permission granted", null);
            return true;
        }
        IMKevaConfig.Companion.getClass();
        if (C1750190vXK.LIZ().getDuoshanNoticePushGuideDialogLastShownTime() > DuoshanNoticePushGuideSettings.LIZ().LJ()) {
            IMLog2.LJIIJ(IMModuleTag.DUOSHAN_PUSH, "guide dialog cannot show: has already shown", null);
            return true;
        }
        return false;
    }

    @Override // X.C15LQ
    public final void LJ(boolean z) {
        LIZIZ = z;
    }

    @Override // X.C15LQ
    public final void LIZJ(InterfaceC1856820yJJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZLLL.add(listener);
    }

    @Override // X.C15LQ
    public final void LIZLLL(InterfaceC1856820yJJ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZLLL.remove(listener);
    }

    @Override // X.C15LQ
    public final void LIZ(int i) {
        LIZJ = i;
        Iterator<InterfaceC1856820yJJ> it = LIZLLL.iterator();
        while (it.hasNext()) {
            it.next().onStateChange(i);
        }
    }
}
