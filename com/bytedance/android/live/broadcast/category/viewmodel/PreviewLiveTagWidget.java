package com.bytedance.android.live.broadcast.category.viewmodel;

import X.AbstractC1444290nZw;
import X.C0C7G;
import X.C1408870meo;
import X.C1444350na2;
import X.C1445310nba;
import X.C1621630sBy;
import X.C2359291HGy;
import X.C280670AsY;
import X.C668970Q5s;
import X.C669020Q5x;
import X.InterfaceC1162204Zt;
import X.InterfaceC1443060nXx;
import X.InterfaceC1445080nbD;
import X.InterfaceC1485280oe3;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import Y.AObjectS167S0100000_30;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.CategoryScene;
import com.bytedance.android.live.broadcast.model.Challenge;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_VIDEO_KTV_ENABLE;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Set;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreviewLiveTagWidget extends PreviewCategoryWidget {
    public boolean A;
    public final Set<Integer> B;
    public final Lazy x;
    public final Lazy y;
    public final CompositeDisposable z;

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return "PreviewLiveTagWidget";
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3889;
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.z.clear();
    }

    public PreviewLiveTagWidget() {
        super(CategoryScene.VIDEO);
        this.x = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 111));
        this.y = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(125));
        this.z = new CompositeDisposable();
        this.B = SetsKt__SetsKt.setOf((Object[]) new Integer[]{1, 2, 3, 5, 11, 12, 3, 109});
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget, com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C280670AsY c280670AsYLIZIZ;
        Observable observableLIZLLL;
        Disposable disposableSubscribe;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtIm1;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        super.onCreate();
        C1408870meo c1408870meo = C1408870meo.LIZ;
        if (c1408870meo.getValue().intValue() > 0 && LIVE_VIDEO_KTV_ENABLE.INSTANCE.getValue().booleanValue()) {
            View view = this.contentView;
            if (view != null) {
                view.setBackground(null);
            }
            Integer value = c1408870meo.getValue();
            if (value != null && value.intValue() == 1) {
                View view2 = this.contentView;
                if (view2 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.c8i);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (textView != null) {
                    textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11aed2));
                }
                View view3 = this.contentView;
                if (view3 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.c8i);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                }
                TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
                if (textView2 != null) {
                    textView2.setEms(5);
                }
            }
        }
        Ah().al1().observe(this, new AObjectS167S0100000_30(this, 12));
        if (((C669020Q5x) C668970Q5s.N1.getValue(null, C668970Q5s.LIZ[376])).LIZ()) {
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) this.y.getValue();
            if (startLiveViewModel != null && (interfaceC1162204ZtIm1 = startLiveViewModel.im1()) != null) {
                DataContextExtensionKt.LIZ(interfaceC1162204ZtIm1, new ALambdaS886S0100000_2(this, 21));
            }
            View view4 = this.contentView;
            if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id._1bs_res_0x7f0ab208)) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 176));
            }
        }
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (c280670AsYLIZIZ = interfaceC1445080nbD.LIZIZ()) != null && (observableLIZLLL = c280670AsYLIZIZ.LIZLLL(InterfaceC1443060nXx.class)) != null && (disposableSubscribe = observableLIZLLL.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 114), 75))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.z);
        }
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget
    public final void Fh(CategoryNode categoryNode) {
        ((C1445310nba) this.x.getValue()).LIZJ(categoryNode);
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget
    public final void zh(CategoryScene categoryScene) {
        ((C1445310nba) this.x.getValue()).LIZ(categoryScene);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void uh(AbstractC1444290nZw titleType) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(titleType, "titleType");
        if ((titleType instanceof C1444350na2) && (viewGroup = this.containerView) != null) {
            viewGroup.setVisibility(4);
        }
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget
    public final void Dh(HashMap<CategoryScene, List<CategoryNode>> map) {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1 = Bh().vl1();
        if (interfaceC1162204ZtVl1 != null) {
            value = interfaceC1162204ZtVl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.SCREEN_RECORD) {
            return;
        }
        C1445310nba c1445310nba = (C1445310nba) this.x.getValue();
        if (map != null) {
            List<CategoryNode> list = map.get(c1445310nba.LIZJ);
            if (list != null) {
                list.isEmpty();
                return;
            }
            return;
        }
        c1445310nba.getClass();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        String str;
        if (liveMode == LiveMode.VIDEO) {
            HashMap<CategoryScene, List<CategoryNode>> value = Ah().Yk1().getValue();
            if (value == null || value.isEmpty()) {
                zh(CategoryScene.VIDEO);
            }
            CategoryNode value2 = Bh().il1().getValue();
            if (value2 != null && value2.challengeIdStr != null && value2 != null && value2.challengeName != null) {
                String str2 = value2.challengeIdStr;
                String str3 = value2.challengeName;
                Challenge value3 = Bh().cl1().getValue();
                if (value3 != null) {
                    str = value3.source;
                } else {
                    str = null;
                }
                if (Intrinsics.areEqual(str, "challenge")) {
                    return;
                }
                if (str2 != null && str2.length() > 0 && str3 != null && str3.length() > 0) {
                    Bh().cl1().setValue(new Challenge(str2, str3));
                    return;
                }
                Challenge value4 = Bh().cl1().getValue();
                if (value4 != null && value4.isCategoryBind) {
                    Bh().cl1().setValue(null);
                }
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.category.viewmodel.PreviewCategoryWidget
    public final void Eh(CategoryNode categoryNode) {
        LiveMode value;
        String str;
        boolean z;
        String currentUserIdStr;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl1;
        String currentUserIdStr2;
        super.Eh(categoryNode);
        if (categoryNode == null) {
            return;
        }
        ((C1445310nba) this.x.getValue()).LIZLLL(categoryNode);
        Bh().il1().setValue(categoryNode);
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtVl12 = Bh().vl1();
        LiveMode value2 = null;
        if (interfaceC1162204ZtVl12 != null) {
            value = interfaceC1162204ZtVl12.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.AUDIO) {
            return;
        }
        String str2 = categoryNode.challengeIdStr;
        String str3 = categoryNode.challengeName;
        Challenge value3 = Bh().cl1().getValue();
        if (value3 != null) {
            str = value3.source;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "challenge") && Intrinsics.areEqual(Ah().cl1().getValue(), Boolean.FALSE)) {
            return;
        }
        if (str2 != null && str2.length() > 0 && str3 != null && str3.length() > 0) {
            Challenge challenge = new Challenge(str2, str3);
            challenge.isCategoryBind = false;
            Bh().cl1().setValue(challenge);
        } else {
            Bh().cl1().setValue(null);
        }
        String challengeIdStr = Bh().il1().getValue().challengeIdStr;
        Intrinsics.checkNotNullExpressionValue(challengeIdStr, "challengeIdStr");
        if (challengeIdStr.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (!this.A && Intrinsics.areEqual(Ah().cl1().getValue(), Boolean.TRUE)) {
                ToastUtil.centerToast(R.string.__res_0x7f1192de);
                this.A = true;
            }
            HashMap map = new HashMap();
            InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            if (interfaceC1485280oe3User != null) {
                currentUserIdStr2 = interfaceC1485280oe3User.getCurrentUserIdStr();
            } else {
                currentUserIdStr2 = null;
            }
            map.put("anchor_id", String.valueOf(currentUserIdStr2));
            map.put("room_id", "");
            map.put("entrance_type", "live_take");
            map.put("tag_id", Bh().il1().getValue().challengeId.toString());
            map.put("tag_source", MiPushMessage.KEY_CONTENT);
            map.put("is_auto", ProfileManager.VERSION);
            map.put("creation_id", UUID.randomUUID().toString());
            C2359291HGy.LIZLLL().sendLog("livesdk_challenge_list_click", map, new Object[0]);
        }
        if (Intrinsics.areEqual(Ah().cl1().getValue(), Boolean.TRUE)) {
            HashMap map2 = new HashMap();
            InterfaceC1485280oe3 interfaceC1485280oe3User2 = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
            if (interfaceC1485280oe3User2 != null) {
                currentUserIdStr = interfaceC1485280oe3User2.getCurrentUserIdStr();
            } else {
                currentUserIdStr = null;
            }
            map2.put("anchor_id", String.valueOf(currentUserIdStr));
            map2.put("request_page", "live_start");
            map2.put(MiPushMessage.KEY_CONTENT, String.valueOf(categoryNode.title));
            StartLiveViewModel startLiveViewModelBh = Bh();
            if (startLiveViewModelBh != null && (interfaceC1162204ZtVl1 = startLiveViewModelBh.vl1()) != null) {
                value2 = interfaceC1162204ZtVl1.getValue();
            }
            map2.put("live_type", C0C7G.LIZ(value2));
            C2359291HGy.LIZLLL().sendLog("livesdk_room_content_select_click", map2, new Object[0]);
        }
    }
}
