package com.bytedance.android.live.liveinteract.digitavatar;

import X.C0CGR;
import X.C0CGS;
import X.InterfaceC639450Ovs;
import com.GlobalProxyLancet;
import com.bef.effectsdk.message.MessageCenter;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.digitavatar.AvatarGender;
import com.bytedance.android.live.liveinteract.digitavatar.DigitAvatarMsgController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class DigitAvatarMsgController implements MessageCenter.Listener {
    public InterfaceC639450Ovs a;
    public final TransmitHandler b;
    public C0CGS c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AvatarStickerType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AvatarStickerType[] $VALUES;
        public static final AvatarStickerType DigitAvatar;
        public static final AvatarStickerType Recognition;

        public static EnumEntries<AvatarStickerType> getEntries() {
            return $ENTRIES;
        }

        public static AvatarStickerType[] values() {
            return (AvatarStickerType[]) $VALUES.clone();
        }

        static {
            AvatarStickerType avatarStickerType = new AvatarStickerType("Recognition", 0);
            Recognition = avatarStickerType;
            AvatarStickerType avatarStickerType2 = new AvatarStickerType("DigitAvatar", 1);
            DigitAvatar = avatarStickerType2;
            AvatarStickerType[] avatarStickerTypeArr = {avatarStickerType, avatarStickerType2};
            $VALUES = avatarStickerTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(avatarStickerTypeArr);
        }

        public static AvatarStickerType valueOf(String str) {
            return (AvatarStickerType) Enum.valueOf(AvatarStickerType.class, str);
        }

        public AvatarStickerType(String str, int i) {
        }
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("向effect发送可见性指令 visible=");
        sb.append(true);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        LIZIZ(8192, 208, 1, null);
    }

    public final void LJ(String mode) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        LIZIZ(8192, 203, 0, mode);
    }

    public DigitAvatarMsgController(InterfaceC639450Ovs interfaceC639450Ovs) {
        this.a = interfaceC639450Ovs;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DigitAvatarMsgController_<init>_uiHandler");
        this.b = transmitHandler;
    }

    public final void LIZ(C0CGR action) {
        Intrinsics.checkNotNullParameter(action, "action");
        List<C0CGR> actions = CollectionsKt__CollectionsJVMKt.listOf(action);
        Intrinsics.checkNotNullParameter(actions, "actions");
        JSONArray jSONArray = new JSONArray();
        JSONArray jSONArray2 = new JSONArray();
        for (C0CGR c0cgr : actions) {
            jSONArray.put(c0cgr.LIZ);
            jSONArray2.put(c0cgr.LIZIZ);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("playClip", jSONArray);
        jSONObject.put("playMode", jSONArray2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("向effect发送动作指令，actionList=");
        sb.append(actions);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        LIZIZ(8192, 204, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public final void LIZLLL(float f, int i) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put(0);
        jSONArray.put(i);
        jSONArray.put(0);
        JSONArray jSONArray2 = new JSONArray();
        jSONArray2.put(0);
        jSONArray2.put(0);
        jSONArray2.put(0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("position", jSONArray);
        jSONObject.put("orientation", jSONArray2);
        jSONObject.put("scale", Float.valueOf(f));
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("向effect发送调整相机位置指令 position=[");
        sb.append(0);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(0);
        sb.append("], scale=");
        sb.append(f);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        LIZIZ(8192, 206, 0, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
    }

    public final void LIZIZ(int i, int i2, int i3, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("向Effect的消息：msgType=0x");
        CharsKt.checkRadix(16);
        String string = Integer.toString(8192, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        sb.append(", arg1=");
        sb.append(i2);
        sb.append(", arg2=");
        sb.append(i3);
        sb.append(", arg3=");
        sb.append(str);
        ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
        InterfaceC639450Ovs interfaceC639450Ovs = this.a;
        if (interfaceC639450Ovs != null) {
            interfaceC639450Ovs.sendEffectMsg(8192, i2, i3, str);
        }
    }

    @Override // com.bef.effectsdk.message.MessageCenter.Listener
    public final void onMessageReceived(int i, final int i2, final int i3, final String str) {
        if (i == 26214) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("收到Effect的消息：msgType=0x");
            CharsKt.checkRadix(16);
            String string = Integer.toString(i, 16);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            sb.append(", arg1=");
            sb.append(i2);
            sb.append(", arg2=");
            sb.append(i3);
            sb.append(", arg3=");
            sb.append(str);
            ALogger.i("KtvDigitAvatar", StringBuilderCache.release(sb));
            this.b.post(new Runnable() { // from class: X.0CGQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    AvatarGender avatarGender;
                    C0CGS c0cgs;
                    int i4 = i2;
                    String str2 = "未知错误";
                    if (i4 != 7) {
                        if (i4 != 8) {
                            if (i4 != 101) {
                                if (i4 == 102) {
                                    int i5 = i3;
                                    if (i5 != 1) {
                                        if (i5 == 2 && (c0cgs = this.c) != null) {
                                            c0cgs.LIZIZ(DigitAvatarMsgController.AvatarStickerType.DigitAvatar);
                                            return;
                                        }
                                        return;
                                    }
                                    C0CGS c0cgs2 = this.c;
                                    if (c0cgs2 == null) {
                                        return;
                                    }
                                    c0cgs2.LIZIZ(DigitAvatarMsgController.AvatarStickerType.Recognition);
                                    return;
                                }
                                return;
                            }
                            C0CGS c0cgs3 = this.c;
                            if (c0cgs3 == null) {
                                return;
                            }
                            c0cgs3.LIZ(i3, System.currentTimeMillis(), this.a);
                            return;
                        }
                        int iOptInt = -1;
                        try {
                            JSONObject jSONObject = new JSONObject(str);
                            iOptInt = jSONObject.optInt("code", -1);
                            String strOptString = jSONObject.optString("msg", "未知错误");
                            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                            str2 = strOptString;
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.liv1.dig6.DigitAvatarMsgController$processMessageOnUiThread$1", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            ALogger.w("KtvDigitAvatar", "解析avatar识别失败信息时出错", e);
                        }
                        C0CGS c0cgs4 = this.c;
                        if (c0cgs4 == null) {
                            return;
                        }
                        c0cgs4.LIZLLL(iOptInt, str2);
                        return;
                    }
                    String str3 = str;
                    if (str3 != null) {
                        if (i3 == 2) {
                            avatarGender = AvatarGender.Female;
                        } else {
                            avatarGender = AvatarGender.Male;
                        }
                        C0CGS c0cgs5 = this.c;
                        if (c0cgs5 == null) {
                            return;
                        }
                        c0cgs5.LIZJ(avatarGender, str3);
                        return;
                    }
                    C0CGS c0cgs6 = this.c;
                    if (c0cgs6 == null) {
                        return;
                    }
                    c0cgs6.LIZLLL(-2, "未知错误");
                }
            });
        }
    }
}
