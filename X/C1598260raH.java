package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1598260raH extends AbstractC1599010rbU<InterfaceC1594020rTR> {
    public final InterfaceC1599000rbT<InterfaceC1594020rTR> LIZJ;
    public final Deque<InterfaceC1594020rTR> LIZLLL;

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
    public C1598260raH(InterfaceC1599000rbT<InterfaceC1594020rTR> danmakuReceiver) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = danmakuReceiver;
        this.LIZLLL = new LinkedList();
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(InterfaceC1594020rTR danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        if (((LinkedList) this.LIZLLL).size() >= 100) {
            ((LinkedList) this.LIZLLL).removeFirst();
        }
        ((LinkedList) this.LIZLLL).add(danmaku);
        LJIIJ();
    }

    @Override // X.AbstractC1599010rbU
    public final void LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR, final InterfaceC1598320raN<InterfaceC1594020rTR> notifier) {
        final C1594050rTU c1594050rTU;
        IImageModel avatarThumb;
        final InterfaceC1594020rTR data = interfaceC1594020rTR;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        IImageModel jumpIcon = null;
        if (data instanceof C1594050rTU) {
            c1594050rTU = (C1594050rTU) data;
        } else {
            c1594050rTU = null;
        }
        IBaseUser userInfo = data.getUserInfo();
        if (userInfo != null) {
            avatarThumb = userInfo.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ScreenChatMessageContentExt contentExt = data.getContentExt();
        if (contentExt != null) {
            jumpIcon = contentExt.getJumpIcon();
        }
        if (avatarThumb == null) {
            if (jumpIcon != null && jumpIcon.isValid()) {
                if (c1594050rTU != null) {
                    c1594050rTU.c = true;
                }
            } else {
                notifier.LIZ(data);
                return;
            }
        } else {
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(avatarThumb, new InterfaceC915670ZpK() { // from class: X.0raK
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Bitmap bitmapLIZJ;
                    C1594050rTU c1594050rTU2;
                    if (bitmap != null && !bitmap.isRecycled() && (bitmapLIZJ = BitmapTranslateUtils.LIZJ(bitmap)) != null && !bitmapLIZJ.isRecycled() && (c1594050rTU2 = c1594050rTU) != null) {
                        c1594050rTU2.b = bitmapLIZJ;
                        if (c1594050rTU2 != null) {
                            c1594050rTU2.c = true;
                            if (c1594050rTU2.e) {
                                notifier.LIZ(data);
                            }
                        }
                    }
                }
            });
        }
        if (jumpIcon != null && jumpIcon.isValid()) {
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(jumpIcon, new InterfaceC915670ZpK() { // from class: X.0raL
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Bitmap bitmapLIZJ;
                    C1594050rTU c1594050rTU2;
                    if (bitmap != null && !bitmap.isRecycled() && (bitmapLIZJ = BitmapTranslateUtils.LIZJ(bitmap)) != null && !bitmapLIZJ.isRecycled() && (c1594050rTU2 = c1594050rTU) != null) {
                        c1594050rTU2.d = bitmapLIZJ;
                        if (c1594050rTU2 != null) {
                            c1594050rTU2.e = true;
                            if (c1594050rTU2.c) {
                                notifier.LIZ(data);
                            }
                        }
                    }
                }
            });
        } else {
            if (c1594050rTU == null) {
                return;
            }
            c1594050rTU.e = true;
            if (!c1594050rTU.c) {
                return;
            }
            notifier.LIZ(data);
        }
    }
}
