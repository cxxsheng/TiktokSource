package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.widget.feedbottommusicanchor.controller.promotion.MusicPromotionRepo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03UF, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03UF implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C03UH b;

    public C03UF(String str, C03UH c03uh) {
        this.a = str;
        this.b = c03uh;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Keva keva = (Keva) MusicPromotionRepo.LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(keva, "access$getMStorageCache(...)");
        String str = this.a;
        C03UH c03uh = this.b;
        if (c03uh == null) {
            keva.erase(str);
            return;
        }
        try {
            keva.storeString(str, GsonUtil.toJson(c03uh));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.w.fee6.con2.pro17.MusicPromotionRepo$writeRecordToStorage$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            ALog.w("KevaStoreGsonObjectError", "can not read or parse data to " + C03UH.class.getSimpleName() + ", content=" + c03uh, e);
        }
    }
}
