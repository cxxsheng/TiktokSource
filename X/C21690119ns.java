package X;

import com.alibaba.a.a.a;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.baichuan.nb_trade.model.ConfigDO;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19ns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21690119ns implements InterfaceC21690219nt {
    public final /* synthetic */ C21690019nr LIZ;

    public C21690119ns(C21690019nr c21690019nr) {
        this.LIZ = c21690019nr;
    }

    public final void LIZIZ(ConfigDO configDO) {
        this.LIZ.LIZIZ = configDO;
        C21691019o1 c21691019o1LIZ = C21691019o1.LIZ();
        ConfigDO configDO2 = this.LIZ.LIZIZ;
        c21691019o1LIZ.getClass();
        C21691019o1.LIZJ(configDO2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("初始化更新数据： config = ");
        sb.append(this.LIZ.LIZIZ.toString());
        StringBuilderCache.release(sb);
        int i = C1278940jHF.LIZ;
        C21689719no c21689719noLIZIZ = C21689719no.LIZIZ();
        if (c21689719noLIZIZ != null) {
            int utUpload = this.LIZ.LIZIZ.getUtUpload();
            if (c21689719noLIZIZ.LIZ) {
                a.a(utUpload);
                a.C0010a.a(utUpload);
            }
        }
        try {
            boolean z = true;
            if (this.LIZ.LIZIZ.getUploadSwitch() != 1) {
                z = false;
            }
            SecurityGuardManager.getInstance(C21690519nw.LJ).setReportSwitch(z);
        } catch (SecException e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("开启report失败: ");
            sb2.append(e.getMessage());
            StringBuilderCache.release(sb2);
        }
    }

    public final void LIZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("请求配置信息失败: code = ");
        sb.append(str);
        sb.append(", msg = ");
        sb.append(str2);
        StringBuilderCache.release(sb);
        int i = C1278940jHF.LIZ;
    }
}
