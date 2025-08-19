package com.bytedance.android.format.live.preview.background;

import X.C12M5;
import X.C1371690lgq;
import X.C1637570sbg;
import X.C2277541DyX;
import X.C2277581Dyb;
import X.C2277641Dyh;
import X.C2277701Dyn;
import X.C2277901Dz7;
import X.C2277931DzA;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS41S0200000_29;
import Y.AConsumerS133S0100000_46;
import android.app.Dialog;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.DialogFragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveEditToolsApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.FormatLiveRoom;
import com.bytedance.android.format.model.GetAiPlayImageGenerateResultResponse;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.dux.toast.IDuxToastOperation;
import com.bytedance.ies.bullet.core.device.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class FormatLivePreviewBgEditDialog extends DialogFragment {
    public static final C2277541DyX Companion = new Object() { // from class: X.1DyX
    };
    public C1371690lgq adapter;
    public final CompositeDisposable cd = new CompositeDisposable();
    public View closeBtn;
    public IFormatLiveEditToolsApi editToolsApi;
    public FormatLiveServiceLogic formatLiveServiceLogic;
    public View generateBtn;
    public boolean isGenerating;
    public FormatLiveLogServiceLogic loggerServiceLogic;
    public IFormatLiveConvContentPlayerApi playerService;
    public RecyclerView recyclerView;

    public final IFormatLiveEditToolsApi getEditToolsApi() {
        return this.editToolsApi;
    }

    public final FormatLiveServiceLogic getFormatLiveServiceLogic() {
        return this.formatLiveServiceLogic;
    }

    public final FormatLiveLogServiceLogic getLoggerServiceLogic() {
        return this.loggerServiceLogic;
    }

    public final IFormatLiveConvContentPlayerApi getPlayerService() {
        return this.playerService;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        setNavigationBarColor(R.color.__res_0x7f060c4f);
    }

    public final void recoverLastStatus() {
        C1371690lgq c1371690lgq = this.adapter;
        if (c1371690lgq != null) {
            c1371690lgq.updateData(c1371690lgq.g);
        }
        showErrorToast();
    }

    private final void initWindow() {
        Window window;
        Dialog dialog = getDialog();
        if (dialog != null && (window = dialog.getWindow()) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setPadding(0, 0, 0, 0);
            }
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.width = -1;
                attributes.gravity = 80;
                attributes.height = -2;
            }
            if (window != null) {
                window.setAttributes(attributes);
                window.setDimAmount(0.5f);
            }
        }
    }

    private final IDuxToastOperation showErrorToast() {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
        String string = context.getString(R.string.__res_0x7f11975e);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f08300d);
        if (drawable != null) {
            drawable.setTint(-1);
        } else {
            drawable = null;
        }
        return DuxToastV2.makeShowSystemToast$default(duxToastV2, context, string, drawable, null, 0, false, null, false, 248, null);
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        List<C2277641Dyh> currentBgImageVideoList;
        super.onDetach();
        IFormatLiveEditToolsApi iFormatLiveEditToolsApi = this.editToolsApi;
        if (iFormatLiveEditToolsApi != null && (currentBgImageVideoList = iFormatLiveEditToolsApi.getCurrentBgImageVideoList()) != null) {
            currentBgImageVideoList.clear();
            C1371690lgq c1371690lgq = this.adapter;
            if (c1371690lgq != null) {
                if (!c1371690lgq.c.isEmpty()) {
                    currentBgImageVideoList.addAll(c1371690lgq.c);
                } else if (!c1371690lgq.g.isEmpty()) {
                    currentBgImageVideoList.addAll(c1371690lgq.g);
                }
            }
        }
        this.cd.clear();
    }

    private final void initData() {
        List<C2277641Dyh> currentBgImageVideoList;
        C1371690lgq c1371690lgq;
        C2277641Dyh backupBgImageVideoItem;
        C1371690lgq c1371690lgq2 = this.adapter;
        if (c1371690lgq2 != null) {
            IFormatLiveEditToolsApi iFormatLiveEditToolsApi = this.editToolsApi;
            if (iFormatLiveEditToolsApi != null) {
                backupBgImageVideoItem = iFormatLiveEditToolsApi.getBackupBgImageVideoItem();
            } else {
                backupBgImageVideoItem = null;
            }
            c1371690lgq2.h = backupBgImageVideoItem;
        }
        IFormatLiveEditToolsApi iFormatLiveEditToolsApi2 = this.editToolsApi;
        if (iFormatLiveEditToolsApi2 != null && (currentBgImageVideoList = iFormatLiveEditToolsApi2.getCurrentBgImageVideoList()) != null && (c1371690lgq = this.adapter) != null) {
            ALogger.i("FormatLivePreviewBgEditAdapter", "setData");
            c1371690lgq.e = currentBgImageVideoList.size();
            int i = 0;
            for (Object obj : currentBgImageVideoList) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2277641Dyh c2277641Dyh = (C2277641Dyh) obj;
                if (c2277641Dyh != null && c2277641Dyh.LJIIIIZZ) {
                    c1371690lgq.d = i;
                }
                i = i2;
            }
            ((ArrayList) c1371690lgq.c).clear();
            ((ArrayList) c1371690lgq.c).addAll(currentBgImageVideoList);
            c1371690lgq.f = false;
            c1371690lgq.notifyDataSetChanged();
        }
    }

    private final void initViews() {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(new LinearLayoutManager(getContext(), 0, false));
        }
        C1371690lgq c1371690lgq = new C1371690lgq(this.playerService, new ALambdaS880S0100000_49(this, 34));
        this.adapter = c1371690lgq;
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(c1371690lgq);
        }
        RecyclerView recyclerView3 = this.recyclerView;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.05fm
                @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
                public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                    int itemCount;
                    Intrinsics.checkNotNullParameter(outRect, "outRect");
                    Intrinsics.checkNotNullParameter(view, "view");
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Intrinsics.checkNotNullParameter(state, "state");
                    UIUtils uIUtils = UIUtils.INSTANCE;
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    int iDip2Px = (int) uIUtils.dip2Px(context, 12.0f);
                    int childAdapterPosition = parent.getChildAdapterPosition(view);
                    RecyclerView.Adapter adapter = parent.getAdapter();
                    if (adapter != null) {
                        itemCount = adapter.getItemCount();
                    } else {
                        itemCount = 0;
                    }
                    if (childAdapterPosition == -1) {
                        return;
                    }
                    if (childAdapterPosition == 0) {
                        outRect.set(0, 0, iDip2Px / 2, 0);
                    } else if (childAdapterPosition == itemCount - 1) {
                        outRect.set(iDip2Px / 2, 0, 0, 0);
                    } else {
                        int i = iDip2Px / 2;
                        outRect.set(i, 0, i, 0);
                    }
                }
            });
        }
        View view = this.closeBtn;
        if (view != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, this, 10));
        }
        View view2 = this.generateBtn;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS41S0200000_29(view2, this, 2));
        }
    }

    public final void fetchDataFromNetwork() {
        String value;
        int iIntValue;
        long avatarUid;
        Observable<C12M5<Object>> observableError;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value2;
        FormatLiveRoom.AvatarInfo avatarInfo;
        C2277931DzA c2277931DzA2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        C2277931DzA c2277931DzA3;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        if (this.isGenerating) {
            return;
        }
        this.isGenerating = true;
        FormatLiveServiceLogic formatLiveServiceLogic = this.formatLiveServiceLogic;
        if (formatLiveServiceLogic == null || (c2277931DzA3 = formatLiveServiceLogic.c) == null || (interfaceC1702306eoZl1 = c2277931DzA3.zl1()) == null || (value = interfaceC1702306eoZl1.getValue()) == null) {
            value = "";
        }
        FormatLiveServiceLogic formatLiveServiceLogic2 = this.formatLiveServiceLogic;
        if (formatLiveServiceLogic2 != null && (c2277931DzA2 = formatLiveServiceLogic2.c) != null && (interfaceC1162204ZtKl1 = c2277931DzA2.Kl1()) != null) {
            iIntValue = interfaceC1162204ZtKl1.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        FormatLiveServiceLogic formatLiveServiceLogic3 = this.formatLiveServiceLogic;
        if (formatLiveServiceLogic3 != null && (c2277931DzA = formatLiveServiceLogic3.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value2 = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value2.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        ALogger.i("FormatLivePreviewBgEditDialog", "请求generate");
        FormatApi formatApi = C2277901Dz7.LIZ;
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == null || (observableError = formatApi2.generateAIPlayImage(String.valueOf(avatarUid), String.valueOf(0L), value, iIntValue)) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableError.compose(new C945080aal()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS933S0100000_49(this, 20), 0), new AConsumerS133S0100000_46((Function1) new ALambdaS933S0100000_49(this, 21), 0)), this.cd);
    }

    public final void getGenerateResult() {
        String value;
        int iIntValue;
        long avatarUid;
        Observable<C12M5<GetAiPlayImageGenerateResultResponse>> observableError;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLiveRoom> interfaceC1162704ZyPl1;
        FormatLiveRoom value2;
        FormatLiveRoom.AvatarInfo avatarInfo;
        C2277931DzA c2277931DzA2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        C2277931DzA c2277931DzA3;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        FormatLiveServiceLogic formatLiveServiceLogic = this.formatLiveServiceLogic;
        if (formatLiveServiceLogic == null || (c2277931DzA3 = formatLiveServiceLogic.c) == null || (interfaceC1702306eoZl1 = c2277931DzA3.zl1()) == null || (value = interfaceC1702306eoZl1.getValue()) == null) {
            value = "";
        }
        FormatLiveServiceLogic formatLiveServiceLogic2 = this.formatLiveServiceLogic;
        if (formatLiveServiceLogic2 != null && (c2277931DzA2 = formatLiveServiceLogic2.c) != null && (interfaceC1162204ZtKl1 = c2277931DzA2.Kl1()) != null) {
            iIntValue = interfaceC1162204ZtKl1.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        FormatLiveServiceLogic formatLiveServiceLogic3 = this.formatLiveServiceLogic;
        if (formatLiveServiceLogic3 != null && (c2277931DzA = formatLiveServiceLogic3.c) != null && (interfaceC1162704ZyPl1 = c2277931DzA.pl1()) != null && (value2 = interfaceC1162704ZyPl1.getValue()) != null && (avatarInfo = value2.getAvatarInfo()) != null) {
            avatarUid = avatarInfo.getAvatarUid();
        } else {
            avatarUid = 0;
        }
        ALogger.i("FormatLivePreviewBgEditDialog", "请求generateResult");
        FormatApi formatApi = C2277901Dz7.LIZ;
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == null || (observableError = formatApi2.getAiPlayImageGenerateResult(String.valueOf(avatarUid), String.valueOf(0L), value, iIntValue)) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(observableError.compose(new C945080aal()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS933S0100000_49(this, 22), 0), new AConsumerS133S0100000_46((Function1) new ALambdaS933S0100000_49(this, 23), 0)), this.cd);
    }

    public final void setEditToolsApi(IFormatLiveEditToolsApi iFormatLiveEditToolsApi) {
        this.editToolsApi = iFormatLiveEditToolsApi;
    }

    public final void setFormatLiveServiceLogic(FormatLiveServiceLogic formatLiveServiceLogic) {
        this.formatLiveServiceLogic = formatLiveServiceLogic;
    }

    public final void setLoggerServiceLogic(FormatLiveLogServiceLogic formatLiveLogServiceLogic) {
        this.loggerServiceLogic = formatLiveLogServiceLogic;
    }

    public final void setPlayerService(IFormatLiveConvContentPlayerApi iFormatLiveConvContentPlayerApi) {
        this.playerService = iFormatLiveConvContentPlayerApi;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f120bd7);
    }

    @JvmStatic
    public static final FormatLivePreviewBgEditDialog newInstance(Bundle bundle) {
        Companion.getClass();
        FormatLivePreviewBgEditDialog formatLivePreviewBgEditDialog = new FormatLivePreviewBgEditDialog();
        if (bundle == null) {
            bundle = new Bundle();
        }
        formatLivePreviewBgEditDialog.setArguments(bundle);
        return formatLivePreviewBgEditDialog;
    }

    private final void setNavigationBarColor(int i) {
        Window window;
        Window window2;
        Dialog dialog = getDialog();
        if (dialog != null && (window2 = dialog.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    public final void mobClickEvent(String str) {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        FormatLiveLogServiceLogic formatLiveLogServiceLogic;
        C2277701Dyn c2277701DynLIZIZ;
        FormatLiveServiceLogic formatLiveServiceLogic = this.formatLiveServiceLogic;
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null && (formatLiveLogServiceLogic = this.loggerServiceLogic) != null) {
            HashMap map = new HashMap();
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            map.put("production_type", FormatUtil.LJII(value.getTaskType()));
            map.put("production_name", FormatUtil.LJIIIZ(value));
            map.put("click_type", str);
            C2277581Dyb interactPlayData = value.getInteractPlayData();
            if (interactPlayData != null && (c2277701DynLIZIZ = interactPlayData.LIZIZ()) != null) {
                map.put("play_script_id", String.valueOf(c2277701DynLIZIZ.LJFF()));
            }
            formatLiveLogServiceLogic.LJIIZILJ("format_production_change_background_click", map);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        initWindow();
        initViews();
        initData();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d1240, viewGroup, false);
        this.recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.vp6);
        this.closeBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cya);
        this.generateBtn = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.jxf);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
