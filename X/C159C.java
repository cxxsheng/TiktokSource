package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansRecommendTabNameExp;
import com.ss.android.ugc.aweme.socialnotice.group.InteractiveGroupValueStore;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.159C, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159C {
    public static DmtDefaultStatus LIZ(int i, Integer num) {
        DmtDefaultStatus dmtDefaultStatusBuild;
        DmtDefaultStatus dmtDefaultStatusBuild2;
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (i == NoticeConstantsHelper.LJII()) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(applicationContext);
            builder.title(R.string.__res_0x7f114307);
            builder.desc(R.string.__res_0x7f114306);
            DmtDefaultStatus dmtDefaultStatusBuild3 = builder.build();
            Intrinsics.checkNotNull(dmtDefaultStatusBuild3);
            return dmtDefaultStatusBuild3;
        }
        if (i == NoticeConstantsHelper.LJIIIIZZ()) {
            DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(applicationContext);
            builder2.title(R.string.__res_0x7f1143a5);
            builder2.desc(R.string.__res_0x7f1143a4);
            DmtDefaultStatus dmtDefaultStatusBuild4 = builder2.build();
            Intrinsics.checkNotNull(dmtDefaultStatusBuild4);
            return dmtDefaultStatusBuild4;
        }
        if (i != NoticeConstantsHelper.LJIIJJI() && i != 485) {
            if (i == NoticeConstantsHelper.LIZIZ()) {
                DmtDefaultStatus.Builder builder3 = new DmtDefaultStatus.Builder(applicationContext);
                builder3.title(R.string.__res_0x7f110aeb);
                builder3.desc(R.string.__res_0x7f110aea);
                DmtDefaultStatus dmtDefaultStatusBuild5 = builder3.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild5);
                return dmtDefaultStatusBuild5;
            }
            if (i == NoticeConstantsHelper.LJ()) {
                DmtDefaultStatus.Builder builder4 = new DmtDefaultStatus.Builder(applicationContext);
                builder4.title(R.string.__res_0x7f113b49);
                builder4.desc(R.string.__res_0x7f113b48);
                DmtDefaultStatus dmtDefaultStatusBuild6 = builder4.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild6);
                return dmtDefaultStatusBuild6;
            }
            if (i == NoticeConstantsHelper.LJFF()) {
                DmtDefaultStatus.Builder builder5 = new DmtDefaultStatus.Builder(applicationContext);
                builder5.title(R.string.__res_0x7f1163d9);
                builder5.desc(R.string.__res_0x7f114306);
                DmtDefaultStatus dmtDefaultStatusBuild7 = builder5.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild7);
                return dmtDefaultStatusBuild7;
            }
            if (i == -101) {
                DmtDefaultStatus.Builder builder6 = new DmtDefaultStatus.Builder(applicationContext);
                builder6.title(R.string.__res_0x7f1163d6);
                builder6.desc(R.string.__res_0x7f114306);
                DmtDefaultStatus dmtDefaultStatusBuild8 = builder6.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild8);
                return dmtDefaultStatusBuild8;
            }
            if (i == 520) {
                DmtDefaultStatus.Builder builder7 = new DmtDefaultStatus.Builder(applicationContext);
                builder7.title(R.string.__res_0x7f110b49);
                builder7.desc(R.string.__res_0x7f110b48);
                DmtDefaultStatus dmtDefaultStatusBuild9 = builder7.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild9);
                return dmtDefaultStatusBuild9;
            }
            if (i == -102) {
                DmtDefaultStatus.Builder builder8 = new DmtDefaultStatus.Builder(applicationContext);
                builder8.title(R.string.__res_0x7f110b4d);
                builder8.desc(R.string.__res_0x7f110b48);
                DmtDefaultStatus dmtDefaultStatusBuild10 = builder8.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild10);
                return dmtDefaultStatusBuild10;
            }
            if (i == NoticeConstantsHelper.LJIIJ()) {
                if (TextUtils.equals((String) HighFansRecommendTabNameExp.LIZ.getValue(), applicationContext.getString(R.string.__res_0x7f1163d7)) && NoticeConstantsHelper.LJIIJJI() == -1) {
                    DmtDefaultStatus.Builder builder9 = new DmtDefaultStatus.Builder(applicationContext);
                    builder9.title(R.string.__res_0x7f114308);
                    builder9.desc(R.string.__res_0x7f110b4a);
                    dmtDefaultStatusBuild2 = builder9.build();
                } else {
                    DmtDefaultStatus.Builder builder10 = new DmtDefaultStatus.Builder(applicationContext);
                    builder10.title(R.string.__res_0x7f110b94);
                    builder10.desc(R.string.__res_0x7f110b4a);
                    dmtDefaultStatusBuild2 = builder10.build();
                }
                Intrinsics.checkNotNull(dmtDefaultStatusBuild2);
                return dmtDefaultStatusBuild2;
            }
            if (i == NoticeConstantsHelper.LJIIIZ()) {
                DmtDefaultStatus.Builder builder11 = new DmtDefaultStatus.Builder(applicationContext);
                builder11.title(R.string.__res_0x7f114308);
                builder11.desc(R.string.__res_0x7f110b4a);
                DmtDefaultStatus dmtDefaultStatusBuild11 = builder11.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild11);
                return dmtDefaultStatusBuild11;
            }
            InteractiveGroupValueStore.LIZ.getClass();
            if (i == InteractiveGroupValueStore.LIZ("24")) {
                DmtDefaultStatus.Builder builder12 = new DmtDefaultStatus.Builder(applicationContext);
                builder12.LJFF("你还没有收到关注消息");
                builder12.LIZJ("赶快让更多人认识你吧");
                DmtDefaultStatus dmtDefaultStatusBuild12 = builder12.build();
                Intrinsics.checkNotNull(dmtDefaultStatusBuild12);
                return dmtDefaultStatusBuild12;
            }
            if (num != null && num.intValue() == 2) {
                DmtDefaultStatus.Builder builder13 = new DmtDefaultStatus.Builder(applicationContext);
                builder13.title(R.string.__res_0x7f110aec);
                builder13.desc(R.string.__res_0x7f114306);
                dmtDefaultStatusBuild = builder13.build();
            } else {
                DmtDefaultStatus.Builder builder14 = new DmtDefaultStatus.Builder(applicationContext);
                builder14.title(R.string.__res_0x7f114307);
                builder14.desc(R.string.__res_0x7f114306);
                dmtDefaultStatusBuild = builder14.build();
            }
            Intrinsics.checkNotNull(dmtDefaultStatusBuild);
            return dmtDefaultStatusBuild;
        }
        DmtDefaultStatus.Builder builder15 = new DmtDefaultStatus.Builder(applicationContext);
        builder15.title(R.string.__res_0x7f110af0);
        builder15.desc(R.string.__res_0x7f110aef);
        DmtDefaultStatus dmtDefaultStatusBuild13 = builder15.build();
        Intrinsics.checkNotNull(dmtDefaultStatusBuild13);
        return dmtDefaultStatusBuild13;
    }
}
