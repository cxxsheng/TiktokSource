package com.bytedance.android.format.live.rips.interaction.cleanscreen.input;

import X.C0P9F;
import X.C0UU9;
import X.C0WW3;
import X.C1295704vQ;
import X.C197309121o;
import X.C1E1A;
import X.C1E1Q;
import X.C21244117y8;
import X.C2277931DzA;
import X.InterfaceC1162204Zt;
import X.InterfaceC1702306eo;
import X.InterfaceC1728110uxi;
import X.InterfaceC1774330wAG;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.format.live.model.FormatLiveMonitorData;
import com.bytedance.android.format.live.rips.api.IFormatLiveAudioUiApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveConvContentPlayerApi;
import com.bytedance.android.format.live.rips.api.IFormatLiveInputUIApi;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.rips.DisplayTiming;
import com.ss.android.ugc.aweme.rips.RipsUI;
import com.ss.android.ugc.aweme.rips.TaskPriority;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.disposables.CompositeDisposable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes46.dex */
public final class FormatLiveInputUI extends RipsUI<FormatLiveInputLogic, C0UU9> implements IFormatLiveInputUIApi {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C1E1Q Companion;
    public final ReadOnlyProperty audioUiApi$delegate;
    public CompositeDisposable cd;
    public PanelType currentMode;
    public boolean hasRequestedAudioPermission;
    public boolean isGranted;
    public boolean isSendRequest;
    public final ReadOnlyProperty liveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;
    public ConstraintLayout mClInput;
    public WeakReference<FormatSoftInputDialog> mInputDialog;
    public ImageView mInputIv;
    public TextView mInputTv;
    public CharSequence mSoftInputBufferContent;
    public ImageView mVoiceIv;
    public TextView mVoiceTv;
    public final ReadOnlyProperty playerApi$delegate;
    public TextView sendButton;

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public int layoutResource() {
        return R.layout.__res_0x7f0d3b87;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveInputUIApi
    public CharSequence getSoftInputBufferContent() {
        return this.mSoftInputBufferContent;
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onPause() {
        super.onPause();
        dismissDialog();
    }

    private final FormatLiveServiceLogic getLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.liveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final IFormatLiveAudioUiApi getAudioUiApi() {
        return (IFormatLiveAudioUiApi) this.audioUiApi$delegate.getValue(this, $$delegatedProperties[2]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    public final IFormatLiveConvContentPlayerApi getPlayerApi() {
        return (IFormatLiveConvContentPlayerApi) this.playerApi$delegate.getValue(this, $$delegatedProperties[3]);
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public C0UU9 initialState() {
        return new C0UU9(false);
    }

    private final void dismissDialog() {
        FormatSoftInputDialog formatSoftInputDialog;
        WeakReference<FormatSoftInputDialog> weakReference = this.mInputDialog;
        if (weakReference != null && (formatSoftInputDialog = weakReference.get()) != null && formatSoftInputDialog.getFragmentManager() != null) {
            formatSoftInputDialog.dismissAllowingStateLoss();
        }
        this.mInputDialog = null;
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveInputUIApi
    public void changeToVoice() {
        switchToVoiceInput();
        this.currentMode = PanelType.VOICE;
        this.isGranted = C197309121o.LJ(getMyView().getContext(), "android.permission.RECORD_AUDIO");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public void onDestroy() {
        super.onDestroy();
        CompositeDisposable compositeDisposable = this.cd;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.cd = null;
        dismissDialog();
    }

    /* JADX WARN: Type inference failed for: r0v8, types: [X.1E1Q] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveInputUI.class, "liveServiceLogic", "getLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveInputUI.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(FormatLiveInputUI.class, "audioUiApi", "getAudioUiApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveAudioUiApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(FormatLiveInputUI.class, "playerApi", "getPlayerApi()Lcom/bytedance/android/format/live/rips/api/IFormatLiveConvContentPlayerApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        Companion = new Object() { // from class: X.1E1Q
        };
    }

    public final void switchToTextInput() {
        boolean z;
        TextView textView = this.mInputTv;
        ImageView imageView = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInputTv");
            textView = null;
        }
        textView.setVisibility(0);
        ImageView imageView2 = this.mInputIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInputIv");
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        TextView textView2 = this.mVoiceTv;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceTv");
            textView2 = null;
        }
        textView2.setVisibility(8);
        CharSequence softInputBufferContent = getSoftInputBufferContent();
        if (softInputBufferContent != null && softInputBufferContent.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            TextView textView3 = this.sendButton;
            if (textView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sendButton");
                textView3 = null;
            }
            textView3.setVisibility(8);
            ImageView imageView3 = this.mVoiceIv;
            if (imageView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mVoiceIv");
            } else {
                imageView = imageView3;
            }
            imageView.setVisibility(0);
            return;
        }
        TextView textView4 = this.sendButton;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
            textView4 = null;
        }
        textView4.setVisibility(0);
        ImageView imageView4 = this.mVoiceIv;
        if (imageView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceIv");
        } else {
            imageView = imageView4;
        }
        imageView.setVisibility(8);
    }

    public final void switchToVoiceInput() {
        TextView textView = this.mInputTv;
        TextView textView2 = null;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInputTv");
            textView = null;
        }
        textView.setVisibility(8);
        ImageView imageView = this.mInputIv;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mInputIv");
            imageView = null;
        }
        imageView.setVisibility(0);
        TextView textView3 = this.mVoiceTv;
        if (textView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceTv");
            textView3 = null;
        }
        textView3.setVisibility(0);
        ImageView imageView2 = this.mVoiceIv;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mVoiceIv");
            imageView2 = null;
        }
        imageView2.setVisibility(8);
        TextView textView4 = this.sendButton;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sendButton");
        } else {
            textView2 = textView4;
        }
        textView2.setVisibility(8);
    }

    public final void showInputDialog() {
        FragmentManager supportFragmentManager;
        FormatSoftInputDialog formatSoftInputDialog;
        FormatSoftInputDialog formatSoftInputDialog2;
        FormatSoftInputDialog formatSoftInputDialog3;
        FormatSoftInputDialog formatSoftInputDialog4;
        FormatSoftInputDialog formatSoftInputDialog5;
        Window window;
        FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ(getMyView().getContext());
        if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null && (!supportFragmentManager.isStateSaved())) {
            Activity activityLIZ = C1295704vQ.LIZ(getMyView().getContext());
            if (activityLIZ != null && (window = activityLIZ.getWindow()) != null) {
                window.setSoftInputMode(32);
            }
            Bundle bundle = new Bundle();
            FormatSoftInputDialog.Companion.getClass();
            FormatSoftInputDialog formatSoftInputDialog6 = new FormatSoftInputDialog();
            formatSoftInputDialog6.setArguments(bundle);
            WeakReference<FormatSoftInputDialog> weakReference = new WeakReference<>(formatSoftInputDialog6);
            this.mInputDialog = weakReference;
            FormatSoftInputDialog formatSoftInputDialog7 = weakReference.get();
            if (formatSoftInputDialog7 != null) {
                formatSoftInputDialog7.setParentCompositeDisposable(this.cd);
            }
            WeakReference<FormatSoftInputDialog> weakReference2 = this.mInputDialog;
            if (weakReference2 != null && (formatSoftInputDialog5 = weakReference2.get()) != null) {
                formatSoftInputDialog5.setFormatLiveInputApi(getLogic());
            }
            WeakReference<FormatSoftInputDialog> weakReference3 = this.mInputDialog;
            if (weakReference3 != null && (formatSoftInputDialog4 = weakReference3.get()) != null) {
                formatSoftInputDialog4.setFormatLiveInputUIApi(this);
            }
            WeakReference<FormatSoftInputDialog> weakReference4 = this.mInputDialog;
            if (weakReference4 != null && (formatSoftInputDialog3 = weakReference4.get()) != null) {
                formatSoftInputDialog3.setLogServiceLogic(getLogServiceLogic());
            }
            WeakReference<FormatSoftInputDialog> weakReference5 = this.mInputDialog;
            if (weakReference5 != null && (formatSoftInputDialog2 = weakReference5.get()) != null) {
                formatSoftInputDialog2.setLiveServiceLogic(getLiveServiceLogic());
            }
            WeakReference<FormatSoftInputDialog> weakReference6 = this.mInputDialog;
            if (weakReference6 != null && (formatSoftInputDialog = weakReference6.get()) != null) {
                formatSoftInputDialog.show(supportFragmentManager, "FormatSoftInputDialog");
            }
        }
    }

    @Override // com.bytedance.android.format.live.rips.api.IFormatLiveInputUIApi
    public void setSoftInputBufferContent(CharSequence value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mSoftInputBufferContent = value;
    }

    public final void updateVisibility(boolean z) {
        boolean z2;
        int i = 0;
        if (getMyView().getVisibility() == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 != z) {
            View myView = getMyView();
            if (!z) {
                i = 8;
            }
            myView.setVisibility(i);
        }
    }

    public final void send(final SpannableString spannableString) {
        FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
        if (logServiceLogic != null) {
            KProperty<Object>[] kPropertyArr = FormatLiveLogServiceLogic.f;
            logServiceLogic.LJIJ("format_live_tech_send_message", null);
        }
        FormatLiveInputLogic logic = getLogic();
        String string = spannableString.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        logic.sendMessage(string, new C0P9F() { // from class: X.1E1C
            @Override // X.C0P9F
            public final void onSuccess(long j) {
                this.LIZ.messageOnScreen(spannableString);
                FormatLiveLogServiceLogic logServiceLogic2 = this.LIZ.getLogServiceLogic();
                if (logServiceLogic2 != null) {
                    KProperty<Object>[] kPropertyArr2 = FormatLiveLogServiceLogic.f;
                    logServiceLogic2.LJIJ("format_live_tech_send_message_success", null);
                }
                FormatLiveLogServiceLogic logServiceLogic3 = this.LIZ.getLogServiceLogic();
                if (logServiceLogic3 != null) {
                    FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.SEND_MESSAGE;
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    SpannableString spannableString2 = spannableString;
                    linkedHashMap.put("status", ProfileManager.VERSION);
                    String string2 = spannableString2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    linkedHashMap.put(MiPushMessage.KEY_CONTENT, string2);
                    logServiceLogic3.LJIL(formatLiveMonitorData, linkedHashMap, 0, "");
                }
                this.LIZ.isSendRequest = false;
            }

            @Override // X.C0P9F
            public final void LIZ(int i, long j, String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("message send ");
                sb.append(j);
                sb.append(" failed: ");
                sb.append(i);
                sb.append(' ');
                sb.append(str);
                C1484260ocP.LIZLLL("FormatLiveInputUI", StringBuilderCache.release(sb), false);
                TransmitHandler transmitHandler = FormatUtil.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("chat消息发送失败: ");
                sb2.append(i);
                FormatUtil.LJIIZILJ(StringBuilderCache.release(sb2));
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119773), 0);
                FormatLiveLogServiceLogic logServiceLogic2 = this.LIZ.getLogServiceLogic();
                if (logServiceLogic2 != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("error_code", String.valueOf(i));
                    linkedHashMap.put(PushMessageHelper.ERROR_MESSAGE, str);
                    logServiceLogic2.LJIJ("format_live_tech_send_message_fail", linkedHashMap);
                }
                FormatLiveLogServiceLogic logServiceLogic3 = this.LIZ.getLogServiceLogic();
                if (logServiceLogic3 != null) {
                    FormatLiveMonitorData formatLiveMonitorData = FormatLiveMonitorData.SEND_MESSAGE;
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    SpannableString spannableString2 = spannableString;
                    linkedHashMap2.put("status", "0");
                    String string2 = spannableString2.toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    linkedHashMap2.put(MiPushMessage.KEY_CONTENT, string2);
                    linkedHashMap2.put("error_code", String.valueOf(i));
                    linkedHashMap2.put(PushMessageHelper.ERROR_MESSAGE, str);
                    logServiceLogic3.LJIL(formatLiveMonitorData, linkedHashMap2, 0, "");
                }
                this.LIZ.isSendRequest = false;
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveInputUI(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, false, false, TaskPriority.Low, TaskPriority.Low, DisplayTiming.AfterFirstFrame, false);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.cd = new CompositeDisposable();
        this.liveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveLogServiceLogic.class, null);
        this.audioUiApi$delegate = getInjectionAware().LJI(this, IFormatLiveAudioUiApi.class, null);
        this.playerApi$delegate = getInjectionAware().LJI(this, IFormatLiveConvContentPlayerApi.class, null);
        this.currentMode = PanelType.SoftKeyBoard;
        this.mSoftInputBufferContent = "";
    }

    public final boolean isAudioPermissionReady(MotionEvent motionEvent) {
        Activity activity;
        if (motionEvent != null && motionEvent.getAction() == 0) {
            this.hasRequestedAudioPermission = false;
        }
        if (!this.isGranted && !this.hasRequestedAudioPermission) {
            this.hasRequestedAudioPermission = true;
            Context context = getMyView().getContext();
            if (context instanceof Activity) {
                activity = (Activity) context;
            } else {
                activity = null;
            }
            final ALambdaS933S0100000_49 aLambdaS933S0100000_49 = new ALambdaS933S0100000_49(this, 38);
            if (activity != null) {
                SettingKey<Boolean> settingKey = C0WW3.LIZ;
                new C21244117y8(activity).LIZIZ(new InterfaceC1774330wAG() { // from class: X.0BUC
                    @Override // X.InterfaceC1774330wAG
                    public final void LIZ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        Function1<Boolean, Unit> function1 = aLambdaS933S0100000_49;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    }

                    @Override // X.InterfaceC1774330wAG
                    public final void LIZJ(String... permissions) {
                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                        aLambdaS933S0100000_49.invoke(Boolean.TRUE);
                    }
                }, null, TokenCert.Companion.with("bpea-format_live_audio_input_permission"), "android.permission.RECORD_AUDIO");
            }
        }
        return this.isGranted;
    }

    public final void messageOnScreen(SpannableString spannableString) {
        String nickName;
        long jLongValue;
        C2277931DzA c2277931DzA;
        InterfaceC1162204Zt<String> interfaceC1162204ZtTl1;
        C2277931DzA c2277931DzA2;
        InterfaceC1702306eo<User> interfaceC1702306eoMl1;
        User value;
        String userId;
        Long longOrNull;
        C2277931DzA c2277931DzA3;
        InterfaceC1702306eo<User> interfaceC1702306eoMl12;
        User value2;
        FormatLiveInputLogic logic = getLogic();
        C1E1A c1e1a = new C1E1A();
        c1e1a.LIZ = spannableString;
        FormatLiveServiceLogic liveServiceLogic = getLiveServiceLogic();
        if (liveServiceLogic == null || (c2277931DzA3 = liveServiceLogic.c) == null || (interfaceC1702306eoMl12 = c2277931DzA3.Ml1()) == null || (value2 = interfaceC1702306eoMl12.getValue()) == null || (nickName = value2.getNickName()) == null) {
            nickName = "";
        }
        c1e1a.LIZJ = nickName;
        FormatLiveServiceLogic liveServiceLogic2 = getLiveServiceLogic();
        if (liveServiceLogic2 != null && (c2277931DzA2 = liveServiceLogic2.c) != null && (interfaceC1702306eoMl1 = c2277931DzA2.Ml1()) != null && (value = interfaceC1702306eoMl1.getValue()) != null && (userId = value.getUserId()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(userId)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c1e1a.LJFF = jLongValue;
        c1e1a.LJ = true;
        c1e1a.LJI = true;
        logic.onMessageSendSuccess(c1e1a);
        FormatLiveServiceLogic liveServiceLogic3 = getLiveServiceLogic();
        if (liveServiceLogic3 != null && (c2277931DzA = liveServiceLogic3.c) != null && (interfaceC1162204ZtTl1 = c2277931DzA.tl1()) != null) {
            interfaceC1162204ZtTl1.setValue("");
        }
        setSoftInputBufferContent("");
    }

    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    public View onCreateView(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewOnCreateView = super.onCreateView(parent);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.jc__res_0x7f0a404f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.mClInput = (ConstraintLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ly8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.mVoiceTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.ly7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.mVoiceIv = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.lyk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.mInputTv = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.jec);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.mInputIv = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewOnCreateView, R.id.nh4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.sendButton = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        return viewOnCreateView;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00f9  */
    @Override // com.ss.android.ugc.aweme.rips.RipsUI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onViewCreated(android.view.View r6) {
        /*
            Method dump skipped, instructions count: 253
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.format.live.rips.interaction.cleanscreen.input.FormatLiveInputUI.onViewCreated(android.view.View):void");
    }
}
