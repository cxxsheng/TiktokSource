package X;

import android.content.Context;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.downgradeimpl.DowngradeGoldWechatTaskServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19eN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21631219eN implements IGoldWechatTaskService {
    public static final C21631219eN LIZIZ = new C21631219eN();
    public final /* synthetic */ IGoldWechatTaskService LIZ;

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void actualShowCoin(String aid, int i) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.actualShowCoin(aid, 2);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void commandParse(String str, String str2) {
        this.LIZ.commandParse(str, str2);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void feedProgressAsyncChange(Aweme aweme, float f) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ.feedProgressAsyncChange(aweme, f);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final int getExistRemainSecond() {
        return this.LIZ.getExistRemainSecond();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void logRemindForTest(String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        this.LIZ.logRemindForTest(str);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void newAidBind(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ.newAidBind(aid);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final boolean noTaskBottomInfoAfterInit() {
        return this.LIZ.noTaskBottomInfoAfterInit();
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void onWechatBottomClick(Context context, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.LIZ.onWechatBottomClick(context, aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final boolean onWechatPanelIconClick(Context context, Aweme aweme, String eventType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return this.LIZ.onWechatPanelIconClick(context, aweme, eventType);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void otherBusinessShareTaskStart(Aweme aweme) {
        this.LIZ.otherBusinessShareTaskStart(aweme);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final void setShareTaskInfo(C1GPW c1gpw) {
        this.LIZ.setShareTaskInfo(c1gpw);
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.wechattask.IGoldWechatTaskService
    public final QLiveData<C21630519eG> taskLiveDate() {
        return this.LIZ.taskLiveDate();
    }

    public C21631219eN() {
        IGoldWechatTaskService iGoldWechatTaskServiceLIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IGoldWechatTaskService.class, false);
        if (serviceFromMap != null) {
            iGoldWechatTaskServiceLIZ = (IGoldWechatTaskService) serviceFromMap;
        } else {
            iGoldWechatTaskServiceLIZ = DowngradeGoldWechatTaskServiceImpl.LIZ();
        }
        this.LIZ = iGoldWechatTaskServiceLIZ;
    }
}
