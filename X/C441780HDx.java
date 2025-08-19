package X;

import Y.AComparatorS64S0000000_10;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Build;
import androidx.core.content.ContextCompat;
import bytedance.io.BdMediaFileSystem;
import bytedance.io.BdMediaItem;
import bytedance.util.BdFileUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import com.ss.android.ugc.aweme.utils.DeviceInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class C441780HDx extends ContentObserver {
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
            CrashlyticsWrapper.log(4, "CommentScreenshotHelper", StringBuilderCache.release(sb));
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
        BdMediaItem bdMediaItem = (BdMediaItem) CollectionsKt___CollectionsKt.firstOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS64S0000000_10(13)));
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
    public C441780HDx(Uri uri) {
        super(null);
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.LIZ = uri;
        this.LIZIZ = Long.MIN_VALUE;
        this.LIZJ = -1;
    }

    public final void LIZIZ(boolean z) throws Throwable {
        int iLJJIIZI;
        super.onChange(z);
        PoiSetting poiSettingLIZ = C16KL.LIZ();
        if (poiSettingLIZ != null && (iLJJIIZI = poiSettingLIZ.LJJIIZI()) > 0) {
            long jLJII = DeviceInfo.LJII(AppContextManager.INSTANCE.getApplicationContext());
            if (jLJII > 0 && jLJII < iLJJIIZI * 1024 * 1024) {
                return;
            }
        }
        if (C441740HDt.LIZJ()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onChange: contentUri=");
        sb.append(this.LIZ);
        sb.append(", selfChange=");
        sb.append(z);
        CrashlyticsWrapper.log(4, "CommentScreenshotHelper", StringBuilderCache.release(sb));
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        int i = Build.VERSION.SDK_INT;
        if (i >= 34) {
            if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") != 0) {
                return;
            }
        } else if (i >= 33) {
            if (!TargetSdkAdaptKt.needAdaptToTarget33() || ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_MEDIA_IMAGES") != 0) {
                return;
            }
        } else if (ContextCompat.checkSelfPermission(applicationContext, "android.permission.READ_EXTERNAL_STORAGE") != 0) {
            return;
        }
        LIZLLL();
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0103 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(long r17, java.lang.String r19, java.lang.String r20) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C441780HDx.LIZJ(long, java.lang.String, java.lang.String):void");
    }
}
