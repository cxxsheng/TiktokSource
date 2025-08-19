package com.bytedance.android.gamecp.business.gamedetail.component.lynx;

import X.C1478570oTE;
import X.C19600511fc;
import X.C19616711iE;
import X.C19619511ig;
import X.C19622411j9;
import X.C19626811jr;
import X.C19634111l2;
import X.C19634211l3;
import X.C19641711mG;
import X.C19641811mH;
import X.C19649911na;
import X.C19654111oG;
import X.C19664911q0;
import X.C826900WPd;
import X.InterfaceC19653811oD;
import Y.AConsumerS126S0100000_39;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import android.view.Window;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.lynx.GameDetailLynxWidget;
import com.bytedance.android.gamecp.business.gamedetail.view.GameDetailLynxCardContainer;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.sve_core.WidgetEffect;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ttm.player.MediaPlayer;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import kotlin.jvm.internal.AFLambdaS453S0000000_39;
import kotlin.jvm.internal.ALambdaS512S0200000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.ALambdaS976S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class GameDetailLynxWidget<T extends C19654111oG> extends BaseGameDetailWidget<T> {
    public final C19619511ig n;
    public final C19664911q0 o;
    public GameDetailLynxCardContainer p;
    public GameDetailLynxCard q;
    public Integer r;
    public final CompositeDisposable s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f5440t;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d13d5;
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onUnMount() {
        super.onUnMount();
        this.s.dispose();
        GameDetailLynxCard gameDetailLynxCard = this.q;
        if (gameDetailLynxCard != null) {
            gameDetailLynxCard.LJFF();
        }
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.ies.sve_list.RecyclerViewItemWidget, com.bytedance.ies.sve_core.PureWidget
    public final void onMount() {
        GameDetailLynxCardContainer gameDetailLynxCardContainer;
        super.onMount();
        View view = this.contentView;
        GameDetailLynxCard gameDetailLynxCard = null;
        if (view != null) {
            gameDetailLynxCardContainer = (GameDetailLynxCardContainer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.qay);
        } else {
            gameDetailLynxCardContainer = null;
        }
        this.p = gameDetailLynxCardContainer;
        View view2 = this.contentView;
        if (view2 != null) {
            gameDetailLynxCard = (GameDetailLynxCard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.qax);
        }
        this.q = gameDetailLynxCard;
        Integer num = this.r;
        if (num != null) {
            int iIntValue = num.intValue();
            View view3 = this.contentView;
            if (view3 != null) {
                view3.setBackgroundColor(iIntValue);
            }
        }
        GameDetailLynxCard gameDetailLynxCard2 = this.q;
        if (gameDetailLynxCard2 != null) {
            gameDetailLynxCard2.setPreLoadEnabled(true);
        }
        C19641811mH value = C19641711mG.LIZ.getValue();
        if (value != null && value.LJIIIIZZ()) {
            GameDetailLynxCardContainer gameDetailLynxCardContainer2 = this.p;
            if (gameDetailLynxCardContainer2 != null) {
                gameDetailLynxCardContainer2.a = C826900WPd.LJII();
                gameDetailLynxCardContainer2.b = true;
            }
            UtilityKotlinExtentionsKt.LJI(2000L, false, false, new ALambdaS870S0100000_39((GameDetailLynxWidget) this, 102));
        }
        GameDetailLynxCard gameDetailLynxCard3 = this.q;
        if (gameDetailLynxCard3 != null) {
            gameDetailLynxCard3.setCardLifeCycle(new InterfaceC19653811oD(this) { // from class: X.11oI
                public final /* synthetic */ GameDetailLynxWidget<T> LIZ;

                @Override // X.InterfaceC19653811oD
                public final void onLoadFail() {
                    String str;
                    C19654111oG c19654111oG = (C19654111oG) this.LIZ.props();
                    if (c19654111oG == null || (str = c19654111oG.LIZJ) == null) {
                        str = "";
                    }
                    C1478570oTE.LIZ().LIZIZ(new C961480b1D(AnonymousClass0296.LIZ(str), false));
                    GameDetailLynxCardContainer gameDetailLynxCardContainer3 = this.LIZ.p;
                    if (gameDetailLynxCardContainer3 != null && gameDetailLynxCardContainer3.a > 0 && gameDetailLynxCardContainer3.b) {
                        gameDetailLynxCardContainer3.a = 0;
                        TimonTransmit.android_view_View_post(gameDetailLynxCardContainer3, new C041O(gameDetailLynxCardContainer3));
                    }
                }

                @Override // X.InterfaceC19653811oD
                public final void onLoadSuccess() {
                    String str;
                    C19654111oG c19654111oG = (C19654111oG) this.LIZ.props();
                    if (c19654111oG == null || (str = c19654111oG.LIZJ) == null) {
                        str = "";
                    }
                    C1478570oTE.LIZ().LIZIZ(new C961480b1D(AnonymousClass0296.LIZ(str), true));
                }

                {
                    this.LIZ = this;
                }
            });
        }
        GameDetailLynxCard gameDetailLynxCard4 = this.q;
        if (gameDetailLynxCard4 != null) {
            gameDetailLynxCard4.k = new ALambdaS923S0100000_39((GameDetailLynxWidget) this, (GameDetailLynxWidget<C19654111oG>) 148);
        }
        final Store storeObtainStore = obtainStore();
        final ALambdaS976S0100000_39 aLambdaS976S0100000_39 = new ALambdaS976S0100000_39(this, (GameDetailLynxWidget<C19654111oG>) 10);
        a1(new WidgetEffect(storeObtainStore, aLambdaS976S0100000_39) { // from class: X.11oJ
            public final Function2<String, Object, Unit> d;

            @Override // X.InterfaceC19675411rh
            public final void LIZ(InterfaceC19618211iT action) {
                Intrinsics.checkNotNullParameter(action, "action");
                if (action instanceof C1758370vkW) {
                    int i = ((C1758370vkW) action).LIZ;
                    if (i == 0) {
                        this.d.invoke("gamecpCardSlidingStateUpdate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gameDetailViewSlidingState", 0)));
                    } else {
                        if (i != 1) {
                            return;
                        }
                        this.d.invoke("gamecpCardSlidingStateUpdate", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("gameDetailViewSlidingState", 1)));
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(storeObtainStore);
                Intrinsics.checkNotNullParameter(storeObtainStore, "store");
                Intrinsics.checkNotNullParameter(aLambdaS976S0100000_39, "sendJsEvent");
                this.d = aLambdaS976S0100000_39;
            }
        }, AFLambdaS397S0000000_39.get$arr$(187));
        this.s.add(C1478570oTE.LIZ().LIZJ(C19616711iE.class).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39((GameDetailLynxWidget) this, (GameDetailLynxWidget<C19654111oG>) MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO), 43)));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget, com.bytedance.android.gamecp.business.monitor.widget.BaseMonitorRecyclerItemWidget, X.InterfaceC19672311rC
    /* renamed from: Jh, reason: merged with bridge method [inline-methods] */
    public final void J4(T props) {
        Intrinsics.checkNotNullParameter(props, "props");
        super.J4(props);
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.lynx.GameDetailLynxWidget$onUpdate$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19654111oG) obj).LJIILIIL;
            }
        }, AFLambdaS453S0000000_39.get$arr$(49), new ALambdaS923S0100000_39((GameDetailLynxWidget) this, (GameDetailLynxWidget<C19654111oG>) 149));
        k2(props, new PropertyReference1Impl() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.lynx.GameDetailLynxWidget$onUpdate$3
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C19654111oG) obj).LIZJ;
            }
        }, new ALambdaS976S0100000_39(this, (GameDetailLynxWidget<C19654111oG>) 11), new ALambdaS512S0200000_39(this, (GameDetailLynxWidget<int>) props, 63));
    }

    @Override // com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget
    public final void Ih(boolean z, DetailPageViewItemProps data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public final void Kh(String str, T t2) {
        String str2;
        float width;
        Activity activity;
        View viewFindViewById;
        C19649911na c19649911na;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String str3;
        C19619511ig c19619511ig = this.n;
        if (c19619511ig != null && (str3 = c19619511ig.LJJIJ) != null) {
            FMPMonitorTracker fMPMonitorTracker = FMPMonitorTracker.LIZ;
            FMPMonitorTracker.LJIIL(str3, t2.LIZIZ, "lynx_load_begin", "lynx_load_duration");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLoadLynxNow ");
        sb.append(t2.LIZIZ);
        GameCPLogger.LIZJ("GameDetailLynxWidget", StringBuilderCache.release(sb));
        GameDetailLynxCard gameDetailLynxCard = this.q;
        if (gameDetailLynxCard != null) {
            gameDetailLynxCard.j = t2.LJI;
        }
        String str4 = "0";
        String strLIZ = "";
        if (str != null) {
            String str5 = t2.LJFF;
            if (str5 == null) {
                str5 = "";
            }
            String str6 = t2.LJI;
            if (str6 == null) {
                str6 = "";
            }
            String str7 = t2.LJII;
            if (str7 == null) {
                str7 = "";
            }
            String string = Integer.valueOf(t2.LJIIJ).toString();
            if (string == null) {
                string = "0";
            }
            String str8 = t2.LJIIIIZZ;
            String str9 = t2.LJIIIZ;
            if (str9 == null) {
                str9 = "{}";
            }
            String str10 = t2.LJIIJJI;
            if (str10 == null) {
                str10 = "";
            }
            String str11 = t2.LJIIL;
            if (str11 != null) {
                strLIZ = str11;
            }
            strLIZ = C19600511fc.LIZ(str, str5, str6, str7, string, str8, str9, str10, strLIZ);
        }
        String string2 = Uri.parse(strLIZ).buildUpon().build().toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        C19626811jr c19626811jr = (C19626811jr) useConstant(C19634111l2.LIZIZ);
        C19619511ig c19619511ig2 = (C19619511ig) useConstant(C19634211l3.LIZIZ);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("cardInfo", t2.LIZLLL);
        linkedHashMap.put("gameDetailCommonParams", t2.LJ);
        C19622411j9.LIZ.getClass();
        JSONObject jSONObjectLIZ = C19622411j9.LIZ(this);
        if (Intrinsics.areEqual(t2.LIZIZ, "header_section")) {
            C19664911q0 c19664911q0 = this.o;
            float width2 = 0.0f;
            if (c19664911q0 != null && (c19649911na = c19664911q0.LIZ) != null && (window = c19649911na.LJFF) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.izz)) != null) {
                width = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth();
            } else {
                width = 0.0f;
            }
            if (width == 0.0f) {
                Context context = this.contentView.getContext();
                if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null && (viewFindViewById = activity.findViewById(R.id.izz)) != null) {
                    width2 = viewFindViewById.getWidth();
                }
                width = width2;
            }
            jSONObjectLIZ.put("is_show_video_cover", new JSONObject(c19619511ig2.LJJJ).optInt("is_show_video_cover", 1));
            jSONObjectLIZ.put("game_detail_content_width", (int) ((width / this.context.getResources().getDisplayMetrics().density) + 0.5f));
        }
        linkedHashMap.put("detailPageInitialData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
        if (c19626811jr.LJI) {
            str4 = ProfileManager.VERSION;
        }
        linkedHashMap.put("isFromCache", str4);
        GameDetailLynxCard gameDetailLynxCard2 = this.q;
        if (gameDetailLynxCard2 != null) {
            GameDetailLynxCard.LIZJ(gameDetailLynxCard2, string2, linkedHashMap);
        }
        C19619511ig c19619511ig3 = this.n;
        if (c19619511ig3 != null && (str2 = c19619511ig3.LJJIJ) != null) {
            FMPMonitorTracker fMPMonitorTracker2 = FMPMonitorTracker.LIZ;
            FMPMonitorTracker.LJIIJJI(str2, t2.LIZIZ, "lynx_load_begin");
        }
    }

    public GameDetailLynxWidget(C19619511ig c19619511ig, C19664911q0 c19664911q0, String str) {
        super(null, null, str, 2);
        this.n = c19619511ig;
        this.o = c19664911q0;
        this.s = new CompositeDisposable();
    }
}
