package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.149l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C202610149l extends C0O4A {
    public String LJ;
    public Integer LJFF;
    public Integer LJI;
    public String LJII;
    public Integer LJIIIIZZ;
    public String LJIIIZ;

    @Override // X.C0O4A
    public final void LJ() {
        String str;
        int iIntValue;
        LIZIZ("kol_video_id", this.LJ);
        LIZIZ("kol_author_id", this.LJII);
        Integer num = this.LJFF;
        if (num != null && num.intValue() == 68) {
            str = "tuwen";
        } else {
            str = UGCMonitor.TYPE_VIDEO;
        }
        LIZIZ("kol_video_type", str);
        LIZIZ("kol_video_rank", String.valueOf(this.LJI));
        LIZIZ("kol_all_video_cnt", null);
        String str2 = this.LJIIIZ;
        if (str2 == null) {
            str2 = "";
        }
        LIZIZ("kol_video_source_page", str2);
        Integer num2 = this.LJIIIIZZ;
        if (num2 != null) {
            iIntValue = num2.intValue();
        } else {
            iIntValue = -1;
        }
        LIZIZ("is_pioneer_test_video", String.valueOf(iIntValue));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C202610149l(String eventName) {
        super(eventName);
        Intrinsics.checkNotNullParameter(eventName, "eventName");
    }
}
