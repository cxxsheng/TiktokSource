package Y;

import X.C483820IrR;
import X.C485620IuL;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import java.io.File;
import java.io.IOException;

/* loaded from: classes4.dex */
public class ARunnableS15S2000000_11 implements Runnable {
    public final int $t;
    public String s0;
    public String s1;

    @Override // java.lang.Runnable
    public final void run() throws IOException {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS15S2000000_11 aRunnableS15S2000000_11) {
        ((MainInnerIpcProvider) C485620IuL.LJFF(MainInnerIpcProvider.class)).logEventV3Async(aRunnableS15S2000000_11.s0, aRunnableS15S2000000_11.s1);
    }

    public static final void run$0(ARunnableS15S2000000_11 aRunnableS15S2000000_11) throws IOException {
        String str = aRunnableS15S2000000_11.s0;
        String str2 = aRunnableS15S2000000_11.s1;
        MainInnerIpcProvider mainInnerIpcProviderLIZIZ = C483820IrR.LIZIZ();
        if (str.length() < 16384) {
            mainInnerIpcProviderLIZIZ.sendToRemoteDevTool(str2, str, null);
            return;
        }
        try {
            File fileCreateTempFile = File.createTempFile("remote_dev_tool", String.valueOf(System.currentTimeMillis()));
            IOUtils.writeStringToFile(fileCreateTempFile.getAbsolutePath(), str, "utf-8");
            mainInnerIpcProviderLIZIZ.sendToRemoteDevTool(str2, null, fileCreateTempFile.getAbsolutePath());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pro3.br.inn2", "lam38trem1dev1too5", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("InnerHostProcessBridge", e);
        }
    }

    public ARunnableS15S2000000_11(String str, String str2, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
    }
}
