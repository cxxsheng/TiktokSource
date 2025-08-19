package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.api.IFlexImageStruct;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.livesdk.gift.effect.normal.utils.BitmapTranslateUtils;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatCarnivalMessage;
import com.bytedance.android.livesdk.interactivity.api.barrage.data.ChatItem;
import com.bytedance.android.livesdk.interactivity.barrage.widget.BarrageWidgetContext;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0raS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public class C1598370raS extends AbstractC1599010rbU<InterfaceC1594020rTR> {
    public final InterfaceC1599000rbT<InterfaceC1594020rTR> LIZJ;
    public final BarrageWidgetContext LIZLLL;
    public final Deque<InterfaceC1594020rTR> LJ;

    @Override // X.AbstractC1599010rbU
    public final InterfaceC1599000rbT<InterfaceC1594020rTR> LJFF() {
        return this.LIZJ;
    }

    @Override // X.AbstractC1599010rbU
    public final Queue<InterfaceC1594020rTR> LJII() {
        return this.LJ;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0rTR, java.lang.Object] */
    @Override // X.AbstractC1599010rbU
    public final InterfaceC1594020rTR LJIIIZ() {
        return ((LinkedList) this.LJ).pollFirst();
    }

    @Override // X.AbstractC1599010rbU
    public final void LJ(InterfaceC1594020rTR danmaku) {
        Intrinsics.checkNotNullParameter(danmaku, "danmaku");
        ((LinkedList) this.LJ).add(danmaku);
        LJIIJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1598370raS(InterfaceC1599000rbT<InterfaceC1594020rTR> danmakuReceiver, BarrageWidgetContext barrageWidgetContext) {
        super(danmakuReceiver);
        Intrinsics.checkNotNullParameter(danmakuReceiver, "danmakuReceiver");
        this.LIZJ = danmakuReceiver;
        this.LIZLLL = barrageWidgetContext;
        this.LJ = new LinkedList();
    }

    @Override // X.AbstractC1599010rbU
    public final void LIZIZ(InterfaceC1594020rTR interfaceC1594020rTR, final InterfaceC1598320raN<InterfaceC1594020rTR> notifier) {
        final C1594030rTS c1594030rTS;
        int i;
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs;
        ChatCarnivalMessage value;
        List<ChatItem> list;
        ChatItem chatItem;
        List<String> listEmptyList;
        InterfaceC1162704Zy<ChatCarnivalMessage> interfaceC1162704ZyGs2;
        ChatCarnivalMessage value2;
        List<ChatItem> list2;
        IImageModel avatarThumb;
        final InterfaceC1594020rTR data = interfaceC1594020rTR;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(notifier, "notifier");
        String uri = null;
        if (data instanceof C1594030rTS) {
            c1594030rTS = (C1594030rTS) data;
        } else {
            c1594030rTS = null;
        }
        if (data.isSelfSendFake()) {
            IBaseUser userInfo = data.getUserInfo();
            if (userInfo != null) {
                avatarThumb = userInfo.getAvatarThumb();
            } else {
                avatarThumb = null;
            }
            ((InterfaceC1604770rkm) ServiceManager.LJIIJ(InterfaceC1604770rkm.class)).LJJLIIIJL(avatarThumb, new InterfaceC915670ZpK() { // from class: X.0raR
                @Override // X.InterfaceC915670ZpK
                public final void LIZ(Bitmap bitmap) {
                    Bitmap bitmapLIZJ;
                    C1594030rTS c1594030rTS2;
                    if (bitmap != null && !bitmap.isRecycled() && (bitmapLIZJ = BitmapTranslateUtils.LIZJ(bitmap)) != null && !bitmapLIZJ.isRecycled() && (c1594030rTS2 = c1594030rTS) != null) {
                        c1594030rTS2.c = bitmapLIZJ;
                        if (c1594030rTS2 != null && c1594030rTS2.e) {
                            notifier.LIZ(data);
                        }
                    }
                }
            });
        }
        int size = 0;
        if (c1594030rTS != null) {
            i = c1594030rTS.b;
        } else {
            i = 0;
        }
        BarrageWidgetContext barrageWidgetContext = this.LIZLLL;
        if (barrageWidgetContext != null && (interfaceC1162704ZyGs2 = barrageWidgetContext.gs()) != null && (value2 = interfaceC1162704ZyGs2.getValue()) != null && (list2 = value2.n) != null) {
            size = list2.size();
        }
        if (i < size) {
            BarrageWidgetContext barrageWidgetContext2 = this.LIZLLL;
            if (barrageWidgetContext2 != null && (interfaceC1162704ZyGs = barrageWidgetContext2.gs()) != null && (value = interfaceC1162704ZyGs.getValue()) != null && (list = value.n) != null && (chatItem = list.get(i)) != null) {
                IFlexImageStruct iFlexImageStruct = chatItem.e;
                IImageModel iImageModel = (IImageModel) C21248617yr.LIZLLL(IImageModel.class);
                if (iFlexImageStruct != null) {
                    uri = iFlexImageStruct.getUri();
                }
                iImageModel.setUri(uri);
                if (iFlexImageStruct == null || (listEmptyList = iFlexImageStruct.getUrlList()) == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                iImageModel.setUrls(listEmptyList);
                LiveImageUtils.LJIJJ(iImageModel, new InterfaceC1606790ro2() { // from class: X.0raQ
                    @Override // X.InterfaceC1606790ro2
                    public final void LIZ(Bitmap bitmap) {
                        C1594030rTS c1594030rTS2 = c1594030rTS;
                        if (c1594030rTS2 != null) {
                            c1594030rTS2.e = true;
                            c1594030rTS2.d = bitmap;
                        }
                        if (data.isSelfSendFake()) {
                            C1594030rTS c1594030rTS3 = c1594030rTS;
                            if (c1594030rTS3 != null && c1594030rTS3.c != null) {
                                notifier.LIZ(data);
                                return;
                            }
                            return;
                        }
                        notifier.LIZ(data);
                    }

                    @Override // X.InterfaceC1606790ro2
                    public final void onFail(Exception exc) {
                        C1594030rTS c1594030rTS2 = c1594030rTS;
                        if (c1594030rTS2 != null) {
                            c1594030rTS2.e = true;
                        }
                        if (data.isSelfSendFake()) {
                            C1594030rTS c1594030rTS3 = c1594030rTS;
                            if (c1594030rTS3 != null && c1594030rTS3.c != null) {
                                notifier.LIZ(data);
                                return;
                            }
                            return;
                        }
                        notifier.LIZ(data);
                    }
                });
                return;
            }
            if (c1594030rTS == null) {
                return;
            }
            c1594030rTS.e = true;
        }
    }
}
