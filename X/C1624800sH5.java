package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS41S0100000_3;
import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.report.ReportDialogFragment;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;

/* renamed from: X.0sH5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1624800sH5 extends RoomRecyclableWidget {
    public static final TokenCert e = TokenCert.Companion.with("bpea-reportroomwidget_request_permission");
    public TextView a;
    public TextView b;
    public TextView c;
    public LinearLayout d;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3eb8;
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        C1633706Lc.LIZJ(this);
        TextView textView = this.a;
        if (textView != null) {
            UtilityKotlinExtentionsKt.LJIL(textView);
        }
        LinearLayout linearLayout = this.d;
        if (linearLayout != null) {
            UtilityKotlinExtentionsKt.LJIJI(linearLayout);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        this.a = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.ch6);
        this.d = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.bpb);
        this.b = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cm5);
        this.c = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.contentView, R.id.cm6);
        TextView textView = this.a;
        if (textView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS40S0100000_2(this, 585));
        }
        TextView textView2 = this.b;
        if (textView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS40S0100000_2(this, 586));
        }
        TextView textView3 = this.c;
        if (textView3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS41S0100000_3(this, 137));
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final void onActivityResult(int i, int i2, Intent intent) {
        Uri uri;
        WidgetManager widgetManager;
        FragmentManager fragmentManager;
        if (i == 40008 && i2 == -1 && intent != null) {
            ArrayList<String> arrayList = new ArrayList<>();
            if (intent.getData() != null) {
                String strLIZLLL = C1480860oWv.LIZLLL(this.context, intent.getData());
                if (strLIZLLL != null) {
                    arrayList.add(strLIZLLL);
                }
            } else {
                ClipData clipData = intent.getClipData();
                if (clipData != null) {
                    int itemCount = clipData.getItemCount();
                    for (int i3 = 0; i3 < itemCount; i3++) {
                        Context context = this.context;
                        ClipData.Item itemAt = clipData.getItemAt(i3);
                        if (itemAt != null) {
                            uri = itemAt.getUri();
                        } else {
                            uri = null;
                        }
                        String strLIZLLL2 = C1480860oWv.LIZLLL(context, uri);
                        if (strLIZLLL2 != null) {
                            arrayList.add(strLIZLLL2);
                        }
                    }
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("从相册读取到以下文件：");
            sb.append(arrayList);
            ALogger.d("ReportRoomWidget", StringBuilderCache.release(sb));
            if (arrayList.size() > 9) {
                ToastUtil.centerToast("图片/视频数量不能超过9个！");
                return;
            }
            if (!(!arrayList.isEmpty())) {
                return;
            }
            C1624810sH6 c1624810sH6 = new C1624810sH6();
            Widget.WidgetCallback widgetCallback = this.widgetCallback;
            if (widgetCallback == null || (widgetManager = widgetCallback.getWidgetManager()) == null || (fragmentManager = widgetManager.getFragmentManager()) == null) {
                return;
            }
            ReportDialogFragment.Companion.getClass();
            ReportDialogFragment reportDialogFragment = new ReportDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("extra_screen_shot_file", null);
            bundle.putStringArrayList("extra_files", arrayList);
            reportDialogFragment.setArguments(bundle);
            reportDialogFragment.callback = c1624810sH6;
            reportDialogFragment.show(fragmentManager, "ReportDialogFragment");
        }
    }
}
