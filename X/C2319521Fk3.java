package X;

import android.text.TextUtils;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mira.plugin.Plugin;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fk3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319521Fk3 {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public final C2319501Fk1 LJFF;
    public int LJI;
    public int LJII;

    public C2319521Fk3(Plugin plugin) {
        Integer num;
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        String mPackageName = plugin.a;
        Intrinsics.checkNotNullExpressionValue(mPackageName, "mPackageName");
        this.LIZ = plugin.c;
        int i = -1;
        this.LIZIZ = -1;
        this.LIZJ = -1;
        this.LJFF = new C2319501Fk1(plugin);
        if (this.LIZ == -1 && LocalTest.get().isPluginBoeMode() && (num = (Integer) plugin.LJJIFFI("targetVersionCode")) != null) {
            this.LIZ = num.intValue();
        }
        String str = plugin.a;
        Keva keva = C459580HtR.LIZ;
        if (!TextUtils.isEmpty(str)) {
            Keva keva2 = C459580HtR.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PREVIOUS_VERSION_");
            sb.append(str);
            i = keva2.getInt(StringBuilderCache.release(sb), -1);
        }
        this.LIZJ = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(int r5) {
        /*
            r4 = this;
            r3 = 11000(0x2af8, float:1.5414E-41)
            if (r5 <= r3) goto Lc
            r0 = 12999(0x32c7, float:1.8215E-41)
            if (r5 > r0) goto Lc
            r0 = 3
        L9:
            r4.LJII = r0
            return
        Lc:
            r2 = 21000(0x5208, float:2.9427E-41)
            if (r5 <= r2) goto L16
            r0 = 22999(0x59d7, float:3.2228E-41)
            if (r5 > r0) goto L16
            r0 = 6
            goto L9
        L16:
            r1 = 31000(0x7918, float:4.344E-41)
            if (r5 <= r1) goto L22
            r0 = 32999(0x80e7, float:4.6241E-41)
            if (r5 > r0) goto L42
            r0 = 9
            goto L9
        L22:
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r5 != r0) goto L28
            r0 = 2
            goto L9
        L28:
            if (r5 != r3) goto L2c
            r0 = 4
            goto L9
        L2c:
            r0 = 20000(0x4e20, float:2.8026E-41)
            if (r5 != r0) goto L32
            r0 = 5
            goto L9
        L32:
            if (r5 != r2) goto L36
            r0 = 7
            goto L9
        L36:
            r0 = 30000(0x7530, float:4.2039E-41)
            if (r5 != r0) goto L3d
            r0 = 8
            goto L9
        L3d:
            if (r5 != r1) goto L42
            r0 = 10
            goto L9
        L42:
            int r0 = r4.LJII
            goto L9
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2319521Fk3.LIZ(int):void");
    }
}
