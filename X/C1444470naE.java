package X;

import Y.ACListenerS7S0300000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.LiveTypeButton;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.ss.android.ugc.aweme.R;
import io.reactivex.functions.Consumer;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* renamed from: X.0naE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public class C1444470naE extends AbsPreviewWidget {
    public static final /* synthetic */ KProperty<Object>[] q;
    public final Lazy p = IPreviewWidget.DefaultImpls.LIZIZ(this, StartLiveViewModel.class);

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public String LLIZ() {
        return "SelectLiveTypeWidget";
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43a6;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public String getSpm() {
        return "a100.a100.a225";
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C1444470naE.class, "startLiveViewModel", "getStartLiveViewModel()Lcom/bytedance/android/live/broadcast/preview/StartLiveViewModel;", 0);
        Reflection.property1(propertyReference1Impl);
        q = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0QJJ initData;
        C1442940nXl c1442940nXl;
        List<Pair<LiveMode, String>> list;
        Object next;
        Boolean boolIsDailyMode;
        super.onCreate();
        Boolean boolLIZ = LivePluginProperties.LIVE_BROADCAST_IS_MEDIA.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
        boolLIZ.booleanValue();
        InterfaceC1444590naQ interfaceC1444590naQ = (InterfaceC1444590naQ) C1445410nbk.LIZJ().LIZIZ().LIZ(InterfaceC1444590naQ.class);
        if (interfaceC1444590naQ != null) {
            List<LiveTypeButton> listLIZ = interfaceC1444590naQ.LIZ(Jg());
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD != null) {
                initData = interfaceC1445080nbD.getInitData();
            } else {
                initData = null;
            }
            if ((initData instanceof C1444870nas) && C1440660nU5.LIZ.getValue().booleanValue()) {
                PreviewSourceParam previewSourceParam = ((C1444870nas) initData).LJIIL;
                if (previewSourceParam != null) {
                    boolIsDailyMode = previewSourceParam.isDailyMode();
                } else {
                    boolIsDailyMode = null;
                }
                if (Intrinsics.areEqual(boolIsDailyMode, Boolean.TRUE)) {
                    listLIZ.add(LiveTypeButton.DAILY);
                }
            }
            if (Jg().tl1().getValue().booleanValue()) {
                InterfaceC1443210nYC interfaceC1443210nYC = this.d;
                if ((interfaceC1443210nYC instanceof C1442940nXl) && (c1442940nXl = (C1442940nXl) interfaceC1443210nYC) != null && (list = c1442940nXl.LIZJ) != null && (!list.isEmpty())) {
                    for (LiveTypeButton liveTypeButton : listLIZ) {
                        Iterator<T> it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (((Pair) next).getFirst() == liveTypeButton.getLiveMode()) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        Pair pair = (Pair) next;
                        if (pair != null && (!Intrinsics.areEqual(liveTypeButton.getTitleType(), C1444350na2.LIZJ) || !C1440660nU5.LIZ.getValue().booleanValue())) {
                            liveTypeButton.setRemoteTitle((String) pair.getSecond());
                        }
                    }
                    ALambdaS503S0200000_30 aLambdaS503S0200000_30 = new ALambdaS503S0200000_30((List) list, (List<? extends Pair<? extends LiveMode, String>>) this, (C1444470naE) 45);
                    Iterator<LiveTypeButton> it2 = listLIZ.iterator();
                    while (it2.hasNext()) {
                        if (((Boolean) aLambdaS503S0200000_30.invoke(it2.next())).booleanValue()) {
                            it2.remove();
                        }
                    }
                }
            }
            zh(listLIZ, Jg());
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = this.p;
        KProperty<Object>[] kPropertyArr = q;
        if (jCurrentTimeMillis > ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(lazy, this, kPropertyArr[0])).Al1().getValue().longValue()) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null && viewGroup.getId() == R.id.xo5) {
                return;
            }
            ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZLLL(this.p, this, kPropertyArr[0])).Al1().setValue(Long.valueOf(System.currentTimeMillis()));
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void uh(AbstractC1444290nZw titleType) {
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(titleType, "titleType");
        if ((titleType instanceof C1444350na2) && (viewGroup = this.containerView) != null) {
            viewGroup.setVisibility(4);
        }
    }

    public void zh(List<LiveTypeButton> buttonList, PreviewWidgetContext previewWidgetContext) {
        Intrinsics.checkNotNullParameter(buttonList, "buttonList");
        Intrinsics.checkNotNullParameter(previewWidgetContext, "previewWidgetContext");
        if (CollectionUtils.isEmpty(buttonList)) {
            return;
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca__res_0x7f0a136e);
        if (viewGroup != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
        }
        for (final LiveTypeButton liveTypeButton : buttonList) {
            final View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d43a7, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.cay).setBackgroundResource(liveTypeButton.getUnselectedDrawableId());
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ca0)).setText(getContext().getString(liveTypeButton.getTitleId()));
            Intrinsics.checkNotNull(viewInflate);
            previewWidgetContext.gl1().onValueChanged().subscribe(new Consumer<LiveMode>(viewInflate, liveTypeButton) { // from class: X.0naF
                public final View a;
                public final LiveTypeButton b;

                @Override // io.reactivex.functions.Consumer
                public final void accept(LiveMode liveMode) {
                    if (liveMode != null && liveMode == this.b.getLiveMode()) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.cay).setBackgroundResource(this.b.getSelectedDrawableId());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ca0).setAlpha(0.9f);
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.cay).setBackgroundResource(this.b.getUnselectedDrawableId());
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.ca0).setAlpha(0.5f);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(viewInflate, "itemView");
                    Intrinsics.checkNotNullParameter(liveTypeButton, "liveTypeButton");
                    this.a = viewInflate;
                    this.b = liveTypeButton;
                }
            });
            ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca__res_0x7f0a136e)).addView(viewInflate);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS7S0300000_6(previewWidgetContext, liveTypeButton.getLiveMode(), this, 9));
            LiveAccessibilityHelper.LIZ(viewInflate, ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ca0)).getText().toString());
            if (buttonList.indexOf(liveTypeButton) < buttonList.size() - 1) {
                View view = new View(getContext());
                view.setBackgroundColor(C1621630sBy.LJ(R.color.__res_0x7f061d09));
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams((int) UIUtils.dip2Px(getContext(), 0.5f), (int) UIUtils.dip2Px(getContext(), 12.0f));
                layoutParams.leftMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
                layoutParams.rightMargin = (int) UIUtils.dip2Px(getContext(), 12.0f);
                layoutParams.gravity = 16;
                ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ca__res_0x7f0a136e)).addView(view, layoutParams);
                view.setPadding(0, (int) UIUtils.dip2Px(getContext(), 2.0f), 0, 0);
            }
        }
    }
}
