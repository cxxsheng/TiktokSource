package X;

import com.bytedance.dux.text.DuxTextView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.exview.ImAvatarImageView;
import kotlin.jvm.internal.ALambdaS48S0301000_34;
import kotlin.jvm.internal.ALambdaS83S0201000_34;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uu9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1725900uu9 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C1725910uuA item, int i, ImAvatarImageView imAvatarImageView, DuxTextView duxTextView) {
        C1725920uuB c1725920uuB;
        GenericDraweeHierarchy hierarchy;
        Intrinsics.checkNotNullParameter(item, "item");
        if (duxTextView != null) {
            duxTextView.setTag(Integer.valueOf(i));
        }
        String str = item.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (Intrinsics.areEqual(str, "single")) {
            C1725950uuE c1725950uuE = item.LIZIZ;
            if (c1725950uuE == null) {
                if (duxTextView != null) {
                    duxTextView.setText("聊天记录");
                }
                ImFrescoHelper.LIZ.getClass();
                ImFrescoHelper.LJI(imAvatarImageView, "CleanStorageAdapter", -1, -1);
                return;
            }
            if (duxTextView != null) {
                duxTextView.setText("聊天记录");
            }
            ImFrescoHelper.LIZ.getClass();
            ImFrescoHelper.LJI(imAvatarImageView, "CleanStorageAdapter", -1, -1);
            C0FF8 c0ff8 = new C0FF8();
            String str3 = c1725950uuE.LIZ;
            if (str3 != null) {
                str2 = str3;
            }
            c0ff8.LIZ.LIZ = str2;
            c0ff8.LIZ.LJ = "ClearStorageAdapter";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS83S0201000_34(duxTextView, i, imAvatarImageView, 7));
            return;
        }
        String str4 = item.LJ;
        if (str4 == null) {
            str4 = "";
        }
        if (Intrinsics.areEqual(str4, "group")) {
            C1725940uuD c1725940uuD = item.LIZLLL;
            if (c1725940uuD == null) {
                return;
            }
            String str5 = c1725940uuD.LIZ;
            if (str5 != null) {
                str2 = str5;
            }
            ImFrescoHelper.LIZIZ(imAvatarImageView, str2, "CleanStorageAdapter");
            if (imAvatarImageView != null && (hierarchy = imAvatarImageView.getHierarchy()) != null) {
                RoundingParams roundingParams = new RoundingParams();
                roundingParams.setRoundAsCircle(false);
                hierarchy.setRoundingParams(roundingParams);
            }
            if (duxTextView == null) {
                return;
            }
            duxTextView.setText(c1725940uuD.LIZIZ);
            return;
        }
        String str6 = item.LJ;
        if (str6 == null) {
            str6 = "";
        }
        if (!Intrinsics.areEqual(str6, "consult") || (c1725920uuB = item.LIZJ) == null) {
            return;
        }
        C0FF8 c0ff82 = new C0FF8();
        String str7 = c1725920uuB.LIZJ;
        if (str7 == null) {
            str7 = "";
        }
        UserRequestParam userRequestParam = c0ff82.LIZ;
        userRequestParam.LIZ = str7;
        String str8 = c1725920uuB.LIZIZ;
        if (str8 != null) {
            str2 = str8;
        }
        userRequestParam.LIZIZ = str2;
        c0ff82.LIZ.LJ = "ClearStorageAdapter";
        c0ff82.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
        IMUserRepository.LJIILJJIL(c0ff82.LIZ, new ALambdaS48S0301000_34(duxTextView, i, imAvatarImageView, c1725920uuB, 3));
    }
}
