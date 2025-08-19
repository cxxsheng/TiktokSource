package Y;

import X.C0JE2;
import X.C492720JDv;
import X.C493010JEy;
import X.C493020JEz;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.ImageUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.media.BdpMediaEntity;
import com.bytedance.minigame.merge.appbase.media.BdpMediaService;
import com.bytedance.minigame.merge.appbase.media.chooser.data.BdpChooseMediaParam;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class ARunnableS36S0201000_11 implements Runnable {
    public final int $t;
    public int i2;
    public Object l0;
    public Object l1;

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS36S0201000_11 aRunnableS36S0201000_11) throws JSONException {
        C493020JEz c493020JEz = (C493020JEz) aRunnableS36S0201000_11.l0;
        c493020JEz.LIZ.d.LIZJ.LIZIZ(true, "chooseMedia:ok", aRunnableS36S0201000_11.i2, 0, (JSONArray) aRunnableS36S0201000_11.l1);
    }

    public static final void run$0(ARunnableS36S0201000_11 aRunnableS36S0201000_11) {
        C492720JDv c492720JDv = (C492720JDv) aRunnableS36S0201000_11.l0;
        BdpChooseMediaParam bdpChooseMediaParam = (BdpChooseMediaParam) aRunnableS36S0201000_11.l1;
        int i = aRunnableS36S0201000_11.i2;
        c492720JDv.getClass();
        ((BdpMediaService) BdpManager.getInst().getService(BdpMediaService.class)).chooseMedia(c492720JDv.LIZJ, c492720JDv.LIZLLL, bdpChooseMediaParam, PrivacyTokenUtil.INSTANCE.getPermitToken("pe.sto.feedback"), new C493010JEy(c492720JDv, bdpChooseMediaParam, i));
    }

    public static final void run$2(ARunnableS36S0201000_11 aRunnableS36S0201000_11) throws Throwable {
        String strSubstring;
        C0JE2 c0je2 = (C0JE2) aRunnableS36S0201000_11.l0;
        List<BdpMediaEntity> list = (List) aRunnableS36S0201000_11.l1;
        int i = aRunnableS36S0201000_11.i2;
        C492720JDv c492720JDv = c0je2.LIZIZ;
        c492720JDv.getClass();
        try {
            ArrayList arrayList = new ArrayList();
            PathService pathService = (PathService) c492720JDv.LIZLLL.getService(PathService.class);
            for (BdpMediaEntity bdpMediaEntity : list) {
                File file = new File(bdpMediaEntity.path);
                if (file.exists()) {
                    BdpLogger.d("tmg_ReportWebViewJsBridge", "media.path ", bdpMediaEntity.path);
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
                    }
                }
            }
            JSONArray jSONArray = new JSONArray();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(pathService.toSchemePath((String) it.next()));
            }
            c492720JDv.LIZ(true, "chooseImage:ok", i, 0, jSONArray);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.fee2.ent.rep4", "hmedliressy", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public ARunnableS36S0201000_11(Object obj, Object obj2, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.l1 = obj2;
        this.i2 = i;
    }
}
