package com.bytedance.android.live.openplatform.impl.miniappanchor.sellingpoint;

import X.C12M5;
import X.C1303204wd;
import X.C1461600o1r;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1469280oEF;
import X.C1470590oGM;
import X.C1471530oHs;
import X.C1471590oHy;
import X.C1474120oM3;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2585209xv;
import X.C634170OnM;
import X.C639570Ow4;
import X.C945080aal;
import X.InterfaceC1162704Zy;
import X.InterfaceC1469380oEP;
import X.InterfaceC1702506eq;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS117S0100000_30;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialogFragment;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductIntroductionInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductLabelInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ProductPriceInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfCardInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfMicroAppInfo;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.base.utils.LiveOpenPlatformClient;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.SellingPointApi;
import com.bytedance.android.live.openplatform.impl.miniappanchor.applog.AnchorMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappanchor.sellingpoint.ShelfManagementSellingPointSettingDialog;
import com.bytedance.android.live.openplatform.impl.miniappanchor.shelf.page.management.view.ShelfManagementCard;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductIntroductionLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductLabelLayout;
import com.bytedance.android.live.openplatform.impl.miniappcommon.shelf.view.CommonProductPriceView;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS155S1100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public final class ShelfManagementSellingPointSettingDialog extends AppCompatDialogFragment {
    public static final C1461600o1r Companion = new Object() { // from class: X.0o1r
    };
    public ShelfCardInfo cardInfo;
    public boolean hasReportedEditStart;
    public InterfaceC1469380oEP miniAppAnchorService;
    public boolean shouldNotifyMoreDialogClose;
    public final /* synthetic */ C639570Ow4 $$delegate_0 = new C639570Ow4();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public int cardPosition = -1;

    public void autoDispose(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.$$delegate_0.LIZ(disposable);
    }

    public void dispose() {
        this.$$delegate_0.LIZIZ();
    }

    public void remove(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.$$delegate_0.LIZJ(d);
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public final InterfaceC1469380oEP getMiniAppAnchorService() {
        InterfaceC1469380oEP interfaceC1469380oEP = this.miniAppAnchorService;
        if (interfaceC1469380oEP != null) {
            return interfaceC1469380oEP;
        }
        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        TimonTransmit.android_view_View_post(_$_findCachedViewById(R.id.edit_text), new Runnable() { // from class: X.04oK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    ((EditText) this.a._$_findCachedViewById(R.id.edit_text)).requestFocus();
                    C1303204wd.LIZIZ(this.a.getContext(), (EditText) this.a._$_findCachedViewById(R.id.edit_text));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.o.im.min6.sellingpoint.ShelfManagementSellingPointSettingDialog$onResume$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    public ShelfManagementSellingPointSettingDialog() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        setMiniAppAnchorService(((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get());
    }

    private final long getSellingPointCacheKey() {
        Long lValueOf;
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        boolean z = false;
        if (openPlatformContextLIZ != null && openPlatformContextLIZ.LJ()) {
            z = true;
        }
        if (z) {
            ShelfCardInfo shelfCardInfo = this.cardInfo;
            if (shelfCardInfo != null) {
                lValueOf = Long.valueOf(shelfCardInfo.getCardId());
            } else {
                return 0L;
            }
        } else {
            ShelfCardInfo shelfCardInfo2 = this.cardInfo;
            if (shelfCardInfo2 != null) {
                lValueOf = Long.valueOf(shelfCardInfo2.LJJIFFI());
            } else {
                return 0L;
            }
        }
        if (lValueOf != null) {
            return lValueOf.longValue();
        }
        return 0L;
    }

    private final String getInitText() {
        InterfaceC1702506eq interfaceC1702506eq;
        HashMap map;
        String str;
        String strLIZIZ;
        ShelfCardInfo shelfCardInfo = this.cardInfo;
        if (shelfCardInfo != null && (strLIZIZ = shelfCardInfo.LIZIZ()) != null) {
            return strLIZIZ;
        }
        long sellingPointCacheKey = getSellingPointCacheKey();
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ == null || (interfaceC1702506eq = (InterfaceC1702506eq) c1462200o2pLIZ.n.LIZ(c1462200o2pLIZ, C1462200o2p.p[8])) == null || (map = (HashMap) interfaceC1702506eq.getValue()) == null || (str = (String) map.get(Long.valueOf(sellingPointCacheKey))) == null) {
            return "";
        }
        return str;
    }

    public final void setMiniAppAnchorService(InterfaceC1469380oEP interfaceC1469380oEP) {
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.miniAppAnchorService = interfaceC1469380oEP;
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        super.onActivityCreated(bundle);
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setLayout(-1, -2);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.dimAmount = 1.0f;
            window.setAttributes(attributes);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        Intrinsics.checkNotNullExpressionValue(dialogOnCreateDialog, "onCreateDialog(...)");
        Window window = dialogOnCreateDialog.getWindow();
        if (window != null) {
            window.setGravity(80);
            window.setLayout(-1, -2);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setSoftInputMode(21);
        }
        return dialogOnCreateDialog;
    }

    private final void initEditText(String str) {
        ((TextView) _$_findCachedViewById(R.id.edit_text)).setText(str);
        ((TextView) _$_findCachedViewById(R.id.edit_text)).setFilters(new InputFilter[]{new InputFilter.LengthFilter(15), new InputFilter() { // from class: X.0oHQ
            @Override // android.text.InputFilter
            public final CharSequence filter(CharSequence source, int i, int i2, Spanned dest, int i3, int i4) {
                Intrinsics.checkNotNullParameter(source, "source");
                Intrinsics.checkNotNullParameter(dest, "dest");
                if (new Regex("[\\uD83C-\\uDBFF\\uDC00-\\uDFFF]+").containsMatchIn(source)) {
                    return "";
                }
                return null;
            }
        }});
        ((TextView) _$_findCachedViewById(R.id.edit_text)).setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.05JQ
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i != 4 && i != 6 && (keyEvent == null || keyEvent.getAction() != 0 || keyEvent.getKeyCode() != 66)) {
                    return false;
                }
                ShelfManagementSellingPointSettingDialog shelfManagementSellingPointSettingDialog = this.a;
                shelfManagementSellingPointSettingDialog.checkSellingPoint(((EditText) shelfManagementSellingPointSettingDialog._$_findCachedViewById(R.id.edit_text)).getText().toString());
                return true;
            }
        });
        _$_findCachedViewById(R.id.edit_text).setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: X.04or
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                if (z) {
                    final ShelfManagementSellingPointSettingDialog shelfManagementSellingPointSettingDialog = this.a;
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.04oq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ((EditText) shelfManagementSellingPointSettingDialog._$_findCachedViewById(R.id.edit_text)).setSelection(((EditText) shelfManagementSellingPointSettingDialog._$_findCachedViewById(R.id.edit_text)).getText().toString().length());
                        }
                    });
                }
            }
        });
        ((TextView) _$_findCachedViewById(R.id.edit_text)).addTextChangedListener(new TextWatcher() { // from class: X.0oH9
            @Override // android.text.TextWatcher
            public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
            }

            @Override // android.text.TextWatcher
            public final void afterTextChanged(Editable editable) {
                String string;
                String sellingPoint;
                if (editable == null || (string = editable.toString()) == null) {
                    string = "";
                }
                ShelfManagementCard shelfManagementCard = (ShelfManagementCard) this.a._$_findCachedViewById(R.id.x7c);
                if (string.length() > 0) {
                    sellingPoint = string;
                } else {
                    sellingPoint = C1621630sBy.LJJIII(R.string.__res_0x7f11a89f);
                }
                Intrinsics.checkNotNull(sellingPoint);
                shelfManagementCard.getClass();
                Intrinsics.checkNotNullParameter(sellingPoint, "sellingPoint");
                ((TextView) shelfManagementCard.LIZ(R.id.xro)).setText(sellingPoint);
                this.a.updateCharacterLimit(string);
            }

            @Override // android.text.TextWatcher
            public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                String str2;
                InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
                ShelfInfo value;
                ShelfMicroAppInfo shelfMicroAppInfo;
                ShelfManagementSellingPointSettingDialog shelfManagementSellingPointSettingDialog = this.a;
                if (!shelfManagementSellingPointSettingDialog.hasReportedEditStart) {
                    shelfManagementSellingPointSettingDialog.hasReportedEditStart = true;
                    OpenPlatformContext openPlatformContextLIZ = shelfManagementSellingPointSettingDialog.getMiniAppAnchorService().LIZ();
                    if (openPlatformContextLIZ != null) {
                        AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
                        C1462200o2p.o.getClass();
                        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
                        if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str2 = shelfMicroAppInfo.a) == null) {
                            str2 = "";
                        }
                        anchorMiniAppAppLogContextService.reportEditSellingPointStart(str2);
                    }
                }
            }
        });
    }

    public final void checkSellingPoint(String str) {
        long j;
        if (StringsKt__StringsKt.isBlank(str)) {
            onCheckSellingPointSuccess("");
            return;
        }
        Lazy<LiveOpenPlatformClient> lazy = LiveOpenPlatformClient.LIZJ;
        SellingPointApi sellingPointApi = (SellingPointApi) C1474120oM3.LIZ().LIZ(SellingPointApi.class);
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        long cardId = 0;
        if (openPlatformContextLIZ != null) {
            j = openPlatformContextLIZ.f;
        } else {
            j = 0;
        }
        ShelfCardInfo shelfCardInfo = this.cardInfo;
        if (shelfCardInfo != null) {
            cardId = shelfCardInfo.getCardId();
        }
        Observable<C12M5<C2585209xv>> observableCheckSellingPoint = sellingPointApi.checkSellingPoint(j, cardId, str);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        observableCheckSellingPoint.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS155S1100000_30(this, str, 17), 403), new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(203), 403));
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        ShelfCardInfo shelfCardInfo;
        int i;
        String str;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        setStyle(1, R.style.__res_0x7f120bb6);
        super.onCreate(bundle);
        setCancelable(true);
        Bundle arguments = getArguments();
        if (arguments != null) {
            shelfCardInfo = (ShelfCardInfo) arguments.getParcelable("card_info");
        } else {
            shelfCardInfo = null;
        }
        this.cardInfo = shelfCardInfo;
        Bundle arguments2 = getArguments();
        if (arguments2 != null) {
            i = arguments2.getInt("card_position");
        } else {
            i = -1;
        }
        this.cardPosition = i;
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str = shelfMicroAppInfo.a) == null) {
                str = "";
            }
            anchorMiniAppAppLogContextService.reportEditSellingPointPanelShow(str);
        }
    }

    public final void updateCharacterLimit(String str) {
        int length = str.length();
        ((TextView) _$_findCachedViewById(R.id.dei)).setText(getString(R.string.__res_0x7f11a89a, Integer.valueOf(length), 15));
        if (length > 0) {
            if (length >= 15) {
                TextView textView = (TextView) _$_findCachedViewById(R.id.dei);
                if (textView != null) {
                    textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f062141));
                    return;
                }
                return;
            }
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.dei);
            if (textView2 == null) {
                return;
            }
            textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f061ed0));
        }
    }

    public final void onCheckSellingPointSuccess(String str) {
        String str2;
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        ShelfMicroAppInfo shelfMicroAppInfo;
        RxBus.LIZJ().LIZ(new C1471530oHs());
        ShelfCardInfo shelfCardInfo = this.cardInfo;
        if (shelfCardInfo != null) {
            RxBus.LIZJ().LIZ(new C1471590oHy(ShelfCardInfo.LJFF(shelfCardInfo, null, null, null, null, false, null, 0L, 0, null, null, null, 0, str, null, null, null, null, 0, 0, -268435457, 7), this.cardPosition));
        }
        C1303204wd.LIZ(getContext(), (EditText) _$_findCachedViewById(R.id.edit_text));
        this.shouldNotifyMoreDialogClose = true;
        dismiss();
        OpenPlatformContext openPlatformContextLIZ = getMiniAppAnchorService().LIZ();
        if (openPlatformContextLIZ != null) {
            AnchorMiniAppAppLogContextService anchorMiniAppAppLogContextService = (AnchorMiniAppAppLogContextService) openPlatformContextLIZ.LIZIZ(AnchorMiniAppAppLogContextService.class);
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ == null || (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) == null || (value = interfaceC1162704ZyZk1.getValue()) == null || (shelfMicroAppInfo = value.a) == null || (str2 = shelfMicroAppInfo.a) == null) {
                str2 = "";
            }
            anchorMiniAppAppLogContextService.reportEditSellingPointResult(str2, true, str.length(), "");
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        InterfaceC1702506eq interfaceC1702506eq;
        HashMap map;
        InterfaceC1702506eq interfaceC1702506eq2;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        if (this.shouldNotifyMoreDialogClose) {
            RxBus.LIZJ().LIZ(new C1471530oHs());
        }
        long sellingPointCacheKey = getSellingPointCacheKey();
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        HashMap map2 = null;
        if (c1462200o2pLIZ != null && (interfaceC1702506eq2 = (InterfaceC1702506eq) c1462200o2pLIZ.n.LIZ(c1462200o2pLIZ, C1462200o2p.p[8])) != null) {
            map2 = (HashMap) interfaceC1702506eq2.getValue();
        }
        ShelfCardInfo shelfCardInfo = this.cardInfo;
        if (shelfCardInfo != null && shelfCardInfo.LIZIZ() != null) {
            if (map2 != null) {
                map2.remove(Long.valueOf(sellingPointCacheKey));
                return;
            }
            return;
        }
        C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
        if (c1462200o2pLIZ2 != null && (interfaceC1702506eq = (InterfaceC1702506eq) c1462200o2pLIZ2.n.LIZ(c1462200o2pLIZ2, C1462200o2p.p[8])) != null && (map = (HashMap) interfaceC1702506eq.getValue()) != null) {
            map.put(Long.valueOf(getSellingPointCacheKey()), ((EditText) _$_findCachedViewById(R.id.edit_text)).getText().toString());
        }
        if (map2 == null) {
            return;
        }
        map2.put(Long.valueOf(sellingPointCacheKey), ((EditText) _$_findCachedViewById(R.id.edit_text)).getText().toString());
    }

    private final void initCard(String sellingPoint) {
        boolean z;
        List<ProductLabelInfo> list;
        List<ProductIntroductionInfo> list2;
        ShelfCardInfo shelfCardInfo = this.cardInfo;
        if (shelfCardInfo != null) {
            ShelfManagementCard shelfManagementCard = (ShelfManagementCard) _$_findCachedViewById(R.id.x7c);
            shelfManagementCard.getClass();
            ImageLoader.LJIIJ((HSImageView) shelfManagementCard.LIZ(R.id.c4k), shelfCardInfo.LJI());
            ((TextView) shelfManagementCard.LIZ(R.id.c55)).setText(shelfCardInfo.LJII(null));
            boolean zLJIJ = C1470590oGM.LIZ.getValue().LJIJ();
            if (zLJIJ) {
                shelfManagementCard.LIZ(R.id.xro).setVisibility(0);
                TextView textView = (TextView) shelfManagementCard.LIZ(R.id.xro);
                String strLIZIZ = shelfCardInfo.LIZIZ();
                if (strLIZIZ == null) {
                    strLIZIZ = "";
                }
                textView.setText(strLIZIZ);
            } else {
                shelfManagementCard.LIZ(R.id.xro).setVisibility(8);
            }
            ProductInfo productInfo = shelfCardInfo.getProductInfo();
            C634170OnM c634170OnM = C634170OnM.LIZ;
            if (c634170OnM.LJII() && productInfo != null) {
                if (c634170OnM.LJIIIIZZ() && (list2 = productInfo.d) != null && !list2.isEmpty()) {
                    CommonProductIntroductionLayout commonProductIntroductionLayout = (CommonProductIntroductionLayout) shelfManagementCard.LIZ(R.id.ut__res_0x7f0a88b2);
                    List<ProductIntroductionInfo> list3 = productInfo.d;
                    Intrinsics.checkNotNull(list3);
                    commonProductIntroductionLayout.LJIJJLI(c634170OnM.LJIIJ(list3));
                    shelfManagementCard.LIZ(R.id.ut__res_0x7f0a88b2).setVisibility(0);
                    z = true;
                } else {
                    shelfManagementCard.LIZ(R.id.ut__res_0x7f0a88b2).setVisibility(8);
                    z = false;
                }
                if ((!zLJIJ || !z) && c634170OnM.LJIIIZ() && (list = productInfo.e) != null && !list.isEmpty()) {
                    CommonProductLabelLayout commonProductLabelLayout = (CommonProductLabelLayout) shelfManagementCard.LIZ(R.id.e0);
                    List<ProductLabelInfo> list4 = productInfo.e;
                    Intrinsics.checkNotNull(list4);
                    commonProductLabelLayout.LJIJJLI(c634170OnM.LJIIJJI(list4));
                    shelfManagementCard.LIZ(R.id.e0).setVisibility(0);
                } else {
                    shelfManagementCard.LIZ(R.id.e0).setVisibility(8);
                }
                if (c634170OnM.LJ() && productInfo.f != null) {
                    CommonProductPriceView commonProductPriceView = (CommonProductPriceView) shelfManagementCard.LIZ(R.id.qm2);
                    ProductPriceInfo productPriceInfo = productInfo.f;
                    Intrinsics.checkNotNull(productPriceInfo);
                    commonProductPriceView.LIZIZ(productPriceInfo);
                    shelfManagementCard.LIZ(R.id.qm2).setVisibility(0);
                } else {
                    shelfManagementCard.LIZ(R.id.qm2).setVisibility(8);
                }
            } else {
                shelfManagementCard.LIZ(R.id.ut__res_0x7f0a88b2).setVisibility(8);
                shelfManagementCard.LIZ(R.id.e0).setVisibility(8);
                shelfManagementCard.LIZ(R.id.qm2).setVisibility(8);
            }
            String strLIZIZ2 = shelfCardInfo.LIZIZ();
            if (strLIZIZ2 == null || strLIZIZ2.length() == 0) {
                ShelfManagementCard shelfManagementCard2 = (ShelfManagementCard) _$_findCachedViewById(R.id.x7c);
                if (!IsNotNullOrEmptyKt.isNotNullOrEmpty(sellingPoint)) {
                    sellingPoint = C1621630sBy.LJJIII(R.string.__res_0x7f11a89f);
                }
                Intrinsics.checkNotNull(sellingPoint);
                shelfManagementCard2.getClass();
                Intrinsics.checkNotNullParameter(sellingPoint, "sellingPoint");
                ((TextView) shelfManagementCard2.LIZ(R.id.xro)).setText(sellingPoint);
            }
        }
    }

    public final void updateCheckRejectReasonText(boolean z, String str) {
        if (z) {
            _$_findCachedViewById(R.id.dhy).setVisibility(0);
            TextView textView = (TextView) _$_findCachedViewById(R.id.dhy);
            if (str == null) {
                str = "";
            }
            textView.setText(str);
            return;
        }
        _$_findCachedViewById(R.id.dhy).setVisibility(8);
        ((TextView) _$_findCachedViewById(R.id.dhy)).setText("");
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.back_btn), new ACListenerS40S0100000_2(this, 468));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.c_x_res_0x7f0a19ab), new ACListenerS40S0100000_2(this, 469));
        String initText = getInitText();
        initCard(initText);
        initEditText(initText);
        updateCharacterLimit(initText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wsi), new ACListenerS40S0100000_2(this, 470));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3f82, viewGroup, false);
    }
}
