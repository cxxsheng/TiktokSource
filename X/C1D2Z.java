package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.RelationLabelUser;
import com.ss.android.ugc.aweme.feed.recommend.experiment.RelationlabelShowNickNameConfig;
import com.ss.android.ugc.aweme.feed.recommend.model.FRTagInfo;
import com.ss.android.ugc.aweme.feed.recommend.utils.FamiliarRecommendLabelInfoUtils;
import com.ss.ugc.aweme.FriendRecommendLabelUserStruct;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1D2Z, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D2Z extends AbstractC2253491D2a {
    public final String LIZIZ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1D2Z(String eventType, String str) {
        super(eventType);
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZIZ = str;
    }

    public final void LIZLLL(Context context, Aweme aweme) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C2253641D2p c2253641D2p = C2253641D2p.LIZIZ;
        c2253641D2p.LJJJ(aweme, aweme.getAid());
        c2253641D2p.LJJLIIJ(context, aweme, this.LIZ, this.LIZIZ, "friend_recommend_tag");
    }

    public static String LIZ(Context context, List list) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C2253591D2k.LIZIZ((RelationLabelUser) obj)) {
                    arrayList.add(obj);
                }
            }
            if (!arrayList.isEmpty()) {
                String string = context.getString(R.string.__res_0x7f1184ef);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            return "";
        }
        return "";
    }

    public final void LJFF(Context context, StringBuilder builder, FRTagInfo tagInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        if (tagInfo.LIZJ == null) {
            List<FriendRecommendLabelUserStruct> list = tagInfo.LIZIZ;
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) it.next()).user;
                if (relationLabelUser != null) {
                    arrayList.add(relationLabelUser);
                }
            }
            LJ(context, builder, arrayList);
        }
    }

    public final String LIZJ(Context context, int i, FRTagInfo tagInfo) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tagInfo, "tagInfo");
        if (tagInfo.LIZJ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("推荐：");
            sb.append(tagInfo.LIZJ.recommendPostscript);
            return StringBuilderCache.release(sb);
        }
        List<FriendRecommendLabelUserStruct> list = tagInfo.LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            RelationLabelUser relationLabelUser = ((FriendRecommendLabelUserStruct) it.next()).user;
            if (relationLabelUser != null) {
                arrayList.add(relationLabelUser);
            }
        }
        return LIZIZ(context, i, tagInfo.LIZ);
    }

    public final String LIZIZ(Context context, int i, Aweme aweme) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (FamiliarRecommendLabelInfoUtils.LJI(aweme, true)) {
            String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f112dda);
            Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
            return strLJFF;
        }
        if (FamiliarRecommendLabelInfoUtils.LJIIJ(aweme)) {
            if (i == 1) {
                String strLJFF2 = C817760Vvn.LJFF(R.string.__res_0x7f112de1);
                Intrinsics.checkNotNullExpressionValue(strLJFF2, "getString(...)");
                return strLJFF2;
            }
            String var1 = String.valueOf(i);
            Intrinsics.checkNotNullParameter(var1, "var1");
            String string2 = C817760Vvn.LJ().getString(R.string.__res_0x7f112ddc, var1);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }
        if (i == 1) {
            string = C817760Vvn.LJFF(R.string.__res_0x7f112de0);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else if (true == ((Boolean) RelationlabelShowNickNameConfig.LIZ.getValue()).booleanValue()) {
            String var12 = String.valueOf(i);
            Intrinsics.checkNotNullParameter(var12, "var1");
            string = C817760Vvn.LJ().getString(R.string.__res_0x7f112ddb, var12);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        } else {
            String var13 = String.valueOf(i);
            Intrinsics.checkNotNullParameter(var13, "var1");
            string = C817760Vvn.LJ().getString(R.string.__res_0x7f112ddd, var13);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        }
        if (C3182015d.LIZ()) {
            String strLJFF3 = C817760Vvn.LJFF(R.string.__res_0x7f112de0);
            Intrinsics.checkNotNullExpressionValue(strLJFF3, "getString(...)");
            return StringsKt__StringsJVMKt.replace$default(string, strLJFF3, "", false, 4, (Object) null);
        }
        return string;
    }

    public final void LJ(Context context, StringBuilder textStr, List<? extends RelationLabelUser> list) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(textStr, "textStr");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (C2253591D2k.LIZIZ((RelationLabelUser) obj)) {
                    arrayList.add(obj);
                }
            }
            if (arrayList != null && !arrayList.isEmpty()) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    RelationLabelUser relationLabelUser = (RelationLabelUser) it.next();
                    if (arrayList.size() == 1 || (true == ((Boolean) RelationlabelShowNickNameConfig.LIZ.getValue()).booleanValue() && !Intrinsics.areEqual(String.valueOf(relationLabelUser.getUid()), AccountProxyService.userService().getCurUserId()))) {
                        String remarkName = relationLabelUser.getRemarkName();
                        if (remarkName != null && remarkName.length() != 0) {
                            textStr.append(relationLabelUser.getRemarkName());
                        } else {
                            textStr.append(relationLabelUser.getNickName());
                        }
                        textStr.append(LIZ(context, list));
                        return;
                    }
                }
                textStr.append(LIZ(context, list));
            }
        }
    }
}
