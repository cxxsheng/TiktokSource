package X;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.card.HybridCard;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.browser.IBaseBrowserService;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.LayoutParamExtensionsKt;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0nbt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445500nbt extends AbsPreviewWidget {
    public final String p = "PreviewCompanionWidget";
    public HybridCard q;
    public View r;

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        HybridCard hybridCard = this.q;
        if (hybridCard != null) {
            hybridCard.release();
        }
        this.q = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        HybridCard hybridCard = this.q;
        if (hybridCard != null) {
            hybridCard.visibleChange(false, "page");
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        HybridCard hybridCard = this.q;
        if (hybridCard != null) {
            hybridCard.visibleChange(true, "page");
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        View viewFindViewById;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl1;
        Disposable disposableLIZ;
        TextView textView;
        String strLJJIII;
        TextView textView2;
        String strLJJIII2;
        super.onCreate();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null) {
            viewFindViewById = interfaceC1445080nbD.findViewById(R.id.o2__res_0x7f0a6460);
        } else {
            viewFindViewById = null;
        }
        this.r = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
        if (C1441520nVT.LIZJ().booleanValue() || C1420380mxN.LIZ.getValue().booleanValue()) {
            InterfaceC1444590naQ interfaceC1444590naQ = (InterfaceC1444590naQ) C1445410nbk.LIZJ().LIZIZ().LIZ(InterfaceC1444590naQ.class);
            PreviewDataContext.c.getClass();
            StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
            if (startLiveViewModel != null && (interfaceC1162204ZtZl1 = startLiveViewModel.zl1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtZl1, new ALambdaS503S0200000_30(this, interfaceC1444590naQ, 24))) != null) {
                IPreviewWidget.DefaultImpls.LIZ(this, disposableLIZ);
            }
        }
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
        if (interfaceC1445080nbD2 != null && (textView2 = (TextView) interfaceC1445080nbD2.findViewById(R.id.sgn)) != null) {
            C1445530nbw c1445530nbw = new SSettingKey<C1445520nbv>() { // from class: X.0nbw
                {
                    new C1445520nbv();
                    new C1445520nbv();
                }
            };
            String strLIZIZ = c1445530nbw.getValue().LIZIZ();
            if (strLIZIZ != null && strLIZIZ.length() != 0) {
                strLJJIII2 = c1445530nbw.getValue().LIZIZ();
            } else {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a7ec);
            }
            textView2.setText(strLJJIII2);
        }
        InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
        if (interfaceC1445080nbD3 != null && (textView = (TextView) interfaceC1445080nbD3.findViewById(R.id.sgm)) != null) {
            C1445530nbw c1445530nbw2 = new SSettingKey<C1445520nbv>() { // from class: X.0nbw
                {
                    new C1445520nbv();
                    new C1445520nbv();
                }
            };
            String strLIZ = c1445530nbw2.getValue().LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                strLJJIII = c1445530nbw2.getValue().LIZ();
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a7eb);
            }
            textView.setText(strLJJIII);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        boolean z;
        View viewFindViewById;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (viewFindViewById = interfaceC1445080nbD.findViewById(R.id.sgo)) != null) {
            viewFindViewById.setVisibility(8);
        }
        InterfaceC1444590naQ interfaceC1444590naQ = (InterfaceC1444590naQ) C1445410nbk.LIZJ().LIZIZ().LIZ(InterfaceC1444590naQ.class);
        if (liveMode == LiveMode.THIRD_PARTY) {
            z = true;
        } else {
            z = false;
        }
        zh(z, liveMode, interfaceC1444590naQ, null);
    }

    public final void zh(boolean z, LiveMode liveMode, InterfaceC1444590naQ interfaceC1444590naQ, C1445510nbu c1445510nbu) {
        View viewFindViewById;
        ImageView imageView;
        View viewFindViewById2;
        InterfaceC1445080nbD interfaceC1445080nbD;
        HSImageView hSImageView;
        RoomCreateInfo value;
        C1463580o53 c1463580o53;
        final String str;
        int iIntValue;
        String str2;
        String str3;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl1;
        C1445510nbu value2;
        String str4;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl12;
        C1445510nbu value3;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl13;
        C1445510nbu value4;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl14;
        C1445510nbu value5;
        InterfaceC1162304Zu interfaceC1162304Zu;
        ScrollView scrollView;
        ViewGroup viewGroup;
        View viewFindViewById3;
        View viewFindViewById4;
        int i;
        View viewFindViewById5;
        int i2;
        View viewFindViewById6;
        View viewFindViewById7;
        int i3;
        View viewFindViewById8;
        int i4;
        View viewFindViewById9;
        int i5;
        View viewFindViewById10;
        InterfaceC1162204Zt<C1445510nbu> interfaceC1162204ZtZl15;
        C1445510nbu value6 = c1445510nbu;
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        if (value6 == null) {
            if (startLiveViewModel != null && (interfaceC1162204ZtZl15 = startLiveViewModel.zl1()) != null) {
                value6 = interfaceC1162204ZtZl15.getValue();
            } else {
                value6 = null;
            }
        }
        long j = 0;
        if (z && value6 != null && (value6.LIZ == 1 || value6.LIZ == 0)) {
            InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
            if (interfaceC1445080nbD2 != null && (viewFindViewById10 = interfaceC1445080nbD2.findViewById(R.id.sgo)) != null) {
                viewFindViewById10.setVisibility(0);
            }
            z = false;
        }
        if (!C1439350nRy.LIZ.getValue().booleanValue()) {
            InterfaceC1445080nbD interfaceC1445080nbD3 = this.f;
            if (interfaceC1445080nbD3 != null && (viewFindViewById9 = interfaceC1445080nbD3.findViewById(R.id.zb6)) != null) {
                if (z) {
                    i5 = 8;
                } else {
                    i5 = 0;
                }
                viewFindViewById9.setVisibility(i5);
            }
            InterfaceC1445080nbD interfaceC1445080nbD4 = this.f;
            if (interfaceC1445080nbD4 != null && (viewFindViewById8 = interfaceC1445080nbD4.findViewById(R.id.dyo)) != null) {
                if (z) {
                    i4 = 0;
                } else {
                    i4 = 8;
                }
                viewFindViewById8.setVisibility(i4);
            }
            InterfaceC1445080nbD interfaceC1445080nbD5 = this.f;
            if (interfaceC1445080nbD5 != null && (viewFindViewById7 = interfaceC1445080nbD5.findViewById(R.id.fkf)) != null) {
                if (z) {
                    i3 = 0;
                } else {
                    i3 = 8;
                }
                viewFindViewById7.setVisibility(i3);
            }
            InterfaceC1445080nbD interfaceC1445080nbD6 = this.f;
            if (interfaceC1445080nbD6 != null && (viewFindViewById6 = interfaceC1445080nbD6.findViewById(R.id.uki)) != null) {
                viewFindViewById6.setVisibility(8);
            }
            InterfaceC1445080nbD interfaceC1445080nbD7 = this.f;
            if (interfaceC1445080nbD7 != null && (viewFindViewById5 = interfaceC1445080nbD7.findViewById(R.id.xo5)) != null) {
                if (z) {
                    i2 = 0;
                } else {
                    i2 = 8;
                }
                viewFindViewById5.setVisibility(i2);
            }
            InterfaceC1445080nbD interfaceC1445080nbD8 = this.f;
            if (interfaceC1445080nbD8 != null && (viewFindViewById4 = interfaceC1445080nbD8.findViewById(R.id.ets)) != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                viewFindViewById4.setVisibility(i);
            }
            if (z && this.q == null && (value = Jg().kl1().getValue()) != null && (c1463580o53 = value.W) != null && (str = c1463580o53.a) != null) {
                IBaseBrowserService iBaseBrowserService = (IBaseBrowserService) ServiceManager.LJIIJ(IBaseBrowserService.class);
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                Uri uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                this.q = iBaseBrowserService.getHybridCard(context, uri, new CommonLifecycle() { // from class: X.0QI9
                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final void onLoadSuccess(View view) {
                        C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_prefix_partner_lynx_load_result", LiveTracingMonitor.EventModule.OPEN_LIVE);
                        c944720aaB.LJIILIIL(0);
                        c944720aaB.LIZ().LIZ();
                        super.onLoadSuccess(view);
                    }

                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                    public final boolean onFallback(int i6, String errorMessage) throws JSONException {
                        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
                        JSONObject jSONObject = new JSONObject();
                        String str5 = str;
                        jSONObject.put("error", errorMessage);
                        jSONObject.put("url", str5);
                        C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_prefix_partner_lynx_load_result", LiveTracingMonitor.EventModule.OPEN_LIVE);
                        c944720aaB.LJIILIIL(i6);
                        c944720aaB.LJ = jSONObject;
                        c944720aaB.LIZ().LIZ();
                        return super.onFallback(i6, errorMessage);
                    }
                }, Bundle.EMPTY);
                InterfaceC1445080nbD interfaceC1445080nbD9 = this.f;
                if (interfaceC1445080nbD9 != null && (viewFindViewById3 = interfaceC1445080nbD9.findViewById(R.id.ets)) != null) {
                    LayoutParamExtensionsKt.LJIIJJI(viewFindViewById3, C1621630sBy.LIZJ(49.0f));
                }
                InterfaceC1445080nbD interfaceC1445080nbD10 = this.f;
                if (interfaceC1445080nbD10 != null && (viewGroup = (ViewGroup) interfaceC1445080nbD10.findViewById(R.id.ets)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup);
                }
                InterfaceC1445080nbD interfaceC1445080nbD11 = this.f;
                if (interfaceC1445080nbD11 != null && (scrollView = (ScrollView) interfaceC1445080nbD11.findViewById(R.id.ets)) != null) {
                    scrollView.addView(this.q);
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                StartLiveViewModel startLiveViewModel2 = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                if (startLiveViewModel2 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModel2.y2.LIZ(startLiveViewModel2, StartLiveViewModel.B4[70])) != null) {
                    iIntValue = ((Number) interfaceC1162304Zu.getValue()).intValue();
                } else {
                    iIntValue = 0;
                }
                linkedHashMap.put("pc_live_permission_apply_status", Integer.valueOf(iIntValue));
                JSONObject jSONObject = new JSONObject();
                if (startLiveViewModel2 != null && (interfaceC1162204ZtZl14 = startLiveViewModel2.zl1()) != null && (value5 = interfaceC1162204ZtZl14.getValue()) != null) {
                    j = value5.LIZ;
                }
                jSONObject.put("obs_audit_status", j);
                String str5 = "";
                if (startLiveViewModel2 == null || (interfaceC1162204ZtZl13 = startLiveViewModel2.zl1()) == null || (value4 = interfaceC1162204ZtZl13.getValue()) == null || (str2 = value4.LIZIZ) == null) {
                    str2 = "";
                }
                jSONObject.put("obs_apply_uri", str2);
                if (startLiveViewModel2 == null || (interfaceC1162204ZtZl12 = startLiveViewModel2.zl1()) == null || (value3 = interfaceC1162204ZtZl12.getValue()) == null || (str3 = value3.LIZJ) == null) {
                    str3 = "";
                }
                jSONObject.put("obs_hover_text", str3);
                if (startLiveViewModel2 != null && (interfaceC1162204ZtZl1 = startLiveViewModel2.zl1()) != null && (value2 = interfaceC1162204ZtZl1.getValue()) != null && (str4 = value2.LIZLLL) != null) {
                    str5 = str4;
                }
                jSONObject.put("live_partner_download_uri", str5);
                linkedHashMap.put("obs_audit_status", jSONObject);
                HybridCard hybridCard = this.q;
                if (hybridCard != null) {
                    hybridCard.load(null, linkedHashMap);
                }
                C944720aaB c944720aaB = new C944720aaB("ttlive_anchor_prefix_partner_lynx_start_load", LiveTracingMonitor.EventModule.OPEN_LIVE);
                c944720aaB.LJIILIIL(0);
                c944720aaB.LIZ().LIZ();
            }
            HybridCard hybridCard2 = this.q;
            if (hybridCard2 != null) {
                hybridCard2.visibleChange(z, "tab");
            }
            if (z) {
                if (liveMode != null && (interfaceC1445080nbD = this.f) != null && (hSImageView = (HSImageView) interfaceC1445080nbD.findViewById(R.id.ett)) != null && interfaceC1444590naQ != null) {
                    interfaceC1444590naQ.LIZLLL(hSImageView, liveMode);
                }
                InterfaceC1445080nbD interfaceC1445080nbD12 = this.f;
                if (interfaceC1445080nbD12 != null && (viewFindViewById2 = interfaceC1445080nbD12.findViewById(R.id.etu)) != null) {
                    viewFindViewById2.setVisibility(0);
                    return;
                }
                return;
            }
            InterfaceC1445080nbD interfaceC1445080nbD13 = this.f;
            if (interfaceC1445080nbD13 != null && (imageView = (ImageView) interfaceC1445080nbD13.findViewById(R.id.ett)) != null) {
                imageView.setVisibility(8);
            }
            InterfaceC1445080nbD interfaceC1445080nbD14 = this.f;
            if (interfaceC1445080nbD14 == null || (viewFindViewById = interfaceC1445080nbD14.findViewById(R.id.etu)) == null) {
                return;
            }
            viewFindViewById.setVisibility(8);
        }
    }
}
