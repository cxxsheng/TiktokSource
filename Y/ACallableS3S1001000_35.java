package Y;

import X.C1775580wCH;
import X.C1775590wCI;
import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.utils.FileUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class ACallableS3S1001000_35 implements Callable {
    public final int $t;
    public int i1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$0(ACallableS3S1001000_35 aCallableS3S1001000_35) {
        return C1775580wCH.LIZ(aCallableS3S1001000_35.i1, aCallableS3S1001000_35.s0);
    }

    public static final Object call$1(ACallableS3S1001000_35 aCallableS3S1001000_35) throws IOException {
        File[] fileArrListFiles;
        String str = aCallableS3S1001000_35.s0;
        int i = aCallableS3S1001000_35.i1;
        File file = new File(str);
        JSONObject jSONObject = null;
        if (!file.exists() || file.isFile() || (fileArrListFiles = file.listFiles()) == null) {
            return null;
        }
        if (fileArrListFiles.length == 1) {
            try {
                FileUtil.unZipFolder(fileArrListFiles[0].getPath(), str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.loc45", "trloloclotim", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        HashMap<String, Bitmap> map = new HashMap<>();
        String string = "";
        boolean z = false;
        for (File file2 : fileArrListFiles) {
            String name = file2.getName();
            if (file2.isDirectory()) {
                for (File file3 : file2.listFiles()) {
                    String name2 = file3.getName();
                    if (name2.contains(".png")) {
                        map.put(name2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file3.getAbsolutePath()));
                    }
                }
            } else if (name.contains(".json") && !z) {
                try {
                    FileInputStream fileInputStream = new FileInputStream(file2);
                    BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(fileInputStream));
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            break;
                        }
                        sb.append(line);
                    }
                    bufferedReader.close();
                    fileInputStream.close();
                    string = sb.toString();
                    jSONObject = new JSONObject(sb.toString());
                    z = true;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.ut.loc45", "trloloclotim", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
        C1775590wCI c1775590wCI = new C1775590wCI();
        c1775590wCI.LIZ = i;
        c1775590wCI.LIZIZ = str;
        c1775590wCI.LIZJ = jSONObject;
        c1775590wCI.LIZLLL = string;
        c1775590wCI.LJ = map;
        return c1775590wCI;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ACallableS3S1001000_35(java.lang.String r3, int r4) {
        /*
            r2 = this;
            r2.$t = r4
            if (r4 == 0) goto Le
            r1 = r2
            r1.s0 = r3
            r0 = 7
            r1.i1 = r0
        La:
            r1.<init>()
            return
        Le:
            r1 = r2
            r1.s0 = r3
            r0 = 5
            r1.i1 = r0
            goto La
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS3S1001000_35.<init>(java.lang.String, int):void");
    }
}
