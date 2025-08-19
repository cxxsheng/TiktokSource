package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.store.setting.ECStoreSettings;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NxY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C615010NxY {
    public final String LIZ;
    public final int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final File LJ;
    public FileReader LJFF;
    public final LinkedList<String> LJI;

    public final void LIZ() {
        FileReader fileReader = this.LJFF;
        if (fileReader == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        try {
            BufferedReader bufferedReader = new BufferedReader(fileReader);
            for (String line = bufferedReader.readLine(); line != null; line = bufferedReader.readLine()) {
                arrayList.add(line);
            }
            bufferedReader.close();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.ut.ecf6", "readtstrli", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.LIZJ = arrayList.size();
        this.LJI.addAll(arrayList);
    }

    public final void LIZIZ() {
        Iterator<String> it = this.LJI.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        this.LIZJ = this.LJI.size();
        while (this.LIZJ > this.LIZIZ) {
            String next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            String str = this.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(next);
            sb.append(".js");
            File file = new File(str, StringBuilderCache.release(sb));
            if (file.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            }
            it.remove();
            this.LIZJ--;
        }
    }

    public C615010NxY(String filesDir) {
        Intrinsics.checkNotNullParameter(filesDir, "filesDir");
        this.LIZ = filesDir;
        Lazy lazy = ECStoreSettings.LIZ;
        Object shopSetting = 100;
        try {
            if (OptSettingManager.autoAnalysisChangedConfig()) {
                Object obj = ExperimentEntityUtiilKt.setting("ec_shop_isv_cache_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = OptSettingManager.getShopSetting("ec_shop_isv_cache_size", obj, shopSetting);
            } else {
                Object obj2 = ExperimentEntityUtiilKt.setting("ec_shop_isv_cache_size", Integer.class, shopSetting, Setting.INSTANCE.isSticky());
                if (obj2 == null) {
                    Intrinsics.throwNpe();
                }
                shopSetting = obj2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.sto.set.ecs1", "getsho3isvcac1siz", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LIZIZ = ((Number) shopSetting).intValue();
        File file = new File(this.LIZ);
        File file2 = new File(file, "lru_info");
        this.LJ = file2;
        this.LJI = new LinkedList<>();
        try {
            if (!file.exists()) {
                file.mkdir();
            }
            if (!file2.exists()) {
                file2.createNewFile();
            }
            this.LJFF = new FileReader(file2);
            LIZ();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.sto.ut.ecp7", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
