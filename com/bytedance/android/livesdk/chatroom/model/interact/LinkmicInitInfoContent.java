package com.bytedance.android.livesdk.chatroom.model.interact;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596509zk;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkmicInitInfoContent extends FlexModelBase<ILinkmicInitInfoContent> implements ILinkmicInitInfoContent, InterfaceC2508409lX, C07WH {
    public static final C2596509zk Companion = new C2596509zk();
    public static final InterfaceC21248117ym<LinkmicInitInfoContent> META;
    public static final InterfaceC21252217zR meta_audio_chat_init_info;
    public static final InterfaceC21252217zR meta_video_chat_init_info;

    @SerializedName("audio_chat_init_info")
    public InitInfoSetting audioChatInitInfo;
    public NullableCachedModelProperty<InitInfoSetting> audioChatInitInfoDelegate;

    @SerializedName("video_chat_init_info")
    public InitInfoSetting videoChatInitInfo;
    public NullableCachedModelProperty<InitInfoSetting> videoChatInitInfoDelegate;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicInitInfoContent
    public InitInfoSetting getAudioChatInitInfo() {
        return this.audioChatInitInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicInitInfoContent
    public InitInfoSetting getVideoChatInitInfo() {
        return this.videoChatInitInfoDelegate.getValue();
    }

    public void setAudioChatInitInfo(InitInfoSetting initInfoSetting) {
        this.audioChatInitInfoDelegate.setValue(initInfoSetting);
    }

    public void setVideoChatInitInfo(InitInfoSetting initInfoSetting) {
        this.videoChatInitInfoDelegate.setValue(initInfoSetting);
    }

    public LinkmicInitInfoContent() {
        super(ILinkmicInitInfoContent.class);
        this.videoChatInitInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_video_chat_init_info, null);
        this.audioChatInitInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_audio_chat_init_info, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("video_chat_init_info", 1, new C21247617yh("webcast.data.InitInfoSetting"), AFLambdaS301S0000000_5.get$arr$(943));
        meta_video_chat_init_info = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("audio_chat_init_info", 2, new C21247617yh("webcast.data.InitInfoSetting"), AFLambdaS301S0000000_5.get$arr$(942));
        meta_audio_chat_init_info = c21247917yk2;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk, c21247917yk2};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkmicInitInfoContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.data.LinkmicInitInfoContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 2);
        META = new C21247817yj(LinkmicInitInfoContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkmicInitInfoContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.videoChatInitInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_video_chat_init_info, null);
        this.audioChatInitInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_audio_chat_init_info, null);
        getDataNode().initWith(reader, META);
    }
}
