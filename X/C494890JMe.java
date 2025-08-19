package X;

import android.os.SystemClock;
import com.bytedance.bdp.appbase.api.BdpOpenApiUrlService;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.network.BdpAppNetService;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.i18n.BdpI18nService;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Locale;

/* renamed from: X.0JMe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public class C494890JMe implements LanguageChangeListener {
    public long a;
    public volatile Locale b = Locale.ENGLISH;
    public final BdpAppContext c;

    @Override // com.bytedance.bdp.appbase.base.language.LanguageChangeListener
    public final void onLanguageChange() {
        LIZIZ();
    }

    public final void LIZIZ() {
        final Locale currentHostSetLocale = LocaleManager.getInst().getCurrentHostSetLocale();
        if (currentHostSetLocale == null) {
            return;
        }
        final String str = String.format(((BdpOpenApiUrlService) BdpManager.getInst().getService(BdpOpenApiUrlService.class)).getsShortcutGuideUrlI18n(), currentHostSetLocale.getLanguage());
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.a = jElapsedRealtime;
        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: X.0HFo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    if (!((BdpAppNetService) BdpManager.getInst().getService(BdpAppNetService.class)).get(this.d.c.getApplicationContext(), str, null, BdpRequest.FromSource.shortcut, null).isSuccessful()) {
                        return;
                    }
                    long j = jElapsedRealtime;
                    C494890JMe c494890JMe = this.d;
                    if (j < c494890JMe.a) {
                        return;
                    }
                    c494890JMe.b = currentHostSetLocale;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.se.sho2.ShortcutGuideDialogUtil$ShortcutUrlManager$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("ShortcutUrlManager", e);
                }
            }
        });
    }

    public final String LIZ() {
        if (!((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableI18nNetRequest()) {
            return ((BdpOpenApiUrlService) BdpManager.getInst().getService(BdpOpenApiUrlService.class)).getShortcutGuideUrlCN();
        }
        return String.format(((BdpOpenApiUrlService) BdpManager.getInst().getService(BdpOpenApiUrlService.class)).getsShortcutGuideUrlI18n(), this.b.getLanguage());
    }

    public C494890JMe(BdpAppContext bdpAppContext) {
        this.c = bdpAppContext;
        if (((BdpI18nService) BdpManager.getInst().getService(BdpI18nService.class)).isEnableI18nNetRequest()) {
            LocaleManager.getInst().registerLangChangeListener(this);
            LIZIZ();
        }
    }
}
