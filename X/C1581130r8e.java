package X;

import android.view.View;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.interactivity.service.textrender.data.RenderPiece;
import com.bytedance.android.livesdkapi.message.Text;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r8e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1581130r8e extends AbstractViewOnClickListenerC1579690r6K implements InterfaceC1218320hhT {

    /* renamed from: m, reason: collision with root package name */
    public static final C1587540rIz f3453m;
    public final long c;
    public final long d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final boolean h;
    public final String i;
    public final String j;
    public final ImageModel k;
    public final C1586890rHw l;

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZLLL() {
        return false;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZIZ() {
        return this.g;
    }

    @Override // X.InterfaceC1579640r6F
    public final boolean LIZJ() {
        return this.e;
    }

    @Override // X.AbstractViewOnClickListenerC1579690r6K
    public final String LJ() {
        return this.i;
    }

    @Override // X.AbstractViewOnClickListenerC1579690r6K
    public final boolean LJFF() {
        return this.h;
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
        return this.f;
    }

    static {
        C1587540rIz c1587540rIzLIZ = C1590890rOO.LIZ();
        c1587540rIzLIZ.LIZLLL = -1;
        c1587540rIzLIZ.LIZ = -1;
        f3453m = c1587540rIzLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1581130r8e(C1580190r78 message) {
        String nickName;
        ImageModel avatarThumb;
        C1586890rHw c1586890rHw;
        IBaseUser user;
        User user2;
        super(message.b);
        Intrinsics.checkNotNullParameter(message, "message");
        this.c = message.getMessageId();
        this.d = C1579100r5N.LIZ(message);
        this.e = message.g;
        this.f = message.isFromFirstRequest();
        message.getReceiveTime();
        this.g = !message.isFromFirstRequest();
        this.h = message.g;
        this.i = message.c;
        if (this.b) {
            nickName = "我";
        } else {
            User user3 = message.b;
            if (user3 == null || (nickName = user3.getNickName()) == null) {
                nickName = "";
            }
        }
        this.j = nickName;
        User user4 = message.b;
        if (user4 != null) {
            avatarThumb = user4.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        this.k = avatarThumb;
        Text text = message.d;
        String str = message.c;
        if (text != null) {
            AnonymousClass0671.LIZ.getClass();
            C1596210rWy c1596210rWy = C1596210rWy.LIZIZ;
            c1586890rHw = C1596210rWy.LIZIZ(text, f3453m);
            for (RenderPiece renderPiece : c1586890rHw.LIZ) {
                ITextPieceUser userValue = renderPiece.getUserValue();
                if (userValue != null) {
                    user = userValue.getUser();
                } else {
                    user = null;
                }
                if ((user instanceof User) && (user2 = (User) user) != null) {
                    renderPiece.setClickAction(new C1581140r8f(user2));
                }
            }
        } else if (str != null) {
            c1586890rHw = new C1586890rHw();
            c1586890rHw.LIZIZ(C1596190rWw.LJFF(str));
            c1586890rHw.LIZIZ = f3453m;
        } else {
            c1586890rHw = new C1586890rHw();
        }
        this.l = c1586890rHw;
    }

    @Override // X.InterfaceC1218320hhT
    public final boolean LIZ(View view, C1218330hhU span) {
        C1581140r8f c1581140r8f;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(span, "span");
        Object obj = span.a;
        if ((obj instanceof C1581140r8f) && (c1581140r8f = (C1581140r8f) obj) != null) {
            User user = c1581140r8f.a;
            long j = this.c;
            String str = this.i;
            if (str == null) {
                str = "";
            }
            C1585950rGQ.LIZIZ(user, j, str);
            return true;
        }
        return false;
    }
}
