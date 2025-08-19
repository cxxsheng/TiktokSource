package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ImIncentiveMessageTabIconAnimFreqConfig;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1855170yGe implements InterfaceC1855770yHc {
    public static volatile C1855170yGe LIZIZ;
    public final Keva LIZ;

    @Override // X.InterfaceC1855770yHc
    public final Pair<Long, Long> LIZLLL() {
        return new Pair<>(Long.valueOf(this.LIZ.getLong("mango_2025_start_time", 0L)), Long.valueOf(this.LIZ.getLong("mango_2025_end_time", 0L)));
    }

    @Override // X.InterfaceC1855770yHc
    public final C1855880yHn LJ() {
        String string = this.LIZ.getString("share_task_info", "");
        if (string != null && string.length() != 0) {
            return (C1855880yHn) C0K4F.LIZIZ(C1855880yHn.class, string);
        }
        return null;
    }

    @Override // X.InterfaceC1855770yHc
    public final long LJIIIZ() {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_entrance_continue_not_count");
        C0USH c0ush = ImIncentiveMessageTabIconAnimFreqConfig.LIZ;
        sb.append(ImIncentiveMessageTabIconAnimFreqConfig.LIZJ);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    @Override // X.InterfaceC1855770yHc
    public final long LJIIJJI() {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_entrance_show_lottie_anim_count");
        C0USH c0ush = ImIncentiveMessageTabIconAnimFreqConfig.LIZ;
        sb.append(ImIncentiveMessageTabIconAnimFreqConfig.LIZJ);
        return keva.getLong(StringBuilderCache.release(sb), 0L);
    }

    public final String LJIIL() {
        String string = this.LIZ.getString("cold_start_raw_string", "");
        if (string == null || string.length() == 0) {
            return null;
        }
        return string;
    }

    @Override // X.InterfaceC1855770yHc
    public final String LIZ() {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_entrance_show_freq_config");
        C0USH c0ush = ImIncentiveMessageTabIconAnimFreqConfig.LIZ;
        sb.append(ImIncentiveMessageTabIconAnimFreqConfig.LIZJ);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1855770yHc
    public final void LJI(C1855880yHn c1855880yHn) {
        String strLIZJ;
        if (c1855880yHn == null) {
            strLIZJ = null;
        } else {
            strLIZJ = C0K4F.LIZJ(c1855880yHn);
        }
        this.LIZ.storeString("share_task_info", strLIZJ);
    }

    public C1855170yGe(long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("im_incenvite_chat_activity_config_");
        sb.append(j);
        this.LIZ = Keva.getRepo(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1855770yHc
    public final String LIZIZ(long j) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_incentive_share_show");
        sb.append(j);
        String string = keva.getString(StringBuilderCache.release(sb), "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // X.InterfaceC1855770yHc
    public final void LIZJ(long j) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_entrance_show_lottie_anim_count");
        sb.append(ImIncentiveMessageTabIconAnimFreqConfig.LIZJ);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    @Override // X.InterfaceC1855770yHc
    public final void LJFF(String config) {
        Intrinsics.checkNotNullParameter(config, "config");
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_entrance_show_freq_config");
        C0USH c0ush = ImIncentiveMessageTabIconAnimFreqConfig.LIZ;
        sb.append(ImIncentiveMessageTabIconAnimFreqConfig.LIZJ);
        keva.storeString(StringBuilderCache.release(sb), config);
    }

    @Override // X.InterfaceC1855770yHc
    public final void LJII(long j) {
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("incentive_entrance_continue_not_count");
        sb.append(ImIncentiveMessageTabIconAnimFreqConfig.LIZJ);
        keva.storeLong(StringBuilderCache.release(sb), j);
    }

    @Override // X.InterfaceC1855770yHc
    public final C1855180yGf LJIIJ(boolean z) {
        String string = this.LIZ.getString(LJIILJJIL("activity_info_", z), "");
        if (string != null && string.length() != 0) {
            return (C1855180yGf) C0K4F.LIZIZ(C1855180yGf.class, string);
        }
        return null;
    }

    public final C1855750yHa LJIILIIL(boolean z) {
        String string = this.LIZ.getString(LJIILJJIL("self_quota_", z), "");
        if (string != null && string.length() != 0) {
            return (C1855750yHa) C0K4F.LIZIZ(C1855750yHa.class, string);
        }
        return null;
    }

    public static String LJIILJJIL(String str, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(z ? 1 : 0);
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1855770yHc
    public final void LJIIIIZZ(long j, String record) {
        Intrinsics.checkNotNullParameter(record, "record");
        Keva keva = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("feed_incentive_share_show");
        sb.append(j);
        keva.storeString(StringBuilderCache.release(sb), record);
    }

    public final void LJIILLIIL(boolean z, C1855750yHa c1855750yHa) {
        String strLIZJ;
        if (c1855750yHa == null) {
            strLIZJ = null;
        } else {
            strLIZJ = C0K4F.LIZJ(c1855750yHa);
        }
        this.LIZ.storeString(LJIILJJIL("self_quota_", z), strLIZJ);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(boolean r5, X.C1855180yGf r6, boolean r7) {
        /*
            r4 = this;
            boolean r0 = com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ABImIncentivePanelBtnInfoSetting.LIZ()
            r3 = 0
            if (r0 == 0) goto L49
            if (r7 != 0) goto L49
            if (r6 == 0) goto L47
            X.0xzG r2 = r6.LJFF()
        Lf:
            r0 = 0
            X.0yGf r1 = r4.LJIIJ(r0)
            if (r2 != 0) goto L44
            if (r6 == 0) goto L36
            if (r1 == 0) goto L42
            X.0xzG r0 = r1.LJFF()
        L1e:
            r6.LJIIJ(r0)
        L21:
            java.lang.String r0 = r6.LIZ()
            if (r0 != 0) goto L49
            if (r6 == 0) goto L36
            if (r1 == 0) goto L2f
            java.lang.String r3 = r1.LIZ()
        L2f:
            r6.LJIIIIZZ(r3)
        L32:
            java.lang.String r3 = X.C0K4F.LIZJ(r6)
        L36:
            com.bytedance.keva.Keva r1 = r4.LIZ
            java.lang.String r0 = "activity_info_"
            java.lang.String r0 = LJIILJJIL(r0, r5)
            r1.storeString(r0, r3)
            return
        L42:
            r0 = r3
            goto L1e
        L44:
            if (r6 == 0) goto L36
            goto L21
        L47:
            r2 = r3
            goto Lf
        L49:
            if (r6 != 0) goto L32
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1855170yGe.LJIILL(boolean, X.0yGf, boolean):void");
    }
}
