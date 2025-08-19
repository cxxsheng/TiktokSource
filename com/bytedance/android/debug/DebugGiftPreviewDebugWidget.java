package com.bytedance.android.debug;

import X.C0B88;
import X.C0BHO;
import X.C0BHS;
import X.C1486650ogG;
import X.C1636310sZe;
import X.C1636350sZi;
import X.C1646420spx;
import X.InterfaceC1636390sZm;
import X.InterfaceC1640970shA;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS69S0100000_32;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextWatcher;
import android.text.style.AbsoluteSizeSpan;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.ALambdaS45S2200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class DebugGiftPreviewDebugWidget extends LiveRecyclableWidget {
    public RadioGroup a;
    public EditText b;
    public TextView c;
    public TextView d;
    public RecyclerView e;
    public C0BHO f;
    public HSImageView g;
    public LinearLayout h;
    public FrameLayout i;
    public C1636350sZi j;
    public Context k;
    public final C0BHS l = new InterfaceC1640970shA() { // from class: X.0BHS
        @Override // X.InterfaceC1640970shA
        public final void LIZIZ() {
        }

        @Override // X.InterfaceC1640970shA
        public final void LIZ(List<? extends IAssetsModel> assetsModels) {
            Intrinsics.checkNotNullParameter(assetsModels, "assetsModels");
            C0BHO c0bho = this.LIZ.f;
            if (c0bho != null && !assetsModels.isEmpty()) {
                ((ArrayList) c0bho.a).clear();
                ((ArrayList) c0bho.b).clear();
                for (IAssetsModel iAssetsModel : assetsModels) {
                    if (iAssetsModel.getResourceType() == 4) {
                        ((ArrayList) c0bho.a).add(iAssetsModel);
                        ((ArrayList) c0bho.b).add(iAssetsModel);
                    }
                }
                c0bho.notifyDataSetChanged();
            }
        }
    };

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3c33;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ((InterfaceC1636390sZm) C1486650ogG.LIZJ(InterfaceC1636390sZm.class)).registerGiftPreviewDebugWidgetInstance(this);
        if (!((Boolean) C1646420spx.LJJIJL.getValue(null, C1646420spx.LIZ[35])).booleanValue()) {
            C1636310sZe.LIZ().qp0(3, "debug_onLoad");
            C1636310sZe.LIZ().jb(this.l);
        }
        this.j = new C1636350sZi();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.containerView.setVisibility(0);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.k = context;
        this.a = (RadioGroup) findViewById(R.id.vb4);
        this.i = (FrameLayout) findViewById(R.id.fqc);
        findViewById(R.id.kgg);
        findViewById(R.id.kgh);
        findViewById(R.id.kgi);
        this.b = (EditText) findViewById(R.id.a5h);
        this.c = (TextView) findViewById(R.id.j1t);
        this.d = (TextView) findViewById(R.id.fp__res_0x7f0a2941);
        this.e = (RecyclerView) findViewById(R.id.a5l);
        this.g = (HSImageView) findViewById(R.id.kf_);
        this.h = (LinearLayout) findViewById(R.id.fsb);
        this.f = new C0BHO();
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(linearLayoutManager);
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(this.f);
        }
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(getContext(), 1);
        Context context2 = this.k;
        if (context2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContext");
            context2 = null;
        }
        dividerItemDecoration.setDrawable(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.white)));
        RecyclerView recyclerView3 = this.e;
        if (recyclerView3 != null) {
            recyclerView3.addItemDecoration(dividerItemDecoration);
        }
        TextView textView = this.d;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 50));
        }
        EditText editText = this.b;
        if (editText != null) {
            SpannableString spannableString = new SpannableString("请输入资源id");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(10, true), 0, spannableString.length(), 33);
            editText.setHint(new SpannableString(spannableString));
        }
        TextView textView2 = this.c;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS69S0100000_32(this, 0));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.dxz), new ACListenerS43S0100000_6(this, 13));
        C0BHO c0bho = this.f;
        if (c0bho != null) {
            c0bho.c = new C0B88() { // from class: X.0sZf
                @Override // X.C0B88
                public final void LIZ(IAssetsModel assetsModel) {
                    Intrinsics.checkNotNullParameter(assetsModel, "assetsModel");
                    EditText editText2 = this.LIZ.b;
                    if (editText2 != null) {
                        editText2.setText(String.valueOf(assetsModel.getId()));
                    }
                }
            };
        }
        EditText editText2 = this.b;
        if (editText2 != null) {
            editText2.addTextChangedListener(new TextWatcher() { // from class: X.0BHR
                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                }

                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                    C0BHO c0bho2 = this.a.f;
                    if (c0bho2 != null) {
                        new C0BHQ(c0bho2).filter(String.valueOf(charSequence));
                    }
                }
            });
        }
    }

    public final void Ig(String str, Long l, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("autoPlayMP4 parameter received assetUrl ");
        sb.append(str);
        sb.append(" guidelineRes ");
        sb.append(str2);
        ALogger.i("GiftPreviewAutoTest", StringBuilderCache.release(sb));
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS45S2200000_32(this, str, l, str2, 0));
    }
}
