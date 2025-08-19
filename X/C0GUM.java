package X;

import Y.ACListenerS40S0100000_2;
import Y.ADListenerS701S0100000_9;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.als.LogicComponent;
import com.bytedance.dux.infopanel.action.DuxInfoPanelSingleBtnActionView;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aicreation.AICreationCreateProcessOptSettings;
import com.ss.android.ugc.aweme.album.model.AvAlbumModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.view.AICreationBottomPanel;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0GUM, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GUM extends LogicComponent<C0GUO> implements C0GUO, InterfaceC680210QfQ {
    public final View a;
    public final ObjectContainer b;
    public final AvAlbumModel c;
    public FrameLayout d;
    public ImageView e;
    public AICreationBottomPanel f;
    public boolean g;
    public InterfaceC1386040m3z h;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00b8  */
    @Override // com.bytedance.als.LogicComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate() {
        /*
            r5 = this;
            super.onCreate()
            android.view.View r1 = r5.a
            r0 = 2131404873(0x7f0aa849, float:1.8430725E38)
            android.view.View r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r1, r0)
            java.lang.String r0 = "findViewById(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            android.widget.FrameLayout r1 = (android.widget.FrameLayout) r1
            r5.d = r1
            android.widget.ImageView r2 = new android.widget.ImageView
            android.view.View r0 = r5.a
            android.content.Context r0 = r0.getContext()
            r2.<init>(r0)
            r0 = 2131231736(0x7f0803f8, float:1.8079561E38)
            r2.setImageResource(r0)
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
            r2.setScaleType(r0)
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 1415(0x587, float:1.983E-42)
            r1.<init>(r5, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
            r5.e = r2
            android.widget.FrameLayout$LayoutParams r3 = new android.widget.FrameLayout$LayoutParams
            r0 = 24
            float r2 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            r4 = 1
            float r0 = android.util.TypedValue.applyDimension(r4, r2, r0)
            int r1 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r2, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r3.<init>(r1, r0)
            r0 = 21
            r3.gravity = r0
            r0 = 16
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r4, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            r3.rightMargin = r0
            android.widget.FrameLayout r2 = r5.d
            r1 = 0
            if (r2 != 0) goto L84
            java.lang.String r0 = "titleLayout"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r2 = r1
        L84:
            android.widget.ImageView r0 = r5.e
            if (r0 != 0) goto Lc6
            java.lang.String r0 = "tipsIv"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L8d:
            r2.addView(r1, r3)
            com.bytedance.keva.Keva r0 = X.C0GUN.LIZ
            X.0Tsv r0 = X.C2268221DjV.LIZ()
            X.0JWy r0 = r0.getAccountService()
            java.lang.String r3 = r0.getCurrentUserID()
            com.bytedance.keva.Keva r2 = X.C0GUN.LIZ
            if (r2 == 0) goto Lb8
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "first_create_portrait_"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = r2.getBoolean(r0, r4)
            if (r0 == 0) goto Lbb
        Lb8:
            r5.showDialog()
        Lbb:
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZ
            r0.getClass()
            java.lang.String r0 = com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LIZJ
            com.ss.android.ugc.aweme.aicreation.lora.AICreationLoraPreDownloader.LJIIL(r0)
            return
        Lc6:
            r1 = r0
            goto L8d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GUM.onCreate():void");
    }

    public final void showDialog() {
        AICreationBottomPanel aICreationBottomPanel = null;
        if (this.f == null) {
            View viewInflate = LayoutInflater.from(this.a.getContext()).inflate(R.layout.__res_0x7f0d1edd, (ViewGroup) null);
            SmartImageView smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._w_res_0x7f0a0617);
            SmartImageView smartImageView2 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._x_res_0x7f0a0618);
            SmartImageView smartImageView3 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._y_res_0x7f0a0619);
            SmartImageView smartImageView4 = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._z_res_0x7f0a061a);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0_res_0x7f0a061b);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            C1111104Gc.LIZJ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 13.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._1_res_0x7f0a061c);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
            C1111104Gc.LIZJ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, 13.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._2_res_0x7f0a061d);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
            C1111104Gc.LIZJ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, 13.0f);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3_res_0x7f0a061e);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
            C1111104Gc.LIZJ((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, 13.0f);
            LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(0));
            lightenImageRequestBuilderLoad.into(smartImageView);
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            float f = 8;
            builderNewBuilder.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            lightenImageRequestBuilderLoad.circle(builderNewBuilder.build());
            lightenImageRequestBuilderLoad.display();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad2 = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(1));
            lightenImageRequestBuilderLoad2.into(smartImageView2);
            CircleOptions.Builder builderNewBuilder2 = CircleOptions.newBuilder();
            builderNewBuilder2.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            lightenImageRequestBuilderLoad2.circle(builderNewBuilder2.build());
            lightenImageRequestBuilderLoad2.display();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad3 = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(2));
            lightenImageRequestBuilderLoad3.into(smartImageView3);
            CircleOptions.Builder builderNewBuilder3 = CircleOptions.newBuilder();
            builderNewBuilder3.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            lightenImageRequestBuilderLoad3.circle(builderNewBuilder3.build());
            lightenImageRequestBuilderLoad3.display();
            LightenImageRequestBuilder lightenImageRequestBuilderLoad4 = Lighten.load(AICreationCreateProcessOptSettings.LIZ().LIZLLL().get(3));
            lightenImageRequestBuilderLoad4.into(smartImageView4);
            CircleOptions.Builder builderNewBuilder4 = CircleOptions.newBuilder();
            builderNewBuilder4.cornersRadius(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            lightenImageRequestBuilderLoad4.circle(builderNewBuilder4.build());
            lightenImageRequestBuilderLoad4.display();
            Context context = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            AICreationBottomPanel aICreationBottomPanel2 = new AICreationBottomPanel(context);
            String string = this.a.getContext().getString(R.string.__res_0x7f1104f3);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            aICreationBottomPanel2.setTitle(string, null, Boolean.FALSE);
            Intrinsics.checkNotNull(viewInflate);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            float f2 = 16;
            layoutParams.setMargins(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 28, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            aICreationBottomPanel2.setMiddleView(viewInflate, layoutParams);
            Context context2 = this.a.getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            DuxInfoPanelSingleBtnActionView duxInfoPanelSingleBtnActionView = new DuxInfoPanelSingleBtnActionView(context2, DuxInfoPanelSingleBtnActionView.Style.PRIMARY);
            duxInfoPanelSingleBtnActionView.setBtnOnClickListener(new ACListenerS40S0100000_2(this, 1414));
            duxInfoPanelSingleBtnActionView.setBtnText("知道了");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(duxInfoPanelSingleBtnActionView, R.id.cl__res_0x7f0a157d);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.setPadding(0, 0, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, new LinearLayout.LayoutParams(-1, -1));
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 68, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            float f3 = 12;
            layoutParams2.setMargins(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            aICreationBottomPanel2.setBottomView(duxInfoPanelSingleBtnActionView, layoutParams2);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(aICreationBottomPanel2, new ADListenerS701S0100000_9(this, 0));
            this.f = aICreationBottomPanel2;
        }
        AICreationBottomPanel aICreationBottomPanel3 = this.f;
        if (aICreationBottomPanel3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("tipsPanel");
        } else {
            aICreationBottomPanel = aICreationBottomPanel3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(aICreationBottomPanel);
        Keva keva = C0GUN.LIZ;
        String currentUserID = C2268221DjV.LIZ().getAccountService().getCurrentUserID();
        Keva keva2 = C0GUN.LIZ;
        if (keva2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("first_create_portrait_");
            sb.append(currentUserID);
            keva2.storeBoolean(StringBuilderCache.release(sb), false);
        }
        CreativeMonitorExperiment.LJII("role_suggestion_window_show", new ALambdaS893S0100000_9(this, 92));
    }

    public C0GUM(View rootView, ObjectContainer diContainer, AvAlbumModel avAlbumModel) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(avAlbumModel, "avAlbumModel");
        this.a = rootView;
        this.b = diContainer;
        this.c = avAlbumModel;
    }
}
