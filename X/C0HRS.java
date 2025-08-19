package X;

import com.monitor.cloudmessage.CloudMessageManager;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0HRS, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HRS extends AbstractC445230HRe implements C0HRP {
    public File LIZIZ;
    public volatile boolean LIZJ;

    @Override // X.AbstractC445230HRe
    public final String LJFF() {
        return "db";
    }

    @Override // X.C0HRP
    public final List<String> LIZIZ() {
        ArrayList arrayList = new ArrayList(1);
        File file = this.LIZIZ;
        if (file != null) {
            arrayList.add(file.getAbsolutePath());
        }
        return arrayList;
    }

    @Override // X.AbstractC445230HRe
    public final boolean LJI(C445400HRv c445400HRv) throws Throwable {
        JSONObject jSONObject = new JSONObject(c445400HRv.LIZ);
        if (AbstractC445230HRe.LJ(jSONObject, c445400HRv)) {
            return true;
        }
        if (this.LIZJ) {
            C0HRN c0hrn = new C0HRN(c445400HRv.LIZJ, null);
            c0hrn.LIZLLL = 0;
            c0hrn.LJ = "数据库文件正在处理中";
            C0HRM.LIZJ(c0hrn);
            return true;
        }
        this.LIZJ = true;
        try {
            String strOptString = jSONObject.optString("db_name", "");
            CloudMessageManager.getInstance().getClass();
            File fileLIZ = C0HRT.LIZ(CloudMessageManager.LJI, strOptString);
            this.LIZJ = false;
            if (fileLIZ != null) {
                this.LIZIZ = fileLIZ;
                C0HRO c0hro = new C0HRO(jSONObject.optString("fileContentType", "default_db_file_type"), c445400HRv.LIZJ, this, null);
                c0hro.LJIIJ = false;
                c0hro.LJIIL = true;
                C0HRM.LIZIZ(c0hro);
                return true;
            }
        } catch (Throwable unused) {
            this.LIZJ = false;
        }
        AbstractC445230HRe.LJIIIIZZ("Sqlite文件拷贝失败", c445400HRv);
        return true;
    }
}
