package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.AnchorInfo;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.music.model.Music;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v5P, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1732880v5P extends AbstractC1718440ui7 {
    public Message LJIIJ;
    public final int LJIIJJI;
    public Aweme LJIIL;
    public String LJIILIIL;
    public Integer LJIILJJIL;
    public String LJIILL;
    public boolean LJIILLIIL;
    public String LJIIZILJ;
    public C1732900v5R LJIJ;

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJ() {
        return R.drawable.__res_0x7f08283f;
    }

    @Override // X.AbstractC1718440ui7, X.AbstractC1722200uoB
    public final int LJFF() {
        return R.string.__res_0x7f1142fa;
    }

    @Override // X.AbstractC1718440ui7
    public int LJIIJ() {
        return R.drawable.im_selector_camera_btn;
    }

    @Override // X.AbstractC1718440ui7
    public void LJIILJJIL() {
    }

    @Override // X.AbstractC1722200uoB
    public final int LIZLLL() {
        return this.LJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1732880v5P(InputPanelParams params) {
        super(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIJJI = 3;
        this.LJIILL = "from_chat";
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1732880v5P(InputPanelParams params, Aweme aweme) {
        this(params);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJIIL = aweme;
        this.LJIILJJIL = 1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:263:0x05ad  */
    /* JADX WARN: Removed duplicated region for block: B:273:0x05f5 A[PHI: r4
      0x05f5: PHI (r4v42 com.ss.android.ugc.aweme.im.service.model.IMUser) = (r4v41 com.ss.android.ugc.aweme.im.service.model.IMUser), (r4v48 com.ss.android.ugc.aweme.im.service.model.IMUser) binds: [B:271:0x05ee, B:259:0x0592] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [boolean, int] */
    @Override // X.AbstractC1722200uoB
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJII(android.content.Context r57, androidx.fragment.app.Fragment r58) {
        /*
            Method dump skipped, instructions count: 1769
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1732880v5P.LJII(android.content.Context, androidx.fragment.app.Fragment):boolean");
    }

    public final void LJIILL(Integer num, String str, String str2) {
        Long longOrNull;
        Aweme aweme = new Aweme();
        AnchorInfo anchorInfo = new AnchorInfo();
        anchorInfo.setId(str);
        aweme.setAnchorInfo(anchorInfo);
        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
            long jLongValue = longOrNull.longValue();
            if (jLongValue > 0) {
                Music music = new Music();
                music.setId(jLongValue);
                aweme.setMusic(music);
            }
        }
        this.LJIIL = aweme;
        if (num != null) {
            this.LJIILJJIL = Integer.valueOf(num.intValue());
        }
    }
}
