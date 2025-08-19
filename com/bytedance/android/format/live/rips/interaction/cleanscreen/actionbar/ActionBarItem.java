package com.bytedance.android.format.live.rips.interaction.cleanscreen.actionbar;

import X.AbstractC2277711Dyo;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.format.live.rips.api.IFormatLiveInputApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLivePlayType;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.formatapi.service.IFormatOuterService;
import com.bytedance.android.formatimpl.service.FormatOuterService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.dux.toast.DuxToast;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedHashMap;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class ActionBarItem {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ActionBarItem[] $VALUES;
    public static final ActionBarItem EnterFormatItem;
    public static final ActionBarItem LocalServiceItem;
    public static final ActionBarItem ShopCartItem;
    public final AbstractC2277711Dyo action;
    public final int iconRes;
    public final int id;
    public final int priority = 1;

    public static EnumEntries<ActionBarItem> getEntries() {
        return $ENTRIES;
    }

    public final AbstractC2277711Dyo getAction() {
        return this.action;
    }

    public final int getIconRes() {
        return this.iconRes;
    }

    public final int getId() {
        return this.id;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static ActionBarItem[] values() {
        return (ActionBarItem[]) $VALUES.clone();
    }

    static {
        ActionBarItem actionBarItem = new ActionBarItem("EnterFormatItem", 0, R.drawable.__res_0x7f08203d, R.id.jg3, new AbstractC2277711Dyo() { // from class: X.1Dyu
            public View LIZIZ;

            @Override // X.AbstractC2277711Dyo
            public final void LIZ(FormatLivePlayInfo.Product product, FormatLiveLogServiceLogic formatLiveLogServiceLogic) {
            }

            @Override // X.AbstractC2277711Dyo
            public final void LJ(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                EventBusWrapper.register(this);
                this.LIZIZ = view;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.icon);
                Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
                layoutParams.width = (int) C1752906my.LIZ(view.getContext(), 28.0f);
                layoutParams.height = (int) C1752906my.LIZ(view.getContext(), 28.0f);
            }

            @Override // X.AbstractC2277711Dyo
            public final void LJFF(View view) {
                InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
                FormatLiveRoom value;
                FormatLiveRoom.AvatarInfo avatarInfo;
                Long lValueOf;
                Intrinsics.checkNotNullParameter(view, "view");
                C2277931DzA c2277931DzALIZJ = AbstractC2277711Dyo.LIZJ(view);
                if (c2277931DzALIZJ != null && (interfaceC1162704ZyPl1 = c2277931DzALIZJ.pl1()) != null && (value = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value.getAvatarInfo()) != null && (lValueOf = Long.valueOf(avatarInfo.getFormatId())) != null) {
                    long jLongValue = lValueOf.longValue();
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C2202681B2p c2202681B2p = new C2202681B2p(context, jLongValue, 0L);
                    Bundle bundle = new Bundle();
                    bundle.putString("enter_from", "avatar_live_page");
                    bundle.putString("enter_method", "format_entrance");
                    c2202681B2p.LJ = bundle;
                    IFormatOuterService iFormatOuterServiceLJIIIIZZ = FormatOuterService.LJIIIIZZ();
                    if (iFormatOuterServiceLJIIIIZZ == null) {
                        DuxToast.showText(view.getContext(), "暂时无法访问，请稍后再试");
                    } else {
                        iFormatOuterServiceLJIIIIZZ.LJI();
                        C2202641B2l.LIZ.LIZ(c2202681B2p);
                    }
                }
            }

            @Override // X.AbstractC2277711Dyo
            public final boolean LIZIZ(int i, FormatLiveRoom formatLiveRoom) {
                long jLongValue;
                FormatLiveRoom.AvatarInfo avatarInfo;
                FormatLiveRoom.AvatarInfo avatarInfo2;
                Long longOrNull;
                if (formatLiveRoom != null && formatLiveRoom.getPlayType() == FormatLivePlayType.V4.getType()) {
                    return false;
                }
                String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                if (currentUserIdStr != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(currentUserIdStr)) != null) {
                    jLongValue = longOrNull.longValue();
                } else {
                    jLongValue = 0;
                }
                if (formatLiveRoom != null && (avatarInfo = formatLiveRoom.getAvatarInfo()) != null && avatarInfo.isFormatOpened() && ((avatarInfo2 = formatLiveRoom.getAvatarInfo()) == null || jLongValue != avatarInfo2.getAvatarUid())) {
                    return true;
                }
                return false;
            }
        });
        EnterFormatItem = actionBarItem;
        ActionBarItem actionBarItem2 = new ActionBarItem("ShopCartItem", 1, R.drawable.__res_0x7f08203c, R.id.jg6, new AbstractC2277711Dyo() { // from class: X.1Dyq
            public String LIZIZ;
            public long LIZJ;

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEvent(C11HI event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZIZ = event.LIZ;
                this.LIZJ = event.LIZIZ;
            }

            @Override // X.AbstractC2277711Dyo
            public final void LJ(final View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                EventBusWrapper.register(this);
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLIZLLL = AbstractC2277711Dyo.LIZLLL(view);
                if (formatLiveLogServiceLogicLIZLLL != null) {
                    KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
                    formatLiveLogServiceLogicLIZLLL.LJIIZILJ("avatar_live_product_entrance_show", null);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Dys
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        Context context;
                        IFormatLiveInputApi iFormatLiveInputApi;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        int width = i + (view.getWidth() / 2);
                        C2277731Dyq c2277731Dyq = this;
                        View view2 = view;
                        c2277731Dyq.getClass();
                        if (view2 != null && (context = view2.getContext()) != null && (iFormatLiveInputApi = (IFormatLiveInputApi) RipsDslKt.getRipsService(context, IFormatLiveInputApi.class, RipsScene.FamiliarList)) != null) {
                            iFormatLiveInputApi.setPromotionCardAnchorLocation(new int[]{width, i2});
                        }
                    }
                });
            }

            @Override // X.AbstractC2277711Dyo
            public final void LJFF(View view) throws JSONException {
                Intrinsics.checkNotNullParameter(view, "view");
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLIZLLL = AbstractC2277711Dyo.LIZLLL(view);
                if (formatLiveLogServiceLogicLIZLLL != null) {
                    KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
                    formatLiveLogServiceLogicLIZLLL.LJIIZILJ("avatar_live_product_entrance_click", null);
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(view);
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken("a1128.b973172.c65716", pageFinderVia, null);
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FormatUtil.LJIIL(context, AbstractC2277711Dyo.LIZJ(view), String.valueOf(this.LIZJ), strCreateJumpSourceBtmToken);
            }

            @Override // X.AbstractC2277711Dyo
            public final boolean LIZIZ(int i, FormatLiveRoom formatLiveRoom) {
                if (FormatLivePlayInfo.TaskType.E_Commerce.getType() == i) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC2277711Dyo
            public final void LIZ(FormatLivePlayInfo.Product product, FormatLiveLogServiceLogic formatLiveLogServiceLogic) {
                String schema;
                long productId;
                if (product != null) {
                    schema = product.getSchema();
                } else {
                    schema = null;
                }
                this.LIZIZ = schema;
                if (product != null) {
                    productId = product.getProductId();
                } else {
                    productId = 0;
                }
                this.LIZJ = productId;
                String str = this.LIZIZ;
                if (str == null) {
                    str = "";
                }
                if (formatLiveLogServiceLogic != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("product_id", String.valueOf(productId));
                    linkedHashMap.put("schema", str);
                    formatLiveLogServiceLogic.LJIJ("format_live_tech_toolbar_item_show_success", linkedHashMap);
                }
            }
        });
        ShopCartItem = actionBarItem2;
        ActionBarItem actionBarItem3 = new ActionBarItem("LocalServiceItem", 2, R.drawable.__res_0x7f08203b, R.id.jg4, new AbstractC2277711Dyo() { // from class: X.1Dyp
            public String LIZIZ;
            public long LIZJ;

            @Subscribe(threadMode = ThreadMode.MAIN)
            public final void onEvent(C11HH event) {
                Intrinsics.checkNotNullParameter(event, "event");
                this.LIZIZ = event.LIZ;
                this.LIZJ = event.LIZIZ;
            }

            @Override // X.AbstractC2277711Dyo
            public final void LJ(final View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                EventBusWrapper.register(this);
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLIZLLL = AbstractC2277711Dyo.LIZLLL(view);
                if (formatLiveLogServiceLogicLIZLLL != null) {
                    KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
                    formatLiveLogServiceLogicLIZLLL.LJIIZILJ("avatar_live_product_entrance_show", null);
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.1Dyr
                    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                    public final void onGlobalLayout() {
                        Context context;
                        IFormatLiveInputApi iFormatLiveInputApi;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this);
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                        int i = iArr[0];
                        int i2 = iArr[1];
                        int width = i + (view.getWidth() / 2);
                        C2277721Dyp c2277721Dyp = this;
                        View view2 = view;
                        c2277721Dyp.getClass();
                        if (view2 != null && (context = view2.getContext()) != null && (iFormatLiveInputApi = (IFormatLiveInputApi) RipsDslKt.getRipsService(context, IFormatLiveInputApi.class, RipsScene.FamiliarList)) != null) {
                            iFormatLiveInputApi.setPromotionCardAnchorLocation(new int[]{width, i2});
                        }
                    }
                });
            }

            @Override // X.AbstractC2277711Dyo
            public final void LJFF(View view) throws JSONException {
                Intrinsics.checkNotNullParameter(view, "view");
                FormatLiveLogServiceLogic formatLiveLogServiceLogicLIZLLL = AbstractC2277711Dyo.LIZLLL(view);
                if (formatLiveLogServiceLogicLIZLLL != null) {
                    KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
                    formatLiveLogServiceLogicLIZLLL.LJIIZILJ("avatar_live_product_entrance_click", null);
                }
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                Context context = view.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                FormatUtil.LJIIL(context, AbstractC2277711Dyo.LIZJ(view), String.valueOf(this.LIZJ), "");
            }

            @Override // X.AbstractC2277711Dyo
            public final boolean LIZIZ(int i, FormatLiveRoom formatLiveRoom) {
                if (FormatLivePlayInfo.TaskType.Local_Service.getType() == i) {
                    return true;
                }
                return false;
            }

            @Override // X.AbstractC2277711Dyo
            public final void LIZ(FormatLivePlayInfo.Product product, FormatLiveLogServiceLogic formatLiveLogServiceLogic) {
                String schema;
                long productId;
                if (product != null) {
                    schema = product.getSchema();
                } else {
                    schema = null;
                }
                this.LIZIZ = schema;
                if (product != null) {
                    productId = product.getProductId();
                } else {
                    productId = 0;
                }
                this.LIZJ = productId;
                String str = this.LIZIZ;
                if (str == null) {
                    str = "";
                }
                if (formatLiveLogServiceLogic != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("product_id", String.valueOf(productId));
                    linkedHashMap.put("schema", str);
                    formatLiveLogServiceLogic.LJIJ("format_live_tech_toolbar_item_show_success", linkedHashMap);
                }
            }
        });
        LocalServiceItem = actionBarItem3;
        ActionBarItem[] actionBarItemArr = {actionBarItem, actionBarItem2, actionBarItem3};
        $VALUES = actionBarItemArr;
        $ENTRIES = EnumEntriesKt.enumEntries(actionBarItemArr);
    }

    public static ActionBarItem valueOf(String str) {
        return (ActionBarItem) Enum.valueOf(ActionBarItem.class, str);
    }

    public ActionBarItem(String str, int i, int i2, int i3, AbstractC2277711Dyo abstractC2277711Dyo) {
        this.iconRes = i2;
        this.id = i3;
        this.action = abstractC2277711Dyo;
    }
}
