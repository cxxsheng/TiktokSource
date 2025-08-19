package X;

import Y.ACListenerS6S0300000_4;
import android.content.Context;
import android.content.res.ColorStateList;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CompilationDistributionStyleExperiment;
import com.ss.android.ugc.aweme.ml.video.channel.extensions.MLVideoCommonMobExtentionsKt;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.awemepushapi.DefaultHubbleIHubblePushGuideServiceImpl;
import com.ss.ugc.aweme.ChanFeedVideoStruct;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.14II, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14II implements InterfaceC1687220ttl, C0W3M {
    public final View a;
    public final DuxImageView b;
    public final TextView c;
    public InterfaceC942300aWH d;
    public long e;
    public final C0W3N f;
    public final AbstractC1074370dxI g;

    @Override // X.InterfaceC1687220ttl
    public final void unBind() {
        EventBusWrapper.unregister(this);
    }

    public C14II(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.a = rootView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ory);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.oa__res_0x7f0a5ff4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        C0W3N c0w3n = new C0W3N();
        this.f = c0w3n;
        C1074380dxJ c1074380dxJ = new C1074380dxJ();
        this.g = c1074380dxJ;
        c0w3n.bindModel(c1074380dxJ);
        c0w3n.LJJ(this);
    }

    public final void LIZJ(long j) {
        String strLIZIZ;
        int i;
        TextView textView = this.c;
        if (j <= 0) {
            strLIZIZ = "赞";
        } else {
            strLIZIZ = C1HGI.LIZIZ(j);
            Intrinsics.checkNotNullExpressionValue(strLIZIZ, "getDisplayCount2(...)");
        }
        textView.setText(strLIZIZ);
        View view = this.a;
        Context context = UGFileUtilsKt.getContext();
        if (this.b.isSelected()) {
            i = R.string.__res_0x7f115da9;
        } else {
            i = R.string.__res_0x7f115daa;
        }
        view.setContentDescription(context.getString(i, this.c.getText()));
    }

    @Override // X.C0W3M
    public final void onItemDiggFailed(Exception exc) {
        boolean zIsSelected = this.b.isSelected();
        this.b.setSelected(!zIsSelected);
        if (zIsSelected) {
            long j = this.e - 1;
            this.e = j;
            LIZJ(j);
        } else {
            long j2 = this.e + 1;
            this.e = j2;
            LIZJ(j2);
        }
    }

    @Override // X.C0W3M
    public final void onItemDiggSuccess(Pair<String, Integer> pair) {
        String aid;
        Aweme aweme;
        Aweme aweme2;
        int iIntValue;
        Integer num;
        InterfaceC942300aWH interfaceC942300aWH = this.d;
        if (interfaceC942300aWH != null && (aweme2 = interfaceC942300aWH.getAweme()) != null) {
            if (pair != null && (num = pair.second) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            aweme2.setUserDigg(iIntValue);
        }
        InterfaceC942300aWH interfaceC942300aWH2 = this.d;
        if (interfaceC942300aWH2 != null && (aweme = interfaceC942300aWH2.getAweme()) != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        EventBusWrapper.post(new C21629419e5(13, aid));
        DefaultHubbleIHubblePushGuideServiceImpl.LIZJ().LIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0053  */
    @org.greenrobot.eventbus.Subscribe
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onVideoEvent(X.C21629419e5 r4) {
        /*
            r3 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            int r1 = r4.LIZ
            r0 = 13
            if (r1 != r0) goto L4d
            com.bytedance.dux.image.DuxImageView r2 = r3.b
            X.0aWH r0 = r3.d
            if (r0 == 0) goto L53
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L53
            int r1 = r0.getUserDigg()
            r0 = 1
            if (r1 != r0) goto L53
        L1e:
            r2.setSelected(r0)
            X.0aWH r0 = r3.d
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
            if (r0 == 0) goto L50
            com.ss.android.ugc.aweme.feed.model.AwemeStatistics r0 = r0.getStatistics()
            if (r0 == 0) goto L50
            long r0 = r0.getDiggCount()
        L35:
            r3.e = r0
            r3.LIZJ(r0)
            X.0aWH r0 = r3.d
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
        L42:
            boolean r0 = X.C1695730u7U.LIZLLL(r0)
            if (r0 != 0) goto L55
            android.view.View r0 = r3.a
            com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
        L4d:
            return
        L4e:
            r0 = 0
            goto L42
        L50:
            r0 = 0
            goto L35
        L53:
            r0 = 0
            goto L1e
        L55:
            android.view.View r0 = r3.a
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIIIZZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14II.onVideoEvent(X.19e5):void");
    }

    @Override // X.InterfaceC1687220ttl
    public final void LIZ(C2Model c2Model) {
        InterfaceC942300aWH interfaceC942300aWH;
        boolean z;
        long diggCount;
        AwemeStatistics statistics;
        InterfaceC942300aWH interfaceC942300aWH2;
        Aweme aweme;
        boolean z2 = c2Model instanceof InterfaceC942300aWH;
        Aweme aweme2 = null;
        if (z2 && (interfaceC942300aWH = (InterfaceC942300aWH) c2Model) != null) {
            this.d = interfaceC942300aWH;
            if (z2 && (interfaceC942300aWH2 = (InterfaceC942300aWH) c2Model) != null && (aweme = interfaceC942300aWH2.getAweme()) != null) {
                if (aweme.lvideoBrief != null) {
                    ViewExtensionsKt.makeGone(this.a);
                    return;
                } else if (C1699130uCy.LJ(aweme) && CompilationDistributionStyleExperiment.LIZ()) {
                    ViewExtensionsKt.makeGone(this.a);
                    return;
                }
            }
            EventBusWrapper.register(this);
            InterfaceC942300aWH interfaceC942300aWH3 = this.d;
            if (interfaceC942300aWH3 != null) {
                aweme2 = interfaceC942300aWH3.getAweme();
            }
            ViewExtensionsKt.LJIIIIZZ(this.a);
            DuxImageView duxImageView = this.b;
            if (aweme2 != null && aweme2.isLike()) {
                z = true;
            } else {
                z = false;
            }
            duxImageView.setSelected(z);
            if (aweme2 != null && (statistics = aweme2.getStatistics()) != null) {
                diggCount = statistics.getDiggCount();
            } else {
                diggCount = 0;
            }
            this.e = diggCount;
            LIZJ(diggCount);
            if (!C1695730u7U.LIZLLL(aweme2)) {
                ViewExtensionsKt.makeGone(this.a);
            } else {
                ViewExtensionsKt.LJIIIIZZ(this.a);
            }
            if (((Number) CardUIOpt.LIZ.getValue()).intValue() != 2) {
                View view = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS6S0300000_4(view, aweme2, this, 85));
            }
            if (C2384211IEu.LIZIZ.LJII()) {
                this.c.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.getContext(), R.color.__res_0x7f060097));
                DuxImageView duxImageView2 = this.b;
                int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                ViewGroup.LayoutParams layoutParams = duxImageView2.getLayoutParams();
                if (layoutParams == null) {
                    layoutParams = new ViewGroup.LayoutParams(iRoundToInt, iRoundToInt);
                }
                layoutParams.height = iRoundToInt;
                layoutParams.width = iRoundToInt;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView2, layoutParams);
                duxImageView2.setImageTintList(ColorStateList.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxImageView2.getRootView().getContext(), R.color.__res_0x7f060097)));
            }
            C1BG0.LIZIZ(this.b);
            return;
        }
        ViewExtensionsKt.makeGone(this.a);
    }

    public final void LIZIZ(final Aweme aweme) {
        Context context;
        int i;
        String str;
        String str2;
        String aid;
        if (aweme == null || (context = this.a.getContext()) == null || !C2252608lN.LIZ(context, aweme, new AccountProxyService.OnLoginCallback() { // from class: X.08MS
            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
            }

            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
            public final void onResultOK() {
                this.a.LIZIZ(aweme);
            }
        })) {
            return;
        }
        boolean zIsSelected = this.b.isSelected();
        boolean z = !zIsSelected;
        this.b.setSelected(z);
        if (zIsSelected) {
            long j = this.e - 1;
            this.e = j;
            LIZJ(j);
            i = 0;
        } else {
            long j2 = this.e + 1;
            this.e = j2;
            LIZJ(j2);
            i = 1;
        }
        if (z) {
            str = "like";
        } else {
            str = "like_cancel";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        MLVideoCommonMobExtentionsKt.LIZ(aweme, "homepage_mediumvideo", eventMapBuilderNewBuilder);
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_card");
        if (C2384211IEu.LIZIZ.LJII()) {
            eventMapBuilderNewBuilder.appendParam("is_medium_video_list", ProfileManager.VERSION);
        }
        ChanFeedVideoStruct chanFeedVideoStruct = aweme.chanFeedVideo;
        if (chanFeedVideoStruct != null) {
            str2 = chanFeedVideoStruct.yummeBoostId;
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            eventMapBuilderNewBuilder.appendParam("boost_task_id", str2);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.card.common.DiggViewPresenter", "com.ss.android.ugc.aweme.ml.video.channel.card.common.DiggViewPresenter", "mobDiggClick", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Z)V", "0");
        if (aweme.isAwemeFromXiGua()) {
            AbstractC1074370dxI abstractC1074370dxI = this.g;
            if (abstractC1074370dxI != null) {
                abstractC1074370dxI.LJIILIIL(1);
            }
        } else {
            AbstractC1074370dxI abstractC1074370dxI2 = this.g;
            if (abstractC1074370dxI2 != null) {
                abstractC1074370dxI2.LJIILIIL(0);
            }
        }
        C0W3N c0w3n = this.f;
        if (c0w3n != null && c0w3n.LJJJJL()) {
            C0W3N c0w3n2 = this.f;
            String aid2 = aweme.getAid();
            if (aid2 == null) {
                aid2 = "";
            }
            boolean zIsAwemeFromXiGua = aweme.isAwemeFromXiGua();
            Aweme forwardItem = aweme.getForwardItem();
            if (forwardItem != null) {
                aid = forwardItem.getAid();
            } else {
                aid = null;
            }
            C817240Vux.LIZ(c0w3n2, aid2, i, zIsAwemeFromXiGua, aid, "homepage_mediumvideo", 0, null, null, 448);
            return;
        }
        C0W3N c0w3n3 = this.f;
        if (c0w3n3 == null) {
            return;
        }
        c0w3n3.sendRequest(aweme.getAid(), Integer.valueOf(i), "homepage_mediumvideo", 0);
    }
}
