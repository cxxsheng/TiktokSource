package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.datasource.DataSource;
import com.facebook.datasource.DataSubscriber;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.video.experiment.ForwardAwemeSupportPreload;
import com.ss.android.ugc.aweme.video.simpreloader.VideoCoverPreloader;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12qo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19924712qo {
    public final WeakReference<Aweme> LIZ;
    public InterfaceC19924912qq LIZIZ;
    public int LIZJ;
    public DataSource<Void> LIZLLL;

    public final void LIZ() {
        DataSource<Void> dataSource = this.LIZLLL;
        if (dataSource != null) {
            dataSource.close();
        }
        String aid = null;
        this.LIZLLL = null;
        this.LIZIZ = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear preload ");
        Aweme aweme = this.LIZ.get();
        if (aweme != null) {
            aid = aweme.getAid();
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
    }

    public final void LIZIZ() {
        String str;
        UrlModel originCover;
        List<String> urlList;
        int i = this.LIZJ;
        String aid = null;
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload ");
            Aweme aweme = this.LIZ.get();
            if (aweme != null) {
                aid = aweme.getAid();
            }
            sb.append(aid);
            sb.append(" already started");
            StringBuilderCache.release(sb);
            return;
        }
        if (i == 2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preload ");
            Aweme aweme2 = this.LIZ.get();
            if (aweme2 != null) {
                aid = aweme2.getAid();
            }
            sb2.append(aid);
            sb2.append(" already finished");
            StringBuilderCache.release(sb2);
            InterfaceC19924912qq interfaceC19924912qq = this.LIZIZ;
            if (interfaceC19924912qq != null) {
                Aweme aweme3 = this.LIZ.get();
                if (aweme3 != null) {
                    aweme3.getAid();
                }
                interfaceC19924912qq.onFinish();
                return;
            }
            return;
        }
        Video videoLIZ = ForwardAwemeSupportPreload.LIZ(this.LIZ.get());
        if (videoLIZ != null && (originCover = videoLIZ.getOriginCover()) != null && (urlList = originCover.getUrlList()) != null && (!urlList.isEmpty())) {
            str = urlList.get(0);
        } else {
            str = "";
        }
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preload ");
            Aweme aweme4 = this.LIZ.get();
            if (aweme4 != null) {
                aid = aweme4.getAid();
            }
            sb3.append(aid);
            sb3.append(" empty url");
            StringBuilderCache.release(sb3);
            InterfaceC19924912qq interfaceC19924912qq2 = this.LIZIZ;
            if (interfaceC19924912qq2 != null) {
                Aweme aweme5 = this.LIZ.get();
                if (aweme5 != null) {
                    aweme5.getAid();
                }
                interfaceC19924912qq2.onFinish();
                return;
            }
            return;
        }
        this.LIZLLL = Fresco.getImagePipeline().prefetchToDiskCache(ImageRequest.fromUri(str), null);
        this.LIZJ = 1;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("preload ");
        Aweme aweme6 = this.LIZ.get();
        if (aweme6 != null) {
            aid = aweme6.getAid();
        }
        sb4.append(aid);
        sb4.append(" start");
        StringBuilderCache.release(sb4);
        DataSource<Void> dataSource = this.LIZLLL;
        if (dataSource != null) {
            DataSubscriber<Void> dataSubscriber = new DataSubscriber<Void>() { // from class: X.12qp
                @Override // com.facebook.datasource.DataSubscriber
                public final void onProgressUpdate(DataSource<Void> dataSource2) {
                    C19924712qo c19924712qo = this.LIZ;
                    InterfaceC19924912qq interfaceC19924912qq3 = c19924712qo.LIZIZ;
                    if (interfaceC19924912qq3 != null) {
                        Aweme aweme7 = c19924712qo.LIZ.get();
                        if (aweme7 != null) {
                            aweme7.getAid();
                        }
                        interfaceC19924912qq3.LIZLLL();
                    }
                }

                @Override // com.facebook.datasource.DataSubscriber
                public final void onCancellation(DataSource<Void> dataSource2) {
                    String aid2;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("preload ");
                    Aweme aweme7 = this.LIZ.LIZ.get();
                    if (aweme7 != null) {
                        aid2 = aweme7.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb5.append(aid2);
                    sb5.append(" cancel");
                    StringBuilderCache.release(sb5);
                    C19924712qo c19924712qo = this.LIZ;
                    InterfaceC19924912qq interfaceC19924912qq3 = c19924712qo.LIZIZ;
                    if (interfaceC19924912qq3 != null) {
                        Aweme aweme8 = c19924712qo.LIZ.get();
                        if (aweme8 != null) {
                            aweme8.getAid();
                        }
                        interfaceC19924912qq3.onCancellation();
                    }
                    this.LIZ.LIZJ = 4;
                }

                @Override // com.facebook.datasource.DataSubscriber
                public final void onFailure(DataSource<Void> dataSource2) {
                    String aid2;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("preload ");
                    Aweme aweme7 = this.LIZ.LIZ.get();
                    if (aweme7 != null) {
                        aid2 = aweme7.getAid();
                    } else {
                        aid2 = null;
                    }
                    sb5.append(aid2);
                    sb5.append(" failure");
                    StringBuilderCache.release(sb5);
                    C19924712qo c19924712qo = this.LIZ;
                    InterfaceC19924912qq interfaceC19924912qq3 = c19924712qo.LIZIZ;
                    if (interfaceC19924912qq3 != null) {
                        Aweme aweme8 = c19924712qo.LIZ.get();
                        if (aweme8 != null) {
                            aweme8.getAid();
                        }
                        interfaceC19924912qq3.onFailure();
                    }
                    this.LIZ.LIZJ = 3;
                }

                @Override // com.facebook.datasource.DataSubscriber
                public final void onNewResult(DataSource<Void> dataSource2) {
                    String aid2;
                    if (dataSource2 != null && dataSource2.isFinished()) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("preload ");
                        Aweme aweme7 = this.LIZ.LIZ.get();
                        if (aweme7 != null) {
                            aid2 = aweme7.getAid();
                        } else {
                            aid2 = null;
                        }
                        sb5.append(aid2);
                        sb5.append(" finish");
                        StringBuilderCache.release(sb5);
                        C19924712qo c19924712qo = this.LIZ;
                        InterfaceC19924912qq interfaceC19924912qq3 = c19924712qo.LIZIZ;
                        if (interfaceC19924912qq3 != null) {
                            Aweme aweme8 = c19924712qo.LIZ.get();
                            if (aweme8 != null) {
                                aweme8.getAid();
                            }
                            interfaceC19924912qq3.onFinish();
                        }
                        this.LIZ.LIZJ = 2;
                    }
                }
            };
            VideoCoverPreloader.LJI.getClass();
            dataSource.subscribe(dataSubscriber, VideoCoverPreloader.LJII.getValue().LJ);
        }
    }

    public C19924712qo(WeakReference awemeWeakRef, C19924312qk c19924312qk) {
        Intrinsics.checkNotNullParameter(awemeWeakRef, "awemeWeakRef");
        this.LIZ = awemeWeakRef;
        this.LIZIZ = c19924312qk;
    }
}
