package X;

import com.bytedance.android.live.liveinteract.plantform.commonwindow.audio.wm.VoiceCommonMultiLinkWindowManager;
import com.ss.android.ugc.aweme.R;
import java.util.List;

/* renamed from: X.0CD2, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CD2 extends AbstractC313690CBg {
    public C0CD2() {
        this(0, 0, 0, null, 31);
    }

    public C0CD2(int i, int i2, int i3, List list, int i4) {
        super((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 1 : i3, 0, R.id.bp1, "MultiLinkVoiceCommonWindow", VoiceCommonMultiLinkWindowManager.class, (i4 & 16) != 0 ? null : list);
    }
}
