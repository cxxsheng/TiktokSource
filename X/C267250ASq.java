package X;

import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.message.PieceType;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.ItemShareMessage;
import com.bytedance.android.livesdk.message.model.VideoShareMessage;
import com.bytedance.android.livesdkapi.message.Text;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267250ASq implements IInterceptor {
    public String a = "";

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage message) {
        List<ITextPiece> pieces;
        Object next;
        ITextPieceUser userValue;
        IBaseUser user;
        Intrinsics.checkNotNullParameter(message, "message");
        if (!KtExtFunsKt.isValidUserId(this.a)) {
            String currentUserIdStr = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            this.a = currentUserIdStr;
        }
        String idString = null;
        if (message instanceof VideoShareMessage) {
            VideoShareMessage videoShareMessage = (VideoShareMessage) message;
            if (videoShareMessage.userInfo != null) {
                if (KtExtFunsKt.isValidUserId(this.a)) {
                    String str = this.a;
                    User user2 = videoShareMessage.userInfo;
                    if (user2 != null) {
                        idString = user2.getIdStr();
                    }
                    if (!Intrinsics.areEqual(str, idString)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            return true;
        }
        if ((message instanceof ItemShareMessage) && KtExtFunsKt.isValidUserId(this.a)) {
            String str2 = this.a;
            Text text = ((ItemShareMessage) message).shareText;
            if (text != null && (pieces = text.getPieces()) != null) {
                Iterator<T> it = pieces.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ITextPiece) next).getType() == PieceType.USER.getPieceType()) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ITextPiece iTextPiece = (ITextPiece) next;
                if (iTextPiece != null && (userValue = iTextPiece.getUserValue()) != null && (user = userValue.getUser()) != null) {
                    idString = user.getIdString();
                }
            }
            if (Intrinsics.areEqual(str2, idString)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
