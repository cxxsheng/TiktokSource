package X;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.host.api.info.IECHostAppInfo;
import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECRouterService;
import com.bytedance.android.ecom.arch.slice.action.ActionContext;
import com.bytedance.android.ecom.arch.slice.action.ActionUIContext;
import com.bytedance.android.ecom.arch.slice.action.CheckParamResult;
import com.bytedance.android.ecom.arch.slice.action.CommonActionHandler;
import com.bytedance.android.ecom.arch.slice.action.SlcCommonAction;
import com.bytedance.android.shopping.anchorv4.tracker.AnchorV4TrackerImpl;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.slice.action.Fields;
import com.bytedance.android.shopping.slice.action.MenuItem;
import com.bytedance.android.shopping.slice.action.MenuParams;
import com.bytedance.android.shopping.slice.action.PDPPopoverParam;
import com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.clipboard.ClipboardEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D0s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336430D0s extends CommonActionHandler<PDPPopoverParam> {
    public final AnchorV4VM a;
    public BubblePopupWindow b;

    public C336430D0s(AnchorV4VM anchorV4VM) {
        Intrinsics.checkNotNullParameter(anchorV4VM, "anchorV4VM");
        this.a = anchorV4VM;
    }

    public static void LIZ(TextView textView, MenuItem menuItem, int i) {
        String text;
        Typeface typefaceCreate;
        MenuParams menuParams;
        textView.setIncludeFontPadding(false);
        textView.setGravity(16);
        if (menuItem != null && (menuParams = menuItem.getMenuParams()) != null) {
            text = menuParams.getText();
        } else {
            text = null;
        }
        textView.setText(text);
        textView.setPadding(C357840Dtj.LIZIZ(8), C357840Dtj.LIZIZ(11), C357840Dtj.LIZIZ(Integer.valueOf(i)), C357840Dtj.LIZIZ(11));
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#161823"));
        textView.setTextSize(13.0f);
        if (Build.VERSION.SDK_INT >= 28) {
            typefaceCreate = Typeface.create(null, LivePhotoEditExperiments.DEFAULT, false);
        } else {
            typefaceCreate = Typeface.DEFAULT_BOLD;
        }
        textView.setTypeface(typefaceCreate);
    }

    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final CheckParamResult<PDPPopoverParam> checkParam(SlcCommonAction action, Map<String, ? extends Object> map, ActionUIContext actionUIContext) {
        List<Map> list;
        Object obj;
        String str;
        Object obj2;
        Map map2;
        Fields fields;
        Object obj3;
        MenuParams menuParams;
        Map map3;
        String str2;
        String str3;
        Double d;
        Double d2;
        String str4;
        Double d3;
        String str5;
        String str6;
        C330710Cr4 c330710Cr4LJII;
        Map map4;
        Map map5;
        Intrinsics.checkNotNullParameter(action, "action");
        C0D16 c0d16 = PDPPopoverParam.Companion;
        c0d16.getClass();
        ArrayList arrayList = null;
        if (map != null) {
            Object obj4 = map.get("menu_items");
            if (obj4 instanceof List) {
                list = (List) obj4;
            } else {
                list = null;
            }
            c0d16.getClass();
            if (list != null) {
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (Map map6 : list) {
                    if (map6 != null) {
                        obj = map6.get("type");
                    } else {
                        obj = null;
                    }
                    if (obj instanceof String) {
                        str = (String) obj;
                    } else {
                        str = null;
                    }
                    C0D16 c0d162 = PDPPopoverParam.Companion;
                    if (map6 != null) {
                        obj2 = map6.get("fields");
                    } else {
                        obj2 = null;
                    }
                    if (obj2 instanceof Map) {
                        map2 = (Map) obj2;
                    } else {
                        map2 = null;
                    }
                    c0d162.getClass();
                    if (map2 != null) {
                        Object obj5 = map2.get("text");
                        if (obj5 instanceof String) {
                            str5 = (String) obj5;
                        } else {
                            str5 = null;
                        }
                        Object obj6 = map2.get("schema");
                        if (obj6 instanceof String) {
                            str6 = (String) obj6;
                        } else {
                            str6 = null;
                        }
                        Object obj7 = map2.get("btm_fields");
                        if ((obj7 instanceof Map) && (map5 = (Map) obj7) != null) {
                            c330710Cr4LJII = C0D0O.LJII(map5);
                        } else {
                            c330710Cr4LJII = null;
                        }
                        Object obj8 = map2.get("click_actions");
                        if (obj8 instanceof Map) {
                            map4 = (Map) obj8;
                        } else {
                            map4 = null;
                        }
                        fields = new Fields(str5, str6, map4, c330710Cr4LJII);
                    } else {
                        fields = null;
                    }
                    if (map6 != null) {
                        obj3 = map6.get("menu_params");
                    } else {
                        obj3 = null;
                    }
                    if ((obj3 instanceof Map) && (map3 = (Map) obj3) != null) {
                        Object obj9 = map3.get("text");
                        if (obj9 instanceof String) {
                            str2 = (String) obj9;
                        } else {
                            str2 = null;
                        }
                        Object obj10 = map3.get("icon");
                        if (obj10 instanceof String) {
                            str3 = (String) obj10;
                        } else {
                            str3 = null;
                        }
                        Object obj11 = map3.get("icon_height");
                        if (obj11 instanceof Double) {
                            d = (Double) obj11;
                        } else {
                            d = null;
                        }
                        Object obj12 = map3.get("icon_width");
                        if (obj12 instanceof Double) {
                            d2 = (Double) obj12;
                        } else {
                            d2 = null;
                        }
                        Object obj13 = map3.get("icon_position");
                        if (obj13 instanceof String) {
                            str4 = (String) obj13;
                        } else {
                            str4 = null;
                        }
                        Object obj14 = map3.get("space");
                        if (obj14 instanceof Double) {
                            d3 = (Double) obj14;
                        } else {
                            d3 = null;
                        }
                        menuParams = new MenuParams(str3, d, d2, str4, d3, str2);
                    } else {
                        menuParams = null;
                    }
                    arrayList2.add(new MenuItem(str, fields, menuParams));
                }
                arrayList = arrayList2;
            }
            return CheckParamResult.Companion.normalResult(new PDPPopoverParam(arrayList));
        }
        return CheckParamResult.Companion.errorResult("pdp pop over param is empty");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v10 */
    /* JADX WARN: Type inference failed for: r12v11 */
    /* JADX WARN: Type inference failed for: r12v2, types: [int] */
    /* JADX WARN: Type inference failed for: r12v9 */
    @Override // com.bytedance.android.ecom.arch.slice.action.CommonActionHandler
    public final void onHandle(final ActionContext actionContext, SlcCommonAction action, PDPPopoverParam pDPPopoverParam, ActionUIContext actionUIContext) {
        Object objCreateFailure;
        View view;
        int iIntValue;
        int heightWithArrow;
        int i;
        List<MenuItem> menuItems;
        String type;
        String icon;
        int iDoubleValue;
        int iDoubleValue2;
        Double space;
        Double iconHeight;
        PDPPopoverParam pDPPopoverParam2 = pDPPopoverParam;
        Intrinsics.checkNotNullParameter(actionContext, "actionContext");
        Intrinsics.checkNotNullParameter(action, "action");
        LinearLayout linearLayout = new LinearLayout(actionContext.getActivity());
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-2, -2);
        int i2 = 16;
        linearLayout.setGravity(16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams);
        int i3 = 8;
        View view2 = null;
        boolean z = 0;
        z = 0;
        z = 0;
        if (pDPPopoverParam2 != null && (menuItems = pDPPopoverParam2.getMenuItems()) != null) {
            int i4 = 0;
            for (Object obj : menuItems) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                final MenuItem menuItem = (MenuItem) obj;
                if (menuItem != null) {
                    type = menuItem.getType();
                } else {
                    type = null;
                }
                if (Intrinsics.areEqual(type, "copyText")) {
                    final TextView textView = new TextView(linearLayout.getContext());
                    LIZ(textView, menuItem, i3);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0D1P
                        @Override // X.AbstractViewOnClickListenerC324150CgU
                        public final void LIZ(View v) {
                            Map<String, ? extends Object> clickActions;
                            Object systemService;
                            Unit unit;
                            ClipboardManager clipboardManager;
                            String text;
                            IECHostAppInfo iECHostAppInfo;
                            Context applicationContext;
                            Intrinsics.checkNotNullParameter(v, "v");
                            MenuItem menuItem2 = menuItem;
                            String strString = null;
                            try {
                                IECHostService iECHostService = (IECHostService) ECSdk.INSTANCE.getService(IECHostService.class);
                                if (iECHostService != null && (iECHostAppInfo = iECHostService.getIECHostAppInfo()) != null && (applicationContext = iECHostAppInfo.getApplicationContext()) != null) {
                                    systemService = applicationContext.getSystemService("clipboard");
                                } else {
                                    systemService = null;
                                }
                                if (!(systemService instanceof ClipboardManager) || (clipboardManager = (ClipboardManager) systemService) == null) {
                                    unit = null;
                                } else {
                                    ClipboardEntry.Companion companion = ClipboardEntry.Companion;
                                    Fields fields = menuItem2.getFields();
                                    if (fields != null) {
                                        text = fields.getText();
                                    } else {
                                        text = null;
                                    }
                                    ClipData clipDataNewPlainText = ClipData.newPlainText("copyText", text);
                                    Intrinsics.checkNotNullExpressionValue(clipDataNewPlainText, "newPlainText(...)");
                                    companion.setPrimaryClip(clipboardManager, clipDataNewPlainText, TokenCert.Companion.with("bpea-ec_pdp_long_press_menu"));
                                    unit = Unit.INSTANCE;
                                }
                                Result.m1866constructorimpl(unit);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.PDPPopoverHandler$onHandle$customView$1$2$1$1", "docl", "java/lang/Throwable", ProfileManager.VERSION);
                                Result.m1866constructorimpl(ResultKt.createFailure(th));
                            }
                            Context context = textView.getContext();
                            Context context2 = textView.getContext();
                            if (context2 != null) {
                                strString = PluginResourcesKt.string(context2, R.string.__res_0x7f112978);
                            }
                            UIUtils.displayToast(context, strString);
                            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM = this.a;
                            c326810Ckm.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                anchorV4TrackerImplLIZIZ.LIZ("pd_copy_click", true, "", false, null);
                            }
                            Fields fields2 = menuItem.getFields();
                            if (fields2 != null && (clickActions = fields2.getClickActions()) != null) {
                                ActionContext actionContext2 = actionContext;
                                SlcCommonAction slcCommonActionFromMap = SlcCommonAction.Companion.fromMap(clickActions);
                                if (slcCommonActionFromMap != null) {
                                    actionContext2.handleAction(slcCommonActionFromMap, null, null);
                                }
                            }
                            BubblePopupWindow bubblePopupWindow = this.b;
                            if (bubblePopupWindow != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null, null, 3);
                        }
                    });
                    linearLayout.addView(textView);
                } else if (Intrinsics.areEqual(type, "openSchema")) {
                    final LinearLayout linearLayout2 = new LinearLayout(linearLayout.getContext());
                    linearLayout2.setGravity(i2);
                    linearLayout2.setPadding(z, z, C357840Dtj.LIZIZ(Integer.valueOf(i3)), z);
                    TextView textView2 = new TextView(linearLayout2.getContext());
                    LIZ(textView2, menuItem, z);
                    linearLayout2.addView(textView2);
                    GenericDraweeView genericDraweeView = new GenericDraweeView(linearLayout2.getContext());
                    MenuParams menuParams = menuItem.getMenuParams();
                    if (menuParams != null) {
                        icon = menuParams.getIcon();
                    } else {
                        icon = null;
                    }
                    ImageHelper.LJ(genericDraweeView, icon, null, null, null, 120);
                    MenuParams menuParams2 = menuItem.getMenuParams();
                    int iDoubleValue3 = z;
                    if (menuParams2 != null) {
                        Double iconWidth = menuParams2.getIconWidth();
                        iDoubleValue3 = z;
                        if (iconWidth != null) {
                            iDoubleValue3 = (int) iconWidth.doubleValue();
                        }
                    }
                    int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(iDoubleValue3));
                    MenuParams menuParams3 = menuItem.getMenuParams();
                    if (menuParams3 != null && (iconHeight = menuParams3.getIconHeight()) != null) {
                        iDoubleValue = (int) iconHeight.doubleValue();
                    } else {
                        iDoubleValue = 0;
                    }
                    ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(iLIZIZ, C357840Dtj.LIZIZ(Integer.valueOf(iDoubleValue)));
                    MenuParams menuParams4 = menuItem.getMenuParams();
                    if (menuParams4 != null && (space = menuParams4.getSpace()) != null) {
                        iDoubleValue2 = (int) space.doubleValue();
                    } else {
                        iDoubleValue2 = 0;
                    }
                    marginLayoutParams.leftMargin = C357840Dtj.LIZIZ(Integer.valueOf(iDoubleValue2));
                    linearLayout2.addView(genericDraweeView, marginLayoutParams);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new AbstractViewOnClickListenerC324150CgU() { // from class: X.0D0P
                        @Override // X.AbstractViewOnClickListenerC324150CgU
                        public final void LIZ(View v) {
                            String schema;
                            Map<String, Object> mapLIZ;
                            Intrinsics.checkNotNullParameter(v, "v");
                            ECRouterService eCRouterService = ECRouterService.INSTANCE;
                            Context context = linearLayout2.getContext();
                            Fields fields = menuItem.getFields();
                            String strLIZIZ = null;
                            if (fields != null && (schema = fields.getSchema()) != null) {
                                C330710Cr4 btmFields = menuItem.getFields().getBtmFields();
                                if (btmFields != null) {
                                    strLIZIZ = btmFields.LIZIZ();
                                }
                                BcmParams bcmParams = new BcmParams();
                                C330710Cr4 btmFields2 = menuItem.getFields().getBtmFields();
                                if (btmFields2 != null && (mapLIZ = btmFields2.LIZ()) != null) {
                                    for (Map.Entry<String, Object> entry : mapLIZ.entrySet()) {
                                        bcmParams.put(entry.getKey(), entry.getValue());
                                    }
                                }
                                strLIZIZ = C0D0O.LIZIZ(schema, v, strLIZIZ, bcmParams);
                            }
                            eCRouterService.openSchema(context, strLIZIZ);
                            C326810Ckm c326810Ckm = C326810Ckm.LIZ;
                            AnchorV4VM anchorV4VM = this.a;
                            c326810Ckm.getClass();
                            AnchorV4TrackerImpl anchorV4TrackerImplLIZIZ = C326810Ckm.LIZIZ(anchorV4VM);
                            if (anchorV4TrackerImplLIZIZ != null) {
                                anchorV4TrackerImplLIZIZ.LIZLLL = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("entrance_location", "title_press"));
                                anchorV4TrackerImplLIZIZ.LIZ("pd_find_similar_entrance_click", true, "", false, null);
                            }
                            BubblePopupWindow bubblePopupWindow = this.b;
                            if (bubblePopupWindow != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(null, null, 3);
                        }
                    });
                    linearLayout.addView(linearLayout2);
                }
                if (i4 < pDPPopoverParam2.getMenuItems().size() - 1) {
                    View imageView = new ImageView(linearLayout.getContext());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, new ViewGroup.MarginLayoutParams(C357840Dtj.LIZIZ(1), C357840Dtj.LIZIZ(16)));
                    imageView.setBackgroundResource(R.drawable.__res_0x7f080444);
                    linearLayout.addView(imageView);
                }
                i2 = 16;
                i4 = i5;
                i3 = 8;
                z = 0;
            }
        }
        BubblePopupWindow bubblePopupWindow = new BubblePopupWindow(actionContext.getActivity(), z, z);
        try {
            bubblePopupWindow.setBubbleView(linearLayout, Boolean.FALSE);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sl.act1.pdp25", "oh", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            ECExceptionMonitor.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        bubblePopupWindow.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFFFFF"));
        bubblePopupWindow.setNeedPath(false);
        bubblePopupWindow.setAutoDismissDelayMillis(0L);
        bubblePopupWindow.setOutsideTouchable(true);
        bubblePopupWindow.setFocusable(false);
        this.b = bubblePopupWindow;
        bubblePopupWindow.setInAnimTime(100L);
        bubblePopupWindow.setShowOutAnim(false);
        bubblePopupWindow.setOutsideTouchable(true);
        bubblePopupWindow.setShadowLayerYOffset(8);
        bubblePopupWindow.setArrowVerticalSize(7);
        bubblePopupWindow.setArrowLongSize(14);
        bubblePopupWindow.setHorizontalPadding(4);
        if (actionUIContext != null) {
            view = actionUIContext.getView();
        } else {
            view = null;
        }
        BubblePopupWindow bubblePopupWindow2 = this.b;
        int iLIZIZ2 = C357840Dtj.LIZIZ(124) + 1;
        int[] iArr = new int[2];
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        }
        Integer orNull = ArraysKt___ArraysKt.getOrNull(iArr, 1);
        if (orNull != null) {
            iIntValue = orNull.intValue();
        } else {
            iIntValue = 0;
        }
        if (bubblePopupWindow2 != null) {
            heightWithArrow = bubblePopupWindow2.getHeightWithArrow();
        } else {
            heightWithArrow = 0;
        }
        if (iIntValue - heightWithArrow < iLIZIZ2) {
            i = 80;
        } else {
            i = 48;
        }
        if (actionUIContext != null) {
            view2 = actionUIContext.getView();
        }
        bubblePopupWindow.show(view2, i, true);
    }
}
