package X;

import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.linkbase.api.LoadDurationItemId;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PuQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C664030PuQ implements InterfaceC667920Q1r {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;

    @Override // X.InterfaceC667920Q1r
    public final void LIZ(C0Q4C c0q4c) {
        if (c0q4c == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (KtExtFunsKt.parseLong(c0q4c.LIZJ()) <= jCurrentTimeMillis) {
            jCurrentTimeMillis = KtExtFunsKt.parseLong(c0q4c.LIZJ());
        }
        String strLIZ = c0q4c.LIZ();
        if (Intrinsics.areEqual(strLIZ, LoadDurationItemId.JSB_RECEIVE_LAYOUT_INFO.getValue())) {
            this.LJFF = jCurrentTimeMillis;
        } else {
            if (!Intrinsics.areEqual(strLIZ, LoadDurationItemId.RENDER_LYNX_SWITCH_LAYOUT_END.getValue())) {
                return;
            }
            LIZIZ(jCurrentTimeMillis);
        }
    }

    public final void LIZIZ(long j) {
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        long j7 = this.LIZLLL;
        if (j7 <= 0) {
            return;
        }
        long j8 = this.LIZIZ;
        if (j8 > 0) {
            j6 = this.LIZJ - j8;
            j5 = j7 - j8;
            j2 = this.LJ - j8;
            j3 = this.LJFF - j8;
            j4 = j - j8;
        } else {
            j2 = this.LJ - j7;
            j3 = this.LJFF - j7;
            j4 = j - j7;
            j5 = 0;
            j6 = 0;
        }
        if (new SSettingKey<Long>() { // from class: X.0PuZ
        }.getValue().longValue() > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("切换接口回包到达：");
            sb.append(j6);
            sb.append(" \n到达switcher：");
            sb.append(j5);
            sb.append(" \n开始发送LayoutInfo：");
            sb.append(j2);
            sb.append(" \nLynx收到LayoutInfo：");
            sb.append(j3);
            sb.append(" \n 布局切换成功:");
            sb.append(j4);
            ToastUtil.centerToast(StringBuilderCache.release(sb));
        }
        this.LIZ = true;
        this.LIZIZ = 0L;
        this.LIZJ = 0L;
        this.LIZLLL = 0L;
        this.LJ = 0L;
        this.LJFF = 0L;
    }
}
