package Y;

import X.C2320621Flp;
import X.InterfaceC1746370vRA;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.business.chat.root.strategy.StrategyConfigManager;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes29.dex */
public class ACallableS2S3100000_34 implements Callable {
    public final int $t;
    public Object l3;
    public String s0;
    public String s1;
    public String s2;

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

    public static final Object call$1(ACallableS2S3100000_34 aCallableS2S3100000_34) {
        List<IBusinessData> list = (List) aCallableS2S3100000_34.l3;
        if (list != null) {
            String str = aCallableS2S3100000_34.s0;
            String str2 = aCallableS2S3100000_34.s1;
            String str3 = aCallableS2S3100000_34.s2;
            for (IBusinessData iBusinessData : list) {
                StrategyConfigManager strategyConfigManager = StrategyConfigManager.a;
                StrategyConfigManager.LJJ(str, str2, iBusinessData.getConfigName(), str3);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$0(ACallableS2S3100000_34 aCallableS2S3100000_34) throws InterruptedException {
        C2320621Flp c2320621Flp = new C2320621Flp();
        final String str = aCallableS2S3100000_34.s0;
        final String str2 = aCallableS2S3100000_34.s1;
        final Function2 function2 = (Function2) aCallableS2S3100000_34.l3;
        c2320621Flp.LIZ = new InterfaceC1746370vRA() { // from class: X.0IFL
            @Override // X.InterfaceC1746370vRA
            public final void LIZIZ(double d) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downLoader onProgress ");
                sb.append(d);
                IMLog.i(StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC1746370vRA
            public final void LIZJ(C558620Lon c558620Lon) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("error ");
                sb.append(c558620Lon);
                IMLog.i(StringBuilderCache.release(sb));
                function2.invoke(Boolean.FALSE, "");
            }

            @Override // X.InterfaceC1746370vRA
            public final void onSuccess(String str3, UrlModel urlModel) {
                IMLog.i("downLoader success");
                try {
                    File file = new File(str + '/' + C1900090zR6.LJIL(str3, str));
                    File file2 = new File(str + '/' + str2);
                    if (file.isDirectory()) {
                        file.renameTo(file2);
                    }
                    function2.invoke(Boolean.TRUE, str + '/' + str2);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.dy.LocalAlphaPlayerUtils$downloadWithUrl$1$1", "osu", "java/lang/Exception", ProfileManager.VERSION);
                    IMLog.i("the exception " + e);
                }
            }
        };
        UrlModel urlModel = new UrlModel();
        ArrayList arrayList = new ArrayList();
        arrayList.add(aCallableS2S3100000_34.s2);
        urlModel.setUrlList(arrayList);
        String str3 = aCallableS2S3100000_34.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aCallableS2S3100000_34.s1);
        sb.append(".zip");
        c2320621Flp.LIZ(600000L, str3, StringBuilderCache.release(sb), urlModel);
        return Unit.INSTANCE;
    }

    public ACallableS2S3100000_34(String str, String str2, String str3, Object obj, int i) {
        this.$t = i;
        this.s0 = str;
        this.s1 = str2;
        this.l3 = obj;
        this.s2 = str3;
    }
}
