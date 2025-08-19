package X;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* renamed from: X.12Cg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public class C19758712Cg implements C12EI, InterfaceC690502g0 {
    public final C19758212Cb LIZ = new SettingKey<C19758212Cb>() { // from class: X.12Ca
        {
            new C19758212Cb(true, CollectionsKt__CollectionsJVMKt.listOf("PEUM00"), new ArrayList());
            new C19758212Cb(true, CollectionsKt__CollectionsJVMKt.listOf("PEUM00"), new ArrayList());
        }
    }.getValue();
    public final String LIZIZ = "dynamic_fold_screen_checker";

    @Override // X.C12EI
    public boolean isFoldScreen() {
        if (!this.LIZ.LIZIZ()) {
            return false;
        }
        return this.LIZ.LIZJ().contains(Build.MODEL);
    }

    @Override // X.InterfaceC690502g0
    public final boolean LIZIZ(Context context) {
        if (!this.LIZ.LIZIZ()) {
            return false;
        }
        return this.LIZ.LIZ().contains(Build.MODEL);
    }

    @Override // X.C12EI
    public int LIZ(Configuration configuration) {
        if (configuration == null || !isFoldScreen()) {
            return -1;
        }
        ALogger.d(this.LIZIZ, new InterfaceC212618182j() { // from class: X.12Ch
            @Override // X.InterfaceC212618182j
            public final String generate() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(Build.MODEL);
                sb.append(" is fold screen!");
                return StringBuilderCache.release(sb);
            }
        });
        float f = (configuration.screenHeightDp * 1.0f) / configuration.screenWidthDp;
        if (f >= 0.75f && f <= 1.5f) {
            return 0;
        }
        return 1;
    }
}
