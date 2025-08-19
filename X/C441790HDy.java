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
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.poi.utils.ScreenShotHelper;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.aweme.utils.permission.PermissionUtils;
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

/* renamed from: X.0HDy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C441790HDy extends ContentObserver {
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
        List<BdMediaItem> images = BdMediaFileSystem.getImages(AppContextManager.INSTANCE.getApplicationContext(), null, null, "date_modified", -1, -1);
        if (this.LIZJ >= images.size()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onChange: modify or delete. lastCount=");
            sb.append(this.LIZJ);
            sb.append(" curCount=");
            sb.append(images.size());
            CrashlyticsWrapper.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
            this.LIZJ = images.size();
            return;
        }
        this.LIZJ = images.size();
        Intrinsics.checkNotNull(images);
        ArrayList arrayList = new ArrayList();
        for (Object obj : images) {
            if (((BdMediaItem) obj).getDateAdded() * 1000 < this.LIZIZ) {
                arrayList.add(obj);
            }
        }
        BdMediaItem bdMediaItem = (BdMediaItem) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS64S0000000_10(18)));
        if (bdMediaItem == null) {
            return;
        }
        String strConvertUriToPath = BdFileUtils.convertUriToPath(AppContextManager.INSTANCE.getApplicationContext(), bdMediaItem.getUri());
        if (strConvertUriToPath == null) {
            strConvertUriToPath = "";
        }
        String relativePath = bdMediaItem.getRelativePath();
        Intrinsics.checkNotNullExpressionValue(relativePath, "getRelativePath(...)");
        LIZJ(bdMediaItem.getDateAdded(), strConvertUriToPath, relativePath);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C441790HDy(Uri uri) {
        super(null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = Long.MIN_VALUE;
        this.LIZJ = -1;
    }

    public final void LIZIZ(boolean z) throws Throwable {
        int iCheckExternalStoragePermission;
        int iLJJIIZI;
        super.onChange(z);
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ != null && (iLJJIIZI = poiSettingLIZ.LJJIIZI()) > 0) {
            long jLJII = DeviceInfo.LJII(AppContextManager.INSTANCE.getApplicationContext());
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("available_memory", jLJII);
            Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
            Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
            C1002310c54.LIZJ("poi_screenshot_memory_check", mapBuilder);
            if (jLJII > 0 && jLJII < iLJJIIZI * 1024 * 1024) {
                return;
            }
        }
        if (AppMonitor.INSTANCE.isAppBackground()) {
            CrashlyticsWrapper.log(5, "ScreenShotObserver", "onChange: do nothing because the app is in the background");
            return;
        }
        if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            CrashlyticsWrapper.log(5, "ScreenShotObserver", "onChange: do nothing because u didn't agree to the privacy policy");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange: contentUri=");
        sb.append(this.LIZ);
        sb.append(", selfChange=");
        sb.append(z);
        CrashlyticsWrapper.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            iCheckExternalStoragePermission = ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_MEDIA_IMAGES");
        } else if (C3260018d.LIZ) {
            iCheckExternalStoragePermission = PermissionUtils.LIZ(applicationContext);
        } else {
            iCheckExternalStoragePermission = PermissionUtils.checkExternalStoragePermission(applicationContext);
        }
        if (iCheckExternalStoragePermission != 0) {
            CrashlyticsWrapper.log(5, "ScreenShotObserver", "onChange: do nothing because u didn't grant the permission");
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
        CrashlyticsWrapper.log(4, "ScreenShotObserver", StringBuilderCache.release(sb));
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.ut.ScreenShotObserver", "dispatchScreenShot", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                CrashlyticsWrapper.logException(thM1869exceptionOrNullimpl);
            }
        }
    }
}
