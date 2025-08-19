package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.livesdk.config.LIVE_VIDEO_KTV_ENABLE;
import com.bytedance.android.livesdk.interactivity.api.settings.config.LiveAnchorTopicConfig;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nXp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1442980nXp extends AbsPreviewWidget {
    public final String p = "PreviewRoomInfoContainerInitWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        ViewGroup viewGroup;
        Context context;
        View viewFindViewById;
        View viewFindViewById2;
        View viewFindViewById3;
        TextView textView;
        ViewGroup viewGroup2;
        Context context2;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        ViewGroup viewGroup3 = null;
        if (interfaceC1445080nbD != null && interfaceC1445080nbD.getContext() != null) {
            if (C1408870meo.LIZ.getValue().intValue() > 0 && LIVE_VIDEO_KTV_ENABLE.INSTANCE.getValue().booleanValue()) {
                InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
                if (interfaceC1445080nbD2 != null && (viewGroup2 = (ViewGroup) interfaceC1445080nbD2.findViewById(R.id.ukh)) != null) {
                    InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
                    if (interfaceC1445080nbD3 != null) {
                        context2 = interfaceC1445080nbD3.getContext();
                    } else {
                        context2 = null;
                    }
                    LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
                    InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
                    if (interfaceC1445080nbD4 != null) {
                        viewGroup3 = (ViewGroup) interfaceC1445080nbD4.findViewById(R.id.ukh);
                    }
                    viewGroup2.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d38af, viewGroup3, false));
                }
                InterfaceC1445080nbD interfaceC1445080nbD5 = this.f;
                if (interfaceC1445080nbD5 != null && (viewFindViewById3 = interfaceC1445080nbD5.findViewById(R.id.ukh)) != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFindViewById3, R.id.c8i)) != null) {
                    textView.setText(R.string.__res_0x7f11aed2);
                }
            } else {
                InterfaceC1445080nbD interfaceC1445080nbD6 = this.f;
                if (interfaceC1445080nbD6 != null && (viewGroup = (ViewGroup) interfaceC1445080nbD6.findViewById(R.id.ukh)) != null) {
                    InterfaceC1445080nbD interfaceC1445080nbD7 = this.f;
                    if (interfaceC1445080nbD7 != null) {
                        context = interfaceC1445080nbD7.getContext();
                    } else {
                        context = null;
                    }
                    LayoutInflater layoutInflaterFrom2 = LayoutInflater.from(context);
                    InterfaceC1445080nbD interfaceC1445080nbD8 = this.f;
                    if (interfaceC1445080nbD8 != null) {
                        viewGroup3 = (ViewGroup) interfaceC1445080nbD8.findViewById(R.id.ukh);
                    }
                    viewGroup.addView(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom2, R.layout.__res_0x7f0d38ae, viewGroup3, false));
                }
            }
            InterfaceC1445080nbD interfaceC1445080nbD9 = this.f;
            if (interfaceC1445080nbD9 != null && (viewFindViewById2 = interfaceC1445080nbD9.findViewById(R.id._1b8_res_0x7f0ab218)) != null) {
                viewFindViewById2.setVisibility(8);
            }
            InterfaceC1445080nbD interfaceC1445080nbD10 = this.f;
            if (interfaceC1445080nbD10 != null && (viewFindViewById = interfaceC1445080nbD10.findViewById(R.id._4c5_res_0x7f0ac526)) != null) {
                viewFindViewById.setVisibility(8);
            }
            super.onCreate();
            return;
        }
        ALogger.e("PreviewRoomInfoContainerInitWidget", "ERROR Context is null.");
        SafetyGuard.ensureNotReachHere("PreviewStartLiveError Context is null.");
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void uh(AbstractC1444290nZw titleType) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(titleType, "titleType");
        if (titleType instanceof C1444350na2) {
            ViewGroup viewGroup = this.containerView;
            if (viewGroup != null) {
                viewGroup.setVisibility(4);
            }
            InterfaceC1445080nbD interfaceC1445080nbD = this.f;
            if (interfaceC1445080nbD != null && (viewFindViewById = interfaceC1445080nbD.findViewById(R.id.ukh)) != null) {
                viewFindViewById.setVisibility(4);
            }
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAl1;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && liveMode != null) {
            int i = C1133004On.LIZ[liveMode.ordinal()];
            if (i != 1) {
                if (i != 2 && i != 3) {
                    if (i == 4) {
                        View viewFindViewById = interfaceC1445080nbD.findViewById(R.id.c7z);
                        if (viewFindViewById != null) {
                            viewFindViewById.setVisibility(0);
                        }
                        View viewFindViewById2 = interfaceC1445080nbD.findViewById(R.id.jqx);
                        if (viewFindViewById2 != null) {
                            viewFindViewById2.setVisibility(0);
                        }
                        View viewFindViewById3 = interfaceC1445080nbD.findViewById(R.id.o_q_res_0x7f0a6604);
                        if (viewFindViewById3 != null) {
                            viewFindViewById3.setVisibility(8);
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (liveMode != LiveMode.THIRD_PARTY) {
                    Lazy<LiveAnchorTopicConfig> lazy = LiveAnchorTopicConfig.LIZJ;
                    if (C1442920nXj.LIZ()) {
                        C1442990nXq c1442990nXq = C1444690naa.p;
                        Context context = this.context;
                        c1442990nXq.getClass();
                        C1444690naa c1444690naaLIZ = C1442990nXq.LIZ(context);
                        if (c1444690naaLIZ != null && (interfaceC1162204ZtAl1 = c1444690naaLIZ.al1()) != null && interfaceC1162204ZtAl1.getValue().booleanValue()) {
                            View viewFindViewById4 = interfaceC1445080nbD.findViewById(R.id.c7z);
                            if (viewFindViewById4 != null) {
                                viewFindViewById4.setVisibility(0);
                            }
                            View viewFindViewById5 = interfaceC1445080nbD.findViewById(R.id.jqx);
                            if (viewFindViewById5 != null) {
                                viewFindViewById5.setVisibility(8);
                            }
                            View viewFindViewById6 = interfaceC1445080nbD.findViewById(R.id.o_q_res_0x7f0a6604);
                            if (viewFindViewById6 == null) {
                                return;
                            }
                            viewFindViewById6.setVisibility(8);
                            return;
                        }
                    }
                }
                View viewFindViewById7 = interfaceC1445080nbD.findViewById(R.id.c7z);
                if (viewFindViewById7 != null) {
                    viewFindViewById7.setVisibility(8);
                }
                View viewFindViewById8 = interfaceC1445080nbD.findViewById(R.id.jqx);
                if (viewFindViewById8 != null) {
                    viewFindViewById8.setVisibility(8);
                }
                View viewFindViewById9 = interfaceC1445080nbD.findViewById(R.id.o_q_res_0x7f0a6604);
                if (viewFindViewById9 == null) {
                    return;
                }
                viewFindViewById9.setVisibility(8);
                return;
            }
            View viewFindViewById10 = interfaceC1445080nbD.findViewById(R.id.c7z);
            if (viewFindViewById10 != null) {
                viewFindViewById10.setVisibility(0);
            }
            View viewFindViewById11 = interfaceC1445080nbD.findViewById(R.id.o_q_res_0x7f0a6604);
            if (viewFindViewById11 != null) {
                viewFindViewById11.setVisibility(0);
            }
            View viewFindViewById12 = interfaceC1445080nbD.findViewById(R.id.jqx);
            if (viewFindViewById12 == null) {
                return;
            }
            viewFindViewById12.setVisibility(8);
        }
    }
}
