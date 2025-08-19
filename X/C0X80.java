package X;

import android.graphics.RectF;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuExtraStruct;
import com.ss.android.ugc.aweme.feed.danmaku.model.DanmakuStruct;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X80, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X80 implements InterfaceC830620WbR {
    public C0XAQ LIZ;
    public String LIZIZ = "";
    public String LIZJ = "";

    @Override // X.InterfaceC830620WbR
    public final String getDebugInfo() {
        return "";
    }

    @Override // X.InterfaceC830620WbR
    public final String getAwemeId() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC830620WbR
    public final String getEnterFrom() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC830620WbR
    public final boolean LIZIZ() {
        DanmakuStruct danmakuStruct;
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null && (danmakuStruct = c0xaq.LIZJ) != null) {
            return danmakuStruct.getShowDigg();
        }
        return false;
    }

    @Override // X.InterfaceC830620WbR
    public final String LIZLLL() {
        DanmakuStruct danmakuStruct;
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null && (danmakuStruct = c0xaq.LIZJ) != null) {
            return danmakuStruct.getDanmaKuId();
        }
        return null;
    }

    @Override // X.InterfaceC830620WbR
    public final RectF LJ() {
        RectF rectF = new RectF();
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null) {
            IDanmakuItem.DefaultImpls.capture$default(c0xaq, rectF, 0, 2, null);
        }
        return rectF;
    }

    @Override // X.InterfaceC830620WbR
    public final String LJFF() {
        DanmakuStruct danmakuStruct;
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null && (danmakuStruct = c0xaq.LIZJ) != null) {
            return danmakuStruct.getUserId();
        }
        return null;
    }

    @Override // X.InterfaceC830620WbR
    public final String getText() {
        DanmakuStruct danmakuStruct;
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null && (danmakuStruct = c0xaq.LIZJ) != null) {
            return danmakuStruct.getText();
        }
        return null;
    }

    @Override // X.InterfaceC830620WbR
    public final boolean isAd() {
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq == null || !c0xaq.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC830620WbR
    public final boolean isDigg() {
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null) {
            return c0xaq.LJIILJJIL;
        }
        return false;
    }

    @Override // X.InterfaceC830620WbR
    public final boolean LIZJ() {
        String userId;
        DanmakuStruct danmakuStruct;
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null && (danmakuStruct = c0xaq.LIZJ) != null) {
            userId = danmakuStruct.getUserId();
        } else {
            userId = null;
        }
        return Intrinsics.areEqual(userId, AccountProxyService.userService().getCurUserId());
    }

    @Override // X.InterfaceC830620WbR
    public final String getSearchSchema() {
        DanmakuStruct danmakuStruct;
        DanmakuExtraStruct extra;
        C0XAQ c0xaq = this.LIZ;
        if (c0xaq != null && (danmakuStruct = c0xaq.LIZJ) != null && (extra = danmakuStruct.getExtra()) != null) {
            return extra.getBubbleSearchSchema();
        }
        return null;
    }

    @Override // X.InterfaceC830620WbR
    public final long LIZ() {
        long diggCount;
        DanmakuStruct danmakuStruct;
        DanmakuStruct danmakuStruct2;
        DanmakuStruct danmakuStruct3;
        C0XAQ c0xaq = this.LIZ;
        long j = 0;
        if (c0xaq != null && (danmakuStruct3 = c0xaq.LIZJ) != null) {
            diggCount = danmakuStruct3.getDiggCount();
        } else {
            diggCount = 0;
        }
        C0XAQ c0xaq2 = this.LIZ;
        if (c0xaq2 == null || !c0xaq2.LJIILJJIL || ((danmakuStruct2 = c0xaq2.LIZJ) != null && danmakuStruct2.getDiggType() == 1)) {
            C0XAQ c0xaq3 = this.LIZ;
            if (c0xaq3 != null && (!c0xaq3.LJIILJJIL) && ((danmakuStruct = c0xaq3.LIZJ) == null || danmakuStruct.getDiggType() != 0)) {
                j = -1;
            }
        } else {
            j = 1;
        }
        return diggCount + j;
    }
}
