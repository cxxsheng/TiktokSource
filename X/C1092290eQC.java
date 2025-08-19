package X;

import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.DuetMobEventConfig;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092290eQC extends OptionAction {
    public final ActionsManager h;
    public final Aweme i;
    public final boolean j;

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.j) {
            super.LIZIZ(v);
        } else {
            DmtToast.makeNeutralToast(this.h.f, "该作品不支持合拍").show();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        Aweme aweme = this.i;
        Context context = this.h.f;
        if (context == null) {
            return;
        }
        ShareDependService.LIZ.getClass();
        C1088560eKB c1088560eKBLJIIIZ = C1081320e8V.LIZ().LJIIIZ(aweme, this.c);
        if (c1088560eKBLJIIIZ != null) {
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("duet");
            builder.LIZJ("shoot_way", "duet");
            builder.LIZJ("enter_from", this.c);
            builder.LIZJ("enter_method", this.d);
            SharePackage sharePackage = new SharePackage(builder);
            C688270QsQ.LIZIZ = "long_press";
            String str = this.c;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            C688270QsQ.LIZ = str;
            c1088560eKBLJIIIZ.execute(context, sharePackage);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1092290eQC(Aweme duetAweme, ActionsManager actionsManager, boolean z) {
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        Intrinsics.checkNotNullParameter(duetAweme, "duetAweme");
        this.h = actionsManager;
        this.i = duetAweme;
        this.j = z;
        String str = duetAweme.duetOriginItemId;
        IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).duetAndDuetSingService().mobEvent(new DuetMobEventConfig("duet_entrance_show", str == null ? duetAweme.getAid() : str, duetAweme.getAid(), 0, "long_press", this.c, null, null, null, null, "duet", null, Integer.valueOf(C21629519e6.LIZJ(duetAweme))));
    }
}
