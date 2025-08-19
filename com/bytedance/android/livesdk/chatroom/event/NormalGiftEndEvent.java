package com.bytedance.android.livesdk.chatroom.event;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.gift.model.ILiteGiftProtocol;
import com.bytedance.android.livesdkapi.message.IPublicAreaCommon;

/* loaded from: classes27.dex */
public class NormalGiftEndEvent {
    public final IBaseUser LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public long LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public IImageModel LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public boolean LJIIJ;
    public ILiteGiftProtocol LJIIJJI;
    public ICommonMessageData LJIIL;
    public boolean LJIILIIL;
    public IPublicAreaCommon LJIILJJIL;

    public ILiteGiftProtocol getGift() {
        return this.LJIIJJI;
    }

    public void setGift(ILiteGiftProtocol iLiteGiftProtocol) {
        this.LJIIJJI = iLiteGiftProtocol;
    }

    public NormalGiftEndEvent(long j, IBaseUser iBaseUser, String str) {
        this.LIZ = iBaseUser;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
