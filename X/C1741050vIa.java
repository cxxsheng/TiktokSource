package X;

import com.GlobalProxyLancet;
import com.aweme.im.platform.host.business.download.wrapper.DownloadSceneStub;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0vIa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1741050vIa {
    public static volatile C1741050vIa LIZIZ;
    public final List<InterfaceC1740140vH7> LIZ = new ArrayList();

    public static C1741050vIa LIZJ() {
        if (LIZIZ == null) {
            synchronized (C1741050vIa.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C1741050vIa();
                }
            }
        }
        return LIZIZ;
    }

    public static void LIZ(Resources resources) {
        File file = new File(C1737230vCQ.LIZ(resources));
        if (file.exists() && file.isFile()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
        }
    }

    public final void LJ(final int i, final Resources resources, boolean z) {
        final List listLIZIZ;
        if (z) {
            listLIZIZ = C1737220vCP.LIZIZ(resources.getType(), resources);
        } else {
            listLIZIZ = null;
        }
        Worker.postMain(new Runnable() { // from class: X.0vIo
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((ArrayList) this.d.LIZ).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1740140vH7) it.next()).LIZ(i, resources, listLIZIZ);
                }
            }
        });
    }

    public final void LIZIZ(final int i, final Resources resources, final boolean z) {
        if (!NetworkUtils.isNetworkAvailable(C1740710vI2.LIZJ())) {
            Worker.postWorker(new Runnable() { // from class: X.0vJh
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ(i, resources, false);
                }
            });
            return;
        }
        String downUrl = resources.getDownUrl();
        HashMap<String, Resources> map = C1741710vJe.LIZ;
        if (map.get(downUrl) != null) {
            return;
        }
        final C1741500vJJ c1741500vJJ = new C1741500vJJ();
        c1741500vJJ.LIZLLL = i;
        c1741500vJJ.LJ = resources.getStickerType();
        File file = new File(C1737230vCQ.LIZ(resources));
        if (!file.getParentFile().exists() && !file.getParentFile().mkdirs()) {
            return;
        }
        map.put(resources.getDownUrl(), resources);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        AbsDownloadListener absDownloadListener = new AbsDownloadListener() { // from class: X.0vIZ
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onCanceled(DownloadInfo downloadInfo) {
                C1741710vJe.LIZ.remove(resources.getDownUrl());
                C1741050vIa.LIZ(resources);
                this.f.LJ(i, resources, false);
                c1741500vJJ.LIZIZ("resource_download", "cancel", false);
            }

            /* JADX WARN: Removed duplicated region for block: B:15:0x0079  */
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo r11) {
                /*
                    r10 = this;
                    X.0vJJ r0 = r2
                    r0.LIZ()
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3
                    java.lang.String r1 = r0.getDownUrl()
                    java.util.HashMap<java.lang.String, com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources> r0 = X.C1741710vJe.LIZ
                    r0.remove(r1)
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3
                    X.C1741050vIa.LIZ(r0)
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3
                    r5 = 1
                    if (r0 == 0) goto L79
                    java.io.File r4 = new java.io.File
                    java.lang.String r3 = r0.getType()
                    long r1 = r0.getId()
                    java.lang.String r0 = r0.getVersion()
                    java.lang.String r0 = X.C1737230vCQ.LIZLLL(r1, r3, r0)
                    r4.<init>(r0)
                    boolean r0 = r4.exists()
                    if (r0 == 0) goto L79
                    boolean r0 = r4.isDirectory()
                    if (r0 == 0) goto L79
                    java.lang.String[] r0 = r4.list()
                    if (r0 == 0) goto L79
                    int r0 = r0.length
                    if (r0 <= 0) goto L79
                    r3 = 1
                L45:
                    X.0vIa r2 = r10.f
                    int r1 = r4
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3
                    r2.LJ(r1, r0, r3)
                    X.0vIa r2 = r10.f
                    int r4 = r4
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3
                    java.lang.String r3 = r0.getVersion()
                    com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources r0 = r3
                    boolean r6 = r0.isNew()
                    long r8 = java.lang.System.currentTimeMillis()
                    long r0 = r5
                    long r8 = r8 - r0
                    java.lang.String r7 = ""
                    r2.getClass()
                    X.C1741050vIa.LIZLLL(r3, r4, r5, r6, r7, r8)
                    X.0vJJ r2 = r2
                    r2.getClass()
                    java.lang.String r1 = "resource_download"
                    r0 = 0
                    r2.LIZIZ(r1, r0, r5)
                    return
                L79:
                    r3 = 0
                    goto L45
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1741040vIZ.onSuccessed(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
            }

            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                c1741500vJJ.LIZ();
                C1741710vJe.LIZ.remove(resources.getDownUrl());
                if (z) {
                    this.f.LIZIZ(i, resources, false);
                } else {
                    C1741050vIa.LIZ(resources);
                    this.f.LJ(i, resources, false);
                }
                C1741050vIa c1741050vIa = this.f;
                int i2 = i;
                String version = resources.getVersion();
                boolean zIsNew = resources.isNew();
                String errorMessage = baseException.getErrorMessage();
                c1741050vIa.getClass();
                C1741050vIa.LIZLLL(version, i2, false, zIsNew, errorMessage, 0L);
                c1741500vJJ.LIZIZ("resource_download", baseException.getErrorMessage(), false);
            }
        };
        c1741500vJJ.LIZJ();
        C19586211dJ c19586211dJWith = PlatformAbility.LIZIZ.getDownload().with(resources.getDownUrl());
        c19586211dJWith.LIZIZ.savePath(C1737230vCQ.LIZJ(resources.getType()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C1737230vCQ.LJ(resources.getId(), resources.getVersion()));
        sb.append(".zip");
        c19586211dJWith.LIZIZ.name(StringBuilderCache.release(sb));
        c19586211dJWith.LIZIZ.subThreadListener(absDownloadListener);
        c19586211dJWith.LIZIZ.monitorScene("emoji_resources_manager_from_im");
        String type = resources.getType();
        long id = resources.getId();
        String version = resources.getVersion();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(C1737230vCQ.LIZJ(type));
        sb2.append(C1737230vCQ.LJ(id, version));
        c19586211dJWith.LJJIJIIJIL(true, StringBuilderCache.release(sb2), null);
        c19586211dJWith.LJJIIJZLJL(DownloadSceneStub.ZIP);
    }

    public static void LIZLLL(String str, int i, boolean z, boolean z2, String str2, long j) {
        String str3;
        String str4 = "success";
        if (i == 8) {
            if (z) {
                str3 = "success";
            } else {
                str3 = "fail";
            }
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            InterfaceC1866720yZH mobEvent = platformAbility.getMobEvent();
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("type", "panel");
            c1849320y7DLJI.LJJIFFI("status", str3);
            c1849320y7DLJI.LJJIFFI("source_version", str);
            mobEvent.onEventV3("lite_emoji_download", c1849320y7DLJI.builder());
        }
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("type", "panel");
        c1849320y7D.LJIL(i, "emoji_type");
        if (!z) {
            str4 = "fail";
        }
        c1849320y7D.LJJIFFI("status", str4);
        c1849320y7D.LJIJJLI(j, "duration");
        c1849320y7D.LJI(Boolean.valueOf(z2), "is_new");
        if (!z) {
            c1849320y7D.LJJIFFI("error_reason", str2);
        }
        PlatformAbility.LIZIZ.getMobEvent().onEventV3("emoji_resources_down", c1849320y7D.builder());
    }
}
