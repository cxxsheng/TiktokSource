package X;

import Y.ACListenerS41S0100000_3;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.api.model.OpenPlatformMgInfoModel;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.openplatform.api.minigame.IOpenPlatformMgAnchorService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveConfigSettingKeysCollection$LIVE_SCREEN_RECORD_MINIGAME_CATEGORY_ID;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.06ba, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1682306ba extends LiveRecyclableWidget implements Observer<KVData> {
    public C1445830ncQ a;
    public final ArrayList<String> b;
    public String c;
    public TextView d;
    public TextView e;
    public TextView f;
    public TextView g;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d3fef;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a169";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
    }

    public final boolean Jg() {
        if (Intrinsics.areEqual(LiveConfigSettingKeysCollection$LIVE_SCREEN_RECORD_MINIGAME_CATEGORY_ID.INSTANCE.getValue(), this.a.LIZ()) && !TextUtils.isEmpty(this.c) && ((IOpenPlatformMgAnchorService) ServiceManager.LJIIJ(IOpenPlatformMgAnchorService.class)).isMiniGameMounted()) {
            return true;
        }
        return false;
    }

    public final String Ig() {
        Object objCreateFailure;
        String strLIZJ;
        try {
            if (Jg()) {
                strLIZJ = this.c;
            } else {
                strLIZJ = this.a.LIZJ();
            }
            objCreateFailure = this.context.getResources().getString(R.string.__res_0x7f11a43f, strLIZJ);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.w.ope26", "gtittvte", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        return (String) objCreateFailure;
    }

    public C1682306ba(C1445830ncQ category) {
        Intrinsics.checkNotNullParameter(category, "category");
        this.a = category;
        this.b = CollectionsKt__CollectionsKt.arrayListOf("其他", "其他手游", "其他非游戏直播");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        BroadcastPauseEvent broadcastPauseEvent;
        C1445830ncQ c1445830ncQ;
        String strLIZJ;
        KVData kVData = (KVData) obj;
        if (isViewValid() && kVData != null && !TextUtils.isEmpty(kVData.getKey()) && kVData.getData() != null) {
            String key = kVData.getKey();
            int iHashCode = key.hashCode();
            if (iHashCode != -2135400523) {
                TextView textView = null;
                if (iHashCode != -1870549751) {
                    if (iHashCode == 287688667 && key.equals("cmd_update_live_game_candy_toolbar_status")) {
                        try {
                            if (Intrinsics.areEqual(kVData.getData(), Boolean.TRUE)) {
                                strLIZJ = this.c;
                            } else {
                                strLIZJ = this.a.LIZJ();
                            }
                            TextView textView2 = this.f;
                            if (textView2 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("openGameButton");
                            } else {
                                textView = textView2;
                            }
                            textView.setText(this.context.getResources().getString(R.string.__res_0x7f11a43f, strLIZJ));
                            Result.m1866constructorimpl(Unit.INSTANCE);
                            return;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.li.w.ope26", "gcan5too2sta", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                            return;
                        }
                    }
                    return;
                }
                if (key.equals("cmd_update_live_game_category") && (c1445830ncQ = (C1445830ncQ) kVData.getData()) != null) {
                    this.a = c1445830ncQ;
                    TextView textView3 = this.f;
                    if (textView3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("openGameButton");
                    } else {
                        textView = textView3;
                    }
                    textView.setText(Ig());
                    return;
                }
                return;
            }
            if (key.equals("data_broadcast_pause_state") && (broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData()) != null && broadcastPauseEvent.LIZ == 3) {
                this.containerView.setVisibility(0);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
        String appName;
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epRo1;
        PreviewSourceParam value;
        OpenPlatformMgInfoModel openPlatformMg;
        View viewFindViewById = findViewById(R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.d = (TextView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.nhr);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.e = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.skp);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._48l_res_0x7f0aca20);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        this.g = (TextView) viewFindViewById4;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        TextView textView = null;
        if (roomContextLIZLLL != null && (interfaceC1702406epRo1 = roomContextLIZLLL.ro1()) != null && (value = interfaceC1702406epRo1.getValue()) != null && (openPlatformMg = value.getOpenPlatformMg()) != null) {
            appName = openPlatformMg.getAppName();
        } else {
            appName = null;
        }
        this.c = appName;
        TextView textView2 = this.d;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
            textView2 = null;
        }
        textView2.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a455));
        TextView textView3 = this.e;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("message");
        } else {
            textView = textView3;
        }
        textView.setText(C1621630sBy.LJJIII(R.string.__res_0x7f11a453));
        Integer num = (Integer) this.dataCenter.get("cmd_broadcast_game_live_intercept_state", (String) 0);
        if (num == null || num.intValue() != 0) {
            this.containerView.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        boolean z;
        C1445830ncQ c1445830ncQ = this.a;
        String strLIZJ = c1445830ncQ.LIZJ();
        if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            Iterator<String> it = this.b.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                if (TextUtils.equals(c1445830ncQ.LIZJ(), it.next())) {
                    z = false;
                    break;
                }
            }
            z = true;
        } else {
            z = false;
            break;
        }
        TextView textView = null;
        if (z) {
            TextView textView2 = this.d;
            if (textView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                textView2 = null;
            }
            textView2.setTextSize(1, 14.0f);
            TextView textView3 = this.f;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openGameButton");
                textView3 = null;
            }
            textView3.setVisibility(0);
            TextView textView4 = this.f;
            if (textView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openGameButton");
                textView4 = null;
            }
            textView4.setText(Ig());
            TextView textView5 = this.f;
            if (textView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openGameButton");
                textView5 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView5, new ACListenerS41S0100000_3(this, 237));
            TextView textView6 = this.g;
            if (textView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("warningMessage");
            } else {
                textView = textView6;
            }
            textView.setVisibility(8);
        } else {
            TextView textView7 = this.d;
            if (textView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException(MiPushMessage.KEY_TITLE);
                textView7 = null;
            }
            textView7.setTextSize(1, 17.0f);
            TextView textView8 = this.f;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openGameButton");
                textView8 = null;
            }
            textView8.setVisibility(8);
            String strLIZLLL = this.a.LIZLLL();
            if (strLIZLLL != null && strLIZLLL.length() > 0) {
                TextView textView9 = this.g;
                if (textView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("warningMessage");
                    textView9 = null;
                }
                textView9.setVisibility(0);
                TextView textView10 = this.g;
                if (textView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("warningMessage");
                } else {
                    textView = textView10;
                }
                textView.setText(this.a.LIZLLL());
            }
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observe("cmd_update_live_game_category", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observe("cmd_update_live_game_candy_toolbar_status", this);
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.observe("data_broadcast_pause_state", this);
        }
    }
}
