package Y;

import X.C0LBI;
import X.C1747460vSv;
import X.C20553215Nv;
import X.InterfaceC1726040uuN;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS4S3200000_12;

/* loaded from: classes5.dex */
public class ACallableS1S2200000_12 implements Callable {
    public final int $t;
    public Object l2;
    public Object l3;
    public String s0;
    public String s1;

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

    public static final Object call$0(ACallableS1S2200000_12 aCallableS1S2200000_12) {
        String conversationId;
        String strLIZ = C1747460vSv.LIZ((Conversation) aCallableS1S2200000_12.l2);
        try {
            InterfaceC1726040uuN interfaceC1726040uuNLJIJJLI = C20553215Nv.LIZIZ.LJIJJLI();
            Conversation conversation = (Conversation) aCallableS1S2200000_12.l2;
            if (conversation != null) {
                conversationId = conversation.getConversationId();
            } else {
                conversationId = null;
            }
            interfaceC1726040uuNLJIJJLI.LJIIL(conversationId, new ALambdaS4S3200000_12(aCallableS1S2200000_12.s0, aCallableS1S2200000_12.s1, strLIZ, (String) aCallableS1S2200000_12.l2, (Conversation) aCallableS1S2200000_12.l3, (Map<String, String>) 1));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.str4.pet.uti.tr.PetElfWidgetMobUtils$mobStreakMonsterLongPressNew$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog2.LJFF(IMModuleTag.PETAI, e);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$1(ACallableS1S2200000_12 aCallableS1S2200000_12) {
        DownloadTask downloadTaskWith = BaseDownloader.with((Context) aCallableS1S2200000_12.l2);
        downloadTaskWith.url(aCallableS1S2200000_12.s0);
        downloadTaskWith.monitorScene("ug_coin_resource_downloader_lottie_file_manager");
        downloadTaskWith.setCacheLifeTimeMax(1209600L);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir((Context) aCallableS1S2200000_12.l2).getPath());
        sb.append(File.separator);
        sb.append("coin");
        downloadTaskWith.savePath(StringBuilderCache.release(sb));
        downloadTaskWith.retryCount(2);
        downloadTaskWith.name(aCallableS1S2200000_12.s1);
        downloadTaskWith.autoSetHashCodeForSameTask(true);
        downloadTaskWith.mainThreadListener((C0LBI) aCallableS1S2200000_12.l3);
        return Integer.valueOf(downloadTaskWith.download());
    }

    public ACallableS1S2200000_12(Object obj, Object obj2, String str, String str2, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj2;
    }
}
