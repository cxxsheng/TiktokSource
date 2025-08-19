package X;

import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.share.ShareFlavorService;
import com.ss.android.ugc.aweme.share.ShareFlavorServiceImpl;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15xR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class CallableC20730215xR<V> implements Callable {
    public final /* synthetic */ String a;
    public final /* synthetic */ Long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;
    public final /* synthetic */ Boolean e;
    public final /* synthetic */ UrlModel f;
    public final /* synthetic */ boolean g;
    public final /* synthetic */ String h;
    public final /* synthetic */ Integer i;
    public final /* synthetic */ boolean j;

    public CallableC20730215xR(long j, UrlModel urlModel, Boolean bool, Integer num, Long l, String str, String str2, String str3, boolean z, boolean z2) {
        this.a = str;
        this.b = l;
        this.c = j;
        this.d = str2;
        this.e = bool;
        this.f = urlModel;
        this.g = z;
        this.h = str3;
        this.i = num;
        this.j = z2;
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        Integer numValueOf;
        List<String> urlList;
        Integer numValueOf2;
        List<String> urlList2;
        String str = this.a;
        if (str != null) {
            boolean zEquals = TextUtils.equals(FileUtils.LJIIIIZZ(str), "20");
            EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
            Long l = this.b;
            long jLongValue = 0;
            if (l != null && l.longValue() != 0) {
                jLongValue = this.c / this.b.longValue();
            }
            eventJsonBuilder.addValuePair("download_rate", Long.valueOf(jLongValue));
            eventJsonBuilder.addValuePair("download_duration", this.b);
            eventJsonBuilder.addValuePair("file_size", Long.valueOf(this.c));
            eventJsonBuilder.addValuePair("errorDesc", "null");
            eventJsonBuilder.addValuePair("errorCode", "null");
            eventJsonBuilder.addValuePair("url", this.d);
            Boolean bool = Boolean.FALSE;
            eventJsonBuilder.addValuePair("needWaterMark", bool);
            eventJsonBuilder.addValuePair("muteAudio", this.e);
            eventJsonBuilder.addValuePair("fileMagic", FileUtils.LJIIIIZZ(this.a));
            eventJsonBuilder.addValuePair("isMp4", Boolean.valueOf(zEquals));
            UrlModel urlModel = this.f;
            if (urlModel != null && (urlList2 = urlModel.getUrlList()) != null) {
                numValueOf2 = Integer.valueOf(urlList2.size());
            } else {
                numValueOf2 = null;
            }
            eventJsonBuilder.addValuePair("urlNums", numValueOf2);
            eventJsonBuilder.addValuePair("isPrivateAweme", Boolean.valueOf(this.g));
            if (!zEquals) {
                ShareFlavorService shareFlavorServiceLJ = ShareFlavorServiceImpl.LJ();
                String str2 = this.a;
                Intrinsics.checkNotNull(eventJsonBuilder);
                shareFlavorServiceLJ.LIZ(str2, eventJsonBuilder);
            }
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            C1289450jYC c1289450jYCLIZ = C1289450jYC.LIZ(appContextManager.getApplicationContext());
            if (c1289450jYCLIZ != null) {
                eventJsonBuilder.addValuePair("has_remove_sd", Boolean.TRUE);
                eventJsonBuilder.addValuePair("sd_state", Boolean.valueOf(c1289450jYCLIZ.LIZJ()));
                eventJsonBuilder.addValuePair("sd_available_size", Long.valueOf(c1289450jYCLIZ.LIZIZ));
                eventJsonBuilder.addValuePair("share_dir", C2231721CGh.LJIIIZ(appContextManager.getApplicationContext()));
            } else {
                eventJsonBuilder.addValuePair("has_remove_sd", bool);
            }
            TerminalMonitor.monitorStatusRate("save_video_success_rate", 0, eventJsonBuilder.build());
            return null;
        }
        EventJsonBuilder eventJsonBuilder2 = new EventJsonBuilder();
        eventJsonBuilder2.addValuePair("download_rate", (Integer) 0);
        eventJsonBuilder2.addValuePair("download_duration", this.b);
        eventJsonBuilder2.addValuePair("file_size", (Integer) (-1));
        eventJsonBuilder2.addValuePair("errorDesc", this.h);
        eventJsonBuilder2.addValuePair("errorCode", this.i);
        eventJsonBuilder2.addValuePair("url", this.d);
        eventJsonBuilder2.addValuePair("needWaterMark", Boolean.valueOf(this.j));
        eventJsonBuilder2.addValuePair("fileMagic", "download_error");
        eventJsonBuilder2.addValuePair("muteAudio", this.e);
        Boolean bool2 = Boolean.FALSE;
        eventJsonBuilder2.addValuePair("strategy_enabled", bool2);
        eventJsonBuilder2.addValuePair("isMp4", "notSure");
        UrlModel urlModel2 = this.f;
        if (urlModel2 != null && (urlList = urlModel2.getUrlList()) != null) {
            numValueOf = Integer.valueOf(urlList.size());
        } else {
            numValueOf = null;
        }
        eventJsonBuilder2.addValuePair("urlNums", numValueOf);
        eventJsonBuilder2.addValuePair("isPrivateAweme", Boolean.valueOf(this.g));
        AppContextManager appContextManager2 = AppContextManager.INSTANCE;
        C1289450jYC c1289450jYCLIZ2 = C1289450jYC.LIZ(appContextManager2.getApplicationContext());
        if (c1289450jYCLIZ2 != null) {
            eventJsonBuilder2.addValuePair("has_remove_sd", Boolean.TRUE);
            eventJsonBuilder2.addValuePair("sd_state", Boolean.valueOf(c1289450jYCLIZ2.LIZJ()));
            eventJsonBuilder2.addValuePair("sd_available_size", Long.valueOf(c1289450jYCLIZ2.LIZIZ));
            eventJsonBuilder2.addValuePair("share_dir", C2231721CGh.LJIIIZ(appContextManager2.getApplicationContext()));
        } else {
            eventJsonBuilder2.addValuePair("has_remove_sd", bool2);
        }
        TerminalMonitor.monitorStatusRate("save_video_success_rate", 1, eventJsonBuilder2.build());
        return null;
    }
}
