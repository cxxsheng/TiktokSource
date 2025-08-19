package X;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.base.model.message.ITextPieceUser;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rcz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1599940rcz {
    public static void LIZ(IText iText) {
        List<ITextPiece> pieces;
        IBaseUser user;
        if (iText.getPieces() != null && (pieces = iText.getPieces()) != null && !pieces.isEmpty()) {
            List<ITextPiece> pieces2 = iText.getPieces();
            if (pieces2 == null) {
                pieces2 = new ArrayList<>();
            }
            int size = pieces2.size();
            for (int i = 0; i < size; i++) {
                ITextPieceUser userValue = pieces2.get(i).getUserValue();
                if (userValue != null && (user = userValue.getUser()) != null) {
                    if (user.getNickName() != null) {
                        if (Intrinsics.areEqual(iText.getKey(), "subscribe_purchase_tip")) {
                            InterfaceC1460480o03 interfaceC1460480o03 = C1526605rZ.LIZ;
                            String nickName = user.getNickName();
                            Intrinsics.checkNotNullExpressionValue(nickName, "<get-nickName>(...)");
                            if (interfaceC1460480o03 != null && interfaceC1460480o03.LIZ()) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append(nickName.charAt(0));
                                sb.append("***");
                                sb.append(nickName.charAt(nickName.length() - 1));
                                user.setNickName(StringBuilderCache.release(sb));
                                return;
                            }
                            if (nickName.length() <= 6) {
                                return;
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            String strSubstring = nickName.substring(0, 5);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            sb2.append(strSubstring);
                            sb2.append("...");
                            user.setNickName(StringBuilderCache.release(sb2));
                            return;
                        }
                        String nickName2 = user.getNickName();
                        Intrinsics.checkNotNullExpressionValue(nickName2, "<get-nickName>(...)");
                        int length = nickName2.length();
                        if (length != 0) {
                            if (length != 1) {
                                if (length != 2) {
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(nickName2.charAt(0));
                                    sb3.append("****");
                                    sb3.append(nickName2.charAt(nickName2.length() - 1));
                                    nickName2 = StringBuilderCache.release(sb3);
                                } else {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append(nickName2.charAt(0));
                                    sb4.append("****");
                                    nickName2 = StringBuilderCache.release(sb4);
                                }
                            } else {
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append(nickName2);
                                sb5.append("****");
                                nickName2 = StringBuilderCache.release(sb5);
                            }
                        }
                        user.setNickName(nickName2);
                        return;
                    }
                    return;
                }
            }
        }
    }
}
