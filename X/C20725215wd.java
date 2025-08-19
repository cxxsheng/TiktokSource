package X;

import android.app.Activity;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.ImageUrlStruct;
import io.reactivex.disposables.Disposable;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.15wd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20725215wd implements InterfaceC20725615wh {
    public final /* synthetic */ List<ImageUrlStruct> LIZ;
    public final /* synthetic */ Aweme LIZIZ;
    public final /* synthetic */ String LIZJ;
    public final /* synthetic */ DownloadMutiPicHelper LIZLLL;
    public final /* synthetic */ Ref.IntRef LJ;
    public final /* synthetic */ Disposable LJFF;
    public final /* synthetic */ InterfaceC20725615wh LJI;
    public final /* synthetic */ InterfaceC20725015wb LJII;
    public final /* synthetic */ Ref.ObjectRef<WeakReference<Activity>> LJIIIIZZ;
    public final /* synthetic */ Ref.LongRef LJIIIZ;
    public final /* synthetic */ Ref.ObjectRef<String> LJIIJ;
    public final /* synthetic */ int LJIIJJI;
    public final /* synthetic */ C20726215wn LJIIL;
    public final /* synthetic */ boolean LJIILIIL;
    public final /* synthetic */ Ref.IntRef LJIILJJIL;

    @Override // X.InterfaceC20725615wh
    public final void onStart() {
        TransmitHandler transmitHandler = this.LIZLLL.LIZIZ;
        final InterfaceC20725615wh interfaceC20725615wh = this.LJI;
        transmitHandler.post(new Runnable() { // from class: X.15wk
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC20725615wh interfaceC20725615wh2 = interfaceC20725615wh;
                if (interfaceC20725615wh2 != null) {
                    interfaceC20725615wh2.onStart();
                }
            }
        });
    }

    @Override // X.InterfaceC20725615wh
    public final void onCancel() {
        InterfaceC20725015wb interfaceC20725015wb = this.LJII;
        if (interfaceC20725015wb != null) {
            interfaceC20725015wb.LIZ(this.LJIIIIZZ.element.get(), false);
        }
        this.LIZLLL.LJII(this.LIZ, this.LIZIZ, this.LIZJ, this.LJIIIZ.element, this.LJIIJ.element, 0, null);
        final DownloadMutiPicHelper downloadMutiPicHelper = this.LIZLLL;
        TransmitHandler transmitHandler = downloadMutiPicHelper.LIZIZ;
        final Disposable disposable = this.LJFF;
        final InterfaceC20725615wh interfaceC20725615wh = this.LJI;
        transmitHandler.post(new Runnable() { // from class: X.15wf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Disposable disposable2;
                Disposable disposable3 = disposable;
                if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = disposable) != null) {
                    disposable2.dispose();
                }
                InterfaceC20725615wh interfaceC20725615wh2 = interfaceC20725615wh;
                if (interfaceC20725615wh2 != null) {
                    interfaceC20725615wh2.onCancel();
                }
                DownloadMutiPicHelper downloadMutiPicHelper2 = downloadMutiPicHelper;
                downloadMutiPicHelper2.LIZ.quit();
                InterfaceC20726015wl interfaceC20726015wl = downloadMutiPicHelper2.LIZJ.LIZ;
                if (interfaceC20726015wl != null) {
                    interfaceC20726015wl.finish();
                }
            }
        });
    }

    @Override // X.InterfaceC20725615wh
    public final void onProgress(float f) {
        float f2 = 100 * f;
        Ref.IntRef intRef = this.LJIILJJIL;
        if (f2 <= intRef.element) {
            return;
        }
        intRef.element = (int) f2;
        InterfaceC20725015wb interfaceC20725015wb = this.LJII;
        if (interfaceC20725015wb != null) {
            this.LJIIIIZZ.element.get();
            interfaceC20725015wb.onProgress(f);
        }
        InterfaceC20725615wh interfaceC20725615wh = this.LJI;
        if (interfaceC20725615wh != null) {
            interfaceC20725615wh.onProgress(f);
        }
    }

    @Override // X.InterfaceC20725615wh
    public final void LIZIZ(final List<? extends List<String>> imgDownloadUrlList) {
        Intrinsics.checkNotNullParameter(imgDownloadUrlList, "imgDownloadUrlList");
        InterfaceC20725015wb interfaceC20725015wb = this.LJII;
        if (interfaceC20725015wb != null) {
            interfaceC20725015wb.LIZ(this.LJIIIIZZ.element.get(), true);
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.LJIIIZ.element;
        Iterator<T> it = imgDownloadUrlList.iterator();
        long j = -1;
        while (it.hasNext()) {
            List list = (List) it.next();
            C20726415wp c20726415wp = C20726415wp.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[downLoad]: onFinish file:");
            sb.append(list);
            ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb));
            Iterator it2 = list.iterator();
            long jFileLength = 0;
            while (it2.hasNext()) {
                jFileLength += UGFileUtilsKt.fileLength((String) it2.next(), false);
            }
            j += jFileLength;
        }
        if (!this.LJIILIIL) {
            EventMapBuilder eventMapBuilder = new EventMapBuilder();
            eventMapBuilder.appendParam("pic_cnt", this.LIZ.size());
            eventMapBuilder.appendParam("aweme_type", this.LIZIZ.getAwemeType());
            eventMapBuilder.appendParam("impr_type", C16EO.LJIIJ(this.LIZIZ));
            eventMapBuilder.appendParam("end_download", System.currentTimeMillis());
            eventMapBuilder.appendParam("is_server_watermark", 1);
            eventMapBuilder.appendParam("enter_from", this.LIZJ);
            eventMapBuilder.appendParam("group_id", this.LIZIZ.getGroupIdForMob());
            eventMapBuilder.appendParam("author_id", this.LIZIZ.getAuthorUid());
            eventMapBuilder.appendParam("duration", jCurrentTimeMillis);
            eventMapBuilder.appendParam("download_id", this.LJIIJ.element);
            eventMapBuilder.appendParam("retry_failed", 0);
            eventMapBuilder.appendParam("content_type", (String) ((LinkedHashMap) this.LIZLLL.LJ).get("content_type"));
            eventMapBuilder.appendParam("package_size", j);
            eventMapBuilder.appendParam("download_success", 1);
            eventMapBuilder.appendParam("user_id", PlatformAbility.LIZIZ.getAccount().LIZ());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("download_end", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downLoad$mListener$1", "onFinish", "(Ljava/util/List;)V", "0");
        }
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("Download_duration", Long.valueOf(jCurrentTimeMillis));
        eventJsonBuilder.addValuePair("errorDesc", "success");
        eventJsonBuilder.addValuePair("aweme_type", Integer.valueOf(this.LIZIZ.getAwemeType()));
        TerminalMonitor.monitorStatusRate("aweme_download_error_rate", 0, eventJsonBuilder.build());
        final DownloadMutiPicHelper downloadMutiPicHelper = this.LIZLLL;
        TransmitHandler transmitHandler = downloadMutiPicHelper.LIZIZ;
        final Disposable disposable = this.LJFF;
        final InterfaceC20725615wh interfaceC20725615wh = this.LJI;
        transmitHandler.post(new Runnable() { // from class: X.15we
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Disposable disposable2;
                Disposable disposable3 = disposable;
                if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = disposable) != null) {
                    disposable2.dispose();
                }
                InterfaceC20725615wh interfaceC20725615wh2 = interfaceC20725615wh;
                if (interfaceC20725615wh2 != null) {
                    interfaceC20725615wh2.LIZIZ(imgDownloadUrlList);
                }
                DownloadMutiPicHelper downloadMutiPicHelper2 = downloadMutiPicHelper;
                downloadMutiPicHelper2.LIZ.quit();
                InterfaceC20726015wl interfaceC20726015wl = downloadMutiPicHelper2.LIZJ.LIZ;
                if (interfaceC20726015wl != null) {
                    interfaceC20726015wl.finish();
                }
            }
        });
    }

    @Override // X.InterfaceC20725615wh
    public final void onError(final int i) {
        C20726415wp c20726415wp = C20726415wp.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[downLoad]: onError errorCode:");
        sb.append(i);
        ToolsLogUtil.i(c20726415wp, StringBuilderCache.release(sb));
        InterfaceC20725015wb interfaceC20725015wb = this.LJII;
        if (interfaceC20725015wb != null) {
            interfaceC20725015wb.LIZ(this.LJIIIIZZ.element.get(), false);
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("pic_cnt", this.LIZ.size());
        eventMapBuilder.appendParam("aweme_type", this.LIZIZ.getAwemeType());
        eventMapBuilder.appendParam("impr_type", C16EO.LJIIJ(this.LIZIZ));
        eventMapBuilder.appendParam("end_download", System.currentTimeMillis());
        eventMapBuilder.appendParam("is_server_watermark", 1);
        eventMapBuilder.appendParam("group_id", this.LIZIZ.getGroupIdForMob());
        eventMapBuilder.appendParam("is_self_video", Boolean.valueOf(C21629519e6.LJJJJLL(this.LIZIZ)));
        eventMapBuilder.appendParam("enter_from", this.LIZJ);
        eventMapBuilder.appendParam("author_id", this.LIZIZ.getAuthorUid());
        eventMapBuilder.appendParam("duration", System.currentTimeMillis() - this.LJIIIZ.element);
        eventMapBuilder.appendParam("download_id", this.LJIIJ.element);
        eventMapBuilder.appendParam("retry_failed", 1);
        eventMapBuilder.appendParam("content_type", (String) ((LinkedHashMap) this.LIZLLL.LJ).get("content_type"));
        eventMapBuilder.appendParam("package_size", -1);
        eventMapBuilder.appendParam("download_success", 0);
        eventMapBuilder.appendParam("save_method", this.LJIIJJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_end", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downLoad$mListener$1", "onError", "(I)V", "0");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("    ***  重试次数 *** :");
        sb2.append(this.LJIIL.LIZJ);
        String strRelease = StringBuilderCache.release(sb2);
        EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
        eventJsonBuilder.addValuePair("errorDesc", strRelease);
        eventJsonBuilder.addValuePair("errorCode", Integer.valueOf(i));
        eventJsonBuilder.addValuePair("aweme_type", Integer.valueOf(this.LIZIZ.getAwemeType()));
        TerminalMonitor.monitorStatusRate("aweme_download_error_rate", 1, eventJsonBuilder.build());
        final DownloadMutiPicHelper downloadMutiPicHelper = this.LIZLLL;
        TransmitHandler transmitHandler = downloadMutiPicHelper.LIZIZ;
        final Disposable disposable = this.LJFF;
        final InterfaceC20725615wh interfaceC20725615wh = this.LJI;
        transmitHandler.post(new Runnable() { // from class: X.15wg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Disposable disposable2;
                Disposable disposable3 = disposable;
                if (disposable3 != null && !disposable3.isDisposed() && (disposable2 = disposable) != null) {
                    disposable2.dispose();
                }
                InterfaceC20725615wh interfaceC20725615wh2 = interfaceC20725615wh;
                if (interfaceC20725615wh2 != null) {
                    interfaceC20725615wh2.onError(i);
                }
                DownloadMutiPicHelper downloadMutiPicHelper2 = downloadMutiPicHelper;
                downloadMutiPicHelper2.LIZ.quit();
                InterfaceC20726015wl interfaceC20726015wl = downloadMutiPicHelper2.LIZJ.LIZ;
                if (interfaceC20726015wl != null) {
                    interfaceC20726015wl.finish();
                }
            }
        });
    }

    @Override // X.InterfaceC20725615wh
    public final void LIZ(final int i, final String str) {
        Disposable disposable;
        ToolsLogUtil.i(C20726415wp.LIZIZ, "[downLoad]: onPartError errorCode:" + i + " url:" + str);
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        eventMapBuilder.appendParam("pic_cnt", this.LIZ.size());
        eventMapBuilder.appendParam("aweme_type", this.LIZIZ.getAwemeType());
        eventMapBuilder.appendParam("enter_from", this.LIZJ);
        eventMapBuilder.appendParam("group_id", this.LIZIZ.getGroupIdForMob());
        eventMapBuilder.appendParam("download_method", this.LIZLLL.LIZLLL);
        eventMapBuilder.appendParam("is_downloading", 0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("download_cancel", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper", "com.ss.android.ugc.aweme.feed.share.task.DownloadMutiPicHelper$downLoad$mListener$1", "onPartError", "(ILjava/lang/String;)V", "0");
        this.LIZLLL.LIZJ.LIZ();
        this.LJ.element = i;
        TransmitHandler transmitHandler = this.LIZLLL.LIZIZ;
        final InterfaceC20725615wh interfaceC20725615wh = this.LJI;
        transmitHandler.post(new Runnable() { // from class: X.15wj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC20725615wh interfaceC20725615wh2 = interfaceC20725615wh;
                if (interfaceC20725615wh2 != null) {
                    interfaceC20725615wh2.LIZ(i, str);
                }
            }
        });
        Disposable disposable2 = this.LJFF;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.LJFF) != null) {
            disposable.dispose();
        }
    }

    public C20725215wd(List<ImageUrlStruct> list, Aweme aweme, String str, DownloadMutiPicHelper downloadMutiPicHelper, Ref.IntRef intRef, Disposable disposable, InterfaceC20725615wh interfaceC20725615wh, InterfaceC20725015wb interfaceC20725015wb, Ref.ObjectRef<WeakReference<Activity>> objectRef, Ref.LongRef longRef, Ref.ObjectRef<String> objectRef2, int i, C20726215wn c20726215wn, boolean z, Ref.IntRef intRef2) {
        this.LIZ = list;
        this.LIZIZ = aweme;
        this.LIZJ = str;
        this.LIZLLL = downloadMutiPicHelper;
        this.LJ = intRef;
        this.LJFF = disposable;
        this.LJI = interfaceC20725615wh;
        this.LJII = interfaceC20725015wb;
        this.LJIIIIZZ = objectRef;
        this.LJIIIZ = longRef;
        this.LJIIJ = objectRef2;
        this.LJIIJJI = i;
        this.LJIIL = c20726215wn;
        this.LJIILIIL = z;
        this.LJIILJJIL = intRef2;
    }
}
