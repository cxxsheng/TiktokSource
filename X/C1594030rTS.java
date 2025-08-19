package X;

import android.graphics.Bitmap;
import com.bytedance.android.live.base.model.data.ScreenChatMessageContentExt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ILandscapeAreaCommon;
import com.bytedance.android.live.base.model.user.IBaseUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rTS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1594030rTS implements InterfaceC1594020rTR {
    public final InterfaceC1594020rTR a;
    public final int b;
    public Bitmap c;
    public Bitmap d;
    public boolean e;

    @Override // X.InterfaceC1594020rTR
    public final boolean LIZIZ() {
        return this.a.LIZIZ();
    }

    @Override // X.InterfaceC1594020rTR
    public final List<String> LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC1594020rTR
    public final String LIZLLL() {
        return this.a.LIZLLL();
    }

    @Override // X.InterfaceC1594020rTR
    public final String LJ() {
        return this.a.LJ();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LJFF() {
        return this.a.LJFF();
    }

    @Override // X.InterfaceC1594020rTR
    public final int LJI() {
        return this.a.LJI();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LJII() {
        return this.a.LJII();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean LJIIIIZZ() {
        return this.a.LJIIIIZZ();
    }

    @Override // X.InterfaceC1594020rTR
    public final CharSequence getChatContent() {
        return this.a.getChatContent();
    }

    @Override // X.InterfaceC1594020rTR
    public final ScreenChatMessageContentExt getContentExt() {
        return this.a.getContentExt();
    }

    @Override // X.InterfaceC1594020rTR
    public final ILandscapeAreaCommon getLandscapeAreaCommon() {
        return this.a.getLandscapeAreaCommon();
    }

    @Override // X.InterfaceC1594020rTR
    public final C07SQ getMedal() {
        return this.a.getMedal();
    }

    @Override // X.InterfaceC1594020rTR
    public final IBaseLiveMessage getMessage() {
        return this.a.getMessage();
    }

    @Override // X.InterfaceC1594020rTR
    public final long getMessageId() {
        return this.a.getMessageId();
    }

    @Override // X.InterfaceC1594020rTR
    public final int getScore() {
        return this.a.getScore();
    }

    @Override // X.InterfaceC1594020rTR
    public final IBaseUser getUserInfo() {
        return this.a.getUserInfo();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean isHot() {
        return this.a.isHot();
    }

    @Override // X.InterfaceC1594020rTR
    public final boolean isSelfSendFake() {
        return this.a.isSelfSendFake();
    }

    public C1594030rTS(InterfaceC1594020rTR carnivalMessage, int i) {
        Intrinsics.checkNotNullParameter(carnivalMessage, "carnivalMessage");
        this.a = carnivalMessage;
        this.b = i;
    }
}
