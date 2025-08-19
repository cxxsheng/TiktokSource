package X;

import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ToolsDetailServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NewFaceSticker;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.ShareExtService;
import com.ss.android.ugc.aweme.share.ShareExtServiceImpl;
import com.ss.android.ugc.aweme.sticker.model.NewFaceStickerBean;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eOB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1091040eOB extends OptionAction implements InterfaceC414700G7t, InterfaceC1369005Hh {
    public static final /* synthetic */ int l = 0;
    public final NewFaceSticker h;
    public final String i;
    public final String j;
    public final boolean k;

    @Override // X.InterfaceC1369005Hh
    public final void LJIIL() {
        LJFF("recall");
    }

    public final boolean LJ() {
        if (this.i.length() > 0 && this.j.length() > 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1369005Hh
    public final void LJIIIIZZ() {
        if (LJ()) {
            ToolsDetailServiceImpl.LJJIJIIJI().LJ(this.i, this.j, true, this);
            LJFF("cancel_confirm");
        }
    }

    @Override // X.InterfaceC414700G7t
    public final void onSuccess() {
        int i;
        Aweme aweme = this.b;
        if (aweme != null) {
            aweme.selectedAsEffectCover = !this.k;
        }
        Context context = this.a.f;
        if (this.k) {
            i = R.string.__res_0x7f111a72;
        } else {
            i = R.string.__res_0x7f111a73;
        }
        DmtToast.makeNeutralToast(context, i).show();
        EventBusWrapper.post(new C1091080eOF(this.i, Intrinsics.areEqual(this.a.e, "long_press")));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1091040eOB(ActionsManager actionsManager) {
        boolean z;
        String aid;
        NewFaceStickerBean stickerEntranceInfo;
        super(actionsManager);
        Intrinsics.checkNotNullParameter(actionsManager, "actionsManager");
        String str = null;
        this.h = null;
        Aweme aweme = this.b;
        if (aweme != null && (stickerEntranceInfo = aweme.getStickerEntranceInfo()) != null) {
            str = stickerEntranceInfo.id;
        }
        String str2 = "";
        this.i = str == null ? "" : str;
        Aweme aweme2 = this.b;
        if (aweme2 != null && (aid = aweme2.getAid()) != null) {
            str2 = aid;
        }
        this.j = str2;
        Aweme aweme3 = this.b;
        if (aweme3 != null) {
            z = aweme3.selectedAsEffectCover;
        } else {
            z = false;
        }
        this.k = z;
    }

    public final void LJFF(String str) {
        Aweme aweme;
        String uid;
        User author;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.a.c);
        eventMapBuilderNewBuilder.appendParam("enter_method", "long_press");
        eventMapBuilderNewBuilder.appendParam("action_type", str);
        eventMapBuilderNewBuilder.appendParam("group_id", this.j);
        eventMapBuilderNewBuilder.appendParam("prop_id", this.i);
        NewFaceSticker newFaceSticker = this.h;
        if ((newFaceSticker == null || (uid = newFaceSticker.getOwnerId()) == null) && ((aweme = this.a.b) == null || (author = aweme.getAuthor()) == null || (uid = author.getUid()) == null)) {
            uid = "";
        }
        eventMapBuilderNewBuilder.appendParam("author_id", uid);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("set_prop_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.EffectSetCoverAction", "com.ss.android.ugc.aweme.feed.ui.masklayer2.action.EffectSetCoverAction", "mobClick", "(Ljava/lang/String;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction
    public final void LIZ(View v) {
        String str;
        Intrinsics.checkNotNullParameter(v, "v");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("button clicked. isCanceling = ");
        sb.append(this.k);
        sb.append("; stickerIdToUse = ");
        sb.append(this.i);
        sb.append("; awemeIdToUse = ");
        sb.append(this.j);
        CrashlyticsWrapper.log("EffectSetCoverAction", StringBuilderCache.release(sb));
        if (this.k) {
            str = "cancel";
        } else {
            str = "click";
        }
        LJFF(str);
        if (this.k) {
            C1091580eP3 c1091580eP3 = new C1091580eP3(v.getContext().getString(R.string.__res_0x7f111a71), v.getContext().getString(R.string.__res_0x7f111a1f), this, Integer.valueOf(R.style.__res_0x7f1206e0), 4);
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                ShareExtServiceImpl.LJJIJL().LJIIIZ(topActivity, c1091580eP3);
                return;
            }
            ShareExtService shareExtServiceLJJIJL = ShareExtServiceImpl.LJJIJL();
            Context context = v.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            shareExtServiceLJJIJL.LJIIIZ(context, c1091580eP3);
            return;
        }
        if (this.b == null || !LJ()) {
            return;
        }
        ToolsDetailServiceImpl.LJJIJIIJI().LJ(this.i, this.j, false, this);
    }

    @Override // X.InterfaceC414700G7t
    public final void onFail(int i, String str) {
        int i2;
        Context context = this.a.f;
        if (this.k) {
            i2 = R.string.__res_0x7f111bf6;
        } else {
            i2 = R.string.__res_0x7f111c2a;
        }
        DmtToast.makeNeutralToast(context, i2).show();
    }
}
