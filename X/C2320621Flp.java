package X;

import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* renamed from: X.1Flp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2320621Flp {
    public InterfaceC1746370vRA LIZ;
    public int LIZIZ;

    public final void LIZ(long j, String str, String str2, UrlModel urlModel) throws InterruptedException {
        InterfaceC1746370vRA interfaceC1746370vRA;
        long j2 = j;
        List<String> urlList = urlModel.getUrlList();
        if (!PlatformAbility.LIZIZ.getNetwork().LJIIJJI(C1740710vI2.LIZJ())) {
            C1745020vOz.LIZ(R.string.__res_0x7f114529, C1740710vI2.LIZJ());
            C558610Lom c558610Lom = new C558610Lom(4);
            c558610Lom.LIZ(-2L);
            C558620Lon c558620Lon = c558610Lom.LIZ;
            c558620Lon.LIZLLL = "checkDownloadCondition";
            InterfaceC1746370vRA interfaceC1746370vRA2 = this.LIZ;
            if (interfaceC1746370vRA2 != null) {
                interfaceC1746370vRA2.LIZJ(c558620Lon);
            }
        } else if (urlModel.getUrlList() != null && !urlModel.getUrlList().isEmpty()) {
            File file = new File(str);
            if (!file.exists()) {
                file.mkdirs();
            }
            if (!urlList.isEmpty()) {
                boolean[] zArr = {true};
                int[] iArr = {0};
                boolean[] zArr2 = {false};
                String[] strArr = {urlList.get(0)};
                while (zArr[0] && iArr[0] < urlList.size()) {
                    CountDownLatch countDownLatch = new CountDownLatch(1);
                    boolean[] zArr3 = zArr2;
                    boolean[] zArr4 = zArr;
                    C2320631Flq c2320631Flq = new C2320631Flq(this, zArr, str, str2, countDownLatch, zArr2, strArr, iArr, urlList);
                    String str3 = strArr[0];
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(new HttpHeader("Host", URI.create(str3).getHost()));
                    C19586211dJ c19586211dJWith = PlatformAbility.LIZIZ.getDownload().with(str3);
                    c19586211dJWith.LIZIZ.name(str2);
                    c19586211dJWith.LIZIZ.savePath(str);
                    AbsDownloadTask absDownloadTask = c19586211dJWith.LIZIZ;
                    absDownloadTask.LJIIIIZZ = arrayList;
                    absDownloadTask.LJJIJIL = true;
                    absDownloadTask.retryCount(3);
                    c19586211dJWith.LIZIZ.monitorScene("im_downloader_from_im");
                    c19586211dJWith.LIZIZ.mainThreadListener(c2320631Flq);
                    this.LIZIZ = c19586211dJWith.LJIILLIIL();
                    try {
                        if (Build.VERSION.SDK_INT >= 24) {
                            if (j2 < 0) {
                                j2 = 60000;
                            }
                            countDownLatch.await(j2, TimeUnit.MILLISECONDS);
                        } else {
                            countDownLatch.await();
                        }
                        if (countDownLatch.getCount() > 0 && (interfaceC1746370vRA = this.LIZ) != null) {
                            C558610Lom c558610Lom2 = new C558610Lom(4);
                            c558610Lom2.LIZ(-24L);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("download timeout ");
                            sb.append(j2);
                            sb.append("ms");
                            String strRelease = StringBuilderCache.release(sb);
                            C558620Lon c558620Lon2 = c558610Lom2.LIZ;
                            c558620Lon2.LIZJ = strRelease;
                            c558620Lon2.LIZLLL = "downloadByDownloaderSdk";
                            interfaceC1746370vRA.LIZJ(c558620Lon2);
                        }
                        zArr2 = zArr3;
                        zArr = zArr4;
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.med.do.dow46", "dowbdow4sd", "java/lang/InterruptedException", ProfileManager.VERSION);
                        IMLog iMLog = IMLog.LIZ;
                        return;
                    }
                }
                return;
            }
        } else {
            C558610Lom c558610Lom3 = new C558610Lom(4);
            c558610Lom3.LIZ(-25L);
            C558620Lon c558620Lon3 = c558610Lom3.LIZ;
            c558620Lon3.LIZLLL = "checkDownloadCondition";
            InterfaceC1746370vRA interfaceC1746370vRA3 = this.LIZ;
            if (interfaceC1746370vRA3 != null) {
                interfaceC1746370vRA3.LIZJ(c558620Lon3);
            }
        }
        IMLog.LIZJ("downloadByDownloaderSdk url empty");
    }
}
