package X;

import android.os.Bundle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask;
import com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0elv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1105760elv extends AbsFollowTask {
    public String e;
    public String f;

    public String LJIIIZ() {
        return "";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1105760elv(C1105700elp param) {
        super(param);
        Intrinsics.checkNotNullParameter(param, "param");
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask
    public final void LJ(EventMapBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.appendParam("enter_method", this.f);
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask
    public final boolean LJI(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return Intrinsics.areEqual(uid, this.e);
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public final boolean LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("follow_target_uid");
        int i = bundle.getInt("target_user_origin_follow_status", -1);
        boolean z = false;
        if (string != null && !StringsKt__StringsKt.isBlank(string) && i != -1) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowTargetUserTask.checkParam: uid=");
        sb.append(string);
        sb.append(", originFollowStatus=");
        sb.append(i);
        sb.append(", result=");
        sb.append(z);
        C1105550ela.LIZ(StringBuilderCache.release(sb));
        return z;
    }

    @Override // com.ss.android.ugc.aweme.promotion.campaign.task.AbsFollowTask, com.ss.android.ugc.aweme.promotion.campaign.task.AbsSocialCampaignTask
    public final void LIZLLL(Bundle bundle, LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(owner, "owner");
        super.LIZLLL(bundle, owner);
        this.e = bundle.getString("follow_target_uid");
        this.f = bundle.getString("enter_method");
        if (bundle.getInt("target_user_origin_follow_status") == 0) {
            String strLJIIIZ = LJIIIZ();
            if (!StringsKt__StringsKt.isBlank(strLJIIIZ)) {
                AbsSocialCampaignTask.Companion.LIZLLL(strLJIIIZ);
            }
        }
    }
}
