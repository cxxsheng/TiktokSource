package X;

import android.graphics.RectF;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X7z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C847920X7z implements InterfaceC830620WbR {
    public final C0XAQ LIZ;
    public final DanmakuStruct LIZIZ;

    @Override // X.InterfaceC830620WbR
    public final String getAwemeId() {
        return null;
    }

    @Override // X.InterfaceC830620WbR
    public final String getDebugInfo() {
        return "";
    }

    @Override // X.InterfaceC830620WbR
    public final String getEnterFrom() {
        return null;
    }

    @Override // X.InterfaceC830620WbR
    public final boolean LIZIZ() {
        return this.LIZIZ.getShowDigg();
    }

    @Override // X.InterfaceC830620WbR
    public final String LIZLLL() {
        return this.LIZIZ.getDanmaKuId();
    }

    @Override // X.InterfaceC830620WbR
    public final String LJFF() {
        return this.LIZIZ.getUserId();
    }

    @Override // X.InterfaceC830620WbR
    public final String getText() {
        return this.LIZIZ.getText();
    }

    @Override // X.InterfaceC830620WbR
    public final boolean isAd() {
        return this.LIZIZ.isAd();
    }

    @Override // X.InterfaceC830620WbR
    public final boolean isDigg() {
        return this.LIZ.LJIILJJIL;
    }

    @Override // X.InterfaceC830620WbR
    public final RectF LJ() {
        RectF rectF = new RectF();
        IDanmakuItem.DefaultImpls.capture$default(this.LIZ, rectF, 0, 2, null);
        return rectF;
    }

    @Override // X.InterfaceC830620WbR
    public final String getSearchSchema() {
        DanmakuExtraStruct extra = this.LIZIZ.getExtra();
        if (extra != null) {
            return extra.getBubbleSearchSchema();
        }
        return null;
    }

    @Override // X.InterfaceC830620WbR
    public final boolean LIZJ() {
        return Intrinsics.areEqual(this.LIZIZ.getUserId(), AccountProxyService.userService().getCurUserId());
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    @Override // X.InterfaceC830620WbR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZ() {
        /*
            r4 = this;
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = r4.LIZIZ
            long r2 = r0.getDiggCount()
            X.0XAQ r1 = r4.LIZ
            boolean r0 = r1.LJIILJJIL
            if (r0 == 0) goto L18
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = r1.LIZJ
            int r1 = r0.getDiggType()
            r0 = 1
            if (r1 == r0) goto L18
        L15:
            long r0 = (long) r0
            long r2 = r2 + r0
            return r2
        L18:
            X.0XAQ r1 = r4.LIZ
            boolean r0 = r1.LJIILJJIL
            if (r0 != 0) goto L28
            com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct r0 = r1.LIZJ
            int r0 = r0.getDiggType()
            if (r0 == 0) goto L28
            r0 = -1
            goto L15
        L28:
            r0 = 0
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C847920X7z.LIZ():long");
    }

    public C847920X7z(C0XAQ danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        this.LIZ = danmaku;
        this.LIZIZ = danmaku.LIZJ;
    }
}
