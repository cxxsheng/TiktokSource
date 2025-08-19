package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ras, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598630ras extends AbstractC1599010rbU<InterfaceC1594020rTR> {
    public final InterfaceC1599000rbT<InterfaceC1594020rTR> LIZJ;
    public final Deque<InterfaceC1594020rTR> LIZLLL;
    public boolean LJ;
    public boolean LJFF;

    @Override // X.AbstractC1599010rbU
    public final InterfaceC1599000rbT<InterfaceC1594020rTR> LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1599010rbU
    public final Queue<InterfaceC1594020rTR> LJII() {
        return this.LIZLLL;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rTR, java.lang.Object] */
    @Override // X.AbstractC1599010rbU
    public final InterfaceC1594020rTR LJIIIZ() {
        return ((LinkedList) this.LIZLLL).pollFirst();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598630ras(C1598450raa danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = danmakuReceiver;
        this.LIZLLL = new LinkedList();
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(InterfaceC1594020rTR danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (((LinkedList) this.LIZLLL).size() >= 20) {
            ((LinkedList) this.LIZLLL).removeFirst();
        }
        ((LinkedList) this.LIZLLL).add(danmaku);
        LJIIJ();
    }

    @Override // X.AbstractC1599010rbU
    public final void LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR, final InterfaceC1598320raN<InterfaceC1594020rTR> notifier) {
        IImageModel avatarThumb;
        IAuthenticationInfo authenticationInfo;
        IImageModel authenticationBadge;
        IAuthenticationInfo authenticationInfo2;
        final InterfaceC1594020rTR data = interfaceC1594020rTR;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        IBaseUser userInfo = data.getUserInfo();
        String customVerify = null;
        if (userInfo != null && (avatarThumb = userInfo.getAvatarThumb()) != null) {
            IBaseUser userInfo2 = data.getUserInfo();
            if (userInfo2 != null && (authenticationInfo2 = userInfo2.getAuthenticationInfo()) != null) {
                customVerify = authenticationInfo2.getCustomVerify();
            }
            if (!TextUtils.isEmpty(customVerify)) {
                IBaseUser userInfo3 = data.getUserInfo();
                if (userInfo3 != null && (authenticationInfo = userInfo3.getAuthenticationInfo()) != null && (authenticationBadge = authenticationInfo.getAuthenticationBadge()) != null) {
                    ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(authenticationBadge, new InterfaceC915670ZpK() { // from class: X.0rat
                        @Override // X.InterfaceC915670ZpK
                        public final void LIZ(Bitmap bitmap) {
                            Bitmap bitmapLIZJ;
                            C1594040rTT c1594040rTT;
                            if (bitmap != null && !bitmap.isRecycled() && (bitmapLIZJ = BitmapTranslateUtils.LIZJ(bitmap)) != null && !bitmapLIZJ.isRecycled()) {
                                InterfaceC1594020rTR interfaceC1594020rTR2 = data;
                                if ((interfaceC1594020rTR2 instanceof C1594040rTT) && (c1594040rTT = (C1594040rTT) interfaceC1594020rTR2) != null) {
                                    c1594040rTT.c = bitmapLIZJ;
                                }
                                C1598630ras c1598630ras = this;
                                c1598630ras.LJFF = true;
                                if (c1598630ras.LJ) {
                                    notifier.LIZ(interfaceC1594020rTR2);
                                }
                            }
                        }
                    });
                }
            } else {
                this.LJFF = true;
            }
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(avatarThumb, new InterfaceC915670ZpK() { // from class: X.0rau
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Bitmap bitmapLIZJ;
                    C1594040rTT c1594040rTT;
                    if (bitmap != null && !bitmap.isRecycled() && (bitmapLIZJ = BitmapTranslateUtils.LIZJ(bitmap)) != null && !bitmapLIZJ.isRecycled()) {
                        InterfaceC1594020rTR interfaceC1594020rTR2 = data;
                        if ((interfaceC1594020rTR2 instanceof C1594040rTT) && (c1594040rTT = (C1594040rTT) interfaceC1594020rTR2) != null) {
                            c1594040rTT.b = bitmapLIZJ;
                        }
                        C1598630ras c1598630ras = this;
                        c1598630ras.LJ = true;
                        if (c1598630ras.LJFF) {
                            notifier.LIZ(interfaceC1594020rTR2);
                        }
                    }
                }
            });
            return;
        }
        notifier.LIZ(data);
    }
}
