package X;

import Y.AComparatorS64S0000000_10;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import androidx.core.content.ContextCompat;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.biz.screenshot.ScreenShotHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C441800HDz extends ContentObserver {
    public final Uri LIZ;
    public long LIZIZ;
    public int LIZJ;
    public AsyncContext _async_context;

    public void LIZLLL() {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZ();
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            LIZIZ(z);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public final void LIZ() {
        this.LIZIZ = System.currentTimeMillis();
        List<BdMediaItem> images = BdMediaFileSystem.getImages(HostServiceUtilsKt.LJJII().getApplicationContext(), null, null, "date_modified", -1, -1);
        if (this.LIZJ >= images.size()) {
            InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChange: modify or delete. lastCount=");
            sb.append(this.LIZJ);
            sb.append(" curCount=");
            sb.append(images.size());
            interfaceC1918020zu1LIZ.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
            this.LIZJ = images.size();
            return;
        }
        this.LIZJ = images.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : images) {
            if (((BdMediaItem) obj).getDateAdded() * 1000 < this.LIZIZ) {
                arrayList.add(obj);
            }
        }
        List images2 = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS64S0000000_10(4));
        Intrinsics.checkNotNullExpressionValue(images2, "images");
        BdMediaItem bdMediaItem = (BdMediaItem) CollectionsKt___CollectionsKt.firstOrNull(images2);
        if (bdMediaItem == null) {
            return;
        }
        String strConvertUriToPath = BdFileUtils.convertUriToPath(HostServiceUtilsKt.LJJII().getApplicationContext(), bdMediaItem.getUri());
        if (strConvertUriToPath == null) {
            strConvertUriToPath = "";
        }
        String relativePath = bdMediaItem.getRelativePath();
        Intrinsics.checkNotNullExpressionValue(relativePath, "firstOne.relativePath");
        LIZJ(bdMediaItem.getDateAdded(), strConvertUriToPath, relativePath);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C441800HDz(Uri uri) {
        super(null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = Long.MIN_VALUE;
        this.LIZJ = -1;
    }

    public final void LIZIZ(boolean z) {
        int iLIZIZ;
        super.onChange(z);
        int iLJIIIIZZ = HostServiceUtilsKt.LJJJJJ().LJIIIIZZ();
        if (iLJIIIIZZ > 0) {
            long jLIZLLL = HostServiceUtilsKt.LJJJJJ().LIZLLL(HostServiceUtilsKt.LJJII().getApplicationContext());
            C1909230zfq c1909230zfq = new C1909230zfq();
            c1909230zfq.LIZIZ(jLIZLLL, "available_memory");
            Map<String, String> map = c1909230zfq.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "newBuilder()\n           …               .builder()");
            C1015280cPz.LIZJ("poi_screenshot_memory_check", map);
            if (jLIZLLL > 0 && jLIZLLL < iLJIIIIZZ * 1024 * 1024) {
                return;
            }
        }
        if (HostServiceUtilsKt.LJJJJJ().isAppBackground()) {
            HostServiceUtilsKt.LIZ().log(5, "ScreenShotObserver", "onChange: do nothing because the app is in the background");
            return;
        }
        if (!HostServiceUtilsKt.LJJJJJ().isUserAgreePrivacyPolicy()) {
            HostServiceUtilsKt.LIZ().log(5, "ScreenShotObserver", "onChange: do nothing because u didn't agree to the privacy policy");
            return;
        }
        InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange: contentUri=");
        sb.append(this.LIZ);
        sb.append(", selfChange=");
        sb.append(z);
        interfaceC1918020zu1LIZ.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
        Context applicationContext = HostServiceUtilsKt.LJJII().getApplicationContext();
        if (HostServiceUtilsKt.LJJJJJ().LIZ()) {
            iLIZIZ = ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_MEDIA_IMAGES");
        } else {
            iLIZIZ = HostServiceUtilsKt.LJJJJJ().LIZIZ(HostServiceUtilsKt.LJJII().getApplicationContext());
        }
        if (iLIZIZ != 0) {
            HostServiceUtilsKt.LIZ().log(5, "ScreenShotObserver", "onChange: do nothing because u didn't grant the permission");
        } else {
            LIZLLL();
        }
    }

    public final void LIZJ(long j, String absolutePath, String relativePath) {
        int i;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(absolutePath, "absolutePath");
        Intrinsics.checkNotNullParameter(relativePath, "relativePath");
        long j2 = this.LIZIZ - (1000 * j);
        if (j2 < 1500) {
            i = 1;
        } else {
            i = 0;
        }
        int i2 = i ^ 1;
        if (!ScreenShotHelper.LIZJ(relativePath)) {
            i2 |= 2;
        }
        InterfaceC1918020zu1 interfaceC1918020zu1LIZ = HostServiceUtilsKt.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange: absolutePath: ");
        sb.append(absolutePath);
        sb.append(", responseType=");
        sb.append(i2);
        sb.append(", time=");
        sb.append(j);
        sb.append(" interval=");
        sb.append(j2);
        sb.append(" path=");
        sb.append(relativePath);
        interfaceC1918020zu1LIZ.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
        Iterator<WeakReference<InterfaceC1490310omA>> it = ScreenShotHelper.LJFF.iterator();
        while (it.hasNext()) {
            try {
                InterfaceC1490310omA interfaceC1490310omA = it.next().get();
                if (interfaceC1490310omA != null) {
                    interfaceC1490310omA.LIZ(i2, j2, absolutePath, relativePath);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.biz.scr.ScreenShotObserver", "dispatchScreenShot", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                HostServiceUtilsKt.LIZ().LIZ(thM1869exceptionOrNullimpl);
            }
        }
    }
}
