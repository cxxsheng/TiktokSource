package X;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.ImageService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BdpMediaEntity;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.bdp.cpapi.impl.helper.HandleMediaApiHelper;
import com.bytedance.bdp.serviceapi.defaults.image.BdpAlbumConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* renamed from: X.0JDo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC492650JDo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ boolean a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ C492630JDm e;

    @Override // java.lang.Runnable
    public final void run() {
        int iHandleSourceType = HandleMediaApiHelper.Companion.handleSourceType(this.a, this.b);
        BdpAlbumConfig.Builder builder = new BdpAlbumConfig.Builder();
        builder.setSelectMaxCount(this.c);
        ((ImageService) this.e.LIZLLL.getService(ImageService.class)).chooseImages(this.e.LIZJ, iHandleSourceType, builder.build(), new ImageService.ResultCallback<List<BdpMediaEntity>>() { // from class: X.0JDn
            @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
            public final void onSucceed(List<BdpMediaEntity> list) throws Throwable {
                String strSubstring;
                List<BdpMediaEntity> list2 = list;
                char c = 1;
                int i = 0;
                BdpLogger.i("tma_ReportWebViewJsBridge", "onSuccess");
                if (list2 != null && list2.size() > 0) {
                    RunnableC492650JDo runnableC492650JDo = this.LIZ;
                    C492630JDm c492630JDm = runnableC492650JDo.e;
                    int i2 = runnableC492650JDo.d;
                    c492630JDm.getClass();
                    try {
                        ArrayList arrayList = new ArrayList();
                        PathService pathService = (PathService) c492630JDm.LIZLLL.getService(PathService.class);
                        for (BdpMediaEntity bdpMediaEntity : list2) {
                            File file = new File(bdpMediaEntity.path);
                            if (file.exists()) {
                                if (DebugUtil.DEBUGLOG) {
                                    Object[] objArr = new Object[2];
                                    objArr[i] = "media.path ";
                                    objArr[c] = bdpMediaEntity.path;
                                    BdpLogger.d("tma_ReportWebViewJsBridge", objArr);
                                }
                                File currentContextTempDir = pathService.getCurrentContextTempDir();
                                if (bdpMediaEntity.path.endsWith(".png")) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("");
                                    sb.append(System.currentTimeMillis());
                                    sb.append(".png");
                                    File file2 = new File(currentContextTempDir, StringBuilderCache.release(sb));
                                    ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, file2.toString());
                                    arrayList.add(file2.toString());
                                } else if (bdpMediaEntity.path.endsWith(".jpg")) {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append("");
                                    sb2.append(System.currentTimeMillis());
                                    sb2.append(".jpg");
                                    File file3 = new File(currentContextTempDir, StringBuilderCache.release(sb2));
                                    ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, file3.toString());
                                    arrayList.add(file3.toString());
                                } else if (bdpMediaEntity.path.endsWith(".jpeg")) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("");
                                    sb3.append(System.currentTimeMillis());
                                    sb3.append(".jpeg");
                                    File file4 = new File(currentContextTempDir, StringBuilderCache.release(sb3));
                                    ImageUtil.compressImage(file, 640, 480, Bitmap.CompressFormat.PNG, 75, file4.toString());
                                    arrayList.add(file4.toString());
                                } else {
                                    int iLastIndexOf = file.getName().lastIndexOf(".");
                                    if (iLastIndexOf <= 0) {
                                        strSubstring = "";
                                    } else {
                                        strSubstring = file.getName().substring(iLastIndexOf);
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("");
                                    sb4.append(System.currentTimeMillis());
                                    sb4.append(strSubstring);
                                    File file5 = new File(currentContextTempDir, StringBuilderCache.release(sb4));
                                    IOUtils.copyFile(file, file5, false);
                                    arrayList.add(file5.toString());
                                    i = 0;
                                    c = 1;
                                }
                                c = 1;
                                i = 0;
                            }
                        }
                        JSONArray jSONArray = new JSONArray();
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            jSONArray.put(pathService.toSchemePath((String) it.next()));
                        }
                        c492630JDm.LIZ(true, "chooseImage:ok", i2, i, jSONArray);
                        return;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.se.fee2.ent.rep4", "hmedliressy", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                RunnableC492650JDo runnableC492650JDo2 = this.LIZ;
                runnableC492650JDo2.e.LIZ(false, "chooseImage:fail cancel", runnableC492650JDo2.d, 10502, null);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.media.ImageService.ResultCallback
            public final void onFailed(int i, String str) throws JSONException {
                if (i == 7) {
                    BdpLogger.e("tma_ReportWebViewJsBridge", "onCancel");
                    RunnableC492650JDo runnableC492650JDo = this.LIZ;
                    runnableC492650JDo.e.LIZ(false, "chooseImage:fail cancel", runnableC492650JDo.d, 10502, null);
                } else {
                    if (i == 10) {
                        RunnableC492650JDo runnableC492650JDo2 = this.LIZ;
                        runnableC492650JDo2.e.LIZ(false, "chooseImage:fail system auth deny", runnableC492650JDo2.d, 10200, null);
                        return;
                    }
                    BdpLogger.e("tma_ReportWebViewJsBridge", "onFail", str);
                    C492630JDm c492630JDm = this.LIZ.e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("chooseImage:internal error, cause: ");
                    sb.append(i);
                    sb.append(", errMsg = ");
                    sb.append(str);
                    c492630JDm.LIZ(false, StringBuilderCache.release(sb), this.LIZ.d, 10401, null);
                }
            }
        });
    }

    public RunnableC492650JDo(int i, int i2, C492630JDm c492630JDm, boolean z, boolean z2) {
        this.e = c492630JDm;
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
    }
}
