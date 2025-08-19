package com.bytedance.android.livesdk.chatroom.ui;

import X.C07G4;
import X.C07G5;
import X.C1949007dV;
import X.C1949307dY;
import X.C1949507da;
import X.C1949707dc;
import X.C289910BHu;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.ui.ResolutionItemView;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.DialogUIHelper;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdk.widget.CommonStandardBottomDialog;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS833S0100000_2;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes34.dex */
public final class AudienceResolutionPickerDialog extends CommonStandardBottomDialog {
    public final boolean changeDialogUI;
    public String curChosenResolutionKey;
    public List<AudienceResolutionItemInfo> dataList;
    public String defaultResolutionKey;
    public final C07G5 dialogOptimizeConfig;
    public Function1<? super String, String> getResolutionNameFunc;
    public final Lazy isDebug$delegate;
    public boolean isVideo;
    public Function0<String> lastProbeResolutionFunc;
    public String lastResolutionKey;
    public Function0<String> lastSelectResolutionFunc;
    public LiveMode liveMode;
    public ProbeResult localProbeResult;
    public ProbeItemView probeItemView;
    public ProbeResult probeResult;
    public int resolutionBackgroundResource;
    public final Function1<String, Unit> selectedCallback;
    public Function1<? super String, Unit> toastFunc;
    public Function1<? super String, Unit> updateCurKeyFunc;

    public final List<AudienceResolutionItemInfo> getDataList() {
        return this.dataList;
    }

    public final ProbeResult getLocalProbeResult() {
        return this.localProbeResult;
    }

    public final Function1<String, Unit> getSelectedCallback() {
        return this.selectedCallback;
    }

    public final Function1<String, Unit> getToastFunc() {
        return this.toastFunc;
    }

    private final RecyclerView.Adapter<C1949007dV> createAdapter() {
        return new RecyclerView.Adapter<C1949007dV>() { // from class: X.07dU
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemCount() {
                return this.a.getDataList().size();
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) throws Throwable {
                int i2;
                Intrinsics.checkNotNullParameter(parent, "parent");
                if (this.a.dialogOptimizeConfig.LIZIZ()) {
                    i2 = R.layout.__res_0x7f0d3d56;
                } else {
                    i2 = R.layout.__res_0x7f0d3d55;
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.a.getContext()), i2, parent, false);
                Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type com.bytedance.android.livesdk.chatroom.ui.ResolutionItemView");
                ResolutionItemView resolutionItemView = (ResolutionItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
                Intrinsics.areEqual(this.a.getDataList().get(i).LIZLLL, "disable");
                resolutionItemView.setSelectedCallback(new ALambdaS887S0100000_3(this.a, 445));
                resolutionItemView.setToastAction(this.a.getToastFunc());
                return new C1949007dV(resolutionItemView);
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x01bd  */
            /* JADX WARN: Removed duplicated region for block: B:103:0x01c5  */
            /* JADX WARN: Removed duplicated region for block: B:106:0x01ca  */
            /* JADX WARN: Removed duplicated region for block: B:125:0x020e  */
            /* JADX WARN: Removed duplicated region for block: B:134:0x0234  */
            /* JADX WARN: Removed duplicated region for block: B:135:0x0236  */
            /* JADX WARN: Removed duplicated region for block: B:137:0x023a  */
            /* JADX WARN: Removed duplicated region for block: B:140:0x0241  */
            /* JADX WARN: Removed duplicated region for block: B:143:0x0248  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x024f  */
            /* JADX WARN: Removed duplicated region for block: B:187:0x02d9  */
            /* JADX WARN: Removed duplicated region for block: B:223:0x0348  */
            /* JADX WARN: Removed duplicated region for block: B:224:0x0351  */
            /* JADX WARN: Removed duplicated region for block: B:226:0x0355  */
            /* JADX WARN: Removed duplicated region for block: B:229:0x035c  */
            /* JADX WARN: Removed duplicated region for block: B:232:0x0363  */
            /* JADX WARN: Removed duplicated region for block: B:235:0x036a  */
            /* JADX WARN: Removed duplicated region for block: B:245:0x0394  */
            /* JADX WARN: Removed duplicated region for block: B:62:0x011a  */
            /* JADX WARN: Removed duplicated region for block: B:65:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x013e  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0157  */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onBindViewHolder(androidx.recyclerview.widget.RecyclerView.ViewHolder r16, int r17) {
                /*
                    Method dump skipped, instructions count: 958
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1948907dU.onBindViewHolder(androidx.recyclerview.widget.RecyclerView$ViewHolder, int):void");
            }
        };
    }

    private final boolean isDebug() {
        return ((Boolean) this.isDebug$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog
    public int getLayoutId() {
        if (this.dialogOptimizeConfig.LIZIZ()) {
            return R.layout.__res_0x7f0d3932;
        }
        return R.layout.__res_0x7f0d3931;
    }

    private final void initDialogUI() {
        if (this.resolutionBackgroundResource == 0) {
            DialogUIHelper.INSTANCE.updateContentBackground(false, this, new ALambdaS834S0100000_3(this, 204));
        }
        DialogUIHelper.INSTANCE.updateUI(false, new ALambdaS833S0100000_2(this, 96));
    }

    @Override // com.bytedance.android.livesdk.widget.LiveStandardSheetDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ProbeItemView probeItemView = this.probeItemView;
        if (probeItemView != null) {
            probeItemView.LIZIZ.clearAnimation();
            Disposable disposable = probeItemView.LJIIIZ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public final void onResolutionChange() {
        RecyclerView.Adapter adapter = ((RecyclerView) findViewById(R.id.qb4)).getAdapter();
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }

    private final void showProbeItemViewIfNeed() {
        if (!C1949307dY.LIZ.getValue().getEnable()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show probe item probeResult ");
        sb.append(this.probeResult);
        C1949507da.LIZ(StringBuilderCache.release(sb));
        if (this.probeResult == null || this.getResolutionNameFunc == null || this.lastProbeResolutionFunc == null) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.uq__res_0x7f0a883d);
        ImageView imageView = (ImageView) findViewById(R.id.ura);
        TextView textView = (TextView) findViewById(R.id.urb);
        ProbeResult probeResult = this.probeResult;
        Intrinsics.checkNotNull(probeResult);
        Function0<String> function0 = this.lastProbeResolutionFunc;
        Intrinsics.checkNotNull(function0);
        Function1<? super String, String> function1 = this.getResolutionNameFunc;
        Intrinsics.checkNotNull(function1);
        ProbeItemView probeItemView = new ProbeItemView(constraintLayout, imageView, textView, probeResult, function0, function1, AFLambdaS355S0000000_3.get$arr$(239), LiveMode.UNDEFINED, new ALambdaS887S0100000_3(this, 446));
        this.probeItemView = probeItemView;
        probeItemView.LIZ();
    }

    private final void showProbeItemViewIfNeedInVideo() {
        if (!C1949707dc.LIZ.getValue().getEnable()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("渲染自动测速结果 probeResult ");
        sb.append(this.probeResult);
        sb.append(", getResolutionNameFunc ");
        sb.append(this.getResolutionNameFunc);
        sb.append(", lastProbeResolutionFunc ");
        sb.append(this.lastProbeResolutionFunc);
        logWithE(StringBuilderCache.release(sb));
        if (this.probeResult == null || this.getResolutionNameFunc == null || this.lastProbeResolutionFunc == null) {
            return;
        }
        ConstraintLayout constraintLayout = (ConstraintLayout) findViewById(R.id.uq__res_0x7f0a883d);
        ImageView imageView = (ImageView) findViewById(R.id.ura);
        TextView textView = (TextView) findViewById(R.id.urb);
        ProbeResult probeResult = this.probeResult;
        Intrinsics.checkNotNull(probeResult);
        Function0<String> function0 = this.lastProbeResolutionFunc;
        Intrinsics.checkNotNull(function0);
        Function1<? super String, String> function1 = this.getResolutionNameFunc;
        Intrinsics.checkNotNull(function1);
        ProbeItemView probeItemView = new ProbeItemView(constraintLayout, imageView, textView, probeResult, function0, function1, new ALambdaS887S0100000_3(this, 447), this.liveMode, new ALambdaS887S0100000_3(this, 448));
        this.probeItemView = probeItemView;
        probeItemView.LIZ();
    }

    public final void setLocalProbeResult(ProbeResult probeResult) {
        this.localProbeResult = probeResult;
    }

    public final void setToastFunc(Function1<? super String, Unit> function1) {
        this.toastFunc = function1;
    }

    public final void setDataList(List<AudienceResolutionItemInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.dataList = list;
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends Lambda implements Function1<String, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog$2, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends Lambda implements Function1<String, Unit> {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.bytedance.android.livesdk.chatroom.ui.AudienceResolutionPickerDialog$3, reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass3 extends Lambda implements Function1<String, Unit> {
        public static final AnonymousClass3 INSTANCE = new AnonymousClass3();

        public AnonymousClass3() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }
    }

    public final void logWithE(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (isDebug()) {
            ALogger.e("VideoBWProbe", msg);
        }
    }

    public final boolean isResolutionValid(String str) {
        if (str != null && str.length() > 0) {
            for (Object obj : this.dataList) {
                if (Intrinsics.areEqual(((AudienceResolutionItemInfo) obj).LJII, str)) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void setBackgroundColor(String color) {
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(color, "color");
        View viewFindViewById = findViewById(R.id.qcz);
        Drawable background = null;
        if (viewFindViewById != null) {
            background = viewFindViewById.getBackground();
        }
        if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
            gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
        }
    }

    public final void reportPanelShow(ProbeResult probeResult) {
        boolean z;
        Object obj;
        Intrinsics.checkNotNullParameter(probeResult, "probeResult");
        this.localProbeResult = probeResult;
        Boolean boolLIZ = LivePluginProperties.LJJI.LIZ();
        if (probeResult.getProbeRecommendResolution().length() > 0) {
            z = true;
        } else {
            z = false;
        }
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[2];
        boolean zBooleanValue = boolLIZ.booleanValue();
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_manual_selected", obj);
        if (!z) {
            str = "0";
        }
        pairArr[1] = TuplesKt.to("is_generate_recommend", str);
        middlewareLiveLoggerInst.sendLog("livesdk_livetake_definition_panel_show", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.widget.CommonStandardBottomDialog, com.bytedance.android.livesdk.pannel.SheetBaseDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.resolutionBackgroundResource != 0) {
            findViewById(R.id.qcz).setBackgroundResource(this.resolutionBackgroundResource);
        }
        ((RecyclerView) findViewById(R.id.qb4)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) findViewById(R.id.qb4)).setAdapter(createAdapter());
        if (!this.dialogOptimizeConfig.LIZIZ()) {
            ((TextView) findViewById(R.id.qb3)).getPaint().setFakeBoldText(true);
        }
        View viewFindViewById = findViewById(R.id.qb3);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 595));
        }
        Window window = getWindow();
        if (window != null) {
            window.setDimAmount(0.0f);
        }
        if (this.isVideo && C1949707dc.LIZ.getValue().getEnable()) {
            showProbeItemViewIfNeedInVideo();
        } else {
            showProbeItemViewIfNeed();
        }
        initDialogUI();
    }

    public final void reportPanelClick(String clickOption, boolean z) {
        boolean zEquals;
        Object obj;
        Object obj2;
        String strDeviceResolution;
        Intrinsics.checkNotNullParameter(clickOption, "clickOption");
        String probeRecommendResolution = null;
        if (!z) {
            String str = "default";
            for (AudienceResolutionItemInfo audienceResolutionItemInfo : this.dataList) {
                if (Intrinsics.areEqual(audienceResolutionItemInfo.LIZ, clickOption)) {
                    str = audienceResolutionItemInfo.LJII;
                }
            }
            ProbeResult probeResult = this.localProbeResult;
            if (probeResult != null) {
                strDeviceResolution = probeResult.deviceResolution();
            } else {
                strDeviceResolution = null;
            }
            zEquals = str.equals(strDeviceResolution);
        } else {
            zEquals = false;
        }
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJJI;
        Boolean boolLIZ = pluginProperty.LIZ();
        ProbeResult probeResult2 = this.localProbeResult;
        if (probeResult2 != null) {
            probeRecommendResolution = probeResult2.getProbeRecommendResolution();
        }
        boolean zIsNotNullOrEmpty = IsNotNullOrEmptyKt.isNotNullOrEmpty(probeRecommendResolution);
        MiddlewareLiveLogger middlewareLiveLoggerInst = MiddlewareLiveLogger.inst();
        Pair[] pairArr = new Pair[4];
        boolean zBooleanValue = boolLIZ.booleanValue();
        String str2 = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("is_manual_selected", obj);
        if (!zIsNotNullOrEmpty) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        pairArr[1] = TuplesKt.to("is_generate_recommend", obj2);
        pairArr[2] = TuplesKt.to("click_option", clickOption);
        if (!zEquals) {
            str2 = "0";
        }
        pairArr[3] = TuplesKt.to("click_option_is_recommend", str2);
        middlewareLiveLoggerInst.sendLog("livesdk_livetake_definition_panel_click", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
        Boolean bool = Boolean.TRUE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public AudienceResolutionPickerDialog(Context context, List<AudienceResolutionItemInfo> dataList, Function1<? super String, Unit> selectedCallback) {
        super(context, false);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(selectedCallback, "selectedCallback");
        this.dataList = dataList;
        this.selectedCallback = selectedCallback;
        this.defaultResolutionKey = "";
        this.liveMode = LiveMode.UNDEFINED;
        this.dialogOptimizeConfig = C07G4.LIZ.getValue();
        this.isDebug$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(172));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudienceResolutionPickerDialog(Context context, List<AudienceResolutionItemInfo> dataList, boolean z, Function1<? super String, Unit> selectedCallback) {
        int i;
        this(context, dataList, selectedCallback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(selectedCallback, "selectedCallback");
        if (z) {
            i = R.drawable.__res_0x7f0860fe;
        } else if (this.changeDialogUI) {
            i = R.drawable.__res_0x7f0866d9;
        } else {
            i = R.drawable.__res_0x7f0860fc;
        }
        this.resolutionBackgroundResource = i;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AudienceResolutionPickerDialog(Context context, List<AudienceResolutionItemInfo> dataList, LiveMode liveMode, Function1<? super String, Unit> selectedCallback) {
        this(context, dataList, selectedCallback);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        Intrinsics.checkNotNullParameter(selectedCallback, "selectedCallback");
        this.liveMode = liveMode;
        if (liveMode == LiveMode.VIDEO) {
            this.isVideo = true;
        } else {
            this.isVideo = false;
        }
    }

    public final void setProbeResult(ProbeResult result, String defaultKey, Function0<String> function0, Function1<? super String, Unit> function1, Function1<? super String, String> getNameFunc, Function0<String> function02, String str, String str2) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(defaultKey, "defaultKey");
        Intrinsics.checkNotNullParameter(getNameFunc, "getNameFunc");
        this.probeResult = result;
        this.getResolutionNameFunc = getNameFunc;
        this.lastProbeResolutionFunc = function0;
        this.updateCurKeyFunc = function1;
        this.defaultResolutionKey = defaultKey;
        this.lastSelectResolutionFunc = function02;
        this.lastResolutionKey = str;
        this.curChosenResolutionKey = str2;
    }
}
