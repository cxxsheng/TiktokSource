package X;

import Y.AFunctionS244S0000000_50;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.io.File;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1FbJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314101FbJ implements InterfaceC1322470kPS {
    public final PublishSubject<C2314061FbF> LIZ = PublishSubject.create();
    public final Map<String, C2314061FbF> LIZIZ = new ConcurrentHashMap();
    public File LIZJ;
    public boolean LIZLLL;
    public boolean LJ;

    @Override // X.InterfaceC1322470kPS
    public final Single<Typeface> get() {
        final String str = C21201817rJ.LIZ.getValue().LIZ;
        if (str == null) {
            return Single.create(new SingleOnSubscribe() { // from class: X.0leZ
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter singleEmitter) {
                    singleEmitter.onError(new NoSuchElementException("Font not found!"));
                }
            });
        }
        C2314061FbF c2314061FbF = (C2314061FbF) ((ConcurrentHashMap) this.LIZIZ).get(str);
        if (c2314061FbF != null) {
            return Single.just(c2314061FbF.LIZ).observeOn(AndroidSchedulers.mainThread());
        }
        return this.LIZ.filter(new Predicate() { // from class: X.1FbG
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return TextUtils.equals(((C2314061FbF) obj).LIZIZ, str);
            }
        }).map(new AFunctionS244S0000000_50(0)).firstOrError().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread());
    }

    public final void LIZ() {
        ImageModel imageModel;
        String next;
        if (this.LJ) {
            return;
        }
        C21203417rZ value = C21201817rJ.LIZ.getValue();
        String str = value.LIZ;
        if (TextUtils.isEmpty(str) || ((ConcurrentHashMap) this.LIZIZ).get(str) != null || (imageModel = value.LIZIZ) == null) {
            return;
        }
        Iterator<String> it = imageModel.getUrls().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (!TextUtils.isEmpty(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (TextUtils.isEmpty(next)) {
            return;
        }
        this.LJ = true;
        DownloadTask downloadTaskWith = BaseDownloader.with(((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context());
        downloadTaskWith.url(next);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(".ttf");
        downloadTaskWith.name(StringBuilderCache.release(sb));
        downloadTaskWith.savePath(this.LIZJ.getAbsolutePath());
        downloadTaskWith.monitorScene("live_font_manager");
        downloadTaskWith.mainThreadListener(new C2314051FbE(this, str));
        downloadTaskWith.download();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0065 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0066  */
    @Override // X.InterfaceC1322470kPS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void init() {
        /*
            r7 = this;
            boolean r0 = r7.LIZLLL
            if (r0 == 0) goto L5
            return
        L5:
            com.bytedance.android.live.core.widget.LiveTextView.setFontManager(r7)
            com.bytedance.android.live.core.widget.LiveEditText.setFontManager(r7)
            X.04QB r0 = com.bytedance.android.livesdk.TTLiveSDKContext.getHostService()
            X.0ofK r0 = (X.C1486070ofK) r0
            com.bytedance.android.livehostapi.foundation.IHostContext r0 = r0.LIZIZ()
            android.content.Context r0 = r0.context()
            java.io.File r6 = new java.io.File
            java.lang.String r5 = "ttlive_init"
            java.lang.String r2 = "/src/hotsoon/assets/fonts"
            java.io.File r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(r0)     // Catch: java.lang.Exception -> L3c
            if (r1 == 0) goto L33
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3c
            r0.<init>()     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = r1.getAbsolutePath()     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = O.O.C(r0, r2)     // Catch: java.lang.Exception -> L3c
            goto L5a
        L33:
            com.bytedance.android.livesdk.log.LiveTraceLogger.inst()     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "getFontCacheDirPath failed; getExternalCacheDir is null"
            X.AbstractC212611182c.LJIILL(r5, r0)     // Catch: java.lang.Exception -> L3c
            goto L58
        L3c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.w.fon.liv240"
            java.lang.String r0 = "gfoncadirpat"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            com.bytedance.android.livesdk.log.LiveTraceLogger.inst()
            java.lang.String r0 = "LiveFontManager init crash!!!"
            X.AbstractC212611182c.LIZ(r5, r0)
            com.bytedance.android.livesdk.log.LiveTraceLogger.inst()
            java.lang.String r0 = "ttlive_exception"
            X.AbstractC212611182c.LJFF(r0, r4)
        L58:
            java.lang.String r0 = ""
        L5a:
            r6.<init>(r0)
            r7.LIZJ = r6
            boolean r0 = com.bytedance.android.live.core.utils.FileUtils.ensureDirExists(r6)
            if (r0 != 0) goto L66
            return
        L66:
            io.reactivex.subjects.PublishSubject<X.1FbF> r1 = r7.LIZ
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            X.1FbH r0 = new X.1FbH
            r0.<init>()
            r1.subscribe(r0)
            java.io.File r0 = r7.LIZJ
            java.io.File[] r0 = r0.listFiles()
            if (r0 != 0) goto L8f
            r7.LIZ()
        L8b:
            r0 = 1
            r7.LIZLLL = r0
            return
        L8f:
            io.reactivex.Observable r1 = io.reactivex.Observable.fromArray(r0)
            io.reactivex.Scheduler r0 = io.reactivex.schedulers.Schedulers.io()
            io.reactivex.Observable r1 = r1.subscribeOn(r0)
            X.1FbK r0 = new X.1FbK
            r0.<init>()
            io.reactivex.Observable r2 = r1.filter(r0)
            Y.AFunctionS244S0000000_50 r1 = new Y.AFunctionS244S0000000_50
            r0 = 1
            r1.<init>(r0)
            io.reactivex.Observable r1 = r2.map(r1)
            io.reactivex.Scheduler r0 = io.reactivex.android.schedulers.AndroidSchedulers.mainThread()
            io.reactivex.Observable r1 = r1.observeOn(r0)
            X.1FbI r0 = new X.1FbI
            r0.<init>()
            r1.subscribe(r0)
            goto L8b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2314101FbJ.init():void");
    }

    @Override // X.InterfaceC1322470kPS
    public final Typeface getHostTypeface(int i) {
        return ((C1486070ofK) TTLiveSDKContext.getHostService()).LJFF().getHostTypeface(i);
    }
}
