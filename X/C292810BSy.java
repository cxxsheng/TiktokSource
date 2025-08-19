package X;

import Y.ACListenerS43S0100000_6;
import Y.AObjectS146S0100000_6;
import android.content.Context;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.liveinteract.linkpanel.vm.VideoRoomAudiencePreApplyViewModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292810BSy extends LiveWidget {
    public final VideoRoomAudiencePreApplyViewModel a;
    public final IRoom b;
    public final String c;
    public final C0B3Z d;
    public TextView e;
    public TextView f;
    public final C292800BSx g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d398d;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C0C7H.LJIIJ().LJIIIZ(this.g);
    }

    public final void Ig() {
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        map.put("is_approve_needed", ProfileManager.VERSION);
        map.put("source", "pre_apply");
        map.put("function_type", "new_audience");
        map.put("function_type2", "new_audience");
        String str = this.c;
        if (str != null && str.length() != 0) {
            map.put("request_page", this.c);
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_apply", map, IRoom.class, C274780Aj3.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        MutableLiveData<IText> mutableLiveData;
        super.onCreate();
        this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.tv_title);
        this.f = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id._1uj_res_0x7f0ab4fe);
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num == null || num.intValue() != 2) {
            C0C7H.LJIIJ().LJI(this.g);
        }
        VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel = this.a;
        if (videoRoomAudiencePreApplyViewModel != null && (mutableLiveData = videoRoomAudiencePreApplyViewModel.h) != null) {
            mutableLiveData.observe(this, new AObjectS146S0100000_6(this, 26));
        }
        if (C0C7H.LJIIJ().LJIIJJI()) {
            Context context = this.context;
            if (context != null) {
                VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel2 = this.a;
                if (videoRoomAudiencePreApplyViewModel2 != null) {
                    videoRoomAudiencePreApplyViewModel2.al1(context, this.b);
                }
                Ig();
            }
        } else {
            VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel3 = this.a;
            if (videoRoomAudiencePreApplyViewModel3 != null) {
                videoRoomAudiencePreApplyViewModel3.cl1(this.b, true);
            }
        }
        TextView textView = this.f;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS43S0100000_6(this, 162));
        }
    }

    public final void Jg(IText iText) {
        TextView textView;
        if (iText == null) {
            if (C0C7H.LJIIJ().LJIIJJI() && (textView = this.e) != null) {
                textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119abc));
                return;
            }
            return;
        }
        TextView textView2 = this.e;
        if (textView2 == null) {
            return;
        }
        textView2.setText(C1596160rWt.LJII(iText, "", false));
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0BSx] */
    public C292810BSy(VideoRoomAudiencePreApplyViewModel videoRoomAudiencePreApplyViewModel, IRoom iRoom, String requestPage, C0B3Z guestApply) {
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(guestApply, "guestApply");
        this.a = videoRoomAudiencePreApplyViewModel;
        this.b = iRoom;
        this.c = requestPage;
        this.d = guestApply;
        this.g = new InterfaceC1698806eF() { // from class: X.0BSx
            @Override // X.InterfaceC1698806eF
            public final void onChanged(Object obj) {
                Integer num = (Integer) obj;
                if (num != null) {
                    C292810BSy c292810BSy = this.a;
                    int iIntValue = num.intValue();
                    if (iIntValue != 0) {
                        if (iIntValue != 1) {
                            if (iIntValue == 2) {
                                DataCenter dataCenter = c292810BSy.dataCenter;
                                if (dataCenter != null) {
                                    dataCenter.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.FALSE);
                                }
                                c292810BSy.d.dismiss();
                                return;
                            }
                            return;
                        }
                        DataCenter dataCenter2 = c292810BSy.dataCenter;
                        if (dataCenter2 != null) {
                            dataCenter2.lambda$put$1("data_audience_pre_linkmic_waiting", Boolean.TRUE);
                        }
                        TextView textView = c292810BSy.f;
                        if (textView == null) {
                            return;
                        }
                        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119abb));
                        return;
                    }
                    TextView textView2 = c292810BSy.f;
                    if (textView2 != null) {
                        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f119aba));
                    }
                    c292810BSy.Jg(null);
                }
            }
        };
    }
}
