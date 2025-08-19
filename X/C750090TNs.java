package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.ugc.aweme.live.LiveModel;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C750090TNs {
    public static final void LIZ(CreationData creationData) {
        LiveModel liveModel;
        User liveAuthor;
        String nickname;
        String uid;
        User liveAuthor2;
        Intrinsics.checkNotNullParameter(creationData, "<this>");
        if (TextUtils.isEmpty(creationData.getPublishModel().getText()) && creationData.getLiveModel() != null && (liveModel = creationData.getLiveModel()) != null && C748290TGu.LJ(liveModel)) {
            LiveModel liveModel2 = creationData.getLiveModel();
            if (liveModel2 != null && liveModel2.getSelfVideo()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append('@');
            LiveModel liveModel3 = creationData.getLiveModel();
            if (liveModel3 != null) {
                liveAuthor = liveModel3.getLiveAuthor();
            } else {
                liveAuthor = null;
            }
            if (liveAuthor == null || (nickname = liveAuthor.getNickname()) == null) {
                nickname = "";
            }
            sb.append(nickname);
            String strRelease = StringBuilderCache.release(sb);
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f1121cb, strRelease);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (StringsKt__StringsJVMKt.endsWith$default(string, strRelease, false, 2, null)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(string);
                sb2.append(' ');
                string = StringBuilderCache.release(sb2);
            }
            int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) string, strRelease, 0, false, 6, (Object) null);
            int length = strRelease.length() + iIndexOf$default;
            ArrayList arrayList = new ArrayList();
            LiveModel liveModel4 = creationData.getLiveModel();
            if (liveModel4 != null && liveModel4.getLiveAuthor() != null) {
                LiveModel liveModel5 = creationData.getLiveModel();
                if (liveModel5 == null || (liveAuthor2 = liveModel5.getLiveAuthor()) == null || (uid = liveAuthor2.getUid()) == null) {
                    uid = "";
                }
                TextExtraStruct textExtraStruct = new TextExtraStruct();
                textExtraStruct.setAtUserType("");
                textExtraStruct.setType(0);
                textExtraStruct.setStart(iIndexOf$default);
                textExtraStruct.setEnd(length);
                textExtraStruct.setUserId(uid);
                textExtraStruct.setAwemeId("");
                arrayList.add(textExtraStruct);
                creationData.getPublishModel().setTextExtra(arrayList);
            }
            creationData.getPublishModel().setText(string);
        }
    }
}
