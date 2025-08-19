package X;

import android.net.Uri;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IBusinessData;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.functions.Function1;

/* renamed from: X.0v0v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1730100v0v {
    public Conversation LIZ;
    public IMUser LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;
    public final Boolean LJFF;
    public String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;
    public final SessionInfo LJIIJJI;
    public Function1<? super IBusinessData, Boolean> LJIIL;
    public final Boolean LJIILIIL;
    public final Uri LJIILJJIL;
    public final boolean LJIILL;

    public final String LIZ() {
        IMUser iMUserLJIJJLI;
        if (C1748690vUu.LIZ(this.LIZJ)) {
            return this.LIZJ;
        }
        IMUser iMUser = this.LIZIZ;
        if (iMUser != null) {
            return iMUser.getSecUid();
        }
        Conversation conversation = this.LIZ;
        if (conversation == null || !conversation.isSingleChat() || (iMUserLJIJJLI = ConversationExtKt.LJIJJLI(this.LIZ, "DefaultDecisionDataProvider")) == null) {
            return null;
        }
        return iMUserLJIJJLI.getSecUid();
    }

    public C1730100v0v(Conversation conversation, IMUser iMUser, String str, String str2, Boolean bool, String str3, String str4, String str5, String str6, String str7, SessionInfo sessionInfo, Function1 function1, Boolean bool2, Uri uri, boolean z, int i) {
        IMUser iMUser2 = iMUser;
        String str8 = str2;
        String str9 = str;
        String str10 = str3;
        Boolean bool3 = bool;
        String str11 = str5;
        String str12 = str4;
        String str13 = str7;
        String str14 = str6;
        Function1 function12 = function1;
        SessionInfo sessionInfo2 = sessionInfo;
        Uri uri2 = uri;
        Boolean bool4 = bool2;
        boolean z2 = z;
        Conversation conversation2 = (i & 1) != 0 ? null : conversation;
        iMUser2 = (i & 2) != 0 ? null : iMUser2;
        str9 = (i & 4) != 0 ? null : str9;
        str8 = (i & 8) != 0 ? null : str8;
        bool3 = (i & 16) != 0 ? null : bool3;
        str10 = (i & 64) != 0 ? null : str10;
        str12 = (i & 128) != 0 ? null : str12;
        str11 = (i & 256) != 0 ? null : str11;
        str14 = (i & 512) != 0 ? null : str14;
        str13 = (i & 1024) != 0 ? null : str13;
        sessionInfo2 = (i & 2048) != 0 ? null : sessionInfo2;
        function12 = (i & 4096) != 0 ? null : function12;
        bool4 = (i & 8192) != 0 ? null : bool4;
        uri2 = (i & 16384) != 0 ? null : uri2;
        z2 = (i & 32768) != 0 ? false : z2;
        this.LIZ = conversation2;
        this.LIZIZ = iMUser2;
        this.LIZJ = str9;
        this.LIZLLL = str8;
        this.LJ = bool3;
        this.LJFF = null;
        this.LJI = str10;
        this.LJII = str12;
        this.LJIIIIZZ = str11;
        this.LJIIIZ = str14;
        this.LJIIJ = str13;
        this.LJIIJJI = sessionInfo2;
        this.LJIIL = function12;
        this.LJIILIIL = bool4;
        this.LJIILJJIL = uri2;
        this.LJIILL = z2;
    }
}
