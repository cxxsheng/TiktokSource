package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.AddictionBlockStrategy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kGl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317080kGl {
    public static final Keva LJIIIIZZ = Keva.getRepo("teen_use_time_record_database");
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public int LJ;
    public int LJFF;
    public Boolean LJI;
    public AddictionBlockStrategy LJII;

    public final Boolean LIZIZ() {
        Boolean bool = this.LJI;
        if (bool == null) {
            Boolean boolValueOf = Boolean.valueOf(LJIIIIZZ.getBoolean(this.LIZJ, false));
            this.LJI = boolValueOf;
            return boolValueOf;
        }
        return bool;
    }

    public final AddictionBlockStrategy LIZ() {
        AddictionBlockStrategy addictionBlockStrategy = this.LJII;
        if (addictionBlockStrategy == null) {
            C689502fq.LIZ.getClass();
            AddictionBlockStrategy addictionBlockStrategy2 = C689502fq.LIZIZ;
            if (addictionBlockStrategy2 == null) {
                String string = LJIIIIZZ.getString(this.LIZLLL, "");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        LIZJ((AddictionBlockStrategy) new Gson().fromJson(string, AddictionBlockStrategy.class));
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.ant.rem1.imp1.per2.tee62", "loca", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    return LIZ();
                }
                return null;
            }
            return addictionBlockStrategy2;
        }
        return addictionBlockStrategy;
    }

    public final void LIZJ(AddictionBlockStrategy addictionBlockStrategy) {
        this.LJII = addictionBlockStrategy;
        if (addictionBlockStrategy == null) {
            LJIIIIZZ.storeString(this.LIZLLL, "");
            C689502fq.LIZ.getClass();
            C689502fq.LIZIZ = null;
        } else {
            LJIIIIZZ.storeString(this.LIZLLL, GsonProtectorUtils.toJson(new Gson(), addictionBlockStrategy));
            C689502fq.LIZ.getClass();
            C689502fq.LIZIZ = addictionBlockStrategy;
        }
    }

    public C1317080kGl(String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("key_accumulate_time_total_");
        sb.append(tag);
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("key_record_frequency_");
        sb2.append(tag);
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("key_time_record_on_");
        sb3.append(tag);
        this.LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("key_addiction_block_strategy_");
        sb4.append(tag);
        this.LIZLLL = StringBuilderCache.release(sb4);
        this.LJFF = 30;
    }
}
