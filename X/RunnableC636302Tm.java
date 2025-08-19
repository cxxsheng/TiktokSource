package X;

import android.content.ContentResolver;
import android.content.ContentValues;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.02Tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class RunnableC636302Tm implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ ContentValues b;

    public RunnableC636302Tm(String str, ContentValues contentValues) {
        this.a = str;
        this.b = contentValues;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ContentResolver contentResolver = AppContextManager.INSTANCE.getApplicationContext().getContentResolver();
        if (contentResolver == null) {
            return;
        }
        Uri uri = Uri.parse("content://com.smartisanos.keyguard.provider/aweme");
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("source", this.a);
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_insert_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_insert(contentResolver, uri, this.b);
            eventMapBuilder.appendParam("is_success", Boolean.TRUE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sma63.SmartisanManager$sendData$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
            eventMapBuilder.appendParam("is_success", Boolean.FALSE);
            eventMapBuilder.appendParam("error_desc", e.toString());
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("smartisan_data_transmission", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.smartisan.SmartisanManager", "com.ss.android.ugc.aweme.account.business.smartisan.SmartisanManager$sendData$1", "run", "()V", "0");
    }
}
