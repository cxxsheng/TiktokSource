package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdk.interactivity.api.enteranim.model.BaseEnterUserMessage;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1604630rkY extends BaseEnterUserMessage {
    public final String LJIJ;
    public final IText LJIJI;
    public final Map<String, ITextPiece> LJIJJ;
    public final IBaseUser LJIJJLI;
    public final String LJIL;
    public final InterfaceC1606650rno LJJ;
    public final Map<String, String> LJJI;
    public final AtomicBoolean LJJIFFI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1604630rkY(String dressId, IText iText, Map map, IBaseUser user, String finishSelfSchema, C1634810sXE playListener, Map map2) {
        List<String> urls;
        String str;
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(finishSelfSchema, "finishSelfSchema");
        Intrinsics.checkNotNullParameter(playListener, "playListener");
        String idString = user.getIdString();
        String nickName = user.getNickName();
        String str2 = "";
        nickName = nickName == null ? "" : nickName;
        IImageModel avatarThumb = user.getAvatarThumb();
        if (avatarThumb != null && (urls = avatarThumb.getUrls()) != null && (str = (String) CollectionsKt___CollectionsKt.getOrNull(urls, 0)) != null) {
            str2 = str;
        }
        super(idString, nickName, str2);
        this.LJIJ = dressId;
        this.LJIJI = iText;
        this.LJIJJ = map;
        this.LJIJJLI = user;
        this.LJIL = finishSelfSchema;
        this.LJJ = playListener;
        this.LJJI = map2;
        this.LJIILL = 90000L;
        this.LJJIFFI = new AtomicBoolean(false);
    }
}
