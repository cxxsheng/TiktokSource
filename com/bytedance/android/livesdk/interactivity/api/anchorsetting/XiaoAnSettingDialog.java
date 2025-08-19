package com.bytedance.android.livesdk.interactivity.api.anchorsetting;

import X.C1440005db;
import X.C1637570sbg;
import X.C941030aUE;
import X.C945080aal;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS90S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RadioGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.interactivity.api.anchorsetting.XiaoAnSettingDialog;
import com.bytedance.android.livesdk.message.model.SkyEyeAnchorSetMessage;
import com.bytedance.android.livesdk.user.LiveEmptyObserver;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS19S0001000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class XiaoAnSettingDialog extends LiveDialogFragment {
    public static final C1440005db Companion = new C1440005db();
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public Integer chatSwitch;
    public DataCenter dataCenter;
    public final Map<Integer, Integer> follow2idMap;
    public final Map<Integer, Integer> id2followMap;
    public SkyEyeAnchorSetMessage skyEyeAnchorSetMessage;

    @JvmStatic
    public static final void open(DataCenter dataCenter, Context context, SkyEyeAnchorSetMessage skyEyeAnchorSetMessage) {
        Companion.getClass();
        C1440005db.LIZ(dataCenter, context, skyEyeAnchorSetMessage);
    }

    public final Integer getChatSwitch() {
        return this.chatSwitch;
    }

    public final Map<Integer, Integer> getFollow2idMap() {
        return this.follow2idMap;
    }

    public final Map<Integer, Integer> getId2followMap() {
        return this.id2followMap;
    }

    public final SkyEyeAnchorSetMessage getSkyEyeAnchorSetMessage() {
        return this.skyEyeAnchorSetMessage;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    public XiaoAnSettingDialog() {
        Integer numValueOf = Integer.valueOf(R.id.vbc);
        Integer numValueOf2 = Integer.valueOf(R.id.vbd);
        Integer numValueOf3 = Integer.valueOf(R.id.vbe);
        this.id2followMap = MapsKt__MapsKt.mapOf(TuplesKt.to(numValueOf, 3), TuplesKt.to(numValueOf2, 5), TuplesKt.to(numValueOf3, 1));
        this.follow2idMap = MapsKt__MapsKt.mapOf(TuplesKt.to(1, numValueOf3), TuplesKt.to(3, numValueOf), TuplesKt.to(5, numValueOf2));
        this.chatSwitch = 3;
    }

    private final void initViews() {
        ImageModel imageModel;
        String str;
        String str2;
        ((RadioGroup) _$_findCachedViewById(R.id.vb4)).check(R.id.vbc);
        ((RadioGroup) _$_findCachedViewById(R.id.vb4)).setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: X.05dc
            @Override // android.widget.RadioGroup.OnCheckedChangeListener
            public final void onCheckedChanged(RadioGroup radioGroup, int i) {
                XiaoAnSettingDialog xiaoAnSettingDialog = this.LIZ;
                xiaoAnSettingDialog.setChatSwitch(xiaoAnSettingDialog.getId2followMap().get(Integer.valueOf(i)));
            }
        });
        if (this.skyEyeAnchorSetMessage == null) {
            return;
        }
        View view_$_findCachedViewById = _$_findCachedViewById(R.id._5a__res_0x7f0acb2c);
        Intrinsics.checkNotNull(view_$_findCachedViewById, "null cannot be cast to non-null type com.bytedance.android.live.core.widget.HSImageView");
        HSImageView hSImageView = (HSImageView) view_$_findCachedViewById;
        SkyEyeAnchorSetMessage skyEyeAnchorSetMessage = this.skyEyeAnchorSetMessage;
        String str3 = null;
        if (skyEyeAnchorSetMessage != null) {
            imageModel = skyEyeAnchorSetMessage.titleImage;
        } else {
            imageModel = null;
        }
        ImageLoader.LJFF(hSImageView, imageModel);
        TextView textView = (TextView) _$_findCachedViewById(R.id._5a__res_0x7f0acb2d);
        SkyEyeAnchorSetMessage skyEyeAnchorSetMessage2 = this.skyEyeAnchorSetMessage;
        if (skyEyeAnchorSetMessage2 != null) {
            str = skyEyeAnchorSetMessage2.title;
        } else {
            str = null;
        }
        textView.setText(str);
        TextView textView2 = (TextView) _$_findCachedViewById(R.id._5a__res_0x7f0acb2e);
        SkyEyeAnchorSetMessage skyEyeAnchorSetMessage3 = this.skyEyeAnchorSetMessage;
        if (skyEyeAnchorSetMessage3 != null) {
            str2 = skyEyeAnchorSetMessage3.topTip;
        } else {
            str2 = null;
        }
        textView2.setText(str2);
        TextView textView3 = (TextView) _$_findCachedViewById(R.id._5a8_res_0x7f0acb2a);
        SkyEyeAnchorSetMessage skyEyeAnchorSetMessage4 = this.skyEyeAnchorSetMessage;
        if (skyEyeAnchorSetMessage4 != null) {
            str3 = skyEyeAnchorSetMessage4.bottomTip;
        }
        textView3.setText(str3);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._5a9_res_0x7f0acb2b), new ACListenerS40S0100000_2(this, 715));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.btn_cancel), new ACListenerS40S0100000_2(this, 716));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.cn4), new ACListenerS40S0100000_2(this, 717));
    }

    public final void sendCommentSetting() {
        long id;
        Room room;
        Integer num = this.chatSwitch;
        if (num != null) {
            int iIntValue = num.intValue();
            if (iIntValue != 1) {
                if (iIntValue != 3) {
                    if (iIntValue == 5) {
                        ToastUtil.centerToast(R.string.__res_0x7f1193cc);
                    }
                } else {
                    ToastUtil.centerToast(R.string.__res_0x7f1193cb);
                }
            } else {
                ToastUtil.centerToast(R.string.__res_0x7f1193c1);
            }
            DataCenter dataCenter = this.dataCenter;
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
                id = room.getId();
            } else {
                id = 0;
            }
            if (new SSettingKey<Boolean>() { // from class: X.05dd
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(id, 46, iIntValue, null);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Observable<R> observableCompose = observableUpdateAudioChatSwitch.compose(new C945080aal());
                if (observableCompose != 0) {
                    observableCompose.subscribe(new AConsumerS90S0100000_2((Function1) new ALambdaS19S0001000_2(iIntValue, 0), 72));
                    return;
                }
                return;
            }
            Observable<C941030aUE<Object>> observableUpdateAudioChatSwitch2 = ((AudioCommentApi) LiveClient.get().getService(AudioCommentApi.class)).updateAudioChatSwitch(id, 46, iIntValue, null);
            C1637570sbg c1637570sbg2 = RxUtil.LIZ;
            observableUpdateAudioChatSwitch2.compose(new C945080aal()).subscribe(new LiveEmptyObserver());
        }
    }

    public final void setChatSwitch(Integer num) {
        this.chatSwitch = num;
    }

    public final void setSkyEyeAnchorSetMessage(SkyEyeAnchorSetMessage skyEyeAnchorSetMessage) {
        this.skyEyeAnchorSetMessage = skyEyeAnchorSetMessage;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b7e);
        setAnimationType("bottom");
        setShouldUseNewPanel(true);
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(false);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(false);
        }
        initViews();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ad2, viewGroup, false);
    }
}
