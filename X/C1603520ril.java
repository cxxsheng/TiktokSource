package X;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSetting;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.BarrageSettingFont;
import com.bytedance.android.livesdk.interactivity.barrage.setting.InterceptConstraintLayout;
import com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener;
import com.bytedance.android.livesdk.widget.rangeseekbar.RangeSeekBar;
import com.bytedance.android.livesdk.widget.rangeseekbar.SeekBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0ril, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1603520ril extends AbstractC1603240riJ {
    public RangeSeekBar c;
    public TextView d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3ee6;
    }

    @Override // X.AbstractC1603240riJ, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final void Lg() {
        String str;
        BarrageSettingFont fontSize = this.a.getFontSize();
        TextView textView = this.d;
        if (textView != null) {
            Intrinsics.checkNotNull(fontSize);
            int i = C1602500rh7.LIZ[fontSize.ordinal()];
            if (i != 1) {
                if (i != 2 && i == 3) {
                    str = "大号";
                } else {
                    str = "中号";
                }
            } else {
                str = "小号";
            }
            textView.setText(str);
        }
        RangeSeekBar rangeSeekBar = this.c;
        if (rangeSeekBar != null) {
            rangeSeekBar.setStep(fontSize.getLevel());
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
            TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0rik
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    final C1603520ril c1603520ril = this.a;
                    RangeSeekBar rangeSeekBar = c1603520ril.c;
                    if (rangeSeekBar != null) {
                        rangeSeekBar.setStepCount(2);
                    }
                    RangeSeekBar rangeSeekBar2 = c1603520ril.c;
                    if (rangeSeekBar2 != null) {
                        rangeSeekBar2.setOnRangeChangedListener(new OnRangeChangedListener() { // from class: X.0riV
                            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
                            public final void onRangeChanged(RangeSeekBar rangeSeekBar3, float f, float f2, boolean z) {
                            }

                            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
                            public final void onStartTrackingTouch(RangeSeekBar rangeSeekBar3, boolean z) {
                            }

                            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
                            public final void onStopTrackingTouch(RangeSeekBar rangeSeekBar3, boolean z) {
                                C1603520ril c1603520ril2 = c1603520ril;
                                c1603520ril2.b.storeLocal(c1603520ril2.a);
                                c1603520ril.Ig();
                            }

                            @Override // com.bytedance.android.livesdk.widget.rangeseekbar.OnRangeChangedListener
                            public final void onStep(RangeSeekBar rangeSeekBar3, int i, boolean z) {
                                BarrageSettingFont barrageSettingFont;
                                String str;
                                if (!z && rangeSeekBar3 != null && rangeSeekBar3.getStepCount() > 0) {
                                    c1603520ril.getClass();
                                    if (i != 0) {
                                        if (i == 1 || i != 2) {
                                            barrageSettingFont = BarrageSettingFont.MID;
                                        } else {
                                            barrageSettingFont = BarrageSettingFont.BIG;
                                        }
                                    } else {
                                        barrageSettingFont = BarrageSettingFont.SMALL;
                                    }
                                    TextView textView = c1603520ril.d;
                                    if (textView != null) {
                                        int i2 = C1602500rh7.LIZ[barrageSettingFont.ordinal()];
                                        if (i2 != 1) {
                                            if (i2 != 2 && i2 == 3) {
                                                str = "大号";
                                            } else {
                                                str = "中号";
                                            }
                                        } else {
                                            str = "小号";
                                        }
                                        textView.setText(str);
                                    }
                                    c1603520ril.a.setFontSize(barrageSettingFont);
                                }
                            }
                        });
                    }
                    this.a.Lg();
                }
            });
        }
    }

    @Override // X.AbstractC1603240riJ
    public final void Kg(boolean z) {
        InterceptConstraintLayout interceptConstraintLayout;
        float f;
        View view = this.contentView;
        if ((view instanceof InterceptConstraintLayout) && (interceptConstraintLayout = (InterceptConstraintLayout) view) != null) {
            interceptConstraintLayout.setmIsIntercept(z);
            if (z) {
                f = 0.5f;
            } else {
                f = 1.0f;
            }
            interceptConstraintLayout.setAlpha(f);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        Resources resources;
        Resources resources2;
        RangeSeekBar rangeSeekBar = (RangeSeekBar) findViewById(R.id.ygu);
        if (rangeSeekBar != null) {
            rangeSeekBar.setGravity(2);
            rangeSeekBar.setSeekBarMode(1);
            Context context = rangeSeekBar.getContext();
            if (context != null && (resources2 = context.getResources()) != null) {
                rangeSeekBar.setProgressColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources2, R.color.__res_0x7f061cb9));
            }
            Context context2 = rangeSeekBar.getContext();
            if (context2 != null && (resources = context2.getResources()) != null) {
                rangeSeekBar.setProgressDefaultColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, R.color.__res_0x7f061cba));
            }
            rangeSeekBar.setProgressHeight(C0X2A.LIZIZ(rangeSeekBar.getContext(), 3.0f));
            rangeSeekBar.setProgressRadius(C0X2A.LIZIZ(rangeSeekBar.getContext(), 2.0f));
            rangeSeekBar.setStepCircleStyle(true);
            rangeSeekBar.setStepsColor(-1);
            rangeSeekBar.setStepsHeight(C0X2A.LIZIZ(rangeSeekBar.getContext(), 3.0f));
            rangeSeekBar.setStepsWidth(C0X2A.LIZIZ(rangeSeekBar.getContext(), 3.0f));
            SeekBar leftSeekBar = rangeSeekBar.getLeftSeekBar();
            if (leftSeekBar != null) {
                leftSeekBar.LJIJI = C0X2A.LIZIZ(rangeSeekBar.getContext(), 14.0f);
            }
            SeekBar leftSeekBar2 = rangeSeekBar.getLeftSeekBar();
            if (leftSeekBar2 != null) {
                leftSeekBar2.LJIJ = C0X2A.LIZIZ(rangeSeekBar.getContext(), 14.0f);
            }
            SeekBar rightSeekBar = rangeSeekBar.getRightSeekBar();
            if (rightSeekBar != null) {
                rightSeekBar.LJIJI = C0X2A.LIZIZ(rangeSeekBar.getContext(), 14.0f);
            }
            SeekBar rightSeekBar2 = rangeSeekBar.getRightSeekBar();
            if (rightSeekBar2 != null) {
                rightSeekBar2.LJIJ = C0X2A.LIZIZ(rangeSeekBar.getContext(), 14.0f);
            }
            SeekBar leftSeekBar3 = rangeSeekBar.getLeftSeekBar();
            if (leftSeekBar3 != null) {
                leftSeekBar3.LIZ = 1;
            }
            SeekBar rightSeekBar3 = rangeSeekBar.getRightSeekBar();
            if (rightSeekBar3 != null) {
                rightSeekBar3.LIZ = 1;
            }
        } else {
            rangeSeekBar = null;
        }
        this.c = rangeSeekBar;
        this.d = (TextView) findViewById(R.id.jfx);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1603520ril(BarrageSetting barrageSetting, InterfaceC1603220riH callback) {
        super(barrageSetting, callback);
        Intrinsics.checkNotNullParameter(barrageSetting, "barrageSetting");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }
}
