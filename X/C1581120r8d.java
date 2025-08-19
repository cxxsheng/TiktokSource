package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceImage;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdkapi.message.Text;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581120r8d extends AbstractViewOnClickListenerC1579690r6K {

    /* renamed from: m, reason: collision with root package name */
    public static final int f3452m = C1621630sBy.LIZJ(30.0f);
    public static final C1587540rIz n;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final String h;
    public final boolean i;
    public final String j;
    public final ImageModel k;
    public final C1586890rHw l;

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZIZ() {
        return this.f;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZJ() {
        return this.e;
    }

    @Override // X.AbstractViewOnClickListenerC1579690r6K
    public final String LJ() {
        return this.h;
    }

    @Override // X.AbstractViewOnClickListenerC1579690r6K
    public final boolean LJFF() {
        return this.i;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getChannelId() {
        return this.d;
    }

    @Override // X.InterfaceC1579640r6F
    public final long getId() {
        return this.c;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean isFromFirstRequest() {
        return this.g;
    }

    static {
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = -1;
        c1587540rIzLIZ.LIZ = -1;
        n = c1587540rIzLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581120r8d(C1580160r75 message) {
        String nickName;
        ImageModel avatarThumb;
        C1586890rHw c1586890rHw;
        super(message.b);
        Intrinsics.checkNotNullParameter(message, "message");
        this.c = message.getMessageId();
        this.d = C1579100r5N.LIZ(message);
        this.e = message.f;
        message.getReceiveTime();
        this.f = !message.isFromFirstRequest();
        this.g = message.isFromFirstRequest();
        this.h = message.e;
        this.i = message.f;
        if (this.b) {
            nickName = "我";
        } else {
            User user = message.b;
            if (user == null || (nickName = user.getNickName()) == null) {
                nickName = "未知";
            }
        }
        this.j = nickName;
        User user2 = message.b;
        if (user2 != null) {
            avatarThumb = user2.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        this.k = avatarThumb;
        Text text = message.d;
        if (text != null) {
            String str = message.e;
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            c1586890rHw = C1596210rWy.LIZIZ(text, n);
            for (RenderPiece renderPiece : c1586890rHw.LIZ) {
                ITextPieceImage imageValue = renderPiece.getImageValue();
                if (imageValue != null) {
                    imageValue.setScaleType(ITextPieceImage.ScaleType.FIT_Y);
                    imageValue.setHeight(f3452m);
                    if (str != null && !TextUtils.isEmpty(str)) {
                        imageValue.setEnableTextWhenFailed(true);
                        renderPiece.setText(str);
                    }
                }
            }
        } else {
            String str2 = message.e;
            if (str2 != null) {
                c1586890rHw = new C1586890rHw();
                c1586890rHw.LIZIZ(C1596190rWw.LJFF(str2));
                c1586890rHw.LIZIZ = n;
            } else {
                c1586890rHw = new C1586890rHw();
            }
        }
        this.l = c1586890rHw;
    }
}
