package X;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.longpresspanel.ItemIdentity;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.aweme.feed.model.LongPressPanelClickEvent;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.OptionsDialogV2;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.FunsShareAction;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eDE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1084250eDE implements IImContactService.ILoadCallback {
    public final /* synthetic */ OptionsDialogV2 LIZ;

    public C1084250eDE(OptionsDialogV2 optionsDialogV2) {
        this.LIZ = optionsDialogV2;
    }

    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
    public final void onLoadError(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.LIZ.mNeedMoreFriendCell = false;
        OptionsDialogV2 optionsDialogV2 = this.LIZ;
        optionsDialogV2.addOptionItemView(optionsDialogV2.mOptionItems);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [com.ss.android.ugc.aweme.feed.ui.masklayer2.action.IMShareAction] */
    /* JADX WARN: Type inference failed for: r10v1, types: [com.ss.android.ugc.aweme.feed.ui.masklayer2.action.OptionAction] */
    /* JADX WARN: Type inference failed for: r10v2, types: [X.0e7i] */
    @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
    public final void onLoadSuccess(final List<IMContact> list) {
        LinearLayout mOptionsView;
        ViewTreeObserver viewTreeObserver;
        ?? iMShareAction;
        Room roomLIZ;
        Map<String, String> map;
        String str;
        Intrinsics.checkNotNullParameter(list, "list");
        if (C1093580eSH.LIZIZ.getCommonService().LJFF(this.LIZ.aweme)) {
            OptionsDialogV2 optionsDialogV2 = this.LIZ;
            optionsDialogV2.insertShareToDairyToFirst(optionsDialogV2.mOptionItems);
        }
        C1092500eQX c1092500eQXLJJIL = this.LIZ.getMActionsManager().LJJIL(this.LIZ.getConfig().LJIJ());
        if (c1092500eQXLJJIL != null) {
            this.LIZ.mOptionItems.add(c1092500eQXLJJIL);
        }
        boolean z = false;
        C1092560eQd c1092560eQdLJJIJ = this.LIZ.getMActionsManager().LJJIJ(false);
        if (c1092560eQdLJJIJ != null) {
            this.LIZ.mOptionItems.add(c1092560eQdLJJIJ);
        }
        SharedPreferences sharedPreferences = C930060aCX.LIZ;
        Aweme aweme = this.LIZ.aweme;
        if (aweme != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme)) != null && (map = roomLIZ.anchorAbMap) != null && (str = map.get("allow_shared_to_fans")) != null && str.equals("true") && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            OptionsDialogV2 optionsDialogV22 = this.LIZ;
            List<AbstractC1083370eBo> list2 = optionsDialogV22.mOptionItems;
            ActionsManager mActionsManager = optionsDialogV22.getMActionsManager();
            mActionsManager.getClass();
            list2.add(new C1084270eDG(new FunsShareAction(mActionsManager), ItemIdentity.SHARE_FANS));
        }
        OptionsDialogV2 optionsDialogV23 = this.LIZ;
        List<AbstractC1083370eBo> list3 = optionsDialogV23.mOptionItems;
        for (IMContact contact : list) {
            ActionsManager mActionsManager2 = optionsDialogV23.getMActionsManager();
            LongPressDialogConfig config = optionsDialogV23.getConfig();
            mActionsManager2.getClass();
            Intrinsics.checkNotNullParameter(contact, "contact");
            if (config != null && Intrinsics.areEqual(config.LJIILLIIL(), Boolean.TRUE)) {
                LongPressPanelClickEvent longPressPanelClickEvent = LongPressPanelClickEvent.CLICK_IM_SHARE;
                Function2<LongPressPanelClickEvent, Bundle, Unit> function2LJJIIJ = config.LJJIIJ();
                Bundle bundle = new Bundle();
                bundle.putStringArray("conversation_ids", (String[]) IMProxy.get().getShareService().LJIILL(new IMContact[]{contact}).toArray(new String[0]));
                if (C0MZA.LIZ()) {
                    bundle.putString("im_share_enter_from", "camera");
                    bundle.putString("im_take_message_enter_method", "long_press");
                }
                bundle.putString("im_share_enter_method", mActionsManager2.e);
                bundle.putString("im_share_enter_from", mActionsManager2.c);
                bundle.putString("im_share_panel_type", mActionsManager2.j);
                iMShareAction = new C1080830e7i(mActionsManager2, contact, longPressPanelClickEvent, function2LJJIIJ, bundle);
            } else {
                iMShareAction = new IMShareAction(mActionsManager2, contact, false, null, null, 28);
                iMShareAction.n = true;
            }
            list3.add(new C1083310eBi(contact, iMShareAction));
        }
        OptionsDialogV2 optionsDialogV24 = this.LIZ;
        if (optionsDialogV24.mNeedMoreFriendCell && (optionsDialogV24.getConfig().LJIJJLI() || list.size() > 0)) {
            z = true;
        }
        optionsDialogV24.mNeedMoreFriendCell = z;
        View mRootView = this.LIZ.getMRootView();
        if (mRootView != null && (viewTreeObserver = mRootView.getViewTreeObserver()) != null) {
            final OptionsDialogV2 optionsDialogV25 = this.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver, new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0eDF
                @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                public final void onGlobalLayout() {
                    ViewTreeObserver viewTreeObserver2;
                    C1082700eAj.LIZ((optionsDialogV25.mNeedMoreFriendCell ? 1 : 0) + list.size(), optionsDialogV25.initTime, System.currentTimeMillis(), false);
                    try {
                        View mRootView2 = optionsDialogV25.getMRootView();
                        if (mRootView2 != null && (viewTreeObserver2 = mRootView2.getViewTreeObserver()) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver2, this);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ui.mas1.OptionsDialogV2$addOptionItemView$callBack$1$onLoadSuccess$4", "onGlobalLayout", "java/lang/Exception", ProfileManager.VERSION);
                        C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                        String strValueOf = String.valueOf(e.getMessage());
                        c2318031Fhe.getClass();
                        C2318031Fhe.LIZIZ("OptionsDialogV2", strValueOf, null);
                    }
                }
            });
        }
        this.LIZ.fetchActiveStatus(list);
        OptionsDialogV2 optionsDialogV26 = this.LIZ;
        optionsDialogV26.addOptionItemView(optionsDialogV26.mOptionItems);
        Function2<LongPressPanelClickEvent, Bundle, Unit> function2LJJIIJ2 = this.LIZ.getConfig().LJJIIJ();
        if (function2LJJIIJ2 != null) {
            function2LJJIIJ2.invoke(LongPressPanelClickEvent.ON_DIALOG_SHOW, null);
        }
        if (this.LIZ.getConfig().LJIIJJI() != -1 && (mOptionsView = this.LIZ.getMOptionsView()) != null) {
            mOptionsView.setPadding(mOptionsView.getPaddingLeft(), mOptionsView.getPaddingTop(), mOptionsView.getPaddingRight(), this.LIZ.getConfig().LJIIJJI());
        }
    }
}
