package X;

import android.view.ViewGroup;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingArea;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0riK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603250riK extends AbstractC1603240riJ {
    public RadioGroup c;
    public RadioButton d;
    public RadioButton e;
    public RadioButton f;
    public RadioButton g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3ee3;
    }

    @Override // X.AbstractC1603240riJ, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final void Lg() {
        RadioButton radioButton;
        BarrageSettingArea barrageArea = this.a.getBarrageArea();
        if (barrageArea != null) {
            int i = C1602290rgm.LIZ[barrageArea.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4 && (radioButton = this.g) != null) {
                            radioButton.setChecked(true);
                            return;
                        }
                        return;
                    }
                    RadioButton radioButton2 = this.f;
                    if (radioButton2 == null) {
                        return;
                    }
                    radioButton2.setChecked(true);
                    return;
                }
                RadioButton radioButton3 = this.e;
                if (radioButton3 == null) {
                    return;
                }
                radioButton3.setChecked(true);
                return;
            }
            RadioButton radioButton4 = this.d;
            if (radioButton4 == null) {
                return;
            }
            radioButton4.setChecked(true);
        }
    }

    @Override // X.AbstractC1603240riJ
    public final void Jg(BarrageSetting barrageSetting) {
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        this.a = barrageSetting;
        Lg();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        ViewGroup viewGroup = this.containerView;
        if (viewGroup != null) {
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0riM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.Lg();
                    final C1603250riK c1603250riK = this.a;
                    RadioGroup radioGroup = c1603250riK.c;
                    if (radioGroup != null) {
                        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.0riG
                            @Override // android.widget.RadioGroup.OnCheckedChangeListener
                            public final void onCheckedChanged(RadioGroup radioGroup2, int i) {
                                boolean z;
                                WidgetManager widgetManager;
                                List<Widget> list;
                                InterfaceC1599400rc7 interfaceC1599400rc7LIZIZ;
                                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtJZ0;
                                boolean z2 = false;
                                if (i == R.id.o19) {
                                    c1603250riK.a.setBarrageArea(BarrageSettingArea.CLOSE);
                                } else if (i == R.id.o1__res_0x7f0a643b) {
                                    c1603250riK.a.setBarrageArea(BarrageSettingArea.TOP);
                                    c1603250riK.a.setNeedRollback(false);
                                } else if (i == R.id.o1__res_0x7f0a643a) {
                                    c1603250riK.a.setBarrageArea(BarrageSettingArea.HALF);
                                    c1603250riK.a.setNeedRollback(false);
                                } else if (i == R.id.o1_) {
                                    c1603250riK.a.setBarrageArea(BarrageSettingArea.FULL);
                                    c1603250riK.a.setNeedRollback(false);
                                }
                                C1603250riK c1603250riK2 = c1603250riK;
                                c1603250riK2.b.storeLocal(c1603250riK2.a);
                                c1603250riK.Ig();
                                C1603250riK c1603250riK3 = c1603250riK;
                                if (i == R.id.o19) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                c1603250riK3.getClass();
                                PluginProperty<Boolean> pluginProperty = InterfaceC1584170rDY.LJI;
                                Boolean boolValueOf = Boolean.valueOf(z);
                                pluginProperty.getClass();
                                C289910BHu.LJ(pluginProperty, boolValueOf);
                                RxBus.LIZJ().LIZ(new C1722006hz(z, 0, "vs"));
                                if (z || (!C06AH.LIZ().LIZLLL() && (interfaceC1599400rc7LIZIZ = C1578090r3k.LIZIZ()) != null && (interfaceC1162204ZtJZ0 = interfaceC1599400rc7LIZIZ.jZ0()) != null && interfaceC1162204ZtJZ0.getValue().booleanValue())) {
                                    z2 = true;
                                }
                                Widget.WidgetCallback widgetCallback = c1603250riK3.widgetCallback;
                                if (widgetCallback != null && (widgetManager = widgetCallback.getWidgetManager()) != null && (list = widgetManager.widgets) != null) {
                                    for (Widget widget : list) {
                                        if (widget instanceof AbstractC1603240riJ) {
                                            ((AbstractC1603240riJ) widget).Kg(z2);
                                        }
                                    }
                                }
                            }
                        });
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.c = (RadioGroup) findViewById(R.id.o1j);
        this.d = (RadioButton) findViewById(R.id.o19);
        this.e = (RadioButton) findViewById(R.id.o1__res_0x7f0a643b);
        this.f = (RadioButton) findViewById(R.id.o1__res_0x7f0a643a);
        this.g = (RadioButton) findViewById(R.id.o1_);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603250riK(BarrageSetting barrageSetting, InterfaceC1603220riH callback) {
        super(barrageSetting, callback);
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
